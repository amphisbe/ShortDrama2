package com.blankj.utilcode.util;

import android.content.res.Resources;

/* JADX INFO: renamed from: com.blankj.utilcode.util.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class lLi1LL {
    public static int IL1Iii() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
    }
}
