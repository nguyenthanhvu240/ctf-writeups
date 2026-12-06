# Edge Writeup

**Difficulty:** Medium  
**Target:** 10.1.84.80  
**Objective:** Conduct an assumed breach penetration test against
Vantara, starting from the provided jmorris credentials,
and retrieve the root flag.

---

## Recon

### Port Scan

The initial Nmap scan was performed to identify open services
on the target.

```bash
nmap -sCV 10.1.84.80
```

The scan revealed the following open ports:

```text
PORT     STATE SERVICE       VERSION
135/tcp  open  msrpc         Microsoft Windows RPC
445/tcp  open  microsoft-ds?
3389/tcp open  ms-wbt-server
| rdp-ntlm-info:
|   Target_Name: VANTARAOPS
|   NetBIOS_Computer_Name: VANTARAOPS
|   Product_Version: 10.0.26100
5985/tcp open  http          Microsoft HTTPAPI httpd 2.0
```

Key observations:

- Port 5985 is open, indicating WinRM is available
  for remote management.
- Port 3389 is open, indicating RDP is available.
- Port 445 exposes SMB.
- The RDP NTLM information discloses the hostname
  VANTARAOPS and Windows build number 26100.

---

## Initial Access via WinRM

The client provided the following starting credentials:

```text
Username: jmorris
Password: [REDACTED]
```

Port 5985 (WinRM) was used to establish an initial
PowerShell session using Evil-WinRM.

The connection succeeded.

```text
Info: Establishing connection to remote endpoint
Info: Connection successful
```

After logging in, basic enumeration of the filesystem
was performed.

```powershell
dir C:\
type C:\README.txt
```

![alt text](image-18.png)

The README.txt file disclosed the following share path:

```text
\\VANTARAOPS\VantaraOps
```

It also referenced an IT-managed automation directory.

Local Windows accounts were enumerated.

```powershell
net user
```
![alt text](image-19.png)

Several interesting service accounts were identified:

```text
svc_vdi
svc_vdi_mgmt
svc_backup
```

The svc_vdi and svc_vdi_mgmt accounts were identified
as potential escalation targets, but no credentials
were immediately available on disk.

---

## Credential Extraction from Edge Process Memory

Since RDP was open and the target appeared to be
a VDI environment, the Microsoft Edge browser process
was investigated.

EdgeSnapper was used to identify plaintext credentials
stored in the browser's process memory.

### Preparing EdgeSnapper

The source code was cloned from its repository and
compiled on Kali using the MinGW cross-compiler.

```bash
sudo apt install mingw-w64
```

The repository directory names were inconsistent.
The live memory extraction source file, edgeSnapper.cpp,
was located in the PathBeta directory.

```bash
find /home/kali/Downloads/labs/EdgeSnapper \
  -name "edgeSnapper.cpp"
```

Since RDP was open and the target appeared to be a VDI environment, the Edge browser process was assumed to be running. The EdgeSnapper tool was used to extract plaintext credentials stored in the browser's memory.

The source code was cloned from the official repository and compiled on Kali using the MinGW cross-compiler. The repository directory names are inconsistent; the live memory extraction source file '(edgeSnapper.cpp)' is located in the 'PathBeta' directory.

The 'processsnapshot.h' header was missing from the cross-compilation toolchain, so it was downloaded manually.

    cd /home/kali/Downloads/labs/EdgeSnapper/PathBeta
    wget https://raw.githubusercontent.com/mingw-w64/mingw-w64/master/mingw-w64-headers/include/processsnapshot.h
    x86_64-w64-mingw32-g++ edgeSnapper.cpp -I. -o edgeSnapper_live.exe -static -static-libgcc -static-libstdc++ -ldbghelp -lpsapi


The resulting executable was named:

```text
edgeSnapper_live.exe
```

![alt text](image-20.png)

### Transferring the Executable

An attempt to upload the binary using Evil-WinRM
failed with an NTLM decryption error.

```text
Error: Upload failed. Check filenames or paths:
Could not decrypt NTLM message. ().

Error: Connection timeout or error occurred:
WinRM::WinRMHTTPTransportError
```

A Python HTTP server was started on Kali, and the
executable was transferred using PowerShell.

The binary was placed in C:\Windows\Temp because
the user's Documents directory presented write
permission issues.

![alt text](image-21.png)

### Extracting Credentials

The tool successfully scanned the msedge.exe process.

```text
[*] Scanning processes for msedge.exe
[+] Found msedge.exe at PID 6124

[*] Creating handle to process 6124
[+] Handle to process acquired!

[*] Attempting Process Snapshot...
[+] Process successfully Snapshotted!

[*] Scanning frozen snapshot regions...
```

Among the extracted credential records, the following
service account was identified:

```text
Username/eMail: svc_vdi
Password:       [REDACTED]
```

This confirmed that plaintext credentials were exposed
in Microsoft Edge process memory.

---

## RDP Access and Kiosk Escape

The recovered svc_vdi credentials were used to connect
to the target via RDP using FreeRDP.

The session opened a restricted kiosk interface
displaying a Vantara plant operations dashboard.

The session landed in a restricted kiosk interface displaying a Vantara plant operations dashboard. In the left navigation menu, the "Support Contact" link opened an Edge browser window.

```text
Support Contact
```

In the Edge address bar, the local 'cmd.exe' path was entered.

![alt text](image-22.png)


---

## Credential Discovery in putty.conf

After obtaining a command shell, the Documents directory
of the svc_vdi account was inspected.

```cmd
cd C:\Users\svc_vdi.VANTARAOPS\Documents
type putty.conf
```

![alt text](image-24.png)

The file contained a PowerShell script for configuring
a PuTTY session named VDI-MGMT.

Relevant configuration:

```text
Session:    VDI-MGMT
HostName:   10.10.10.25
Protocol:   ssh
PortNumber: 22
UserName:   svc_vdi_mgmt
Password:   [REDACTED]
```

The configuration stored a plaintext password for
the svc_vdi_mgmt service account.

The recovered credentials provided a path to
a higher-privileged account.

---

## Privilege Escalation and Flag Retrieval

The svc_vdi_mgmt credentials discovered in putty.conf
were used to establish a new WinRM session.

Authentication succeeded.

The account had sufficient privileges to access
the Administrator's desktop directly.

```powershell
cd C:\Users\Administrator\Desktop
type root.txt
```

![alt text](image-25.png)
