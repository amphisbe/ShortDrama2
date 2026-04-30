package com.inmobi.media;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.d9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class HandlerC2165d9 extends Handler {
    public final WeakReference a;

    public HandlerC2165d9(C2182e9 controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = new WeakReference(controller);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        C2294l9 c2294l9;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what != 2) {
            super.handleMessage(msg);
            return;
        }
        C2182e9 c2182e9 = (C2182e9) this.a.get();
        if (c2182e9 != null) {
            C2294l9 c2294l92 = c2182e9.d;
            if (c2294l92 != null) {
                int currentPosition = c2294l92.getCurrentPosition();
                int duration = c2294l92.getDuration();
                if (duration != 0) {
                    c2182e9.h.setProgress((currentPosition * 100) / duration);
                }
            }
            if (c2182e9.e && (c2294l9 = c2182e9.d) != null && c2294l9.isPlaying()) {
                Message messageObtainMessage = obtainMessage(2);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                sendMessageDelayed(messageObtainMessage, 200L);
            }
        }
    }
}
