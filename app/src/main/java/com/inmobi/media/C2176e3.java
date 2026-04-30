package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C2176e3;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2176e3 {
    public final C2220h a;
    public final long b;
    public final String c = C2176e3.class.getSimpleName();
    public final C2240i3 d = new C2240i3();
    public long e = -1;
    public final AtomicBoolean f = new AtomicBoolean();
    public final AtomicBoolean g = new AtomicBoolean();

    public final void a() {
        C2220h c2220h;
        C2220h c2220h2;
        Long lM;
        String strH;
        Boolean boolC;
        Intrinsics.checkNotNull(this.c);
        C2220h c2220h3 = this.a;
        if (c2220h3 != null && (boolC = c2220h3.C()) != null) {
            boolean zBooleanValue = boolC.booleanValue();
            C2224h3 c2224h3 = C2224h3.a;
            Context contextD = Uc.d();
            if (contextD != null) {
                Intrinsics.checkNotNull("h3");
                if (zBooleanValue != C2224h3.d()) {
                    Intrinsics.checkNotNull("h3");
                    ConcurrentHashMap concurrentHashMap = C6.b;
                    C6.a(B6.a(contextD, "c_data_store"), "isEnabled", zBooleanValue, false, 4, (Object) null);
                    if (!zBooleanValue) {
                        c2224h3.e();
                    }
                }
            }
        }
        if (C2224h3.d() && !this.f.getAndSet(true)) {
            this.e = System.currentTimeMillis();
            if (!this.g.get()) {
                C2220h c2220h4 = this.a;
                if ((c2220h4 != null ? c2220h4.h() : null) != null && (strH = this.a.h()) != null) {
                    C2240i3 c2240i3 = this.d;
                    c2240i3.getClass();
                    Intrinsics.checkNotNullParameter(strH, "<set-?>");
                    c2240i3.a = strH;
                    Intrinsics.checkNotNull(this.c);
                }
            }
            if (!this.g.get() && (c2220h2 = this.a) != null && (lM = c2220h2.m()) != null) {
                this.d.b = lM.longValue();
                Intrinsics.checkNotNull(this.c);
            }
            if (!this.g.get()) {
                this.d.e = this.b;
                Intrinsics.checkNotNull(this.c);
            }
            if (!this.g.get() && (c2220h = this.a) != null) {
                this.d.f = c2220h.n();
                Intrinsics.checkNotNull(this.c);
            }
            long j = this.e / ((long) 1000);
            if (this.g.get()) {
                return;
            }
            this.d.c = j;
            Intrinsics.checkNotNull(this.c);
        }
    }

    public C2176e3(C2220h c2220h, long j) {
        this.a = c2220h;
        this.b = j;
    }

    public final void b() {
        if (!C2224h3.d()) {
            Intrinsics.checkNotNull(this.c);
            return;
        }
        if (!this.f.get()) {
            Intrinsics.checkNotNull(this.c);
            return;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.e);
        if (!this.g.get()) {
            this.d.d = iCurrentTimeMillis;
            Intrinsics.checkNotNull(this.c);
        }
        if (this.g.getAndSet(true)) {
            Intrinsics.checkNotNull(this.c);
        } else {
            Intrinsics.checkNotNull(this.c);
            Uc.a(new Runnable() { // from class: i丨l.LIIiL
                @Override // java.lang.Runnable
                public final void run() {
                    C2176e3.a(this.f16205ill);
                }
            });
        }
    }

    public static final void a(C2176e3 this$0) {
        List<String> listEmptyList;
        AdConfig.ContextualDataConfig contextualData;
        AdConfig.ContextualDataConfig contextualData2;
        AdConfig.ContextualDataConfig contextualData3;
        AdConfig.ContextualDataConfig contextualData4;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C2224h3 c2224h3 = C2224h3.a;
        C2240i3 contextualDataModel = this$0.d;
        Intrinsics.checkNotNullParameter(contextualDataModel, "contextualDataModel");
        synchronized (c2224h3) {
            try {
                Intrinsics.checkNotNull("h3");
                long jCurrentTimeMillis = System.currentTimeMillis();
                AdConfig adConfig = C2224h3.e;
                int maxAdRecords = 0;
                long expiryTime = jCurrentTimeMillis - ((long) (((adConfig == null || (contextualData4 = adConfig.getContextualData()) == null) ? 0 : contextualData4.getExpiryTime()) * 1000));
                AdConfig adConfig2 = C2224h3.e;
                C2224h3.a(expiryTime, ((adConfig2 == null || (contextualData3 = adConfig2.getContextualData()) == null) ? 0 : contextualData3.getMaxAdRecords()) - 1);
                AdConfig adConfig3 = C2224h3.e;
                if (adConfig3 == null || (contextualData2 = adConfig3.getContextualData()) == null || (listEmptyList = contextualData2.getSkipFields()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                String string = AbstractC2256j3.a(contextualDataModel, listEmptyList).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C2241i4 c2241i4 = new C2241i4(AbstractC2257j4.a(string, C2224h3.f), jCurrentTimeMillis);
                C2224h3.b.add(c2241i4);
                Object objClone = C2224h3.b.clone();
                Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
                C2224h3.c = (LinkedList) objClone;
                AdConfig adConfig4 = C2224h3.e;
                if (adConfig4 != null && (contextualData = adConfig4.getContextualData()) != null) {
                    maxAdRecords = contextualData.getMaxAdRecords();
                }
                Intrinsics.checkNotNull("h3");
                C2159d3 c2159d3 = (C2159d3) Nc.d.getValue();
                c2159d3.getClass();
                Objects.toString(c2241i4);
                c2159d3.a(c2241i4);
                c2159d3.a("id NOT IN (SELECT id FROM ( SELECT id FROM c_data WHERE timestamp > " + expiryTime + " ORDER BY timestamp DESC LIMIT " + maxAdRecords + ") foo);", null);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
