package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.Se;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Se {
    public static final Se a = new Se();
    public static final Lazy b = LazyKt.lazy(Re.a);
    public static final Lazy c = LazyKt.lazy(Qe.a);

    public static void a(final C2220h ad, final AdConfig adConfig, final Te te, final InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        ((ExecutorService) b.getValue()).execute(new Runnable() { // from class: i丨l.iLiliI丨
            @Override // java.lang.Runnable
            public final void run() {
                Se.b(ad, adConfig, te, interfaceC2513z5);
            }
        });
    }

    public static final void b(C2220h ad, AdConfig adConfig, Te te, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(ad, "$ad");
        Intrinsics.checkNotNullParameter(adConfig, "$adConfig");
        Se se = a;
        try {
            if (se.a(ad.s(), te)) {
                C2220h c2220hA = J.a(ad, adConfig, interfaceC2513z5);
                if (c2220hA == null) {
                    se.a(ad, false, (short) 75);
                } else {
                    se.a(c2220hA, true, (short) 0);
                }
            }
        } catch (VastException e) {
            se.a(ad, false, e.getTelemetryErrorCode());
        } catch (JSONException unused) {
            se.a(ad, false, (short) 58);
        }
    }

    public final synchronized boolean a(String str, Te te) {
        Lazy lazy = c;
        List list = (List) ((HashMap) lazy.getValue()).get(str);
        if (list != null) {
            list.add(new WeakReference(te));
            return false;
        }
        ((HashMap) lazy.getValue()).put(str, CollectionsKt.mutableListOf(new WeakReference(te)));
        return true;
    }

    public final synchronized void a(final C2220h c2220h, final boolean z, final short s) {
        Unit unit;
        try {
            List list = (List) ((HashMap) c.getValue()).remove(c2220h.s());
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    final Te te = (Te) ((WeakReference) it.next()).get();
                    if (te != null) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: i丨l.l1i丨I丨I丨
                            @Override // java.lang.Runnable
                            public final void run() {
                                Se.a(te, c2220h, z, s);
                            }
                        });
                    } else {
                        Intrinsics.checkNotNullExpressionValue("Se", "TAG");
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                Intrinsics.checkNotNullExpressionValue("Se", "TAG");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void a(Te te, C2220h ad, boolean z, short s) {
        Intrinsics.checkNotNullParameter(ad, "$ad");
        te.a(ad, z, s);
    }
}
