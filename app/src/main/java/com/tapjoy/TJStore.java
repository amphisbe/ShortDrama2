package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/tapjoy/TJStore;", "", "", "a", "Ljava/lang/String;", "getStore", "()Ljava/lang/String;", "setStore", "(Ljava/lang/String;)V", "store", "", "b", "Z", "getStoreView", "()Z", "setStoreView", "(Z)V", "storeView", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJStore {

    @NotNull
    public static final TJStore INSTANCE = new TJStore();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static String store;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static boolean storeView;

    static {
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            a(context);
        }
    }

    public static void a(Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("market://details"));
            Intent.createChooser(intent, "Google Play store in US");
            storeView = intent.resolveActivity(context.getPackageManager()) != null;
        } catch (Exception e) {
            TapjoyLog.w("Error trying to detect store intent on device: " + e.getMessage());
        }
    }

    @Nullable
    public final String getStore() {
        return store;
    }

    public final boolean getStoreView() {
        return storeView;
    }

    public final void setStore(@Nullable String str) {
        store = str;
    }

    public final void setStoreView(boolean z) {
        storeView = z;
    }
}
