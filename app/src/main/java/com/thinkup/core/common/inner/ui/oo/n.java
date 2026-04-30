package com.thinkup.core.common.inner.ui.oo;

import android.content.Context;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o00;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class n {
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 1;
    public static final int o0 = 4;
    public static final int om = 7;
    public static final int oo = 6;

    public static int o(Context context, ooo oooVar) {
        int iOom = oooVar.oom();
        return (iOom == 1 || iOom == 4) ? o00.o(context, "myoffer_cta_install_now", "string") : o00.o(context, "myoffer_cta_learn_more", "string");
    }

    public static int o(Context context, int i) {
        return (i == 1 || i == 4) ? o00.o(context, "myoffer_shake_full_title_download_type", "string") : o00.o(context, "myoffer_shake_full_title", "string");
    }
}
