package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.Ll1;
import com.facebook.share.internal.ShareConstants;
import com.iab.omid.library.inmobi.adsession.media.Position;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C2114a9;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.a9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2114a9 extends T7 {
    public final String U;
    public final String V;
    public final InterfaceC2513z5 W;
    public final String X;
    public final String Y;
    public WeakReference Z;
    public final Z8 a0;
    public final Y8 b0;

    public final void a(View view, final boolean z) {
        final C2294l9 c2294l9 = (C2294l9) view.findViewById(Integer.MAX_VALUE);
        if (c2294l9 != null) {
            Object tag = c2294l9.getTag();
            final C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
            if (c2148c9 != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: i丨l.iIl丨I
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2114a9.a(c2148c9, z, this, c2294l9);
                    }
                });
            }
        }
    }

    @Override // com.inmobi.media.T7
    public final void b(View view) {
        if (this.r || this.t || !(view instanceof C2294l9)) {
            return;
        }
        this.r = true;
        C2176e3 c2176e3 = this.h;
        if (c2176e3 != null) {
            c2176e3.a();
        }
        Object tag = ((C2294l9) view).getTag();
        if (tag instanceof C2148c9) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            C2148c9 c2148c9 = (C2148c9) tag;
            Object obj = c2148c9.t.get("didImpressionFire");
            if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
                return;
            }
            ArrayList<U8> arrayList = c2148c9.s;
            HashMap mapJ = j(c2148c9);
            List list = null;
            for (U8 u8 : arrayList) {
                if (Intrinsics.areEqual("VideoImpression", u8.b)) {
                    if (StringsKt.startsWith$default(u8.d, "http", false, 2, (Object) null)) {
                        C2164d8.a(u8, mapJ, (L7) null, this.W);
                    }
                    HashMap map = u8.e;
                    Object obj2 = map != null ? map.get("referencedEvents") : null;
                    list = obj2 instanceof List ? (List) obj2 : null;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            c2148c9.a((String) it.next(), mapJ, (L7) null, this.W);
                        }
                    }
                }
            }
            if (list == null || list.isEmpty()) {
                c2148c9.a("start", mapJ, (L7) null, this.W);
                c2148c9.a("Impression", mapJ, this.O, this.W);
            }
            C2229h8 c2229h8 = this.b.e;
            if (c2229h8 != null) {
                c2229h8.a("Impression", j(c2148c9), this.O, this.W);
            }
            c2148c9.t.put("didImpressionFire", Boolean.TRUE);
            We we = this.p;
            if (we != null) {
                we.a((byte) 0);
            }
            P0 p0 = this.w;
            if (p0 != null) {
                p0.f();
            }
        }
    }

    @Override // com.inmobi.media.T7
    public final void c(C2164d8 asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        byte b = asset.k;
        if (b != 0) {
            if (b == 2) {
                try {
                    if (1 != this.a) {
                        P0 p0 = this.w;
                        if (p0 != null) {
                            p0.h();
                        }
                        r();
                        return;
                    }
                    super.c(asset);
                    if (Intrinsics.areEqual(ShareConstants.VIDEO_URL, asset.c)) {
                        View videoContainerView = getVideoContainerView();
                        C2310m9 c2310m9 = videoContainerView instanceof C2310m9 ? (C2310m9) videoContainerView : null;
                        if (c2310m9 != null) {
                            c2310m9.getVideoView().c();
                            c2310m9.getVideoView().j();
                        }
                        r();
                        return;
                    }
                    InterfaceC2513z5 interfaceC2513z5 = this.W;
                    if (interfaceC2513z5 != null) {
                        String TAG = this.X;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        ((A5) interfaceC2513z5).b(TAG, "Action 2 not valid for asset of type: " + asset.c);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    InterfaceC2513z5 interfaceC2513z52 = this.W;
                    if (interfaceC2513z52 != null) {
                        String str = this.X;
                        StringBuilder sbA = H6.a(str, "TAG", "Action 2 not valid for asset of type: ");
                        sbA.append(asset.c);
                        ((A5) interfaceC2513z52).b(str, sbA.toString());
                    }
                    S5 s5 = S5.a;
                    S5.d.a(AbstractC2465w5.a(e, "event"));
                    return;
                }
            }
            if (b == 3) {
                try {
                    if (!Intrinsics.areEqual(ShareConstants.VIDEO_URL, asset.c)) {
                        InterfaceC2513z5 interfaceC2513z53 = this.W;
                        if (interfaceC2513z53 != null) {
                            String TAG2 = this.X;
                            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                            ((A5) interfaceC2513z53).b(TAG2, "Action 3 not valid for asset of type: " + asset.c);
                            return;
                        }
                        return;
                    }
                    GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.H;
                    if (gestureDetectorOnGestureListenerC2185ec != null) {
                        InterfaceC2513z5 interfaceC2513z54 = gestureDetectorOnGestureListenerC2185ec.i;
                        if (interfaceC2513z54 != null) {
                            String TAG3 = GestureDetectorOnGestureListenerC2185ec.a1;
                            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                            ((A5) interfaceC2513z54).a(TAG3, "replayToInterActive");
                        }
                        gestureDetectorOnGestureListenerC2185ec.c("window.imraid.broadcastEvent('replay');");
                    }
                    View viewG = g();
                    if (viewG != null) {
                        T8 t8A = T7.a(viewG);
                        if (t8A != null) {
                            t8A.d();
                        }
                        ViewParent parent = viewG.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(viewG);
                        }
                    }
                    View videoContainerView2 = getVideoContainerView();
                    C2310m9 c2310m92 = videoContainerView2 instanceof C2310m9 ? (C2310m9) videoContainerView2 : null;
                    if (c2310m92 != null) {
                        c2310m92.getVideoView().k();
                        c2310m92.getVideoView().start();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    InterfaceC2513z5 interfaceC2513z55 = this.W;
                    if (interfaceC2513z55 != null) {
                        String str2 = this.X;
                        ((A5) interfaceC2513z55).b(str2, rf.a(e2, H6.a(str2, "TAG", "Encountered unexpected error in handling replay action on video: ")));
                    }
                    AbstractC2228h7.a((byte) 2, this.Y, "SDK encountered unexpected error in replaying video");
                    S5 s52 = S5.a;
                    S5.d.a(AbstractC2465w5.a(e2, "event"));
                    return;
                }
            }
            if (b == 1) {
                super.c(asset);
                return;
            }
            if (b == 4) {
                try {
                    if (this.a != 0) {
                        InterfaceC2513z5 interfaceC2513z56 = this.W;
                        if (interfaceC2513z56 != null) {
                            String TAG4 = this.X;
                            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                            ((A5) interfaceC2513z56).b(TAG4, "Invalid action! Online inline videos can be expanded to fullscreen!");
                            return;
                        }
                        return;
                    }
                    View videoContainerView3 = getVideoContainerView();
                    C2310m9 c2310m93 = videoContainerView3 instanceof C2310m9 ? (C2310m9) videoContainerView3 : null;
                    if (c2310m93 != null) {
                        C2294l9 videoView = c2310m93.getVideoView();
                        Object tag = videoView.getTag();
                        C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
                        if (videoView.getState() == 1 || c2148c9 == null) {
                            return;
                        }
                        try {
                            a(c2148c9, videoView);
                            return;
                        } catch (Exception e3) {
                            InterfaceC2513z5 interfaceC2513z57 = this.W;
                            if (interfaceC2513z57 != null) {
                                String TAG5 = this.X;
                                Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
                                ((A5) interfaceC2513z57).b(TAG5, "SDK encountered unexpected error in handling the onVideoRequestedFullScreen event; " + e3.getMessage());
                            }
                            S5 s53 = S5.a;
                            C2191f2 event = new C2191f2(e3);
                            Intrinsics.checkNotNullParameter(event, "event");
                            S5.d.a(event);
                            return;
                        }
                    }
                    return;
                } catch (Exception e4) {
                    InterfaceC2513z5 interfaceC2513z58 = this.W;
                    if (interfaceC2513z58 != null) {
                        String str3 = this.X;
                        ((A5) interfaceC2513z58).b(str3, rf.a(e4, H6.a(str3, "TAG", "Encountered unexpected error in handling fullscreen action on video: ")));
                    }
                    AbstractC2228h7.a((byte) 2, this.Y, "SDK encountered unexpected error in expanding video to fullscreen");
                    S5 s54 = S5.a;
                    S5.d.a(AbstractC2465w5.a(e4, "event"));
                    return;
                }
            }
            if (b == 5) {
                try {
                    View videoContainerView4 = getVideoContainerView();
                    C2310m9 c2310m94 = videoContainerView4 instanceof C2310m9 ? (C2310m9) videoContainerView4 : null;
                    if (c2310m94 != null) {
                        Object tag2 = c2310m94.getVideoView().getTag();
                        C2148c9 c2148c92 = tag2 instanceof C2148c9 ? (C2148c9) tag2 : null;
                        if (c2148c92 != null) {
                            HashMap map = c2148c92.t;
                            Boolean bool = Boolean.TRUE;
                            map.put("shouldAutoPlay", bool);
                            C2164d8 c2164d8 = c2148c92.w;
                            if (c2164d8 != null) {
                                c2164d8.t.put("shouldAutoPlay", bool);
                            }
                        }
                        c2310m94.getVideoView().start();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    InterfaceC2513z5 interfaceC2513z59 = this.W;
                    if (interfaceC2513z59 != null) {
                        String str4 = this.X;
                        ((A5) interfaceC2513z59).b(str4, rf.a(e5, H6.a(str4, "TAG", "Encountered unexpected error in handling play action on video: ")));
                    }
                    AbstractC2228h7.a((byte) 2, this.Y, "SDK encountered unexpected error in playing video");
                    S5 s55 = S5.a;
                    S5.d.a(AbstractC2465w5.a(e5, "event"));
                    return;
                }
            }
            try {
                if (1 != this.a) {
                    P0 p02 = this.w;
                    if (p02 != null) {
                        p02.h();
                    }
                    r();
                    return;
                }
                super.c(asset);
                if (Intrinsics.areEqual(ShareConstants.VIDEO_URL, asset.c)) {
                    View videoContainerView5 = getVideoContainerView();
                    C2310m9 c2310m95 = videoContainerView5 instanceof C2310m9 ? (C2310m9) videoContainerView5 : null;
                    if (c2310m95 != null) {
                        c2310m95.getVideoView().c();
                        c2310m95.getVideoView().j();
                    }
                    r();
                    return;
                }
                InterfaceC2513z5 interfaceC2513z510 = this.W;
                if (interfaceC2513z510 != null) {
                    String TAG6 = this.X;
                    Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
                    ((A5) interfaceC2513z510).b(TAG6, "Action 2 not valid for asset of type: " + asset.c);
                }
            } catch (Exception e6) {
                InterfaceC2513z5 interfaceC2513z511 = this.W;
                if (interfaceC2513z511 != null) {
                    String str5 = this.X;
                    StringBuilder sbA2 = H6.a(str5, "TAG", "Action 2 not valid for asset of type: ");
                    sbA2.append(asset.c);
                    ((A5) interfaceC2513z511).b(str5, sbA2.toString());
                }
                S5 s56 = S5.a;
                S5.d.a(AbstractC2465w5.a(e6, "event"));
            }
        }
    }

    @Override // com.inmobi.media.T7
    public final ef i() {
        return this.b0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2114a9(Context context, byte b, C2357p8 dataModel, String impressionId, Set set, AdConfig adConfig, long j, boolean z, String creativeId, C2176e3 c2176e3, S6 s6, InterfaceC2513z5 interfaceC2513z5) {
        super(context, b, dataModel, impressionId, set, adConfig, j, z, creativeId, c2176e3, s6, interfaceC2513z5);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        Intrinsics.checkNotNullParameter(impressionId, "impressionId");
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        this.U = impressionId;
        this.V = creativeId;
        this.W = interfaceC2513z5;
        this.X = C2114a9.class.getSimpleName();
        this.Y = "InMobi";
        this.a0 = new Z8(this);
        this.b0 = new Y8(this);
    }

    public final void d(C2148c9 videoAsset) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        InterfaceC2513z5 interfaceC2513z5 = this.W;
        if (interfaceC2513z5 != null) {
            String str = this.X;
            StringBuilder sbA = H6.a(str, "TAG", "Firing Q4 beacons for completion at ");
            sbA.append(videoAsset.D);
            ((A5) interfaceC2513z5).c(str, sbA.toString());
        }
        videoAsset.t.put("didQ4Fire", Boolean.TRUE);
        videoAsset.a("complete", j(videoAsset), (L7) null, this.W);
        We we = this.p;
        if (we != null) {
            we.a((byte) 12);
        }
        InterfaceC2513z5 interfaceC2513z52 = this.W;
        if (interfaceC2513z52 != null) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).c(TAG, "onVideoQuartileEvent(Q4)");
        }
    }

    public final void e(C2148c9 videoAsset) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        if (this.t) {
            return;
        }
        videoAsset.t.put("lastMediaVolume", 0);
        videoAsset.a("mute", j(videoAsset), (L7) null, this.W);
        InterfaceC2513z5 interfaceC2513z5 = this.W;
        if (interfaceC2513z5 != null) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onVideoMuted");
        }
        We we = this.p;
        if (we != null) {
            we.a((byte) 13);
        }
    }

    public final void f(C2148c9 videoAsset) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        if (this.t) {
            return;
        }
        T8 t8A = T7.a(g());
        if (t8A != null) {
            t8A.b();
        }
        videoAsset.a("pause", j(videoAsset), (L7) null, this.W);
        InterfaceC2513z5 interfaceC2513z5 = this.W;
        if (interfaceC2513z5 != null) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onVideoPaused");
        }
        We we = this.p;
        if (we != null) {
            we.a((byte) 7);
        }
    }

    public final void g(C2148c9 videoAsset) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        if (this.t) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z5 = this.W;
        if (interfaceC2513z5 != null) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onVideoPlayed");
        }
        if (this.a == 0) {
            Object obj = videoAsset.t.get("currentMediaVolume");
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 0;
            Object obj2 = videoAsset.t.get("lastMediaVolume");
            Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            if (iIntValue > 0 && iIntValue2 == 0) {
                i(videoAsset);
            }
            Object obj3 = videoAsset.t.get("currentMediaVolume");
            Integer num3 = obj3 instanceof Integer ? (Integer) obj3 : null;
            int iIntValue3 = num3 != null ? num3.intValue() : 0;
            Object obj4 = videoAsset.t.get("lastMediaVolume");
            Integer num4 = obj4 instanceof Integer ? (Integer) obj4 : null;
            int iIntValue4 = num4 != null ? num4.intValue() : 0;
            if (iIntValue3 == 0 && iIntValue4 > 0) {
                e(videoAsset);
            }
        }
        Object obj5 = videoAsset.t.get("didStartPlaying");
        if (Intrinsics.areEqual(obj5 instanceof Boolean ? (Boolean) obj5 : null, Boolean.FALSE)) {
            videoAsset.t.put("didStartPlaying", Boolean.TRUE);
            Xe viewableAd = getViewableAd();
            if (viewableAd != null) {
                viewableAd.a((byte) 6);
            }
        }
    }

    @Override // com.inmobi.media.T7, com.inmobi.media.InterfaceC2475x
    public final String getCreativeId() {
        return this.V;
    }

    @Override // com.inmobi.media.T7, com.inmobi.media.InterfaceC2475x
    public final InterfaceC2459w getFullScreenEventsListener() {
        return this.a0;
    }

    @Override // com.inmobi.media.T7, com.inmobi.media.InterfaceC2475x
    public final String getImpressionId() {
        return this.U;
    }

    @Override // com.inmobi.media.T7, com.inmobi.media.InterfaceC2475x
    public final View getVideoContainerView() {
        WeakReference weakReference = this.Z;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public final void h(C2148c9 videoAsset) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        if (this.t) {
            return;
        }
        T8 t8A = T7.a(g());
        if (t8A != null) {
            t8A.c();
        }
        videoAsset.a("resume", j(videoAsset), (L7) null, this.W);
        InterfaceC2513z5 interfaceC2513z5 = this.W;
        if (interfaceC2513z5 != null) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onVideoResumed");
        }
        We we = this.p;
        if (we != null) {
            we.a((byte) 8);
        }
    }

    public final void i(C2148c9 videoAsset) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        if (this.t) {
            return;
        }
        videoAsset.t.put("lastMediaVolume", 15);
        videoAsset.a("unmute", j(videoAsset), (L7) null, this.W);
        InterfaceC2513z5 interfaceC2513z5 = this.W;
        if (interfaceC2513z5 != null) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onVideoUnMuted");
        }
        We we = this.p;
        if (we != null) {
            we.a((byte) 14);
        }
    }

    public final HashMap j(C2148c9 c2148c9) {
        String strB;
        C2294l9 videoView;
        C2229h8 c2229h8 = c2148c9.r;
        if (!Ll1.IL1Iii(c2229h8)) {
            c2229h8 = null;
        }
        HashMap map = new HashMap();
        WeakReference weakReference = this.Z;
        View view = weakReference != null ? (View) weakReference.get() : null;
        C2310m9 c2310m9 = view instanceof C2310m9 ? (C2310m9) view : null;
        if (c2310m9 != null && (videoView = c2310m9.getVideoView()) != null) {
        }
        map.put("[ERRORCODE]", "405");
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        int iNextInt = 0;
        while (iNextInt == 0) {
            iNextInt = (secureRandom.nextInt() & Integer.MAX_VALUE) % 10;
        }
        sb.append(iNextInt);
        for (int i = 1; i < 8; i++) {
            sb.append((secureRandom.nextInt() & Integer.MAX_VALUE) % 10);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        map.put("[CACHEBUSTING]", string);
        Ve veD = c2148c9.d();
        if (veD != null && (strB = ((Ue) veD).b()) != null) {
        }
        map.put("$TS", String.valueOf(System.currentTimeMillis()));
        Object obj = c2148c9.t.get("seekPosition");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 0;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = iIntValue;
        String str = String.format(locale, "%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j))), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j))), Long.valueOf(j - (timeUnit.toSeconds(j) * ((long) 1000)))}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        map.put("[CONTENTPLAYHEAD]", str);
        if (c2229h8 != null) {
        }
        Object map2 = this.b.t;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map.putAll(map2);
        return map;
    }

    @Override // com.inmobi.media.T7
    public final boolean k() {
        return this.a == 0 && f() != null;
    }

    @Override // com.inmobi.media.T7
    public final boolean n() {
        return !this.A;
    }

    public final void r() {
        C2176e3 c2176e3 = this.h;
        if (c2176e3 != null) {
            if (!c2176e3.g.get()) {
                c2176e3.d.h = 1;
                Intrinsics.checkNotNull(c2176e3.c);
            }
            this.h.b();
        }
        We we = this.p;
        if (we != null) {
            we.a((byte) 15);
        }
    }

    @Override // com.inmobi.media.T7, com.inmobi.media.InterfaceC2475x
    public final Xe getViewableAd() {
        C2114a9 c2114a9;
        C2215ga c2215ga;
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        boolean zBooleanValue2;
        VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia;
        Context contextJ = j();
        if (this.p == null && contextJ != null) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                String TAG = this.m;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "fireLoadedAndServedBeacons");
            }
            C2229h8 c2229h8 = this.b.e;
            if (c2229h8 != null) {
                HashMap mapA = a(c2229h8);
                a((byte) 1, mapA);
                a((byte) 2, mapA);
            }
            this.p = new N5(this, new C2154cf(this, this.W), this.W);
            Set<C2379qe> set = this.d;
            if (set != null) {
                for (C2379qe c2379qe : set) {
                    try {
                        if (c2379qe.a == 3) {
                            Object obj = c2379qe.b.get("omidAdSession");
                            Integer num = null;
                            if (obj instanceof C2215ga) {
                                c2215ga = (C2215ga) obj;
                            } else {
                                c2215ga = null;
                            }
                            Object obj2 = c2379qe.b.get("videoAutoPlay");
                            if (obj2 instanceof Boolean) {
                                bool = (Boolean) obj2;
                            } else {
                                bool = null;
                            }
                            int iIntValue = 0;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            Object obj3 = c2379qe.b.get("videoSkippable");
                            if (obj3 instanceof Boolean) {
                                bool2 = (Boolean) obj3;
                            } else {
                                bool2 = null;
                            }
                            if (bool2 != null) {
                                zBooleanValue2 = bool2.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            Object obj4 = c2379qe.b.get("videoSkipOffset");
                            if (obj4 instanceof Integer) {
                                num = (Integer) obj4;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            if (zBooleanValue2) {
                                vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForSkippableMedia(iIntValue, zBooleanValue, Position.STANDALONE);
                            } else {
                                vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(zBooleanValue, Position.STANDALONE);
                            }
                            VastProperties vastProperties = vastPropertiesCreateVastPropertiesForNonSkippableMedia;
                            C2215ga c2215ga2 = c2215ga;
                            We we = this.p;
                            if (c2215ga2 != null && we != null) {
                                Intrinsics.checkNotNull(vastProperties);
                                c2114a9 = this;
                                try {
                                    c2114a9.p = new C2311ma(contextJ, we, c2114a9, c2215ga2, vastProperties, this.W);
                                } catch (Exception e) {
                                    e = e;
                                    InterfaceC2513z5 interfaceC2513z52 = c2114a9.W;
                                    if (interfaceC2513z52 != null) {
                                        String str = c2114a9.X;
                                        ((A5) interfaceC2513z52).b(str, rf.a(e, H6.a(str, "TAG", "Exception occurred while creating the video viewable ad : ")));
                                    }
                                    S5 s5 = S5.a;
                                    S5.d.a(AbstractC2465w5.a(e, "event"));
                                }
                            } else {
                                InterfaceC2513z5 interfaceC2513z53 = this.W;
                                if (interfaceC2513z53 != null) {
                                    String TAG2 = this.X;
                                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                                    ((A5) interfaceC2513z53).b(TAG2, "Did not find a OMID video ad session; the OMID decorator will not be applied.");
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        c2114a9 = this;
                    }
                }
            }
        }
        return this.p;
    }

    @Override // com.inmobi.media.T7
    public final void l() {
        C2310m9 c2310m9;
        super.l();
        View videoContainerView = getVideoContainerView();
        if (videoContainerView instanceof C2310m9) {
            c2310m9 = (C2310m9) videoContainerView;
        } else {
            c2310m9 = null;
        }
        if (c2310m9 != null) {
            C2294l9 videoView = c2310m9.getVideoView();
            if (this.a == 0 && !k() && videoView.getVideoVolume() > 0) {
                videoView.setLastVolume(-2);
                a(true);
            }
            videoView.pause();
        }
    }

    public static final void a(C2148c9 c2148c9, boolean z, C2114a9 this$0, C2294l9 c2294l9) {
        int videoVolume;
        int lastVolume;
        int videoVolume2;
        int lastVolume2;
        int videoVolume3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        c2148c9.t.put(TJAdUnitConstants.String.VISIBLE, Boolean.valueOf(z));
        if (z && !this$0.u) {
            c2148c9.t.put("lastVisibleTimestamp", Long.valueOf(SystemClock.uptimeMillis()));
            if (c2294l9.getPauseScheduled() && c2294l9.getMediaPlayer() != null) {
                if (c2148c9.c()) {
                    c2294l9.k();
                } else {
                    c2294l9.c();
                }
            }
            Handler handler = c2294l9.s;
            if (handler != null) {
                handler.removeMessages(0);
            }
            c2294l9.t = false;
            Intrinsics.checkNotNull(c2294l9);
            if (this$0.a == 0 && !this$0.k() && (videoVolume3 = c2294l9.getVideoVolume()) != c2294l9.getLastVolume() && c2294l9.isPlaying()) {
                this$0.a(videoVolume3 <= 0);
                c2294l9.setLastVolume(videoVolume3);
            }
            if (this$0.a == 0 && !this$0.k() && !c2148c9.B && !c2294l9.isPlaying() && c2294l9.getState() == 5 && (videoVolume2 = c2294l9.getVideoVolume()) != (lastVolume2 = c2294l9.getLastVolume()) && lastVolume2 > 0) {
                this$0.a(true);
                c2294l9.setLastVolume(videoVolume2);
            }
            if (1 == c2294l9.getState()) {
                G8 mediaPlayer = c2294l9.getMediaPlayer();
                if (mediaPlayer == null) {
                    return;
                }
                mediaPlayer.b = 3;
                return;
            }
            if (2 == c2294l9.getState() || 4 == c2294l9.getState() || (5 == c2294l9.getState() && c2148c9.B)) {
                c2294l9.start();
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(c2294l9);
        if (this$0.a == 0 && !this$0.k() && !this$0.u && (videoVolume = c2294l9.getVideoVolume()) != (lastVolume = c2294l9.getLastVolume()) && lastVolume > 0) {
            this$0.a(true);
            c2294l9.setLastVolume(videoVolume);
        }
        c2294l9.a(c2148c9.E);
    }

    public final void b(C2148c9 videoAsset, C2294l9 videoView) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        InterfaceC2513z5 interfaceC2513z5 = this.W;
        if (interfaceC2513z5 != null) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onVideoViewCreated");
        }
        videoView.setIsLockScreen(this.D);
        ViewParent parent = videoView.getParent();
        C2310m9 c2310m9 = parent instanceof C2310m9 ? (C2310m9) parent : null;
        if (c2310m9 != null) {
            this.Z = new WeakReference(c2310m9);
            C2182e9 mediaController = c2310m9.getVideoView().getMediaController();
            if (mediaController != null) {
                mediaController.setVideoAd(this);
            }
        }
    }

    @Override // com.inmobi.media.T7, com.inmobi.media.InterfaceC2475x
    public final void b() {
        C2294l9 videoView;
        if (this.t) {
            return;
        }
        View videoContainerView = getVideoContainerView();
        C2310m9 c2310m9 = videoContainerView instanceof C2310m9 ? (C2310m9) videoContainerView : null;
        if (c2310m9 != null && (videoView = c2310m9.getVideoView()) != null) {
            videoView.g();
        }
        super.b();
    }

    public final void a(boolean z) {
        P0 p0;
        if (this.a != 0 || k() || (p0 = this.w) == null) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z5 = p0.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).a(strE, "onAudioStateChanged");
        }
        if (p0.a.Z()) {
            return;
        }
        F0 f0 = (F0) p0.b.get();
        if (f0 != null) {
            f0.a(z);
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = p0.a.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).b("InMobi", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void b(C2148c9 videoAsset) {
        HashMap map;
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        if (this.t) {
            return;
        }
        Object obj = videoAsset.t.get("didRequestFullScreen");
        if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
            HashMap map2 = videoAsset.t;
            Boolean bool = Boolean.FALSE;
            map2.put("didRequestFullScreen", bool);
            C2164d8 c2164d8 = videoAsset.w;
            if (c2164d8 != null && (map = c2164d8.t) != null) {
                map.put("didRequestFullScreen", bool);
            }
            a();
            videoAsset.t.put("isFullScreen", bool);
        }
    }

    public final void a(C2148c9 videoAsset, int i) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        if (this.t) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z5 = this.W;
        if (interfaceC2513z5 != null) {
            String str = this.X;
            ((A5) interfaceC2513z5).a(str, X8.a(str, "TAG", "Moat onVideoError + ", i));
        }
        videoAsset.a("error", j(videoAsset), (L7) null, this.W);
        InterfaceC2513z5 interfaceC2513z52 = this.W;
        if (interfaceC2513z52 != null) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).c(TAG, "onVideoError");
        }
        We we = this.p;
        if (we != null) {
            we.a((byte) 17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.inmobi.media.C2148c9 r7, com.inmobi.media.C2294l9 r8) {
        /*
            r6 = this;
            boolean r0 = r6.t
            if (r0 != 0) goto Lc0
            java.lang.ref.WeakReference r0 = r6.x
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto Le
            goto Lc0
        Le:
            java.util.HashMap r0 = r7.t
            java.lang.String r1 = "didRequestFullScreen"
            java.lang.Object r0 = r0.get(r1)
            boolean r2 = r0 instanceof java.lang.Boolean
            if (r2 == 0) goto L1d
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L1e
        L1d:
            r0 = 0
        L1e:
            r2 = 0
            if (r0 == 0) goto L26
            boolean r0 = r0.booleanValue()
            goto L27
        L26:
            r0 = r2
        L27:
            if (r0 != 0) goto Lc0
            java.util.HashMap r0 = r7.t
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r0.put(r1, r3)
            int r1 = r8.getCurrentPosition()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = "seekPosition"
            r0.put(r4, r1)
            int r1 = r8.getVolume()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r5 = "lastMediaVolume"
            r0.put(r5, r1)
            com.inmobi.media.G8 r0 = r8.getMediaPlayer()
            if (r0 == 0) goto L58
            boolean r0 = r0.isPlaying()
            r1 = 1
            if (r0 != r1) goto L58
            goto L59
        L58:
            r1 = r2
        L59:
            if (r1 == 0) goto L6b
            com.inmobi.media.G8 r0 = r8.getMediaPlayer()
            if (r0 == 0) goto L64
            com.safedk.android.internal.partials.InMobiVideoBridge.MediaPlayerPause(r0)
        L64:
            com.inmobi.media.f8 r0 = r8.getAudioFocusManager$media_release()
            r0.a()
        L6b:
            com.inmobi.media.G8 r0 = r8.getMediaPlayer()
            if (r0 != 0) goto L72
            goto L75
        L72:
            r1 = 4
            r0.a = r1
        L75:
            java.util.HashMap r0 = r7.t
            java.lang.String r1 = "isFullScreen"
            r0.put(r1, r3)
            java.util.HashMap r7 = r7.t
            com.inmobi.media.G8 r8 = r8.getMediaPlayer()
            if (r8 == 0) goto L88
            int r2 = r8.getCurrentPosition()
        L88:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            r7.put(r4, r8)
            com.inmobi.media.z5 r7 = r6.j
            if (r7 == 0) goto La1
            java.lang.String r8 = r6.m
            java.lang.String r0 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            com.inmobi.media.A5 r7 = (com.inmobi.media.A5) r7
            java.lang.String r0 = "launchFullscreen"
            r7.c(r8, r0)
        La1:
            com.inmobi.media.T7 r7 = com.inmobi.media.T7.c(r6)
            if (r7 != 0) goto La8
            goto Lc0
        La8:
            com.inmobi.media.P0 r8 = r7.w
            if (r8 == 0) goto Laf
            r8.e()
        Laf:
            com.inmobi.media.A r8 = r6.M
            int r0 = r6.hashCode()
            com.inmobi.media.M7 r1 = new com.inmobi.media.M7
            r1.<init>(r6, r7)
            r8.getClass()
            com.inmobi.media.A.a(r0, r1)
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2114a9.a(com.inmobi.media.c9, com.inmobi.media.l9):void");
    }

    public final void c(C2148c9 videoAsset) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        InterfaceC2513z5 interfaceC2513z5 = this.W;
        if (interfaceC2513z5 != null) {
            String TAG = this.X;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "Video completed; rewards, if any, will be unlocked and end-card displayed");
        }
        Object obj = videoAsset.t.get("didSignalVideoCompleted");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        C2176e3 c2176e3 = this.h;
        if (c2176e3 != null) {
            if (!c2176e3.g.get()) {
                c2176e3.d.i = 1;
                Intrinsics.checkNotNull(c2176e3.c);
            }
            this.h.b();
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            InterfaceC2513z5 interfaceC2513z52 = this.W;
            if (interfaceC2513z52 != null) {
                String TAG2 = this.X;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).c(TAG2, "Ignoring callback onAdRewardsUnlocked(), as it is only fired after first time video is played.");
            }
        } else {
            q();
            P0 p0 = this.w;
            if (p0 != null) {
                InterfaceC2513z5 interfaceC2513z53 = p0.a.j;
                if (interfaceC2513z53 != null) {
                    String strE = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                    ((A5) interfaceC2513z53).a(strE, "onMediaPlaybackComplete");
                }
                if (!p0.a.Z()) {
                    F0 f0 = (F0) p0.b.get();
                    if (f0 != null) {
                        f0.f();
                    } else {
                        InterfaceC2513z5 interfaceC2513z54 = p0.a.j;
                        if (interfaceC2513z54 != null) {
                            ((A5) interfaceC2513z54).b("InMobi", "Listener was garbage collected.Unable to give callback");
                        }
                    }
                }
            }
        }
        if (1 == this.a) {
            b((C2164d8) videoAsset);
        }
    }
}
