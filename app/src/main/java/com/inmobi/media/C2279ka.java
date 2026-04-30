package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2279ka extends We {
    public static final /* synthetic */ int h = 0;
    public final Xe e;
    public C2215ga f;
    public final InterfaceC2513z5 g;

    @Override // com.inmobi.media.Xe
    public final View a(View view, ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.e.a(view, parent, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279ka(InterfaceC2475x adContainer, Xe mViewableAd, C2215ga c2215ga, InterfaceC2513z5 interfaceC2513z5) {
        super(adContainer);
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        Intrinsics.checkNotNullParameter(mViewableAd, "mViewableAd");
        this.e = mViewableAd;
        this.f = c2215ga;
        this.g = interfaceC2513z5;
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("ka", "TAG");
            ((A5) interfaceC2513z5).a("ka", "addFriendlyView with obstruction code: " + obstructionCode);
        }
        C2215ga c2215ga = this.f;
        if (c2215ga != null) {
            c2215ga.a(childView, obstructionCode);
        }
        this.e.a(childView, obstructionCode);
    }

    @Override // com.inmobi.media.Xe
    public final View b() {
        return this.e.b();
    }

    @Override // com.inmobi.media.Xe
    public final View d() {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("ka", "TAG");
            ((A5) interfaceC2513z5).c("ka", "inflateView called");
        }
        return this.e.d();
    }

    @Override // com.inmobi.media.Xe
    public final void e() {
        try {
            try {
                InterfaceC2513z5 interfaceC2513z5 = this.g;
                if (interfaceC2513z5 != null) {
                    Intrinsics.checkNotNullExpressionValue("ka", "TAG");
                    ((A5) interfaceC2513z5).a("ka", "stopTrackingForImpression");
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
                    Intrinsics.checkNotNullExpressionValue("ka", "TAG");
                    ((A5) interfaceC2513z52).b("ka", "Exception in stopTrackingForImpression with message : " + e.getMessage());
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
        C2215ga c2215ga = this.f;
        if (c2215ga != null) {
            Intrinsics.checkNotNullParameter(childView, "childView");
            byte b = c2215ga.e;
            if (b > 0) {
                AdSession adSession = c2215ga.f;
                if (adSession != null) {
                    adSession.removeFriendlyObstruction(childView);
                }
            } else {
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(new Exception("Omid AdSession State Error currentState :: " + ((int) b) + ", expectedState :: 1"));
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
            }
        }
        this.e.a(childView);
    }

    @Override // com.inmobi.media.Xe
    public final void a(Map map) {
        View view;
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("ka", "TAG");
            ((A5) interfaceC2513z5).a("ka", "startTrackingForImpression");
        }
        try {
            try {
                if (this.d.getViewability().getOmidConfig().isOmidEnabled()) {
                    AbstractC2327na.a.getClass();
                    if (Omid.isActive()) {
                        InterfaceC2475x interfaceC2475x = this.a;
                        if (interfaceC2475x instanceof T7) {
                            T7 t7 = (T7) interfaceC2475x;
                            view = t7.H;
                            if (view == null) {
                                view = t7.I;
                            }
                        } else {
                            View viewB = this.e.b();
                            view = viewB instanceof WebView ? (WebView) viewB : null;
                        }
                        if (view != null) {
                            InterfaceC2513z5 interfaceC2513z52 = this.g;
                            if (interfaceC2513z52 != null) {
                                Intrinsics.checkNotNullExpressionValue("ka", "TAG");
                                ((A5) interfaceC2513z52).a("ka", "creating OMSDK session");
                            }
                            C2215ga c2215ga = this.f;
                            if (c2215ga != null) {
                                c2215ga.a(view, map, (View) null);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z53 = this.g;
                if (interfaceC2513z53 != null) {
                    Intrinsics.checkNotNullExpressionValue("ka", "TAG");
                    ((A5) interfaceC2513z53).b("ka", "Exception in startTrackingForImpression with message : " + e.getMessage());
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
        this.e.a(b);
    }

    @Override // com.inmobi.media.Xe
    public final void a(Context context, byte b) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e.a(context, b);
    }

    @Override // com.inmobi.media.Xe
    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("ka", "TAG");
            ((A5) interfaceC2513z5).c("ka", "destroy");
        }
        super.a();
        try {
            this.f = null;
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this.g;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("ka", "TAG");
                ((A5) interfaceC2513z52).a("ka", "Exception in destroy with message", e);
            }
        } finally {
            this.e.a();
        }
    }
}
