package com.mobilehackinglab.yay.tidelock;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PasswordDetailDialogFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0017J\b\u0010\u001d\u001a\u00020\u0011H\u0002J\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/PasswordDetailDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "yayentryyay", "Lcom/mobilehackinglab/yay/tidelock/PasswordEntry;", "listener", "Lcom/mobilehackinglab/yay/tidelock/PasswordDetailDialogFragment$PasswordUpdateListener;", "getListener", "()Lcom/mobilehackinglab/yay/tidelock/PasswordDetailDialogFragment$PasswordUpdateListener;", "setListener", "(Lcom/mobilehackinglab/yay/tidelock/PasswordDetailDialogFragment$PasswordUpdateListener;)V", "editPasswordLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreate", "", "yaybundleyay", "Landroid/os/Bundle;", "onStart", "onCreateView", "Landroid/view/View;", "yayinflateryay", "Landroid/view/LayoutInflater;", "yaycontaineryay", "Landroid/view/ViewGroup;", "onViewCreated", "yayviewyay", "updateUI", "yaycopytoclipboardyay", "yaylabelyay", "", "yaytextyay", "PasswordUpdateListener", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class PasswordDetailDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String yayanargyay = "ENTRY";
    private final ActivityResultLauncher<Intent> editPasswordLauncher;
    private PasswordUpdateListener listener;
    private PasswordEntry yayentryyay;

    /* JADX INFO: compiled from: PasswordDetailDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/PasswordDetailDialogFragment$PasswordUpdateListener;", "", "onPasswordUpdated", "", "entry", "Lcom/mobilehackinglab/yay/tidelock/PasswordEntry;", "onFaviconFetched", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public interface PasswordUpdateListener {
        void onFaviconFetched(PasswordEntry entry);

        void onPasswordUpdated(PasswordEntry entry);
    }

    public PasswordDetailDialogFragment() {
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PasswordDetailDialogFragment.editPasswordLauncher$lambda$0(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.editPasswordLauncher = activityResultLauncherRegisterForActivityResult;
    }

    public final PasswordUpdateListener getListener() {
        return this.listener;
    }

    public final void setListener(PasswordUpdateListener passwordUpdateListener) {
        this.listener = passwordUpdateListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void editPasswordLauncher$lambda$0(PasswordDetailDialogFragment this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            PasswordEntry passwordEntry = data != null ? (PasswordEntry) data.getParcelableExtra("UPDATED_ENTRY") : null;
            if (passwordEntry != null) {
                this$0.yayentryyay = passwordEntry;
                PasswordUpdateListener passwordUpdateListener = this$0.listener;
                if (passwordUpdateListener != null) {
                    passwordUpdateListener.onPasswordUpdated(passwordEntry);
                }
                this$0.updateUI();
            }
        }
    }

    /* JADX INFO: compiled from: PasswordDetailDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/PasswordDetailDialogFragment$Companion;", "", "<init>", "()V", "yayanargyay", "", "newInstance", "Lcom/mobilehackinglab/yay/tidelock/PasswordDetailDialogFragment;", "yayentryyay", "Lcom/mobilehackinglab/yay/tidelock/PasswordEntry;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PasswordDetailDialogFragment newInstance(PasswordEntry yayentryyay) {
            Intrinsics.checkNotNullParameter(yayentryyay, "yayentryyay");
            PasswordDetailDialogFragment passwordDetailDialogFragment = new PasswordDetailDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(PasswordDetailDialogFragment.yayanargyay, yayentryyay);
            passwordDetailDialogFragment.setArguments(bundle);
            return passwordDetailDialogFragment;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle yaybundleyay) {
        super.onCreate(yaybundleyay);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Parcelable parcelable = arguments.getParcelable(yayanargyay);
            Intrinsics.checkNotNull(parcelable);
            this.yayentryyay = (PasswordEntry) parcelable;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater yayinflateryay, ViewGroup yaycontaineryay, Bundle yaybundleyay) {
        Intrinsics.checkNotNullParameter(yayinflateryay, "yayinflateryay");
        return yayinflateryay.inflate(R.layout.fragment_password_detail, yaycontaineryay, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View yayviewyay, Bundle yaybundleyay) {
        Intrinsics.checkNotNullParameter(yayviewyay, "yayviewyay");
        super.onViewCreated(yayviewyay, yaybundleyay);
        updateUI();
        View viewFindViewById = yayviewyay.findViewById(R.id.copyUsernameButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = yayviewyay.findViewById(R.id.copyPasswordButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = yayviewyay.findViewById(R.id.fetchFaviconButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = yayviewyay.findViewById(R.id.editButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ((Button) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordDetailDialogFragment.onViewCreated$lambda$2(this.f$0, view);
            }
        });
        ((Button) viewFindViewById2).setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordDetailDialogFragment.onViewCreated$lambda$3(this.f$0, view);
            }
        });
        ((Button) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordDetailDialogFragment.onViewCreated$lambda$7(this.f$0, yayviewyay, view);
            }
        });
        ((Button) viewFindViewById4).setOnClickListener(new View.OnClickListener() { // from class: com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordDetailDialogFragment.onViewCreated$lambda$8(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(PasswordDetailDialogFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PasswordEntry passwordEntry = this$0.yayentryyay;
        if (passwordEntry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
            passwordEntry = null;
        }
        this$0.yaycopytoclipboardyay("Username", passwordEntry.getUsername());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(PasswordDetailDialogFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PasswordEntry passwordEntry = this$0.yayentryyay;
        if (passwordEntry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
            passwordEntry = null;
        }
        this$0.yaycopytoclipboardyay("Password", passwordEntry.getPassword());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7(final PasswordDetailDialogFragment this$0, View yayviewyay, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(yayviewyay, "$yayviewyay");
        PasswordEntry passwordEntry = this$0.yayentryyay;
        if (passwordEntry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
            passwordEntry = null;
        }
        String url = passwordEntry.getUrl();
        if (StringsKt.startsWith$default(url, NativeUtils.INSTANCE.decodeScheme(new byte[]{67, 68, 94, 79, 68, 94, 16}), false, 2, (Object) null)) {
            try {
                Intent uri = Intent.parseUri(url, 1);
                NativeUtils nativeUtils = NativeUtils.INSTANCE;
                Intrinsics.checkNotNull(uri);
                nativeUtils.sanitizeIntent(uri);
                uri.addFlags(268435456);
                yayviewyay.getContext().startActivity(uri);
                return;
            } catch (URISyntaxException e) {
                e.printStackTrace();
                Toast.makeText(this$0.getContext(), "Invalid URL", 0).show();
                return;
            }
        }
        if (StringsKt.startsWith$default(url, NativeUtils.INSTANCE.decodeScheme(new byte[]{66, 94, 94, 90, 16, 5, 5}), false, 2, (Object) null) || StringsKt.startsWith$default(url, NativeUtils.INSTANCE.decodeScheme(new byte[]{66, 94, 94, 90, 89, 16, 5, 5}), false, 2, (Object) null)) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            final Handler handler = new Handler(Looper.getMainLooper());
            executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PasswordDetailDialogFragment.onViewCreated$lambda$7$lambda$6(this.f$0, handler);
                }
            });
            return;
        }
        Toast.makeText(this$0.getContext(), "Invalid URL", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7$lambda$6(final PasswordDetailDialogFragment this$0, Handler handler) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(handler, "$handler");
        try {
            PasswordEntry passwordEntry = this$0.yayentryyay;
            PasswordEntry passwordEntry2 = null;
            if (passwordEntry == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
                passwordEntry = null;
            }
            URLConnection uRLConnectionOpenConnection = new URL("https://www.google.com/s2/favicons?sz=64&domain_url=" + passwordEntry.getUrl()).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            PasswordEntry passwordEntry3 = this$0.yayentryyay;
            if (passwordEntry3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
            } else {
                passwordEntry2 = passwordEntry3;
            }
            passwordEntry2.setFavicon(byteArrayOutputStream.toByteArray());
            handler.post(new Runnable() { // from class: com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    PasswordDetailDialogFragment.onViewCreated$lambda$7$lambda$6$lambda$4(this.f$0, bitmapDecodeStream);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            handler.post(new Runnable() { // from class: com.mobilehackinglab.yay.tidelock.PasswordDetailDialogFragment$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    PasswordDetailDialogFragment.onViewCreated$lambda$7$lambda$6$lambda$5(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7$lambda$6$lambda$4(PasswordDetailDialogFragment this$0, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view = this$0.getView();
        PasswordEntry passwordEntry = null;
        ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.faviconImageView) : null;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        PasswordUpdateListener passwordUpdateListener = this$0.listener;
        if (passwordUpdateListener != null) {
            PasswordEntry passwordEntry2 = this$0.yayentryyay;
            if (passwordEntry2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
            } else {
                passwordEntry = passwordEntry2;
            }
            passwordUpdateListener.onFaviconFetched(passwordEntry);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7$lambda$6$lambda$5(PasswordDetailDialogFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Toast.makeText(this$0.getContext(), "Failed to fetch favicon", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$8(PasswordDetailDialogFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intent intent = new Intent(this$0.getContext(), (Class<?>) EditPasswordActivity.class);
        PasswordEntry passwordEntry = this$0.yayentryyay;
        if (passwordEntry == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
            passwordEntry = null;
        }
        intent.putExtra(yayanargyay, passwordEntry);
        this$0.editPasswordLauncher.launch(intent);
    }

    private final void updateUI() {
        View view = getView();
        if (view != null) {
            View viewFindViewById = view.findViewById(R.id.websiteTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.urlTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.usernameTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            TextView textView3 = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.passwordTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            TextView textView4 = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.faviconImageView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById5;
            PasswordEntry passwordEntry = this.yayentryyay;
            PasswordEntry passwordEntry2 = null;
            if (passwordEntry == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
                passwordEntry = null;
            }
            textView.setText(passwordEntry.getWebsite());
            PasswordEntry passwordEntry3 = this.yayentryyay;
            if (passwordEntry3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
                passwordEntry3 = null;
            }
            textView2.setText(passwordEntry3.getUrl());
            PasswordEntry passwordEntry4 = this.yayentryyay;
            if (passwordEntry4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
                passwordEntry4 = null;
            }
            textView3.setText(passwordEntry4.getUsername());
            PasswordEntry passwordEntry5 = this.yayentryyay;
            if (passwordEntry5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
                passwordEntry5 = null;
            }
            textView4.setText(passwordEntry5.getPassword());
            PasswordEntry passwordEntry6 = this.yayentryyay;
            if (passwordEntry6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("yayentryyay");
            } else {
                passwordEntry2 = passwordEntry6;
            }
            byte[] favicon = passwordEntry2.getFavicon();
            if (favicon != null) {
                imageView.setImageBitmap(BitmapFactory.decodeByteArray(favicon, 0, favicon.length));
            }
        }
    }

    private final void yaycopytoclipboardyay(String yaylabelyay, String yaytextyay) {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("clipboard") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(yaylabelyay, yaytextyay));
        Toast.makeText(getContext(), yaylabelyay + " copied to clipboard", 0).show();
    }
}
