package com.mobilehackinglab.yay.tidelock;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001bH\u0002J\b\u0010&\u001a\u00020\u001dH\u0002J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u0018H\u0016J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u0018H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/mobilehackinglab/yay/tidelock/PasswordDetailDialogFragment$PasswordUpdateListener;", "<init>", "()V", "yaywebsiteyay", "Landroid/widget/EditText;", "yayurlyay", "yayusernameyay", "yaypasswordyay", "yayaddentrybuttonyay", "Landroid/widget/Button;", "yaypasswordsrecycleryay", "Landroidx/recyclerview/widget/RecyclerView;", "yaybackupbuttonyay", "yayrestorebuttonyay", "yaycryptoyay", "Lcom/mobilehackinglab/yay/tidelock/CryptoManager;", "yayrepositoryyay", "Lcom/mobilehackinglab/yay/tidelock/PasswordRepository;", "yayauthyay", "Lcom/mobilehackinglab/yay/tidelock/AuthManager;", "yaycurrententriesyay", "", "Lcom/mobilehackinglab/yay/tidelock/PasswordEntry;", "allowedSchemes", "", "", "onCreate", "", "yaybundleyay", "Landroid/os/Bundle;", "yayauthenticatedyay", "yayupdateuiyay", "yayaddentryyay", "isValidUrl", "", "url", "yayclearinputsyay", "onPasswordUpdated", "entry", "onFaviconFetched", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class MainActivity extends AppCompatActivity implements PasswordDetailDialogFragment.PasswordUpdateListener {
    private Button yayaddentrybuttonyay;
    private AuthManager yayauthyay;
    private Button yaybackupbuttonyay;
    private CryptoManager yaycryptoyay;
    private RecyclerView yaypasswordsrecycleryay;
    private EditText yaypasswordyay;
    private PasswordRepository yayrepositoryyay;
    private Button yayrestorebuttonyay;
    private EditText yayurlyay;
    private EditText yayusernameyay;
    private EditText yaywebsiteyay;
    private List<PasswordEntry> yaycurrententriesyay = new ArrayList();
    private final List<String> allowedSchemes = CollectionsKt.listOf((Object[]) new String[]{"http://", "https://", "ftp://", "smb://", "rdp://", "ssh://", "scp://"});

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle yaybundleyay) {
        super.onCreate(yaybundleyay);
        File file = new File(getFilesDir(), "flag.txt");
        Button button = null;
        try {
            if (!file.exists()) {
                FilesKt.writeText$default(file, "MHL{yay_fake_flag_yay}", null, 2, null);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.yaycryptoyay = new CryptoManager();
        MainActivity mainActivity = this;
        this.yayauthyay = new AuthManager(mainActivity);
        CryptoManager cryptoManager = this.yaycryptoyay;
        if (cryptoManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yaycryptoyay");
            cryptoManager = null;
        }
        this.yayrepositoryyay = new PasswordRepository(mainActivity, cryptoManager);
        AuthManager authManager = this.yayauthyay;
        if (authManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayauthyay");
            authManager = null;
        }
        if (!authManager.isMasterPasswordSet()) {
            startActivity(new Intent(mainActivity, (Class<?>) CreateMasterPasswordActivity.class));
            finish();
            return;
        }
        boolean booleanExtra = getIntent().getBooleanExtra("FROM_LOCKER_UNLOCKED", false);
        AuthManager authManager2 = this.yayauthyay;
        if (authManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayauthyay");
            authManager2 = null;
        }
        if (authManager2.isMasterPasswordSet() && !booleanExtra) {
            startActivity(new Intent(mainActivity, (Class<?>) LockerActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_main);
        this.yaywebsiteyay = (EditText) findViewById(R.id.websiteEditText);
        this.yayurlyay = (EditText) findViewById(R.id.urlEditText);
        this.yayusernameyay = (EditText) findViewById(R.id.usernameEditText);
        this.yaypasswordyay = (EditText) findViewById(R.id.passwordEditText);
        this.yayaddentrybuttonyay = (Button) findViewById(R.id.addEntryButton);
        this.yaypasswordsrecycleryay = (RecyclerView) findViewById(R.id.passwordsRecyclerView);
        this.yaybackupbuttonyay = (Button) findViewById(R.id.backupButton);
        this.yayrestorebuttonyay = (Button) findViewById(R.id.restoreButton);
        RecyclerView recyclerView = this.yaypasswordsrecycleryay;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yaypasswordsrecycleryay");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(mainActivity));
        Button button2 = this.yayaddentrybuttonyay;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayaddentrybuttonyay");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.MainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        Button button3 = this.yaybackupbuttonyay;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yaybackupbuttonyay");
            button3 = null;
        }
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$2(this.f$0, view);
            }
        });
        Button button4 = this.yayrestorebuttonyay;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayrestorebuttonyay");
        } else {
            button = button4;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$3(this.f$0, view);
            }
        });
        yayauthenticatedyay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.yayaddentryyay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(final MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        new AlertDialog.Builder(this$0).setTitle("Backup Warning").setMessage("This backup will be stored in plaintext. We aren't responsible if this data gets read by other applications.").setPositiveButton("Proceed", new DialogInterface.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.MainActivity$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.onCreate$lambda$2$lambda$1(this.f$0, dialogInterface, i);
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$lambda$1(MainActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PasswordRepository passwordRepository = this$0.yayrepositoryyay;
        if (passwordRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayrepositoryyay");
            passwordRepository = null;
        }
        if (passwordRepository.yaybackupentriesyay()) {
            Toast.makeText(this$0, "Backup successful", 0).show();
        } else {
            Toast.makeText(this$0, "Backup failed", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PasswordRepository passwordRepository = this$0.yayrepositoryyay;
        if (passwordRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayrepositoryyay");
            passwordRepository = null;
        }
        if (passwordRepository.yayrestoreentriesyay()) {
            Toast.makeText(this$0, "Restore successful", 0).show();
            this$0.yayauthenticatedyay();
        } else {
            Toast.makeText(this$0, "Restore failed", 0).show();
        }
    }

    private final void yayauthenticatedyay() {
        try {
            PasswordRepository passwordRepository = this.yayrepositoryyay;
            if (passwordRepository == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayrepositoryyay");
                passwordRepository = null;
            }
            this.yaycurrententriesyay = CollectionsKt.toMutableList((Collection) passwordRepository.yayloadentriesyay());
            yayupdateuiyay();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to decrypt file", 1).show();
        }
    }

    private final void yayupdateuiyay() {
        RecyclerView recyclerView = this.yaypasswordsrecycleryay;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yaypasswordsrecycleryay");
            recyclerView = null;
        }
        recyclerView.setAdapter(new PasswordAdapter(this.yaycurrententriesyay, new Function1() { // from class: com.mobilehackinglab.yay.tidelock.MainActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivity.yayupdateuiyay$lambda$4(this.f$0, (PasswordEntry) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit yayupdateuiyay$lambda$4(MainActivity this$0, PasswordEntry yayentryyay) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(yayentryyay, "yayentryyay");
        PasswordDetailDialogFragment passwordDetailDialogFragmentNewInstance = PasswordDetailDialogFragment.INSTANCE.newInstance(yayentryyay);
        passwordDetailDialogFragmentNewInstance.setListener(this$0);
        passwordDetailDialogFragmentNewInstance.show(this$0.getSupportFragmentManager(), "PasswordDetailDialog");
        return Unit.INSTANCE;
    }

    private final void yayaddentryyay() {
        EditText editText = this.yaywebsiteyay;
        PasswordRepository passwordRepository = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yaywebsiteyay");
            editText = null;
        }
        String string = editText.getText().toString();
        EditText editText2 = this.yayurlyay;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayurlyay");
            editText2 = null;
        }
        String string2 = editText2.getText().toString();
        EditText editText3 = this.yayusernameyay;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayusernameyay");
            editText3 = null;
        }
        String string3 = editText3.getText().toString();
        EditText editText4 = this.yaypasswordyay;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yaypasswordyay");
            editText4 = null;
        }
        String string4 = editText4.getText().toString();
        if (StringsKt.isBlank(string) || StringsKt.isBlank(string2) || StringsKt.isBlank(string3) || StringsKt.isBlank(string4)) {
            Toast.makeText(this, "Fill all fields", 0).show();
            return;
        }
        if (!isValidUrl(string2)) {
            new AlertDialog.Builder(this).setTitle("Invalid URL Scheme").setMessage("The following URL schemes are allowed:\n\n" + CollectionsKt.joinToString$default(this.allowedSchemes, "\n", null, null, 0, null, null, 62, null)).setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
            return;
        }
        this.yaycurrententriesyay.add(new PasswordEntry(string, string2, string3, string4, null, 16, null));
        try {
            PasswordRepository passwordRepository2 = this.yayrepositoryyay;
            if (passwordRepository2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayrepositoryyay");
            } else {
                passwordRepository = passwordRepository2;
            }
            passwordRepository.yaysaveentriesyay(this.yaycurrententriesyay);
            Toast.makeText(this, "Entry saved", 0).show();
            yayclearinputsyay();
            yayupdateuiyay();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to encrypt/save", 1).show();
        }
    }

    private final boolean isValidUrl(String url) {
        List<String> list = this.allowedSchemes;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.startsWith$default(url, (String) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final void yayclearinputsyay() {
        EditText editText = this.yaywebsiteyay;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yaywebsiteyay");
            editText = null;
        }
        editText.getText().clear();
        EditText editText3 = this.yayurlyay;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayurlyay");
            editText3 = null;
        }
        editText3.getText().clear();
        EditText editText4 = this.yayusernameyay;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayusernameyay");
            editText4 = null;
        }
        editText4.getText().clear();
        EditText editText5 = this.yaypasswordyay;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yaypasswordyay");
        } else {
            editText2 = editText5;
        }
        editText2.getText().clear();
    }

    @Override // com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment.PasswordUpdateListener
    public void onPasswordUpdated(PasswordEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Iterator<PasswordEntry> it = this.yaycurrententriesyay.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getWebsite(), entry.getWebsite())) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.yaycurrententriesyay.set(i, entry);
            try {
                PasswordRepository passwordRepository = this.yayrepositoryyay;
                if (passwordRepository == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("yayrepositoryyay");
                    passwordRepository = null;
                }
                passwordRepository.yaysaveentriesyay(this.yaycurrententriesyay);
                yayupdateuiyay();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment.PasswordUpdateListener
    public void onFaviconFetched(PasswordEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Iterator<PasswordEntry> it = this.yaycurrententriesyay.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getWebsite(), entry.getWebsite())) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.yaycurrententriesyay.set(i, entry);
            try {
                PasswordRepository passwordRepository = this.yayrepositoryyay;
                if (passwordRepository == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("yayrepositoryyay");
                    passwordRepository = null;
                }
                passwordRepository.yaysaveentriesyay(this.yaycurrententriesyay);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
