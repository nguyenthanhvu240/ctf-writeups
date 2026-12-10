package com.mobilehackinglab.yay.tidelock;

import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* JADX INFO: compiled from: NativeUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086 J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086 J\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0086 ¨\u0006\u000e"}, d2 = {"Lcom/mobilehackinglab/yay/tidelock/NativeUtils;", "", "<init>", "()V", "decodeScheme", "", "encoded", "", "sanitizeIntent", "", "intent", "Landroid/content/Intent;", "isIntentValid", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class NativeUtils {
    public static final NativeUtils INSTANCE = new NativeUtils();

    public final native String decodeScheme(byte[] encoded);

    public final native boolean isIntentValid(Intent intent);

    public final native void sanitizeIntent(Intent intent);

    private NativeUtils() {
    }

    static {
        System.loadLibrary("utils");
    }
}
