package com.mobilehackinglab.yay.tidelock;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PasswordEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/PasswordEntry;", "Landroid/os/Parcelable;", "website", "", "url", "username", "password", "favicon", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V", "getWebsite", "()Ljava/lang/String;", "getUrl", "getUsername", "getPassword", "getFavicon", "()[B", "setFavicon", "([B)V", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final /* data */ class PasswordEntry implements Parcelable {
    public static final Parcelable.Creator<PasswordEntry> CREATOR = new Creator();
    private byte[] favicon;
    private final String password;
    private final String url;
    private final String username;
    private final String website;

    /* JADX INFO: compiled from: PasswordEntry.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Creator implements Parcelable.Creator<PasswordEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordEntry createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PasswordEntry(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createByteArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordEntry[] newArray(int i) {
            return new PasswordEntry[i];
        }
    }

    public static /* synthetic */ PasswordEntry copy$default(PasswordEntry passwordEntry, String str, String str2, String str3, String str4, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = passwordEntry.website;
        }
        if ((i & 2) != 0) {
            str2 = passwordEntry.url;
        }
        if ((i & 4) != 0) {
            str3 = passwordEntry.username;
        }
        if ((i & 8) != 0) {
            str4 = passwordEntry.password;
        }
        if ((i & 16) != 0) {
            bArr = passwordEntry.favicon;
        }
        byte[] bArr2 = bArr;
        String str5 = str3;
        return passwordEntry.copy(str, str2, str5, str4, bArr2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWebsite() {
        return this.website;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final byte[] getFavicon() {
        return this.favicon;
    }

    public final PasswordEntry copy(String website, String url, String username, String password, byte[] favicon) {
        Intrinsics.checkNotNullParameter(website, "website");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        return new PasswordEntry(website, url, username, password, favicon);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PasswordEntry)) {
            return false;
        }
        PasswordEntry passwordEntry = (PasswordEntry) other;
        return Intrinsics.areEqual(this.website, passwordEntry.website) && Intrinsics.areEqual(this.url, passwordEntry.url) && Intrinsics.areEqual(this.username, passwordEntry.username) && Intrinsics.areEqual(this.password, passwordEntry.password) && Intrinsics.areEqual(this.favicon, passwordEntry.favicon);
    }

    public int hashCode() {
        int iHashCode = ((((((this.website.hashCode() * 31) + this.url.hashCode()) * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31;
        byte[] bArr = this.favicon;
        return iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public String toString() {
        return "PasswordEntry(website=" + this.website + ", url=" + this.url + ", username=" + this.username + ", password=" + this.password + ", favicon=" + Arrays.toString(this.favicon) + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.website);
        dest.writeString(this.url);
        dest.writeString(this.username);
        dest.writeString(this.password);
        dest.writeByteArray(this.favicon);
    }

    public PasswordEntry(String website, String url, String username, String password, byte[] bArr) {
        Intrinsics.checkNotNullParameter(website, "website");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        this.website = website;
        this.url = url;
        this.username = username;
        this.password = password;
        this.favicon = bArr;
    }

    public /* synthetic */ PasswordEntry(String str, String str2, String str3, String str4, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : bArr);
    }

    public final String getWebsite() {
        return this.website;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getPassword() {
        return this.password;
    }

    public final byte[] getFavicon() {
        return this.favicon;
    }

    public final void setFavicon(byte[] bArr) {
        this.favicon = bArr;
    }
}
