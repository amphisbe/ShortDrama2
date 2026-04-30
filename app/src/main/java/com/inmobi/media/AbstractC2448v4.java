package com.inmobi.media;

import com.inmobi.media.AbstractC2448v4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.v4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2448v4 {
    public static final Lazy a = LazyKt.lazy(C2432u4.a);

    public static final void a(N9 mRequest, C2416t4 listener, C2400s4 eventPayload, int i, String str, int i2, long j, C2442ue c2442ue, boolean z) {
        Intrinsics.checkNotNullParameter(mRequest, "$request");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(eventPayload, "$eventPayload");
        Intrinsics.checkNotNullParameter(mRequest, "mRequest");
        P9 p9B = mRequest.b();
        if (p9B.b()) {
            boolean z2 = T9.a;
            I9 i9 = p9B.d;
            EnumC2337o4 enumC2337o4 = i9 != null ? i9.a : null;
            if (T9.a && (enumC2337o4 == EnumC2337o4.q || enumC2337o4 == EnumC2337o4.p || enumC2337o4 == EnumC2337o4.o || enumC2337o4 == EnumC2337o4.n || enumC2337o4 == EnumC2337o4.r)) {
                listener.a(eventPayload, false);
                return;
            } else {
                if (i <= 1) {
                    listener.a(eventPayload, true);
                    return;
                }
                Intrinsics.checkNotNullExpressionValue("v4", "TAG");
                p9B.a();
                a(eventPayload, str, i2, i - 1, j, c2442ue, listener, z);
                return;
            }
        }
        listener.getClass();
        Intrinsics.checkNotNullParameter(eventPayload, "eventPayload");
        String TAG = listener.d;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        listener.a.a(eventPayload.a);
        listener.a.a(System.currentTimeMillis());
        if (listener.c != null) {
            ArrayList eventIds = eventPayload.a;
            Intrinsics.checkNotNullParameter(eventIds, "eventIds");
            Integer num = Ud.c;
            if (num != null && eventIds.contains(Integer.valueOf(num.intValue()))) {
                Ud.b = 0;
                C6 c6 = Ud.a;
                if (c6 != null) {
                    C6.a(c6, "count", 0, false, 4, (Object) null);
                }
                Ud.c = null;
            }
        }
        listener.e.set(false);
    }

    public static void a(final C2400s4 c2400s4, final String str, final int i, final int i2, final long j, final C2442ue c2442ue, final C2416t4 c2416t4, final boolean z) {
        long j2;
        HashMap mapHashMapOf;
        HashMap map;
        Intrinsics.checkNotNullExpressionValue("v4", "TAG");
        if (T9.a(false) == null && Uc.m()) {
            final N9 n9 = new N9("POST", str, c2442ue, false, (InterfaceC2513z5) null, (String) null, 104);
            HashMap mapHashMapOf2 = MapsKt.hashMapOf(TuplesKt.to("payload", c2400s4.b));
            if (mapHashMapOf2 != null && (map = n9.k) != null) {
                map.putAll(mapHashMapOf2);
            }
            int i3 = i - i2;
            if (i3 > 0 && (mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("X-im-retry-count", String.valueOf(i3)))) != null) {
                n9.i.putAll(mapHashMapOf);
            }
            n9.x = false;
            n9.t = false;
            n9.u = false;
            if (z) {
                long jPow = i2 != i ? ((long) Math.pow(2.0d, i3)) * j : 0L;
                j2 = jPow;
                Object value = a.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((ScheduledExecutorService) value).schedule(new Runnable() { // from class: i丨l.iI1ILI
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2448v4.a(n9, c2416t4, c2400s4, i2, str, i, j, c2442ue, z);
                    }
                }, j2, TimeUnit.SECONDS);
                return;
            }
            if (i2 != i) {
                j2 = j;
                Object value2 = a.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                ((ScheduledExecutorService) value2).schedule(new Runnable() { // from class: i丨l.iI1ILI
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2448v4.a(n9, c2416t4, c2400s4, i2, str, i, j, c2442ue, z);
                    }
                }, j2, TimeUnit.SECONDS);
                return;
            }
            j2 = jPow;
            Object value22 = a.getValue();
            Intrinsics.checkNotNullExpressionValue(value22, "getValue(...)");
            ((ScheduledExecutorService) value22).schedule(new Runnable() { // from class: i丨l.iI1ILI
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC2448v4.a(n9, c2416t4, c2400s4, i2, str, i, j, c2442ue, z);
                }
            }, j2, TimeUnit.SECONDS);
            return;
        }
        Intrinsics.checkNotNullExpressionValue("v4", "TAG");
        c2416t4.a(c2400s4, false);
    }
}
