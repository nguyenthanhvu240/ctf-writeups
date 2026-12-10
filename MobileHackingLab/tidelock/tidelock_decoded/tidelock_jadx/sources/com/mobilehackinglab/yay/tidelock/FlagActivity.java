package com.mobilehackinglab.yay.tidelock;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlagActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/FlagActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class FlagActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String str;
        super.onCreate(savedInstanceState);
        FlagActivity flagActivity = this;
        if (new AuthManager(flagActivity).isUserAuthenticated()) {
            NativeUtils nativeUtils = NativeUtils.INSTANCE;
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            if (nativeUtils.isIntentValid(intent)) {
                setContentView(R.layout.activity_flag);
                View viewFindViewById = findViewById(R.id.flagTextView);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextView textView = (TextView) viewFindViewById;
                File file = new File(getFilesDir(), "flag.txt");
                try {
                    String str2 = "The flag is:\n\n" + FilesKt.readText$default(file, null, 1, null);
                    File externalFilesDir = getExternalFilesDir(null);
                    if (externalFilesDir != null) {
                        File file2 = new File(externalFilesDir, "flag.txt");
                        try {
                            FilesKt.copyTo$default(file, file2, true, 0, 4, null);
                            str = str2 + "\n\nThe flag has also been copied to:\n\n" + file2.getAbsolutePath();
                        } catch (IOException e) {
                            e.printStackTrace();
                            str = str2 + "\nCould not copy flag to public directory.";
                        }
                    } else {
                        str = str2 + "\nCould not access public directory.";
                    }
                    textView.setText(str);
                    return;
                } catch (IOException e2) {
                    textView.setText("Error: Could not read flag file.");
                    e2.printStackTrace();
                    return;
                }
            }
        }
        Toast.makeText(flagActivity, "Unauthorized Access", 0).show();
        finish();
    }
}
