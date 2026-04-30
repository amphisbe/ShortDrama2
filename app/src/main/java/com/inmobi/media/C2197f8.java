package com.inmobi.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.audio.lLi1LL;
import com.google.android.exoplayer2.I1I;
import com.inmobi.media.C2197f8;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.f8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2197f8 {
    public final Context a;
    public final C2294l9 b;
    public boolean c;
    public final Object d;
    public final AudioAttributes e;
    public AudioFocusRequest f;
    public AudioManager.OnAudioFocusChangeListener g;

    public final void a() {
        synchronized (this.d) {
            try {
                Object systemService = this.a.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        AudioFocusRequest audioFocusRequest = this.f;
                        if (audioFocusRequest != null) {
                            audioManager.abandonAudioFocusRequest(audioFocusRequest);
                        }
                    } else {
                        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.g;
                        if (onAudioFocusChangeListener != null) {
                            audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C2197f8(Context context, C2294l9 audioFocusListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(audioFocusListener, "audioFocusListener");
        this.a = context;
        this.b = audioFocusListener;
        this.d = new Object();
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build();
        Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
        this.e = audioAttributesBuild;
    }

    public final AudioManager.OnAudioFocusChangeListener b() {
        return new AudioManager.OnAudioFocusChangeListener() { // from class: i丨l.l1LIiIl
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                C2197f8.a(this.f16395ill, i);
            }
        };
    }

    public final void c() {
        int iRequestAudioFocus;
        synchronized (this.d) {
            try {
                Object systemService = this.a.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    if (this.g == null) {
                        this.g = b();
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (this.f == null) {
                            I1I.IL1Iii();
                            AudioFocusRequest.Builder audioAttributes = lLi1LL.IL1Iii(2).setAudioAttributes(this.e);
                            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.g;
                            Intrinsics.checkNotNull(onAudioFocusChangeListener);
                            AudioFocusRequest audioFocusRequestBuild = audioAttributes.setOnAudioFocusChangeListener(onAudioFocusChangeListener, new Handler(Looper.getMainLooper())).build();
                            Intrinsics.checkNotNullExpressionValue(audioFocusRequestBuild, "build(...)");
                            this.f = audioFocusRequestBuild;
                        }
                        AudioFocusRequest audioFocusRequest = this.f;
                        Intrinsics.checkNotNull(audioFocusRequest);
                        iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
                    } else {
                        iRequestAudioFocus = audioManager.requestAudioFocus(this.g, 3, 2);
                    }
                } else {
                    iRequestAudioFocus = 0;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iRequestAudioFocus == 1) {
            C2294l9 c2294l9 = this.b;
            c2294l9.i();
            C2182e9 c2182e9 = c2294l9.n;
            if (c2182e9 == null || c2182e9.d == null) {
                return;
            }
            c2182e9.j = false;
            c2182e9.i.removeView(c2182e9.g);
            c2182e9.i.removeView(c2182e9.f);
            c2182e9.a();
            return;
        }
        C2294l9 c2294l92 = this.b;
        c2294l92.h();
        C2182e9 c2182e92 = c2294l92.n;
        if (c2182e92 == null || c2182e92.d == null) {
            return;
        }
        c2182e92.j = true;
        c2182e92.i.removeView(c2182e92.f);
        c2182e92.i.removeView(c2182e92.g);
        c2182e92.b();
    }

    public static final void a(C2197f8 this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i == -2) {
            synchronized (this$0.d) {
                this$0.c = true;
                Unit unit = Unit.INSTANCE;
            }
            C2294l9 c2294l9 = this$0.b;
            c2294l9.h();
            C2182e9 c2182e9 = c2294l9.n;
            if (c2182e9 == null || c2182e9.d == null) {
                return;
            }
            c2182e9.j = true;
            c2182e9.i.removeView(c2182e9.f);
            c2182e9.i.removeView(c2182e9.g);
            c2182e9.b();
            return;
        }
        if (i == -1) {
            synchronized (this$0.d) {
                this$0.c = false;
                Unit unit2 = Unit.INSTANCE;
            }
            C2294l9 c2294l92 = this$0.b;
            c2294l92.h();
            C2182e9 c2182e92 = c2294l92.n;
            if (c2182e92 == null || c2182e92.d == null) {
                return;
            }
            c2182e92.j = true;
            c2182e92.i.removeView(c2182e92.f);
            c2182e92.i.removeView(c2182e92.g);
            c2182e92.b();
            return;
        }
        if (i != 1) {
            return;
        }
        synchronized (this$0.d) {
            try {
                if (this$0.c) {
                    C2294l9 c2294l93 = this$0.b;
                    if (c2294l93.isPlaying()) {
                        c2294l93.i();
                        C2182e9 c2182e93 = c2294l93.n;
                        if (c2182e93 != null && c2182e93.d != null) {
                            c2182e93.j = false;
                            c2182e93.i.removeView(c2182e93.g);
                            c2182e93.i.removeView(c2182e93.f);
                            c2182e93.a();
                        }
                    }
                }
                this$0.c = false;
                Unit unit3 = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
