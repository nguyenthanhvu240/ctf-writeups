package com.mobilehackinglab.yay.tidelock;

import android.security.keystore.KeyGenParameterSpec;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CryptoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/CryptoManager;", "", "<init>", "()V", "yaykeystoreyay", "Ljava/security/KeyStore;", "yaygetkeyyay", "Ljavax/crypto/SecretKey;", "yayencryptdatayay", "", "yayplaintextyay", "yaydecryptdatayay", "yaycipherdatayay", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class CryptoManager {
    private static final String yayaliasyay = "PasswordManagerKey";
    private static final int yayivsizeyay = 12;
    private static final String yayschemeyay = "AndroidKeyStore";
    private static final int yaytaglengthyay = 128;
    private static final String yaytransformationyay = "AES/GCM/NoPadding";
    private final KeyStore yaykeystoreyay;

    public CryptoManager() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(yayschemeyay);
        keyStore.load(null);
        Intrinsics.checkNotNullExpressionValue(keyStore, "apply(...)");
        this.yaykeystoreyay = keyStore;
    }

    private final SecretKey yaygetkeyyay() throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Key key = this.yaykeystoreyay.getKey(yayaliasyay, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", yayschemeyay);
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(yayaliasyay, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
        keyGenerator.init(keyGenParameterSpecBuild);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    public final byte[] yayencryptdatayay(byte[] yayplaintextyay) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(yayplaintextyay, "yayplaintextyay");
        SecretKey secretKeyYaygetkeyyay = yaygetkeyyay();
        Cipher cipher = Cipher.getInstance(yaytransformationyay);
        cipher.init(1, secretKeyYaygetkeyyay);
        byte[] iv = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(yayplaintextyay);
        Intrinsics.checkNotNull(iv);
        Intrinsics.checkNotNull(bArrDoFinal);
        return ArraysKt.plus(iv, bArrDoFinal);
    }

    public final byte[] yaydecryptdatayay(byte[] yaycipherdatayay) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(yaycipherdatayay, "yaycipherdatayay");
        if (yaycipherdatayay.length < 12) {
            throw new IllegalArgumentException("Invalid cipher data");
        }
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(yaycipherdatayay, 0, 12);
        byte[] bArrCopyOfRange2 = ArraysKt.copyOfRange(yaycipherdatayay, 12, yaycipherdatayay.length);
        SecretKey secretKeyYaygetkeyyay = yaygetkeyyay();
        Cipher cipher = Cipher.getInstance(yaytransformationyay);
        cipher.init(2, secretKeyYaygetkeyyay, new GCMParameterSpec(128, bArrCopyOfRange));
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }
}
