package com.mobilehackinglab.yay.tidelock;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: AuthManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/AuthManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "yaysecurerandomyay", "Ljava/security/SecureRandom;", "yaycryptoyay", "Lcom/mobilehackinglab/yay/tidelock/CryptoManager;", "isMasterPasswordSet", "", "isUserAuthenticated", "setMasterPassword", "", "password", "", "verifyMasterPassword", "hashPassword", "", "salt", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class AuthManager {
    private static boolean userAuthenticated = false;
    private static final String yayhashyay = "master_hash";
    private static final String yayprefsyay = "auth_prefs";
    private static final String yaysaltyay = "master_salt";
    private final SharedPreferences prefs;
    private final CryptoManager yaycryptoyay;
    private final SecureRandom yaysecurerandomyay;

    public AuthManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(yayprefsyay, 0);
        this.yaysecurerandomyay = new SecureRandom();
        this.yaycryptoyay = new CryptoManager();
    }

    public final boolean isMasterPasswordSet() {
        return this.prefs.contains(yayhashyay) && this.prefs.contains(yaysaltyay);
    }

    public final boolean isUserAuthenticated() {
        return userAuthenticated;
    }

    public final void setMasterPassword(String password) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(password, "password");
        byte[] bArr = new byte[16];
        this.yaysecurerandomyay.nextBytes(bArr);
        byte[] bArrHashPassword = hashPassword(password, bArr);
        this.prefs.edit().putString(yaysaltyay, Base64.encodeToString(this.yaycryptoyay.yayencryptdatayay(bArr), 2)).putString(yayhashyay, Base64.encodeToString(this.yaycryptoyay.yayencryptdatayay(bArrHashPassword), 2)).apply();
    }

    public final boolean verifyMasterPassword(String password) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String string;
        Intrinsics.checkNotNullParameter(password, "password");
        String string2 = this.prefs.getString(yaysaltyay, null);
        if (string2 == null || (string = this.prefs.getString(yayhashyay, null)) == null) {
            return false;
        }
        byte[] bArrDecode = Base64.decode(string2, 2);
        byte[] bArrDecode2 = Base64.decode(string, 2);
        CryptoManager cryptoManager = this.yaycryptoyay;
        Intrinsics.checkNotNull(bArrDecode);
        byte[] bArrYaydecryptdatayay = cryptoManager.yaydecryptdatayay(bArrDecode);
        CryptoManager cryptoManager2 = this.yaycryptoyay;
        Intrinsics.checkNotNull(bArrDecode2);
        boolean zEquals = Arrays.equals(cryptoManager2.yaydecryptdatayay(bArrDecode2), hashPassword(password, bArrYaydecryptdatayay));
        if (zEquals) {
            userAuthenticated = true;
        }
        return zEquals;
    }

    private final byte[] hashPassword(String password, byte[] salt) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(salt);
        byte[] bytes = password.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bArrDigest;
    }
}
