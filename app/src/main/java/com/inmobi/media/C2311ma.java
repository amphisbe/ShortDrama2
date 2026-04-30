package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.Ll1;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2311ma extends We {
    public final We e;
    public C2215ga f;
    public final VastProperties g;
    public final InterfaceC2513z5 h;
    public final String i;
    public final float j;
    public final WeakReference k;
    public WeakReference l;

    @Override // com.inmobi.media.Xe
    public final View a(View view, ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.e.a(view, parent, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2311ma(Context context, We mViewableAd, C2114a9 adContainer, C2215ga c2215ga, VastProperties mVastProperties, InterfaceC2513z5 interfaceC2513z5) {
        super(adContainer);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mViewableAd, "mViewableAd");
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        Intrinsics.checkNotNullParameter(mVastProperties, "mVastProperties");
        this.e = mViewableAd;
        this.f = c2215ga;
        this.g = mVastProperties;
        this.h = interfaceC2513z5;
        this.i = C2311ma.class.getSimpleName();
        this.j = 1.0f;
        this.k = new WeakReference(context);
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
        C2215ga c2215ga = this.f;
        if (c2215ga != null) {
            c2215ga.a(childView, obstructionCode);
        }
    }

    @Override // com.inmobi.media.Xe
    public final View b() {
        return this.e.b();
    }

    @Override // com.inmobi.media.Xe
    public final C2484x8 c() {
        return this.e.c();
    }

    @Override // com.inmobi.media.Xe
    public final View d() {
        return this.e.d();
    }

    @Override // com.inmobi.media.Xe
    public final void e() {
        try {
            try {
                InterfaceC2475x interfaceC2475x = this.a;
                if ((interfaceC2475x instanceof C2114a9) && !((C2114a9) interfaceC2475x).k()) {
                    C2215ga c2215ga = this.f;
                    if (c2215ga != null && C2215ga.a(c2215ga.e, (byte) 2)) {
                        AdSession adSession = c2215ga.f;
                        if (adSession != null) {
                            adSession.finish();
                        }
                        c2215ga.f = null;
                        c2215ga.e = (byte) 3;
                    }
                    InterfaceC2513z5 interfaceC2513z5 = this.h;
                    if (interfaceC2513z5 != null) {
                        String TAG = this.i;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        StringBuilder sb = new StringBuilder("Unregistered VideoView to OMID AdSession : ");
                        C2215ga c2215ga2 = this.f;
                        sb.append(c2215ga2 != null ? c2215ga2.hashCode() : 0);
                        ((A5) interfaceC2513z5).a(TAG, sb.toString());
                    }
                }
                this.e.e();
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z52 = this.h;
                if (interfaceC2513z52 != null) {
                    String TAG2 = this.i;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z52).b(TAG2, "Exception in stopTrackingForImpression with message : " + e.getMessage());
                }
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
                this.e.e();
            }
        } catch (Throwable th) {
            this.e.e();
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        C2215ga c2215ga = this.f;
        if (c2215ga != null) {
            Intrinsics.checkNotNullParameter(childView, "childView");
            byte b = c2215ga.e;
            if (b > 0) {
                AdSession adSession = c2215ga.f;
                if (adSession != null) {
                    adSession.removeFriendlyObstruction(childView);
                    return;
                }
                return;
            }
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(new Exception("Omid AdSession State Error currentState :: " + ((int) b) + ", expectedState :: 1"));
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(Map map) {
        try {
            try {
                InterfaceC2513z5 interfaceC2513z5 = this.h;
                if (interfaceC2513z5 != null) {
                    String TAG = this.i;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).c(TAG, "startTrackingForImpression");
                }
                if (this.d.getViewability().getOmidConfig().isOmidEnabled()) {
                    AbstractC2327na.a.getClass();
                    if (Omid.isActive()) {
                        InterfaceC2513z5 interfaceC2513z52 = this.h;
                        if (interfaceC2513z52 != null) {
                            String TAG2 = this.i;
                            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                            ((A5) interfaceC2513z52).a(TAG2, "OMID enabled and OM SDK initialised");
                        }
                        InterfaceC2475x interfaceC2475x = this.a;
                        if (interfaceC2475x instanceof C2114a9) {
                            View videoContainerView = ((C2114a9) interfaceC2475x).getVideoContainerView();
                            C2310m9 c2310m9 = videoContainerView instanceof C2310m9 ? (C2310m9) videoContainerView : null;
                            if (Ll1.IL1Iii(c2310m9)) {
                                C2182e9 mediaController = c2310m9.getVideoView().getMediaController();
                                this.l = new WeakReference(c2310m9);
                                InterfaceC2513z5 interfaceC2513z53 = this.h;
                                if (interfaceC2513z53 != null) {
                                    String TAG3 = this.i;
                                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                                    ((A5) interfaceC2513z53).a(TAG3, "creating new OM SDK ad session");
                                }
                                C2215ga c2215ga = this.f;
                                if (c2215ga != null) {
                                    c2215ga.a(c2310m9, mediaController != null ? mediaController.getFriendlyViews() : null, this.e.b());
                                }
                                InterfaceC2513z5 interfaceC2513z54 = this.h;
                                if (interfaceC2513z54 != null) {
                                    String TAG4 = this.i;
                                    Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                                    StringBuilder sb = new StringBuilder("Registered ad view with OMID Video AdSession ");
                                    C2215ga c2215ga2 = this.f;
                                    sb.append(c2215ga2 != null ? c2215ga2.hashCode() : 0);
                                    ((A5) interfaceC2513z54).a(TAG4, sb.toString());
                                }
                            }
                        }
                    }
                }
                this.e.a(map);
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z55 = this.h;
                if (interfaceC2513z55 != null) {
                    String TAG5 = this.i;
                    Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
                    ((A5) interfaceC2513z55).b(TAG5, "Exception in startTrackingForImpression with message : " + e.getMessage());
                }
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
                this.e.a(map);
            }
        } catch (Throwable th) {
            this.e.a(map);
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(byte b) {
        try {
            try {
                InterfaceC2513z5 interfaceC2513z5 = this.h;
                if (interfaceC2513z5 != null) {
                    String TAG = this.i;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).a(TAG, "onAdView - event - " + ((int) b));
                }
                float fA = this.j;
                int duration = 0;
                if (b == 13) {
                    fA = 0.0f;
                } else if (b != 14) {
                    if (b == 6) {
                        InterfaceC2475x interfaceC2475x = this.a;
                        if (interfaceC2475x instanceof C2114a9) {
                            View videoContainerView = ((C2114a9) interfaceC2475x).getVideoContainerView();
                            C2310m9 c2310m9 = videoContainerView instanceof C2310m9 ? (C2310m9) videoContainerView : null;
                            if (c2310m9 != null) {
                                duration = c2310m9.getVideoView().getDuration();
                                Object tag = c2310m9.getVideoView().getTag();
                                fA = a(tag instanceof C2148c9 ? (C2148c9) tag : null);
                            }
                        }
                    } else if (b == 5) {
                        InterfaceC2475x interfaceC2475x2 = this.a;
                        if ((interfaceC2475x2 instanceof C2114a9) && ((C2114a9) interfaceC2475x2).k()) {
                            this.e.a(b);
                            return;
                        }
                    }
                }
                C2215ga c2215ga = this.f;
                if (c2215ga != null) {
                    c2215ga.a(b, duration, fA, this.g);
                }
                this.e.a(b);
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z52 = this.h;
                if (interfaceC2513z52 != null) {
                    String TAG2 = this.i;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z52).b(TAG2, "Exception in onAdEvent with message : " + e.getMessage());
                }
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
                this.e.a(b);
            }
        } catch (Throwable th) {
            this.e.a(b);
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(Context context, byte b) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            String str = this.i;
            ((A5) interfaceC2513z5).c(str, X8.a(str, "TAG", "onActivityStateChanged - state - ", b));
        }
        this.e.a(context, b);
    }

    @Override // com.inmobi.media.Xe
    public final void a() {
        super.a();
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            String TAG = this.i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "destroy");
        }
        try {
            try {
                this.k.clear();
                WeakReference weakReference = this.l;
                if (weakReference != null) {
                    weakReference.clear();
                }
                this.f = null;
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z52 = this.h;
                if (interfaceC2513z52 != null) {
                    String TAG2 = this.i;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z52).b(TAG2, "Exception in destroy with message : " + e.getMessage());
                }
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
            }
            this.e.a();
        } catch (Throwable th) {
            this.e.a();
            throw th;
        }
    }

    public final float a(C2148c9 c2148c9) {
        if (c2148c9 == null) {
            return 0.0f;
        }
        Object obj = c2148c9.t.get("currentMediaVolume");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        Object obj2 = c2148c9.t.get("lastMediaVolume");
        Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num == null || num2 == null || num.intValue() <= 0 || num2.intValue() != 0) {
            return 0.0f;
        }
        return this.j;
    }
}
