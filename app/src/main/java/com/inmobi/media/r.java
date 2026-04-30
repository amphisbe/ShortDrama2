package com.inmobi.media;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import androidx.mediarouter.media.SystemMediaRouteProvider;
import com.inmobi.media.r;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class r extends Lambda implements Function0 {
    public final /* synthetic */ InterfaceC2513z5 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ long c;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Unit invoke() {
        if (!C2395s.d.compareAndSet(false, true)) {
            InterfaceC2513z5 interfaceC2513z5 = this.a;
            if (interfaceC2513z5 == null) {
                return null;
            }
            ((A5) interfaceC2513z5).c("AdAudioTracker", "Audio volume tracking is already started");
            return Unit.INSTANCE;
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue();
        final InterfaceC2513z5 interfaceC2513z52 = this.a;
        final Context context = this.b;
        final long j = this.c;
        scheduledThreadPoolExecutor.execute(new Runnable() { // from class: i丨l.I11IIL1
            @Override // java.lang.Runnable
            public final void run() {
                r.a(interfaceC2513z52, context, j);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(InterfaceC2513z5 interfaceC2513z5, Context context, long j) {
        super(0);
        this.a = interfaceC2513z5;
        this.b = context;
        this.c = j;
    }

    public static final void a(InterfaceC2513z5 interfaceC2513z5, Context context, long j) {
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("AdAudioTracker", "Starting audio volume tracking");
        }
        if (C2395s.b == null) {
            Object systemService = context.getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            C2395s.b = (AudioManager) systemService;
        }
        C2395s c2395s = C2395s.a;
        C2395s.a(j);
        C2364q c2364q = new C2364q(j);
        C2395s.h = c2364q;
        Uc.f().a(new int[]{102, 101}, c2364q);
        C2395s.c = new C2316n();
        context.registerReceiver(C2395s.c, new IntentFilter(SystemMediaRouteProvider.LegacyImpl.VolumeChangeReceiver.VOLUME_CHANGED_ACTION));
        C2395s.a(Float.valueOf(c2395s.a()));
    }
}
