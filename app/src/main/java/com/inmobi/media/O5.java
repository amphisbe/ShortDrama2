package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class O5 extends Xe {
    public final C2297lc e;
    public final S4 f;
    public final InterfaceC2513z5 g;
    public final String h;

    @Override // com.inmobi.media.Xe
    public final void a(byte b) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O5(C2297lc container, C2297lc renderView, S4 htmlAdTracker, InterfaceC2513z5 interfaceC2513z5) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(htmlAdTracker, "htmlAdTracker");
        this.e = renderView;
        this.f = htmlAdTracker;
        this.g = interfaceC2513z5;
        this.h = O5.class.getSimpleName();
    }

    @Override // com.inmobi.media.Xe
    public final View a(View view, ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return d();
    }

    @Override // com.inmobi.media.Xe
    public final View d() {
        this.c = new WeakReference(this.e);
        return this.e;
    }

    @Override // com.inmobi.media.Xe
    public final void e() {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "stopTrackingForImpression");
        }
        InterfaceC2513z5 interfaceC2513z52 = this.g;
        if (interfaceC2513z52 != null) {
            String TAG2 = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "stopTrackingForVisibility");
        }
        S4 s4 = this.f;
        View viewB = b();
        if (viewB == null) {
            return;
        }
        s4.b(viewB);
    }

    @Override // com.inmobi.media.Xe
    public final void a(Map map) {
        View viewB;
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String str = this.h;
            StringBuilder sbA = H6.a(str, "TAG", "startTrackingForImpression with ");
            sbA.append(map != null ? Integer.valueOf(map.size()) : null);
            sbA.append(" friendly views");
            ((A5) interfaceC2513z5).a(str, sbA.toString());
        }
        this.e.setFriendlyViews(map);
        InterfaceC2513z5 interfaceC2513z52 = this.g;
        if (interfaceC2513z52 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).a(TAG, "startTrackingVisibility");
        }
        InterfaceC2475x interfaceC2475x = this.a;
        C2297lc c2297lc = interfaceC2475x instanceof C2297lc ? (C2297lc) interfaceC2475x : null;
        if (c2297lc == null) {
            return;
        }
        S4 s4 = this.f;
        View viewB2 = b();
        if (viewB2 == null || (viewB = b()) == null) {
            return;
        }
        s4.a(viewB2, viewB, c2297lc.getVISIBILITY_CHANGE_LISTENER(), this.d.getViewability(), true);
    }

    @Override // com.inmobi.media.Xe
    public final void a(View view, FriendlyObstructionPurpose obstructionCode) {
        Intrinsics.checkNotNullParameter(view, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "addFriendlyView - childView: " + view + ", obstructionCode: " + obstructionCode);
        }
        Map<View, FriendlyObstructionPurpose> friendlyViews = this.e.getFriendlyViews();
        if (friendlyViews != null) {
            friendlyViews.put(view, obstructionCode);
        }
        I exposureTracker = this.e.getExposureTracker();
        if (exposureTracker != null) {
            Intrinsics.checkNotNullParameter(view, "view");
            InterfaceC2513z5 interfaceC2513z52 = exposureTracker.e;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).c("AdExposureTracker", "Adding friendly view: " + view);
            }
            Set set = exposureTracker.b;
            if (set != null) {
                set.add(view);
            }
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "childView");
        Map<View, FriendlyObstructionPurpose> friendlyViews = this.e.getFriendlyViews();
        if (friendlyViews != null) {
            friendlyViews.remove(view);
        }
        I exposureTracker = this.e.getExposureTracker();
        if (exposureTracker != null) {
            Intrinsics.checkNotNullParameter(view, "view");
            InterfaceC2513z5 interfaceC2513z5 = exposureTracker.e;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).c("AdExposureTracker", "Removing friendly view: " + view);
            }
            Set set = exposureTracker.b;
            if (set != null) {
                set.remove(view);
            }
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(Context context, byte b) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String str = this.h;
            ((A5) interfaceC2513z5).a(str, X8.a(str, "TAG", "onActivityStateChanged - state - ", b));
        }
        try {
            if (b == 0) {
                S4 s4 = this.f;
                InterfaceC2513z5 interfaceC2513z52 = s4.f;
                if (interfaceC2513z52 != null) {
                    ((A5) interfaceC2513z52).c("HtmlAdTracker", "onActivityStarted");
                }
                C2210g5 c2210g5 = s4.g;
                if (c2210g5 != null) {
                    String TAG = c2210g5.d;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    for (Map.Entry entry : c2210g5.a.entrySet()) {
                        View view = (View) entry.getKey();
                        C2178e5 c2178e5 = (C2178e5) entry.getValue();
                        c2210g5.c.a(view, c2178e5.a, c2178e5.b);
                    }
                    if (!c2210g5.e.hasMessages(0)) {
                        c2210g5.e.postDelayed(c2210g5.f, c2210g5.g);
                    }
                    c2210g5.c.f();
                }
                X4 x4 = s4.h;
                if (x4 != null) {
                    x4.f();
                    return;
                }
                return;
            }
            if (b == 1) {
                S4 s42 = this.f;
                InterfaceC2513z5 interfaceC2513z53 = s42.f;
                if (interfaceC2513z53 != null) {
                    ((A5) interfaceC2513z53).c("HtmlAdTracker", "onActivityStopped");
                }
                C2210g5 c2210g52 = s42.g;
                if (c2210g52 != null) {
                    String TAG2 = c2210g52.d;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    c2210g52.c.a();
                    c2210g52.e.removeCallbacksAndMessages(null);
                    c2210g52.b.clear();
                }
                X4 x42 = s42.h;
                if (x42 != null) {
                    x42.e();
                    return;
                }
                return;
            }
            if (b == 2) {
                S4 s43 = this.f;
                InterfaceC2513z5 interfaceC2513z54 = s43.f;
                if (interfaceC2513z54 != null) {
                    ((A5) interfaceC2513z54).c("HtmlAdTracker", "onActivityDestroyed");
                }
                C2210g5 c2210g53 = s43.g;
                if (c2210g53 != null) {
                    c2210g53.a.clear();
                    c2210g53.b.clear();
                    c2210g53.c.a();
                    c2210g53.e.removeMessages(0);
                    c2210g53.c.b();
                }
                s43.g = null;
                X4 x43 = s43.h;
                if (x43 != null) {
                    x43.b();
                }
                s43.h = null;
                return;
            }
            String TAG3 = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z55 = this.g;
            if (interfaceC2513z55 != null) {
                String str2 = this.h;
                ((A5) interfaceC2513z55).b(str2, rf.a(e, H6.a(str2, "TAG", "Exception in onActivityStateChanged with message : ")));
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "destroy");
        }
        if (b() != null) {
            InterfaceC2513z5 interfaceC2513z52 = this.g;
            if (interfaceC2513z52 != null) {
                String TAG2 = this.h;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).a(TAG2, "stopTrackingForVisibility");
            }
            S4 s4 = this.f;
            View viewB = b();
            if (viewB != null) {
                s4.b(viewB);
            }
        }
        super.a();
    }
}
