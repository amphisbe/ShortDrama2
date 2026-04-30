package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.C2416t4;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.t4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2416t4 {
    public final AbstractC2384r4 a;
    public final InterfaceC2454va b;
    public final Db c;
    public final String d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final LinkedList g;
    public ScheduledExecutorService h;
    public C2369q4 i;

    public final void a(long j, final boolean z) {
        if (this.g.contains("default")) {
            return;
        }
        this.g.add("default");
        if (this.h == null) {
            String TAG = this.d;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            this.h = Executors.newSingleThreadScheduledExecutor(new K5(TAG));
        }
        Intrinsics.checkNotNullExpressionValue(this.d, "TAG");
        ScheduledExecutorService scheduledExecutorService = this.h;
        if (scheduledExecutorService != null) {
            final C2442ue c2442ue = null;
            Runnable runnable = new Runnable() { // from class: i丨l.丨iL1II
                @Override // java.lang.Runnable
                public final void run() {
                    C2416t4.a(this.f16510ill, c2442ue, z);
                }
            };
            C2369q4 c2369q4 = this.i;
            AbstractC2384r4 abstractC2384r4 = this.a;
            abstractC2384r4.getClass();
            Context contextD = Uc.d();
            long j2 = -1;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = C6.b;
                C6 c6A = B6.a(contextD, "batch_processing_info");
                String key = abstractC2384r4.a.concat("_last_batch_process");
                Intrinsics.checkNotNullParameter(key, "key");
                j2 = c6A.a.getLong(key, -1L);
            }
            if (((int) j2) == -1) {
                this.a.a(System.currentTimeMillis());
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            scheduledExecutorService.scheduleAtFixedRate(runnable, Math.max(0L, (timeUnit.toSeconds(j2) + (c2369q4 != null ? c2369q4.c : 0L)) - timeUnit.toSeconds(System.currentTimeMillis())), j, TimeUnit.SECONDS);
        }
    }

    public C2416t4(AbstractC2384r4 mEventDao, InterfaceC2454va mPayloadProvider, C2369q4 eventConfig, Db db) {
        Intrinsics.checkNotNullParameter(mEventDao, "mEventDao");
        Intrinsics.checkNotNullParameter(mPayloadProvider, "mPayloadProvider");
        Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
        this.a = mEventDao;
        this.b = mPayloadProvider;
        this.c = db;
        this.d = C2416t4.class.getSimpleName();
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new LinkedList();
        this.i = eventConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.inmobi.media.C2416t4 r17, com.inmobi.media.C2442ue r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2416t4.a(com.inmobi.media.t4, com.inmobi.media.ue, boolean):void");
    }

    public final void a(C2400s4 eventPayload, boolean z) {
        Intrinsics.checkNotNullParameter(eventPayload, "eventPayload");
        String TAG = this.d;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        eventPayload.getClass();
        this.a.a(System.currentTimeMillis());
        if (this.c != null) {
            ArrayList eventIds = eventPayload.a;
            Intrinsics.checkNotNullParameter(eventIds, "eventIds");
            Integer num = Ud.c;
            if (num != null && eventIds.contains(Integer.valueOf(num.intValue()))) {
                Ud.c = null;
            }
        }
        this.e.set(false);
    }
}
