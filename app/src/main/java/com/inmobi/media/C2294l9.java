package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import com.inmobi.media.C2294l9;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.InMobiVideoBridge;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.inmobi.media.l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2294l9 extends TextureView implements MediaController.MediaPlayerControl {
    public static final String C = "l9";
    public final MediaPlayer.OnErrorListener A;
    public final TextureViewSurfaceTextureListenerC2278k9 B;
    public Uri a;
    public Surface b;
    public G8 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public InterfaceC2230h9 i;
    public InterfaceC2214g9 j;
    public InterfaceC2198f9 k;
    public boolean l;
    public HandlerC2246i9 m;
    public C2182e9 n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public Handler s;
    public boolean t;
    public final C2197f8 u;
    public MediaPlayer.OnVideoSizeChangedListener v;
    public final C2262j9 w;
    public final MediaPlayer.OnCompletionListener x;
    public final MediaPlayer.OnInfoListener y;
    public final MediaPlayer.OnBufferingUpdateListener z;

    public static final void a(C2294l9 this$0, MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.d();
        } catch (Exception e) {
            String TAG = C;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public static final boolean b(C2294l9 this$0, MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (3 != i) {
            return true;
        }
        this$0.a(8, 8);
        return true;
    }

    public static final void c(C2294l9 this$0, MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.e = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this$0.f = videoHeight;
        if (this$0.e == 0 || videoHeight == 0) {
            return;
        }
        this$0.requestLayout();
    }

    public static final void e(C2294l9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.pause();
    }

    public final void d() {
        G8 g8 = this.c;
        if (g8 != null) {
            g8.a = 5;
        }
        if (g8 != null) {
            g8.b = 5;
        }
        C2182e9 c2182e9 = this.n;
        if (c2182e9 != null) {
            c2182e9.c();
        }
        HandlerC2246i9 handlerC2246i9 = this.m;
        if (handlerC2246i9 != null) {
            handlerC2246i9.removeMessages(1);
        }
        Object tag = getTag();
        if (tag instanceof C2148c9) {
            C2148c9 c2148c9 = (C2148c9) tag;
            Object obj = c2148c9.t.get("didCompleteQ4");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) obj).booleanValue()) {
                c2148c9.t.put("didCompleteQ4", Boolean.TRUE);
                InterfaceC2230h9 interfaceC2230h9 = this.i;
                if (interfaceC2230h9 != null) {
                    ((C2516z8) interfaceC2230h9).a((byte) 3);
                }
            }
            c2148c9.t.put("didSignalVideoCompleted", Boolean.TRUE);
            HashMap map = c2148c9.t;
            if (map != null) {
                Boolean bool = Boolean.FALSE;
                map.put("didCompleteQ1", bool);
                map.put("didCompleteQ2", bool);
                map.put("didCompleteQ3", bool);
                map.put("didPause", bool);
                map.put("didStartPlaying", bool);
                map.put("didQ4Fire", bool);
            }
            if (c2148c9.B) {
                start();
                return;
            }
            this.u.a();
            Object obj2 = c2148c9.t.get("isFullScreen");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj2).booleanValue()) {
                a(8, 0);
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void seekTo(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2294l9(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = Integer.MIN_VALUE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.u = new C2197f8(context2, this);
        requestLayout();
        invalidate();
        this.v = new MediaPlayer.OnVideoSizeChangedListener() { // from class: i丨l.iL丨LILi丨
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                C2294l9.c(this.f16330ill, mediaPlayer, i, i2);
            }
        };
        this.w = new C2262j9(this);
        this.x = new MediaPlayer.OnCompletionListener() { // from class: i丨l.l丨ll
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                C2294l9.a(this.f16455ill, mediaPlayer);
            }
        };
        this.y = new MediaPlayer.OnInfoListener() { // from class: i丨l.i1丨l丨il
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                return C2294l9.b(this.f16286ill, mediaPlayer, i, i2);
            }
        };
        this.z = new MediaPlayer.OnBufferingUpdateListener() { // from class: i丨l.I丨Ii丨I
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
                C2294l9.a(this.f16189ill, mediaPlayer, i);
            }
        };
        this.A = new MediaPlayer.OnErrorListener() { // from class: i丨l.I1iIi
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                return C2294l9.a(this.f16132ill, mediaPlayer, i, i2);
            }
        };
        this.B = new TextureViewSurfaceTextureListenerC2278k9(this);
    }

    private final void setVideoURI(Uri uri) {
        this.a = uri;
        e();
        requestLayout();
        invalidate();
    }

    public final void b() {
        try {
            if (this.a != null) {
                Uc.a(new Runnable() { // from class: i丨l.IiIllLI
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2294l9.a(this.f16164ill);
                    }
                });
            }
        } catch (Exception unused) {
            String TAG = C;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canPause() {
        return this.p;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekBackward() {
        return this.q;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekForward() {
        return this.r;
    }

    public final void e() {
        byte bByteValue;
        G8 g8A;
        if (this.a == null || this.b == null) {
            return;
        }
        if (this.c != null) {
            d(this);
            return;
        }
        Object tag = getTag();
        C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
        if (c2148c9 != null) {
            Object obj = c2148c9.t.get("placementType");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Byte");
            bByteValue = ((Byte) obj).byteValue();
        } else {
            bByteValue = 1;
        }
        if (1 == bByteValue) {
            g8A = new G8();
        } else {
            Object obj2 = G8.d;
            g8A = F8.a();
        }
        this.c = g8A;
        int i = this.d;
        if (i != 0) {
            g8A.setAudioSessionId(i);
        } else {
            this.d = g8A.getAudioSessionId();
        }
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue()).execute(new Runnable() { // from class: i丨l.丨丨lLILiL
            @Override // java.lang.Runnable
            public final void run() {
                C2294l9.b(this.f16544ill);
            }
        });
    }

    public final void f() {
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
        }
        this.b = null;
        g();
    }

    public final void g() {
        G8 g8;
        HandlerC2246i9 handlerC2246i9 = this.m;
        if (handlerC2246i9 != null) {
            handlerC2246i9.removeMessages(1);
        }
        C2197f8 c2197f8 = this.u;
        c2197f8.a();
        if (Build.VERSION.SDK_INT >= 26) {
            c2197f8.f = null;
        }
        c2197f8.g = null;
        Object tag = getTag();
        boolean z = tag instanceof C2148c9;
        if (z) {
            ((C2148c9) tag).t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
        }
        G8 g82 = this.c;
        if (g82 != null) {
            g82.a = 0;
        }
        if (g82 != null) {
            g82.b = 0;
        }
        if (g82 != null) {
            try {
                g82.reset();
            } catch (Exception e) {
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
            }
        }
        G8 g83 = this.c;
        if (g83 != null) {
            g83.setOnPreparedListener(null);
            g83.setOnVideoSizeChangedListener(null);
            g83.setOnCompletionListener(null);
            g83.setOnErrorListener(null);
            g83.setOnInfoListener(null);
            g83.setOnBufferingUpdateListener(null);
        }
        if (z) {
            Object obj = ((C2148c9) tag).t.get("placementType");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Byte");
            if (((Byte) obj).byteValue() == 0 && (g8 = this.c) != null) {
                g8.a();
            }
        } else {
            G8 g84 = this.c;
            if (g84 != null) {
                g84.a();
            }
        }
        String TAG = C;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        this.c = null;
    }

    @NotNull
    public final C2197f8 getAudioFocusManager$media_release() {
        return this.u;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        if (this.d == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.d = mediaPlayer.getAudioSessionId();
            InMobiVideoBridge.MediaPlayerRelease(mediaPlayer);
        }
        return this.d;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.c != null) {
            return this.o;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        G8 g8 = this.c;
        if (g8 == null || !a()) {
            return 0;
        }
        return g8.getCurrentPosition();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        G8 g8 = this.c;
        if (g8 == null || !a()) {
            return -1;
        }
        return g8.getDuration();
    }

    public final int getLastVolume() {
        return this.h;
    }

    @NotNull
    public final MediaPlayer.OnVideoSizeChangedListener getMSizeChangedListener() {
        return this.v;
    }

    @Nullable
    public final C2182e9 getMediaController() {
        return this.n;
    }

    @Nullable
    public final G8 getMediaPlayer() {
        return this.c;
    }

    public final boolean getPauseScheduled() {
        return this.t;
    }

    @Nullable
    public final InterfaceC2214g9 getPlaybackEventListener() {
        return this.j;
    }

    @Nullable
    public final InterfaceC2230h9 getQuartileCompletedListener() {
        return this.i;
    }

    public final int getState() {
        G8 g8 = this.c;
        if (g8 != null) {
            return g8.a;
        }
        return 0;
    }

    public final void h() {
        G8 g8 = this.c;
        if (g8 != null) {
            this.g = 0;
            g8.setVolume(0.0f, 0.0f);
            Object tag = getTag();
            if (tag instanceof C2148c9) {
                ((C2148c9) tag).t.put("currentMediaVolume", 0);
            }
        }
    }

    public final void i() {
        G8 g8 = this.c;
        if (g8 != null) {
            this.g = 1;
            g8.setVolume(1.0f, 1.0f);
            Object tag = getTag();
            if (tag instanceof C2148c9) {
                ((C2148c9) tag).t.put("currentMediaVolume", 15);
            }
        }
    }

    public final void k() {
        if (this.c != null) {
            if (isPlaying()) {
                this.u.c();
            } else {
                i();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (r1 > r6) goto L27;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.e     // Catch: java.lang.Exception -> L79
            int r0 = android.view.View.getDefaultSize(r0, r6)     // Catch: java.lang.Exception -> L79
            int r1 = r5.f     // Catch: java.lang.Exception -> L79
            int r1 = android.view.View.getDefaultSize(r1, r7)     // Catch: java.lang.Exception -> L79
            int r2 = r5.e     // Catch: java.lang.Exception -> L79
            if (r2 <= 0) goto L75
            int r2 = r5.f     // Catch: java.lang.Exception -> L79
            if (r2 <= 0) goto L75
            int r0 = android.view.View.MeasureSpec.getMode(r6)     // Catch: java.lang.Exception -> L79
            int r6 = android.view.View.MeasureSpec.getSize(r6)     // Catch: java.lang.Exception -> L79
            int r1 = android.view.View.MeasureSpec.getMode(r7)     // Catch: java.lang.Exception -> L79
            int r7 = android.view.View.MeasureSpec.getSize(r7)     // Catch: java.lang.Exception -> L79
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 != r2) goto L3c
            if (r1 != r2) goto L3c
            int r0 = r5.e     // Catch: java.lang.Exception -> L79
            int r1 = r0 * r7
            int r2 = r5.f     // Catch: java.lang.Exception -> L79
            int r3 = r6 * r2
            if (r1 >= r3) goto L36
            int r3 = r3 / r0
            goto L73
        L36:
            if (r1 <= r3) goto L5a
            int r0 = r1 / r2
        L3a:
            r1 = r7
            goto L75
        L3c:
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r2) goto L4e
            int r0 = r5.f     // Catch: java.lang.Exception -> L79
            int r0 = r0 * r6
            int r2 = r5.e     // Catch: java.lang.Exception -> L79
            int r0 = r0 / r2
            if (r1 != r3) goto L4b
            if (r0 <= r7) goto L4b
            goto L5a
        L4b:
            r1 = r0
        L4c:
            r0 = r6
            goto L75
        L4e:
            if (r1 != r2) goto L5e
            int r1 = r5.e     // Catch: java.lang.Exception -> L79
            int r1 = r1 * r7
            int r2 = r5.f     // Catch: java.lang.Exception -> L79
            int r1 = r1 / r2
            if (r0 != r3) goto L5c
            if (r1 <= r6) goto L5c
        L5a:
            r1 = r7
            goto L4c
        L5c:
            r0 = r1
            goto L3a
        L5e:
            int r2 = r5.e     // Catch: java.lang.Exception -> L79
            int r4 = r5.f     // Catch: java.lang.Exception -> L79
            if (r1 != r3) goto L6a
            if (r4 <= r7) goto L6a
            int r1 = r7 * r2
            int r1 = r1 / r4
            goto L6c
        L6a:
            r1 = r2
            r7 = r4
        L6c:
            if (r0 != r3) goto L5c
            if (r1 <= r6) goto L5c
            int r4 = r4 * r6
            int r3 = r4 / r2
        L73:
            r1 = r3
            goto L4c
        L75:
            r5.setMeasuredDimension(r0, r1)     // Catch: java.lang.Exception -> L79
            return
        L79:
            java.lang.String r6 = com.inmobi.media.C2294l9.C
            java.lang.String r7 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2294l9.onMeasure(int, int):void");
    }

    public final void setIsLockScreen(boolean z) {
        this.l = z;
    }

    public final void setLastVolume(int i) {
        this.h = i;
    }

    public final void setMSizeChangedListener(@NotNull MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        Intrinsics.checkNotNullParameter(onVideoSizeChangedListener, "<set-?>");
        this.v = onVideoSizeChangedListener;
    }

    public final void setMediaController(@Nullable C2182e9 c2182e9) {
        C2182e9 mediaController;
        if (c2182e9 != null) {
            this.n = c2182e9;
            if (this.c == null || (mediaController = getMediaController()) == null) {
                return;
            }
            mediaController.setMediaPlayer(this);
            mediaController.setEnabled(a());
            mediaController.d();
        }
    }

    public final void setMediaErrorListener(@Nullable InterfaceC2198f9 interfaceC2198f9) {
        this.k = interfaceC2198f9;
    }

    public final void setPlaybackEventListener(@Nullable InterfaceC2214g9 interfaceC2214g9) {
        this.j = interfaceC2214g9;
    }

    public final void setQuartileCompletedListener(@Nullable InterfaceC2230h9 interfaceC2230h9) {
        this.i = interfaceC2230h9;
    }

    private final void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public final int getVideoVolume() {
        if (isPlaying()) {
            return this.g;
        }
        return -1;
    }

    public final int getVolume() {
        if (a()) {
            return this.g;
        }
        return -1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean isPlaying() {
        G8 g8;
        if (a() && (g8 = this.c) != null && g8.isPlaying()) {
            return true;
        }
        return false;
    }

    public final void j() {
        G8 g8;
        if (a() && (g8 = this.c) != null && g8.isPlaying()) {
            G8 g82 = this.c;
            if (g82 != null) {
                InMobiVideoBridge.MediaPlayerPause(g82);
            }
            G8 g83 = this.c;
            if (g83 != null) {
                g83.seekTo(0);
            }
            this.u.a();
            Object tag = getTag();
            if (tag instanceof C2148c9) {
                C2148c9 c2148c9 = (C2148c9) tag;
                HashMap map = c2148c9.t;
                Boolean bool = Boolean.TRUE;
                map.put("didPause", bool);
                c2148c9.t.put("seekPosition", 0);
                c2148c9.t.put("didCompleteQ4", bool);
            }
            G8 g84 = this.c;
            if (g84 != null) {
                g84.a = 4;
            }
            InterfaceC2214g9 interfaceC2214g9 = this.j;
            if (interfaceC2214g9 != null) {
                ((A8) interfaceC2214g9).a((byte) 4);
            }
        }
        G8 g85 = this.c;
        if (g85 == null) {
            return;
        }
        g85.b = 4;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void pause() {
        G8 g8;
        if (a() && (g8 = this.c) != null && g8.isPlaying()) {
            G8 g82 = this.c;
            if (g82 != null) {
                InMobiVideoBridge.MediaPlayerPause(g82);
            }
            G8 g83 = this.c;
            if (g83 != null) {
                g83.a = 4;
            }
            this.u.a();
            Object tag = getTag();
            if (tag instanceof C2148c9) {
                C2148c9 c2148c9 = (C2148c9) tag;
                c2148c9.t.put("didPause", Boolean.TRUE);
                c2148c9.t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
            }
            InterfaceC2214g9 interfaceC2214g9 = this.j;
            if (interfaceC2214g9 != null) {
                ((A8) interfaceC2214g9).a((byte) 2);
            }
        }
        G8 g84 = this.c;
        if (g84 != null) {
            g84.b = 4;
        }
        this.t = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    @Override // android.widget.MediaController.MediaPlayerControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void start() {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2294l9.start():void");
    }

    public static final void b(final C2294l9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            G8 g8 = this$0.c;
            if (g8 != null) {
                Context applicationContext = this$0.getContext().getApplicationContext();
                Uri uri = this$0.a;
                Intrinsics.checkNotNull(uri);
                g8.setDataSource(applicationContext, uri, (Map<String, String>) null);
            }
            ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
            Runnable runnable = new Runnable() { // from class: i丨l.iIL
                @Override // java.lang.Runnable
                public final void run() {
                    C2294l9.c(this.f16301ill);
                }
            };
            executorC2340o7.getClass();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            executorC2340o7.a.post(runnable);
        } catch (IOException unused) {
            G8 g82 = this$0.c;
            if (g82 != null) {
                g82.a = -1;
            }
            if (g82 == null) {
                return;
            }
            g82.b = -1;
        }
    }

    public static final void c(C2294l9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        d(this$0);
    }

    public static final void a(C2294l9 this$0, MediaPlayer mediaPlayer, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.o = i;
    }

    public final void c() {
        if (this.c != null) {
            this.u.a();
            h();
        }
    }

    public static final boolean a(C2294l9 this$0, MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String TAG = C;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        InterfaceC2198f9 interfaceC2198f9 = this$0.k;
        if (interfaceC2198f9 != null) {
            B8 b8 = (B8) interfaceC2198f9;
            T7 t7 = b8.a.b;
            if (!t7.t && (t7 instanceof C2114a9)) {
                try {
                    ((C2114a9) t7).a(b8.b, i);
                } catch (Exception e) {
                    D8 d8 = b8.a;
                    InterfaceC2513z5 interfaceC2513z5 = d8.f;
                    if (interfaceC2513z5 != null) {
                        String str = d8.g;
                        ((A5) interfaceC2513z5).b(str, rf.a(e, H6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in handling the onVideoError event; ")));
                    }
                }
            }
        }
        G8 g8 = this$0.c;
        if (g8 != null) {
            g8.a = -1;
        }
        if (g8 != null) {
            g8.b = -1;
        }
        C2182e9 c2182e9 = this$0.n;
        if (c2182e9 != null) {
            c2182e9.c();
        }
        this$0.b();
        return true;
    }

    public static final void a(C2294l9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String diskUrl = String.valueOf(this$0.a);
        C2302m1 c2302m1A = Nc.a();
        c2302m1A.getClass();
        Intrinsics.checkNotNullParameter(diskUrl, "diskUrl");
        ArrayList arrayListA = T1.a(c2302m1A, "disk_uri=? ", new String[]{diskUrl}, null, null, "created_ts DESC ", 1, 12);
        C2252j c2252j = arrayListA.isEmpty() ? null : (C2252j) arrayListA.get(0);
        int iNextInt = new Random().nextInt() & Integer.MAX_VALUE;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (c2252j != null) {
            String url = c2252j.b;
            Intrinsics.checkNotNullParameter(url, "url");
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (url == null) {
                url = "";
            }
            Nc.a().a(new C2252j(iNextInt, url, null, 0, jCurrentTimeMillis, jCurrentTimeMillis2, jCurrentTimeMillis3, 0L));
        }
    }

    public static final void d(C2294l9 c2294l9) {
        G8 g8;
        C2182e9 mediaController;
        try {
            G8 g82 = c2294l9.c;
            if (g82 != null) {
                g82.setOnPreparedListener(c2294l9.w);
                g82.setOnVideoSizeChangedListener(c2294l9.v);
                g82.setOnCompletionListener(c2294l9.x);
                g82.setOnErrorListener(c2294l9.A);
                g82.setOnInfoListener(c2294l9.y);
                g82.setOnBufferingUpdateListener(c2294l9.z);
                InMobiVideoBridge.MediaPlayerSetSurface(g82, c2294l9.b);
            }
            if (L3.a.J()) {
                G8 g83 = c2294l9.c;
                if (g83 != null) {
                    g83.setAudioAttributes(c2294l9.u.e);
                }
            } else {
                G8 g84 = c2294l9.c;
                if (g84 != null) {
                    g84.setAudioStreamType(3);
                }
            }
            G8 g85 = c2294l9.c;
            if (g85 != null) {
                g85.prepareAsync();
            }
            c2294l9.o = 0;
            G8 g86 = c2294l9.c;
            if (g86 != null) {
                g86.a = 1;
            }
            if (g86 != null && (mediaController = c2294l9.getMediaController()) != null) {
                mediaController.setMediaPlayer(c2294l9);
                mediaController.setEnabled(c2294l9.a());
                mediaController.d();
            }
            Object tag = c2294l9.getTag();
            if (tag instanceof C2148c9) {
                Object obj = ((C2148c9) tag).t.get("shouldAutoPlay");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) obj).booleanValue() && (g8 = c2294l9.c) != null) {
                    g8.b = 3;
                }
                Object obj2 = ((C2148c9) tag).t.get("didCompleteQ4");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) obj2).booleanValue()) {
                    c2294l9.a(8, 0);
                    return;
                }
            }
            c2294l9.a(0, 0);
        } catch (Exception e) {
            G8 g87 = c2294l9.c;
            if (g87 != null) {
                g87.a = -1;
            }
            if (g87 != null) {
                g87.b = -1;
            }
            c2294l9.A.onError(g87, 1, 0);
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public final void a(C2148c9 videoAsset) {
        String strB;
        G8 g8A;
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        this.e = 0;
        this.f = 0;
        Object obj = videoAsset.e;
        Ve ve = obj instanceof Ve ? (Ve) obj : null;
        if (ve == null || (strB = ((Ue) ve).b()) == null) {
            strB = "";
        }
        final Uri uri = Uri.parse(strB);
        this.a = uri;
        Object obj2 = videoAsset.t.get("placementType");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Byte");
        if (1 == ((Byte) obj2).byteValue()) {
            g8A = new G8();
        } else {
            Object obj3 = G8.d;
            g8A = F8.a();
        }
        this.c = g8A;
        int i = this.d;
        if (i != 0) {
            g8A.setAudioSessionId(i);
        } else {
            this.d = g8A.getAudioSessionId();
        }
        setTag(videoAsset);
        this.m = new HandlerC2246i9(this);
        setSurfaceTextureListener(this.B);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue()).execute(new Runnable() { // from class: i丨l.l1
            @Override // java.lang.Runnable
            public final void run() {
                C2294l9.a(this.f16389ill, uri);
            }
        });
    }

    public static final void a(C2294l9 this$0, Uri uri) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            G8 g8 = this$0.c;
            if (g8 != null) {
                g8.setDataSource(this$0.getContext().getApplicationContext(), uri, (Map<String, String>) null);
            }
        } catch (IOException unused) {
            G8 g82 = this$0.c;
            if (g82 != null) {
                g82.a = -1;
            }
            if (g82 == null) {
                return;
            }
            g82.b = -1;
        }
    }

    public final boolean a() {
        int i;
        G8 g8 = this.c;
        return g8 == null || !((i = g8.a) == -1 || i == 0 || i == 1);
    }

    public final void a(int i) {
        if (this.t || 4 == getState()) {
            return;
        }
        if (this.s == null) {
            this.s = new Handler(Looper.getMainLooper());
        }
        if (i > 0) {
            this.t = true;
            c();
            Handler handler = this.s;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: i丨l.IlLlL
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2294l9.e(this.f16177ill);
                    }
                }, i * 1000);
                return;
            }
            return;
        }
        pause();
    }

    public final void a(int i, int i2) {
        if (this.c != null) {
            ViewParent parent = getParent();
            C2310m9 c2310m9 = parent instanceof C2310m9 ? (C2310m9) parent : null;
            ProgressBar progressBar = c2310m9 != null ? c2310m9.getProgressBar() : null;
            if (progressBar != null) {
                progressBar.setVisibility(i);
            }
            ViewParent parent2 = getParent();
            C2310m9 c2310m92 = parent2 instanceof C2310m9 ? (C2310m9) parent2 : null;
            ImageView posterImage = c2310m92 != null ? c2310m92.getPosterImage() : null;
            if (posterImage == null) {
                return;
            }
            posterImage.setVisibility(i2);
        }
    }
}
