package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class C7 extends BroadcastReceiver implements InterfaceC2387r7 {
    public final String a;
    public final /* synthetic */ F7 b;

    public C7(F7 f7, String jsCallbackNamespace) {
        Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
        this.b = f7;
        this.a = jsCallbackNamespace;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual("android.media.RINGER_MODE_CHANGED", intent.getAction())) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", 2);
            InterfaceC2513z5 interfaceC2513z5 = this.b.b;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("MraidMediaProcessor", "Ringer mode action changed: " + intExtra);
            }
            F7 f7 = this.b;
            String str = this.a;
            boolean z = 2 != intExtra;
            InterfaceC2513z5 interfaceC2513z52 = f7.b;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).c("MraidMediaProcessor", "fireDeviceMuteChangeEvent");
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = f7.a;
            if (gestureDetectorOnGestureListenerC2185ec != null) {
                gestureDetectorOnGestureListenerC2185ec.a(str, "fireDeviceMuteChangeEvent(" + z + ");");
            }
        }
    }

    @Override // com.inmobi.media.InterfaceC2387r7
    public final void a() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        contextD.unregisterReceiver(this);
    }

    @Override // com.inmobi.media.InterfaceC2387r7
    public final void b() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        B2.a(contextD, this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
    }
}
