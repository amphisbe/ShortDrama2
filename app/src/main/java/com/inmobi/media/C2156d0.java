package com.inmobi.media;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C2156d0;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2156d0 {
    public AdConfig a;
    public final AtomicBoolean b;
    public final AtomicBoolean c;
    public final HashMap d;

    public static final void a(C2156d0 queueUpdateListener) {
        Intrinsics.checkNotNullParameter(queueUpdateListener, "this$0");
        ScheduledExecutorService scheduledExecutorService = C2189f0.a;
        C2205g0 c2205g0 = (C2205g0) Nc.a.getValue();
        c2205g0.getClass();
        Intrinsics.checkNotNullParameter(queueUpdateListener, "queueUpdateListener");
        c2205g0.b = queueUpdateListener;
    }

    public C2156d0(AdConfig adConfig) {
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        this.a = adConfig;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
        this.d = new HashMap();
        Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("adding listener to dao", "message");
        Uc.a(new Runnable() { // from class: i丨l.liliiL1
            @Override // java.lang.Runnable
            public final void run() {
                C2156d0.a(this.f16424ill);
            }
        });
    }

    public final void a() {
        if (this.b.get()) {
            Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("executor already started. ignore.", "message");
        } else {
            if (!this.a.getAdQuality().getEnabled()) {
                Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
                Intrinsics.checkNotNullParameter("kill switch encountered. skip", "message");
                return;
            }
            Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("beacon executor starting", "message");
            C2122b0 execute = new C2122b0(this);
            Intrinsics.checkNotNullParameter(execute, "execute");
            ScheduledExecutorService scheduledExecutorService = C2189f0.a;
            C2189f0.a(new C2138c(execute));
        }
    }
}
