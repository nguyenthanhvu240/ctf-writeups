# HackSmarter — Embedded (Medium)

**Platform:** HackSmarter  
**Challenge:** Embedded  
**Difficulty:** Medium  
**Target:** `10.1.58.99`  
**Category:** Web Application / Authentication / Sensitive File Disclosure / SSH  
**Objective:** Retrieve the flag from the target machine.

## 1. Reconnaissance and Port Scanning

I started by scanning the target to identify exposed ports and running services.

```bash
rustscan -a 10.1.58.99 -- -sC -sV
```

The scan identified three open ports:

| Port | Service | Version / Details |
|---|---|---|
| 22 | SSH | OpenSSH 9.6p1 Ubuntu |
| 2222 | SSH | OpenSSH 10.0p2 Debian |
| 8080 | HTTP | Gunicorn — HackSmarter Cloud |

The web application was accessible on port `8080`, while two SSH services were exposed on ports `22` and `2222`.

The HTTP service redirected to the `/login` endpoint, so I proceeded with web application enumeration.

## 2. Initial Access — Login as Brian

The challenge provided a standard user account:

- **Username:** `brian`
- **Password:** `HackSmarter123!`

I accessed the web application at:

```text
http://10.1.58.99:8080
```

Using the provided credentials, I successfully authenticated to the application.

![alt text](image.png)

## 3. Account Enumeration and MFA Configuration

The challenge also provided a list of potential usernames in `usernames.txt`, along with a leaked password:

```text
cJ2yxWMs3XEHbO
```

I used the supplied username list to investigate the application's account and authentication functionality.

During this process, I identified an MFA-related configuration feature and examined the available account settings.

![alt text](image-1.png)

## 4. Credential Testing — Access as Tommy

Next, I tested the leaked password against the usernames supplied with the challenge.

I identified a valid credential combination for the `tommy` account and successfully authenticated to the application.

![alt text](image-2.png)

This provided access to functionality associated with Tommy's account, which I investigated further.

## 5. HTML Injection — Sensitive File Disclosure

While exploring the application, I discovered a report-rendering feature that processed user-controlled HTML content.

I tested whether the rendering functionality could access local files by injecting an HTML image element containing a `file://` URI.

First, I used the following payload to attempt to read `/etc/passwd`:

```html
<img src="file:///etc/passwd">
```

The application rendered the local file content, demonstrating that the report-rendering functionality could expose files from the underlying system.

![alt text](image-3.png)

### Extracting Tommy's SSH Private Key

After confirming local file disclosure, I attempted to retrieve Tommy's SSH private key.

I used the following payload:

```html
<img src="file:///home/tommy/.ssh/id_rsa">
```

The application exposed the contents of the SSH private key.

![alt text](image-4.png)

I saved the retrieved key locally as `key.txt` for SSH authentication.

## 6. SSH Authentication — Tommy

With the private key obtained, I attempted to connect to the second SSH service running on port `2222`.

```bash
ssh tommy@10.1.58.99 -i key.txt -p 2222
```

Initially, SSH rejected the key because its file permissions were too permissive.

I corrected the permissions:

```
chmod 600 key.txt
```

Then, I retried the SSH connection:

```bash
ssh tommy@10.1.58.99 -i key.txt -p 2222
```

The authentication succeeded, providing an interactive shell as `tommy`.

![alt text](image-5.png)

## 7. Flag Retrieval

After obtaining SSH access, I checked the current user's home directory:

```bash
ls -la
```

The directory contained `flag.txt`.

I retrieved the flag:

```bash
cat flag.txt
```
![alt text](image-6.png)

