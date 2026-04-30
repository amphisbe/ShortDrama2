package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class H3 {
    public volatile CrashConfig a;
    public final H7 b;
    public final List c;

    public H3(Context context, CrashConfig crashConfig, H7 eventBus) {
        H3 h3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashConfig, "crashConfig");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.a = crashConfig;
        this.b = eventBus;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.c = listSynchronizedList;
        if (this.a.getCrashConfig().getEnabled()) {
            listSynchronizedList.add(new C2288l3(Thread.getDefaultUncaughtExceptionHandler(), this));
        }
        if (this.a.getAnr().getAppExitReason().getEnabled() && L3.a.z()) {
            h3 = this;
            listSynchronizedList.add(new C2140c1(context, h3, this.a.getAnr().getAppExitReason().getIncidentWaitInterval(), this.a.getAnr().getAppExitReason().getMaxNumberOfLines()));
        } else {
            h3 = this;
        }
        if (h3.a.getAnr().getWatchdog().getEnabled()) {
            listSynchronizedList.add(new C2121b(h3.a.getAnr().getWatchdog().getInterval(), this));
        }
    }

    public final void a(T5 incidentEvent) {
        int i;
        Intrinsics.checkNotNullParameter(incidentEvent, "incidentEvent");
        if ((incidentEvent instanceof C2157d1) && this.a.getAnr().getAppExitReason().getEnabled()) {
            i = 152;
        } else if ((incidentEvent instanceof C2304m3) && this.a.getCrashConfig().getEnabled()) {
            i = 150;
        } else if (!(incidentEvent instanceof mf) || !this.a.getAnr().getWatchdog().getEnabled()) {
            return;
        } else {
            i = 151;
        }
        this.b.b(new C2158d2(i, incidentEvent.a, MapsKt.mapOf(TuplesKt.to("data", incidentEvent))));
    }
}
