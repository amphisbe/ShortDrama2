package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.inmobi.media.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2224h3 {
    public static final C2224h3 a;
    public static LinkedList b;
    public static LinkedList c;
    public static SignalsConfig d;
    public static AdConfig e;
    public static byte[] f;
    public static String g;

    public static final void a() {
        AdConfig.ContextualDataConfig contextualData;
        AdConfig.ContextualDataConfig contextualData2;
        AdConfig.ContextualDataConfig contextualData3;
        Intrinsics.checkNotNull("h3");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AdConfig adConfig = e;
        int maxAdRecords = 0;
        long expiryTime = jCurrentTimeMillis - (((long) ((adConfig == null || (contextualData3 = adConfig.getContextualData()) == null) ? 0 : contextualData3.getExpiryTime())) * 1000);
        AdConfig adConfig2 = e;
        a(expiryTime, (adConfig2 == null || (contextualData2 = adConfig2.getContextualData()) == null) ? 0 : contextualData2.getMaxAdRecords());
        Object objClone = b.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        c = (LinkedList) objClone;
        AdConfig adConfig3 = e;
        if (adConfig3 != null && (contextualData = adConfig3.getContextualData()) != null) {
            maxAdRecords = contextualData.getMaxAdRecords();
        }
        Intrinsics.checkNotNull("h3");
        C2159d3 c2159d3 = (C2159d3) Nc.d.getValue();
        c2159d3.getClass();
        c2159d3.a("id NOT IN (SELECT id FROM ( SELECT id FROM c_data WHERE timestamp > " + expiryTime + " ORDER BY timestamp DESC LIMIT " + maxAdRecords + ") foo);", null);
    }

    public final void e() {
        synchronized (this) {
            Intrinsics.checkNotNull("h3");
            C2159d3 c2159d3 = (C2159d3) Nc.d.getValue();
            c2159d3.getClass();
            try {
                A3.a(c2159d3.a, null, null);
            } catch (Exception unused) {
            }
            LinkedList linkedList = new LinkedList();
            b = linkedList;
            Object objClone = linkedList.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
            c = (LinkedList) objClone;
            Unit unit = Unit.INSTANCE;
        }
    }

    static {
        List<String> listEmptyList;
        AdConfig.ContextualDataConfig contextualData;
        C2224h3 c2224h3 = new C2224h3();
        a = c2224h3;
        LinkedList linkedList = new LinkedList();
        b = linkedList;
        Object objClone = linkedList.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        c = (LinkedList) objClone;
        C2208g3 c2208g3 = new C2208g3();
        C2192f3 c2192f3 = new C2192f3();
        LinkedHashMap linkedHashMap = O2.a;
        Config configA = M2.a("signals", Uc.b(), c2208g3);
        d = configA instanceof SignalsConfig ? (SignalsConfig) configA : null;
        Config configA2 = M2.a("ads", Uc.b(), c2192f3);
        e = configA2 instanceof AdConfig ? (AdConfig) configA2 : null;
        SignalsConfig signalsConfig = d;
        f = AbstractC2257j4.a(signalsConfig != null ? signalsConfig.getKA() : null);
        AdConfig adConfig = e;
        if (adConfig == null || (contextualData = adConfig.getContextualData()) == null || (listEmptyList = contextualData.getSkipFields()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C2240i3.j);
        arrayList.removeAll(listEmptyList);
        g = CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
        c2224h3.b();
    }

    public static String c() {
        AdConfig.ContextualDataConfig contextualData;
        Intrinsics.checkNotNull("h3");
        if (g.length() == 0) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        long jCurrentTimeMillis = System.currentTimeMillis();
        AdConfig adConfig = e;
        long expiryTime = jCurrentTimeMillis - (((long) ((adConfig == null || (contextualData = adConfig.getContextualData()) == null) ? 0 : contextualData.getExpiryTime())) * 1000);
        LinkedList linkedList = c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((C2241i4) obj).b >= expiryTime) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put(StringsKt.trim((CharSequence) ((C2241i4) it.next()).a).toString());
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static boolean d() {
        boolean z;
        int maxAdRecords;
        AdConfig.ContextualDataConfig contextualData;
        Context contextD = Uc.d();
        boolean z2 = true;
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = C6.b;
            C6 c6A = B6.a(contextD, "c_data_store");
            Intrinsics.checkNotNullParameter("isEnabled", "key");
            z = c6A.a.getBoolean("isEnabled", true);
        } else {
            z = true;
        }
        if (!z) {
            Intrinsics.checkNotNull("h3");
            return false;
        }
        AdConfig adConfig = e;
        if (adConfig != null && (contextualData = adConfig.getContextualData()) != null) {
            maxAdRecords = contextualData.getMaxAdRecords();
        } else {
            maxAdRecords = 1;
        }
        if (maxAdRecords <= 0) {
            z2 = false;
        }
        Intrinsics.checkNotNull("h3");
        return z2;
    }

    public final void b() {
        Context contextD = Uc.d();
        if (contextD != null) {
            Intrinsics.checkNotNull("h3");
            ConcurrentHashMap concurrentHashMap = C6.b;
            C6 c6A = B6.a(contextD, "c_data_store");
            Context contextD2 = Uc.d();
            int vak = 1;
            if (contextD2 != null) {
                C6 c6A2 = B6.a(contextD2, "c_data_store");
                Intrinsics.checkNotNullParameter("akv", "key");
                vak = c6A2.a.getInt("akv", 1);
            }
            SignalsConfig signalsConfig = d;
            if (signalsConfig == null || signalsConfig.getVAK() != vak) {
                Intrinsics.checkNotNull("h3");
                SignalsConfig signalsConfig2 = d;
                if (signalsConfig2 != null) {
                    vak = signalsConfig2.getVAK();
                }
                C6.a(c6A, "akv", vak, false, 4, (Object) null);
                e();
            }
        }
    }

    public static void a(long j, int i) {
        Intrinsics.checkNotNull("h3");
        for (int size = b.size(); size > i; size--) {
            b.remove();
        }
        Intrinsics.checkNotNull("h3");
        Iterator it = b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (((C2241i4) next).b >= j) {
                return;
            } else {
                it.remove();
            }
        }
    }
}
