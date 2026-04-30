package com.inmobi.media;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Yd {
    public final U0 a;
    public final String b;
    public final String c;
    public final String d;
    public String e;

    public Yd(U0 u0, String str, String str2, String markupType) {
        Intrinsics.checkNotNullParameter(markupType, "markupType");
        this.a = u0;
        this.b = str;
        this.c = str2;
        this.d = markupType;
    }

    public final LinkedHashMap a() {
        String strM;
        String strQ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        U0 u0 = this.a;
        if (u0 != null && (strQ = u0.a.q()) != null) {
            linkedHashMap.put("adType", strQ);
        }
        U0 u02 = this.a;
        if (u02 != null) {
            linkedHashMap.put("plId", Long.valueOf(u02.a.I().l()));
        }
        U0 u03 = this.a;
        if (u03 != null && (strM = u03.a.I().m()) != null) {
            linkedHashMap.put("plType", strM);
        }
        U0 u04 = this.a;
        String str = null;
        if (u04 != null) {
            C2492y0 c2492y0Y = u04.a.y();
            Boolean boolO = c2492y0Y != null ? c2492y0Y.o() : null;
            if (boolO != null) {
                linkedHashMap.put("isRewarded", boolO);
            }
        }
        String str2 = this.c;
        if (str2 != null) {
            linkedHashMap.put("creativeId", str2);
        }
        String str3 = this.b;
        if (str3 != null) {
            linkedHashMap.put("creativeType", str3);
        }
        linkedHashMap.put("markupType", this.d);
        String str4 = this.e;
        if (str4 != null) {
            str = str4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("triggerSource");
        }
        linkedHashMap.put("trigger", str);
        U0 u05 = this.a;
        if (u05 != null && u05.a().length() > 0) {
            linkedHashMap.put("metadataBlob", this.a.a());
        }
        return linkedHashMap;
    }

    public final void b() {
        Zd zd;
        AtomicBoolean atomicBoolean;
        U0 u0 = this.a;
        if (u0 == null || (zd = u0.b) == null || (atomicBoolean = zd.a) == null || !atomicBoolean.getAndSet(true)) {
            a().put("networkType", L3.q());
            a().put("errorCode", (short) 2180);
            LinkedHashMap linkedHashMapA = a();
            Pd pd = Pd.a;
            Pd.b("AdImpressionSuccessful", linkedHashMapA, Td.a);
        }
    }

    public final void c() {
        Zd zd;
        AtomicBoolean atomicBoolean;
        U0 u0 = this.a;
        if (u0 == null || (zd = u0.b) == null || (atomicBoolean = zd.a) == null || !atomicBoolean.getAndSet(true)) {
            a().put("networkType", L3.q());
            a().put("errorCode", (short) 2177);
            LinkedHashMap linkedHashMapA = a();
            Pd pd = Pd.a;
            Pd.b("AdImpressionSuccessful", linkedHashMapA, Td.a);
        }
    }

    public final void d() {
        Zd zd;
        AtomicBoolean atomicBoolean;
        U0 u0 = this.a;
        if (u0 == null || (zd = u0.b) == null || (atomicBoolean = zd.a) == null || !atomicBoolean.getAndSet(true)) {
            a().put("networkType", L3.q());
            a().put("errorCode", (short) 0);
            LinkedHashMap linkedHashMapA = a();
            Pd pd = Pd.a;
            Pd.b("AdImpressionSuccessful", linkedHashMapA, Td.a);
        }
    }
}
