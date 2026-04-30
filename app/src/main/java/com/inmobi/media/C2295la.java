package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2295la extends We {
    public final We e;
    public C2215ga f;
    public final InterfaceC2513z5 g;
    public final String h;

    @Override // com.inmobi.media.Xe
    public final View a(View view, ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.e.a(view, parent, z);
    }

    @Override // com.inmobi.media.Xe
    public final View b() {
        return this.e.b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2295la(T7 adContainer, We mViewableAd, C2215ga c2215ga, InterfaceC2513z5 interfaceC2513z5) {
        super(adContainer);
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        Intrinsics.checkNotNullParameter(mViewableAd, "mViewableAd");
        this.e = mViewableAd;
        this.f = c2215ga;
        this.g = interfaceC2513z5;
        this.h = C2295la.class.getSimpleName();
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
        this.e.a(childView, obstructionCode);
    }

    public final void b(Map map) {
        View viewG;
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "registerView");
        }
        InterfaceC2475x interfaceC2475x = this.a;
        if (!(interfaceC2475x instanceof T7) || (viewG = ((T7) interfaceC2475x).g()) == null) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.g;
        if (interfaceC2513z52 != null) {
            String TAG2 = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "creating AD session");
        }
        C2215ga c2215ga = this.f;
        if (c2215ga != null) {
            c2215ga.a(viewG, map, this.e.b());
        }
    }

    @Override // com.inmobi.media.Xe
    public final View d() {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "inflateView");
        }
        return this.e.d();
    }

    @Override // com.inmobi.media.Xe
    public final void e() {
        try {
            try {
                InterfaceC2513z5 interfaceC2513z5 = this.g;
                if (interfaceC2513z5 != null) {
                    String TAG = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).c(TAG, "stopTrackingForImpression");
                }
                C2215ga c2215ga = this.f;
                if (c2215ga != null && C2215ga.a(c2215ga.e, (byte) 2)) {
                    AdSession adSession = c2215ga.f;
                    if (adSession != null) {
                        adSession.finish();
                    }
                    c2215ga.f = null;
                    c2215ga.e = (byte) 3;
                }
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z52 = this.g;
                if (interfaceC2513z52 != null) {
                    String TAG2 = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z52).b(TAG2, "Exception in stopTrackingForImpression with message : " + e.getMessage());
                }
            }
            this.e.e();
        } catch (Throwable th) {
            this.e.e();
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        this.e.a(childView);
    }

    @Override // com.inmobi.media.Xe
    public final void a(Map map) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "startTrackingForImpression");
        }
        try {
            try {
                if (this.d.getViewability().getOmidConfig().isOmidEnabled()) {
                    AbstractC2327na.a.getClass();
                    if (Omid.isActive()) {
                        InterfaceC2513z5 interfaceC2513z52 = this.g;
                        if (interfaceC2513z52 != null) {
                            String TAG2 = this.h;
                            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                            ((A5) interfaceC2513z52).a(TAG2, "OMID enabled and initialised");
                        }
                        b(map);
                        a((byte) 19);
                    }
                }
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z53 = this.g;
                if (interfaceC2513z53 != null) {
                    String TAG3 = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    ((A5) interfaceC2513z53).b(TAG3, "Exception in startTrackingForImpression with message : " + e.getMessage());
                }
            }
            this.e.a(map);
        } catch (Throwable th) {
            this.e.a(map);
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(byte b) {
        C2491y c2491y;
        AdEvents adEvents;
        AdEvents adEvents2;
        try {
            try {
                InterfaceC2513z5 interfaceC2513z5 = this.g;
                if (interfaceC2513z5 != null) {
                    String TAG = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).c(TAG, "onAdEvent - event - " + ((int) b));
                }
                C2215ga c2215ga = this.f;
                if (c2215ga != null && C2215ga.a(c2215ga.e, (byte) 2)) {
                    byte b2 = b;
                    if (b2 == 0) {
                        C2491y c2491y2 = c2215ga.g;
                        if (c2491y2 != null && (adEvents2 = c2491y2.a) != null) {
                            adEvents2.impressionOccurred();
                        }
                    } else if (b2 == 19 && (c2491y = c2215ga.g) != null && (adEvents = c2491y.a) != null) {
                        adEvents.loaded();
                    }
                }
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z52 = this.g;
                if (interfaceC2513z52 != null) {
                    String TAG2 = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z52).b(TAG2, "Exception in onAdEvent with message : " + e.getMessage());
                }
            }
            this.e.a(b);
        } catch (Throwable th) {
            this.e.a(b);
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(Context context, byte b) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e.a(context, b);
    }

    @Override // com.inmobi.media.Xe
    public final void a() {
        super.a();
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "destroy");
        }
        try {
            this.f = null;
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this.g;
            if (interfaceC2513z52 != null) {
                String TAG2 = this.h;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).b(TAG2, "Exception in destroy with message : " + e.getMessage());
            }
        } finally {
            this.e.a();
        }
    }
}
