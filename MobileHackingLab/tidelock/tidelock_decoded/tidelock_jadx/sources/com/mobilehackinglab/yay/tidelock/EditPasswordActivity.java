package com.mobilehackinglab.yay.tidelock;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditPasswordActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/EditPasswordActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "websiteEditText", "Landroid/widget/EditText;", "urlEditText", "usernameEditText", "passwordEditText", "saveButton", "Landroid/widget/Button;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class EditPasswordActivity extends AppCompatActivity {
    private EditText passwordEditText;
    private Button saveButton;
    private EditText urlEditText;
    private EditText usernameEditText;
    private EditText websiteEditText;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_password);
        this.websiteEditText = (EditText) findViewById(R.id.websiteEditText);
        this.urlEditText = (EditText) findViewById(R.id.urlEditText);
        this.usernameEditText = (EditText) findViewById(R.id.usernameEditText);
        this.passwordEditText = (EditText) findViewById(R.id.passwordEditText);
        this.saveButton = (Button) findViewById(R.id.saveButton);
        final PasswordEntry passwordEntry = (PasswordEntry) getIntent().getParcelableExtra("ENTRY");
        Button button = null;
        if (passwordEntry != null) {
            EditText editText = this.websiteEditText;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("websiteEditText");
                editText = null;
            }
            editText.setText(passwordEntry.getWebsite());
            EditText editText2 = this.urlEditText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("urlEditText");
                editText2 = null;
            }
            editText2.setText(passwordEntry.getUrl());
            EditText editText3 = this.usernameEditText;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("usernameEditText");
                editText3 = null;
            }
            editText3.setText(passwordEntry.getUsername());
            EditText editText4 = this.passwordEditText;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("passwordEditText");
                editText4 = null;
            }
            editText4.setText(passwordEntry.getPassword());
        }
        Button button2 = this.saveButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
        } else {
            button = button2;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.EditPasswordActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditPasswordActivity.onCreate$lambda$0(this.f$0, passwordEntry, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(EditPasswordActivity this$0, PasswordEntry passwordEntry, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        EditText editText = this$0.websiteEditText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("websiteEditText");
            editText = null;
        }
        String string = editText.getText().toString();
        EditText editText2 = this$0.urlEditText;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlEditText");
            editText2 = null;
        }
        String string2 = editText2.getText().toString();
        EditText editText3 = this$0.usernameEditText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("usernameEditText");
            editText3 = null;
        }
        String string3 = editText3.getText().toString();
        EditText editText4 = this$0.passwordEditText;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordEditText");
            editText4 = null;
        }
        PasswordEntry passwordEntry2 = new PasswordEntry(string, string2, string3, editText4.getText().toString(), passwordEntry != null ? passwordEntry.getFavicon() : null);
        Intent intent = new Intent();
        intent.putExtra("UPDATED_ENTRY", passwordEntry2);
        this$0.setResult(-1, intent);
        this$0.finish();
    }
}
