package com.inmobi.media;

import android.net.Network;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.C2383r3;
import java.net.InetAddress;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2383r3 implements N2 {
    public static AdConfig.CustomNetworkValidation a;
    public static volatile Network b;
    public static volatile boolean c;
    public static long d;
    public static long e;
    public static final AtomicBoolean f;

    public static void a(final Network network) {
        long nonValidatedExpiry;
        long j = e;
        if (j != 0) {
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            AdConfig.CustomNetworkValidation customNetworkValidation = a;
            if (jElapsedRealtime < (customNetworkValidation != null ? customNetworkValidation.getRefreshDebounceTime() : 1000L)) {
                return;
            }
        }
        e = SystemClock.elapsedRealtime();
        if (Intrinsics.areEqual(b, network)) {
            long j2 = d;
            ScheduledExecutorService scheduledExecutorService2 = Ie.a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j2;
            if (c) {
                AdConfig.CustomNetworkValidation customNetworkValidation2 = a;
                nonValidatedExpiry = customNetworkValidation2 != null ? customNetworkValidation2.getValidatedExpiry() : 120000L;
            } else {
                AdConfig.CustomNetworkValidation customNetworkValidation3 = a;
                nonValidatedExpiry = customNetworkValidation3 != null ? customNetworkValidation3.getNonValidatedExpiry() : 30000L;
            }
            if (jElapsedRealtime2 <= nonValidatedExpiry) {
                return;
            }
        }
        if (f.compareAndSet(false, true)) {
            ((ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue()).execute(new Runnable() { // from class: i丨l.丨1IlI丨丨
                @Override // java.lang.Runnable
                public final void run() {
                    C2383r3.b(network);
                }
            });
        }
    }

    static {
        C2383r3 c2383r3 = new C2383r3();
        LinkedHashMap linkedHashMap = O2.a;
        Config configA = M2.a("ads", Uc.b(), c2383r3);
        Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        a = ((AdConfig) configA).getCustomNwValidation();
        c = true;
        f = new AtomicBoolean(false);
    }

    public static final void b(Network network) {
        AdConfig.CustomNetworkValidation customNetworkValidation;
        String urlDomain;
        Intrinsics.checkNotNullParameter(network, "$network");
        try {
            try {
                customNetworkValidation = a;
            } catch (Exception unused) {
            }
            boolean z = (customNetworkValidation == null || (urlDomain = customNetworkValidation.getUrlDomain()) == null) ? false : !Intrinsics.areEqual(InetAddress.getByName(urlDomain).toString(), "");
            try {
                c = z;
                b = network;
                d = SystemClock.elapsedRealtime();
            } catch (Exception e2) {
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e2);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
            }
        } finally {
            f.set(false);
        }
    }

    @Override // com.inmobi.media.N2
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof AdConfig) {
            a = ((AdConfig) config).getCustomNwValidation();
        }
    }
}
