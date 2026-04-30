package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.F7;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class F7 {
    public final GestureDetectorOnGestureListenerC2185ec a;
    public final InterfaceC2513z5 b;
    public C2451v7 c;
    public C2403s7 d;
    public C2403s7 e;
    public C2403s7 f;

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    public final void a(String url, Activity activity) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2513z5 interfaceC2513z5 = this.b;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("MraidMediaProcessor", "doPlayMedia");
        }
        C2451v7 c2451v7 = new C2451v7(activity, this.b);
        this.c = c2451v7;
        c2451v7.setPlaybackData(url);
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        C2451v7 c2451v72 = this.c;
        if (c2451v72 != null) {
            c2451v72.setLayoutParams(layoutParams);
        }
        C2467w7 c2467w7 = new C2467w7(activity);
        c2467w7.setOnTouchListener(new View.OnTouchListener() { // from class: i丨l.IliI
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return F7.a(view, motionEvent);
            }
        });
        c2467w7.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        c2467w7.addView(this.c);
        InterfaceC2513z5 interfaceC2513z52 = this.b;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a("MraidMediaProcessor", "adding media view on top");
        }
        viewGroup.addView(c2467w7, new ViewGroup.LayoutParams(-1, -1));
        C2451v7 c2451v73 = this.c;
        if (c2451v73 != null) {
            c2451v73.setViewContainer(c2467w7);
        }
        C2451v7 c2451v74 = this.c;
        if (c2451v74 != null) {
            c2451v74.requestFocus();
        }
        C2451v7 c2451v75 = this.c;
        if (c2451v75 != null) {
            c2451v75.setOnKeyListener(new View.OnKeyListener() { // from class: i丨l.l11
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return F7.a(this.f16391ill, view, i, keyEvent);
                }
            });
        }
        C2451v7 c2451v76 = this.c;
        if (c2451v76 != null) {
            c2451v76.setListener(new E7(this));
        }
        C2451v7 c2451v77 = this.c;
        if (c2451v77 != null) {
            c2451v77.a();
        }
    }

    public F7(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec, InterfaceC2513z5 interfaceC2513z5) {
        this.a = gestureDetectorOnGestureListenerC2185ec;
        this.b = interfaceC2513z5;
    }

    public static boolean b() {
        AudioManager audioManager;
        Context contextD = Uc.d();
        if (contextD == null) {
            return false;
        }
        Object systemService = contextD.getSystemService("audio");
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        if (audioManager == null || !audioManager.isWiredHeadsetOn()) {
            return false;
        }
        return true;
    }

    public static final boolean a(F7 this$0, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (4 != i || keyEvent.getAction() != 0) {
            return false;
        }
        C2451v7 c2451v7 = this$0.c;
        if (c2451v7 == null) {
            return true;
        }
        c2451v7.b();
        return true;
    }

    public final int a() {
        AdConfig.RenderingConfig renderingConfig;
        InterfaceC2513z5 interfaceC2513z5 = this.b;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("MraidMediaProcessor", "deviceVolume");
        }
        Context contextD = Uc.d();
        if (contextD == null) {
            return -1;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (((gestureDetectorOnGestureListenerC2185ec == null || (renderingConfig = gestureDetectorOnGestureListenerC2185ec.getRenderingConfig()) == null) ? false : renderingConfig.getEnablePubMuteControl()) && Uc.o()) {
            return 0;
        }
        Object systemService = contextD.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }
}
