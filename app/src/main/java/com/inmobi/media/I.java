package com.inmobi.media;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class I {
    public final GestureDetectorOnGestureListenerC2185ec a;
    public final Set b;
    public final long c;
    public final Sb d;
    public final InterfaceC2513z5 e;
    public final Context f;
    public B g;
    public A4 h;
    public final ScheduledThreadPoolExecutor i;
    public final AtomicBoolean j;
    public ScheduledFuture k;
    public Df l;
    public final H m;

    /* JADX WARN: Removed duplicated region for block: B:98:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.inmobi.media.I r16) {
        /*
            Method dump skipped, instruction units count: 889
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.I.a(com.inmobi.media.I):void");
    }

    public I(GestureDetectorOnGestureListenerC2185ec adView, Set set, long j, Sb listener, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = adView;
        this.b = set;
        this.c = j;
        this.d = listener;
        this.e = interfaceC2513z5;
        this.f = adView.getContext();
        this.i = (ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue();
        this.j = new AtomicBoolean(false);
        this.m = new H(this);
    }

    public final void a(A4 metrics) {
        if (Intrinsics.areEqual(metrics, this.h)) {
            return;
        }
        Sb sb = this.d;
        sb.getClass();
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = sb.a;
        StringBuilder sb2 = new StringBuilder("window.mraidview.broadcastEvent('exposureChange', ");
        sb2.append(metrics.a);
        sb2.append(", ");
        B4 b4 = metrics.b;
        Object jSONArray = AbstractJsonLexerKt.NULL;
        sb2.append(b4 != null ? C4.a(b4) : AbstractJsonLexerKt.NULL);
        sb2.append(", ");
        ArrayList arrayList = metrics.c;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(C4.a((B4) it.next()));
            }
            jSONArray = new JSONArray((Collection) arrayList2);
        }
        sb2.append(jSONArray);
        sb2.append(");");
        gestureDetectorOnGestureListenerC2185ec.c(sb2.toString());
        this.h = metrics;
    }

    public static final void a(Rect rect, ArrayList arrayList, RectF rectF) {
        if (rectF.intersect(new RectF(rect))) {
            arrayList.add(new Rect(B2.b(rectF.left), B2.b(rectF.top), B2.b(rectF.right), B2.b(rectF.bottom)));
        }
    }
}
