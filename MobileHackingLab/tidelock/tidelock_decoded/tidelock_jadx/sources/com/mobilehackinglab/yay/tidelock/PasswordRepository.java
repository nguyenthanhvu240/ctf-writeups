package com.mobilehackinglab.yay.tidelock;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PasswordRepository.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0014\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/PasswordRepository;", "", "yaycontextyay", "Landroid/content/Context;", "yaycryptoyay", "Lcom/mobilehackinglab/yay/tidelock/CryptoManager;", "<init>", "(Landroid/content/Context;Lcom/mobilehackinglab/yay/tidelock/CryptoManager;)V", "yaygsonyay", "Lcom/google/gson/Gson;", "yayfileyay", "", "yaybackupfileyay", "yaygetfileyay", "Ljava/io/File;", "yayisvaultlockedyay", "", "yayloadentriesyay", "", "Lcom/mobilehackinglab/yay/tidelock/PasswordEntry;", "yaysaveentriesyay", "", "yayentriesyay", "yaybackupentriesyay", "yayrestoreentriesyay", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class PasswordRepository {
    private final String yaybackupfileyay;
    private final Context yaycontextyay;
    private final CryptoManager yaycryptoyay;
    private final String yayfileyay;
    private final Gson yaygsonyay;

    public PasswordRepository(Context yaycontextyay, CryptoManager yaycryptoyay) {
        Intrinsics.checkNotNullParameter(yaycontextyay, "yaycontextyay");
        Intrinsics.checkNotNullParameter(yaycryptoyay, "yaycryptoyay");
        this.yaycontextyay = yaycontextyay;
        this.yaycryptoyay = yaycryptoyay;
        this.yaygsonyay = new Gson();
        this.yayfileyay = "passwords.enc";
        this.yaybackupfileyay = "passwords.json";
    }

    private final File yaygetfileyay() {
        return new File(this.yaycontextyay.getFilesDir(), this.yayfileyay);
    }

    public final boolean yayisvaultlockedyay() {
        return yaygetfileyay().exists();
    }

    public final List<PasswordEntry> yayloadentriesyay() {
        File fileYaygetfileyay = yaygetfileyay();
        if (!fileYaygetfileyay.exists()) {
            return CollectionsKt.emptyList();
        }
        String str = new String(this.yaycryptoyay.yaydecryptdatayay(FilesKt.readBytes(fileYaygetfileyay)), Charsets.UTF_8);
        if (StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        List<PasswordEntry> list = (List) this.yaygsonyay.fromJson(str, new TypeToken<List<? extends PasswordEntry>>() { // from class: com.mobilehackinglab.yay.tidelock.PasswordRepository$yayloadentriesyay$yaytypeyay$1
        }.getType());
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final void yaysaveentriesyay(List<PasswordEntry> yayentriesyay) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(yayentriesyay, "yayentriesyay");
        String json = this.yaygsonyay.toJson(yayentriesyay);
        Intrinsics.checkNotNull(json);
        byte[] bytes = json.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        FilesKt.writeBytes(yaygetfileyay(), this.yaycryptoyay.yayencryptdatayay(bytes));
    }

    public final boolean yaybackupentriesyay() {
        String json = this.yaygsonyay.toJson(yayloadentriesyay());
        File file = new File(this.yaycontextyay.getExternalFilesDir(null), this.yaybackupfileyay);
        if (file.exists()) {
            file.delete();
        }
        try {
            Intrinsics.checkNotNull(json);
            FilesKt.writeText$default(file, json, null, 2, null);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean yayrestoreentriesyay() {
        File file = new File(this.yaycontextyay.getExternalFilesDir(null), this.yaybackupfileyay);
        if (!file.exists()) {
            return false;
        }
        try {
            Object objFromJson = this.yaygsonyay.fromJson(FilesKt.readText$default(file, null, 1, null), new TypeToken<List<? extends PasswordEntry>>() { // from class: com.mobilehackinglab.yay.tidelock.PasswordRepository$yayrestoreentriesyay$yaytypeyay$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            yaysaveentriesyay((List) objFromJson);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
