package com.mobilehackinglab.yay.tidelock;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LockerActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/LockerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "masterPasswordEditText", "Landroid/widget/EditText;", "unlockButton", "Landroid/widget/Button;", "authManager", "Lcom/mobilehackinglab/yay/tidelock/AuthManager;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class LockerActivity extends AppCompatActivity {
    private AuthManager authManager;
    private EditText masterPasswordEditText;
    private Button unlockButton;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_locker);
        this.masterPasswordEditText = (EditText) findViewById(R.id.masterPasswordEditText);
        this.unlockButton = (Button) findViewById(R.id.unlockButton);
        this.authManager = new AuthManager(this);
        Button button = this.unlockButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unlockButton");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.LockerActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LockerActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(LockerActivity this$0, View view) {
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
            if (authManager.verifyMasterPassword(string)) {
                Intent intent = new Intent(this$0, (Class<?>) MainActivity.class);
                intent.putExtra("FROM_LOCKER_UNLOCKED", true);
                this$0.startActivity(intent);
                this$0.finish();
                return;
            }
        }
        Toast.makeText(this$0, "Incorrect password", 0).show();
    }
}
