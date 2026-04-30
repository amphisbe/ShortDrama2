package io.adjoe.protection;

import android.content.Context;

/* JADX INFO: renamed from: io.adjoe.protection.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC1067 {
    public static void IL1Iii(Context context, boolean z) {
        context.getSharedPreferences("adjoe-protection", 0).edit().putBoolean("tos-accepted", z).apply();
    }
}
