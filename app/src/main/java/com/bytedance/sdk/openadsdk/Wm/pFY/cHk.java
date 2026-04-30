package com.bytedance.sdk.openadsdk.Wm.pFY;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.vA;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class cHk {
    public static boolean gb(View view, int i) {
        return gb(view, false, i);
    }

    public static boolean gb(View view, boolean z, int i) {
        if (view == null) {
            return false;
        }
        return vA.gb(view, z ? 30 : 50, i, false);
    }
}
