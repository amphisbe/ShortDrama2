package com.inmobi.media;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.inmobi.media.D7;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class D7 extends ContentObserver implements InterfaceC2387r7 {
    public final String a;
    public final Context b;
    public int c;
    public final /* synthetic */ F7 d;

    public static final void a(D7 this$0, F7 this$1, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        Context context = this$0.b;
        if (context != null) {
            Object systemService = context.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                try {
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume != this$0.c) {
                        this$0.c = streamVolume;
                        InterfaceC2513z5 interfaceC2513z5 = this$1.b;
                        if (interfaceC2513z5 != null) {
                            ((A5) interfaceC2513z5).a("MraidMediaProcessor", "volume change detected - " + z);
                        }
                        String str = this$0.a;
                        InterfaceC2513z5 interfaceC2513z52 = this$1.b;
                        if (interfaceC2513z52 != null) {
                            ((A5) interfaceC2513z52).c("MraidMediaProcessor", "fireDeviceVolumeChangeEvent");
                        }
                        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this$1.a;
                        if (gestureDetectorOnGestureListenerC2185ec != null) {
                            gestureDetectorOnGestureListenerC2185ec.a(str, "fireDeviceVolumeChangeEvent(" + streamVolume + ");");
                        }
                    }
                } catch (Exception e) {
                    InterfaceC2513z5 interfaceC2513z53 = this$1.b;
                    if (interfaceC2513z53 != null) {
                        ((A5) interfaceC2513z53).a("MraidMediaProcessor", "Unexpected error in volume listener", e);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D7(F7 f7, String mJsCallbackNamespace, Context context, Handler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(mJsCallbackNamespace, "mJsCallbackNamespace");
        this.d = f7;
        this.a = mJsCallbackNamespace;
        this.b = context;
        this.c = -1;
    }

    @Override // com.inmobi.media.InterfaceC2387r7
    public final void b() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        contextD.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(final boolean z) {
        super.onChange(z);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue();
        final F7 f7 = this.d;
        scheduledThreadPoolExecutor.execute(new Runnable() { // from class: i丨l.丨iI丨Ii丨1
            @Override // java.lang.Runnable
            public final void run() {
                D7.a(this.f16507ill, f7, z);
            }
        });
    }

    @Override // com.inmobi.media.InterfaceC2387r7
    public final void a() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        contextD.getContentResolver().unregisterContentObserver(this);
    }
}
