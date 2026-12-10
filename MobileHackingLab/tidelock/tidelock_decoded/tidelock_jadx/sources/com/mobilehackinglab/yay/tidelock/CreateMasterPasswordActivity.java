package com.mobilehackinglab.yay.tidelock;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CreateMasterPasswordActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/CreateMasterPasswordActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "masterPasswordEditText", "Landroid/widget/EditText;", "createPasswordButton", "Landroid/widget/Button;", "authManager", "Lcom/mobilehackinglab/yay/tidelock/AuthManager;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class CreateMasterPasswordActivity extends AppCompatActivity {
    private AuthManager authManager;
    private Button createPasswordButton;
    private EditText masterPasswordEditText;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_master_password);
        this.masterPasswordEditText = (EditText) findViewById(R.id.masterPasswordEditText);
        this.createPasswordButton = (Button) findViewById(R.id.createPasswordButton);
        this.authManager = new AuthManager(this);
        Button button = this.createPasswordButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createPasswordButton");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.CreateMasterPasswordActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
                CreateMasterPasswordActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(CreateMasterPasswordActivity this$0, View view) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        EditText editText = this$0.masterPasswordEditText;
        AuthManager authManager = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("masterPasswordEditText");
            editText = null;
        }
        String string = editText.getText().toString();
        if (!StringsKt.isBlank(string)) {
            AuthManager authManager2 = this$0.authManager;
            if (authManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authManager");
            } else {
                authManager = authManager2;
            }
            authManager.setMasterPassword(string);
            CreateMasterPasswordActivity createMasterPasswordActivity = this$0;
            Toast.makeText(createMasterPasswordActivity, "Master password created", 0).show();
            this$0.startActivity(new Intent(createMasterPasswordActivity, (Class<?>) MainActivity.class));
            this$0.finish();
            return;
        }
        Toast.makeText(this$0, "Password cannot be empty", 0).show();
    }
}
