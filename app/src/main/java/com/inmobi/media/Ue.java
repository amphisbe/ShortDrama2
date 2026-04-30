package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Ue implements Ve {
    public final AdConfig.VastVideoConfig a;
    public final int b;
    public final int c;
    public final int d;
    public final ArrayList e;
    public String f;
    public String g;
    public final ArrayList h;
    public final ArrayList i;
    public Le j;
    public String k;
    public int l;

    public Ue(List trackers, AdConfig.VastVideoConfig vastVideoConfig) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(vastVideoConfig, "vastVideoConfig");
        this.a = vastVideoConfig;
        this.b = 1048576;
        this.c = 8192;
        this.d = 60;
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        arrayList.addAll(trackers);
        this.e = new ArrayList();
        this.i = new ArrayList();
        this.l = 0;
    }

    public static boolean a(double d, double d2, double d3) {
        return d3 > d && d3 <= d2;
    }

    public final int a() {
        List<String> listSplit;
        String[] strArr;
        String str = this.g;
        if (str != null && (listSplit = new Regex(":").split(str, 0)) != null && (strArr = (String[]) listSplit.toArray(new String[0])) != null && strArr.length > 2) {
            try {
                return (Integer.parseInt(strArr[1]) * this.d) + ((int) Float.parseFloat(strArr[2]));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01d4 A[PHI: r2 r3 r6
  0x01d4: PHI (r2v14 com.inmobi.media.Me) = (r2v7 com.inmobi.media.Me), (r2v17 com.inmobi.media.Me) binds: [B:105:0x01d2, B:81:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x01d4: PHI (r3v11 com.inmobi.media.Me) = (r3v4 com.inmobi.media.Me), (r3v14 com.inmobi.media.Me) binds: [B:105:0x01d2, B:81:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x01d4: PHI (r6v10 double) = (r6v3 double), (r6v13 double) binds: [B:105:0x01d2, B:81:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b() {
        /*
            Method dump skipped, instruction units count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ue.b():java.lang.String");
    }

    public final void a(AdConfig.BitRateConfig bitRateConfig, CountDownLatch countDownLatch) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            new Oe((Me) it.next(), bitRateConfig.getHeaderTimeout(), countDownLatch).a();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Ue(String str, String str2, String str3, ArrayList trackers, ArrayList companionAds, AdConfig.VastVideoConfig vastVideoConfig) {
        this(trackers, vastVideoConfig);
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(companionAds, "companionAds");
        Intrinsics.checkNotNullParameter(vastVideoConfig, "vastVideoConfig");
        if (!companionAds.isEmpty()) {
            this.i = new ArrayList(companionAds);
        }
        if (str != null) {
            this.e.add(new Me(str, 1000));
        }
        this.f = str;
        this.g = str2;
        this.k = str3;
    }
}
