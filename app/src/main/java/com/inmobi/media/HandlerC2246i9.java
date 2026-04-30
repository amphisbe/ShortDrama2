package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.i9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class HandlerC2246i9 extends Handler {
    public final WeakReference a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2246i9(C2294l9 videoView) {
        super(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        this.a = new WeakReference(videoView);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        InterfaceC2214g9 playbackEventListener;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2294l9 c2294l9 = (C2294l9) this.a.get();
        if (c2294l9 != null && msg.what == 1) {
            int duration = c2294l9.getDuration();
            int currentPosition = c2294l9.getCurrentPosition();
            if (duration != -1 && currentPosition != 0) {
                Object tag = c2294l9.getTag();
                C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
                if (c2148c9 != null) {
                    Object obj = c2148c9.t.get("didCompleteQ1");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) obj).booleanValue() && (currentPosition * 4) - duration >= 0) {
                        c2148c9.t.put("didCompleteQ1", Boolean.TRUE);
                        InterfaceC2230h9 quartileCompletedListener = c2294l9.getQuartileCompletedListener();
                        Intrinsics.checkNotNull(quartileCompletedListener);
                        ((C2516z8) quartileCompletedListener).a((byte) 0);
                    }
                    Object obj2 = c2148c9.t.get("didCompleteQ2");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) obj2).booleanValue() && (currentPosition * 2) - duration >= 0) {
                        c2148c9.t.put("didCompleteQ2", Boolean.TRUE);
                        InterfaceC2230h9 quartileCompletedListener2 = c2294l9.getQuartileCompletedListener();
                        if (quartileCompletedListener2 != null) {
                            ((C2516z8) quartileCompletedListener2).a((byte) 1);
                        }
                    }
                    Object obj3 = c2148c9.t.get("didCompleteQ3");
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) obj3).booleanValue() && (currentPosition * 4) - (duration * 3) >= 0) {
                        c2148c9.t.put("didCompleteQ3", Boolean.TRUE);
                        InterfaceC2230h9 quartileCompletedListener3 = c2294l9.getQuartileCompletedListener();
                        if (quartileCompletedListener3 != null) {
                            ((C2516z8) quartileCompletedListener3).a((byte) 2);
                        }
                    }
                    if ((currentPosition / duration) * 100 > c2148c9.D) {
                        Object obj4 = c2148c9.t.get("didQ4Fire");
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) obj4).booleanValue() && (playbackEventListener = c2294l9.getPlaybackEventListener()) != null) {
                            ((A8) playbackEventListener).a((byte) 5);
                        }
                    }
                }
            }
            sendEmptyMessageDelayed(1, 1000L);
        }
        super.handleMessage(msg);
    }
}
