package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2167db {
    public static String a;
    public static C2439ub b;
    public static final SignalsConfig c;
    public static int d;
    public static final Lazy e;

    static {
        LinkedHashMap linkedHashMap = O2.a;
        c = (SignalsConfig) AbstractC2354p5.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null);
        e = LazyKt.lazy(C2150cb.a);
    }

    public static boolean a(Context context) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!L3.G()) {
            return false;
        }
        if (!((Boolean) e.getValue()).booleanValue()) {
            AbstractC2280kb.a(new C2216gb((short) 2230));
            return false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            zContains = CollectionsKt.contains(c.getPurchases().getVersionList(), string);
            if (!zContains) {
                AbstractC2280kb.a(new C2248ib(string));
            }
        } catch (Exception unused) {
            zContains = false;
        }
        if (!zContains) {
            return false;
        }
        int i = d;
        if (i != 1 && i != 2) {
            return true;
        }
        AbstractC2280kb.a(new C2216gb(i != 1 ? i != 2 ? (short) 0 : (short) 2232 : (short) 2231));
        return false;
    }
}
