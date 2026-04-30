package com.smartdigimkt.b5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.smartdigimkt.k3.b;
import com.smartdigimkt.m3.g;
import com.smartdigimkt.q5.a;
import com.smartdigimkt.sdk.api.IExHandlerBaseAd;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.basead.ui.OwnNativeATView;
import com.smartdigimkt.w5.c;
import com.smartdigimkt.w5.g;
import com.smartdigimkt.w6.l;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class a extends com.smartdigimkt.b5.d {
    com.smartdigimkt.k7.c A;
    HashMap<String, Object> B;
    private IExHandlerBaseAd.DataFetchListener C;
    private boolean D;
    com.smartdigimkt.k5.d E;
    View.OnClickListener F;
    View.OnClickListener G;
    private final String p;
    volatile boolean q;
    volatile boolean r;
    OwnNativeATView s;
    WeakReference<View> t;
    com.smartdigimkt.l5.a u;
    a.c v;
    com.smartdigimkt.m3.g w;
    com.smartdigimkt.w5.a x;
    com.smartdigimkt.a6.c y;
    com.smartdigimkt.k7.c z;

    /* JADX INFO: renamed from: com.smartdigimkt.b5.a$a, reason: collision with other inner class name */
    public class C0711a extends com.smartdigimkt.k7.a {
        public C0711a() {
        }

        @Override // com.smartdigimkt.k7.a, com.smartdigimkt.k7.b
        public void recordImpression(View view) {
            a.this.h();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.F.onClick(view);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.a(view, false);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.a(view, true);
        }
    }

    public class e implements g.d {
        final /* synthetic */ int a;
        final /* synthetic */ int b;

        @Override // com.smartdigimkt.m3.g.d
        public boolean openInternalWebView(String str, IOfferClickHandler iOfferClickHandler) {
            return false;
        }

        public e(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // com.smartdigimkt.m3.g.d
        public void clickCallback() {
            if (a.this.r) {
                return;
            }
            l lVar = a.this.c;
            if (lVar != null && lVar.U0()) {
                if (a.this.c.i() == null || a.this.c.i().A() != 2) {
                    a aVar = a.this;
                    com.smartdigimkt.i7.d.c(aVar.c, aVar.d, 1);
                    return;
                } else {
                    a aVar2 = a.this;
                    com.smartdigimkt.i7.d.c(aVar2.c, aVar2.d, 2);
                }
            }
            com.smartdigimkt.f5.a aVar3 = a.this.f;
            if (aVar3 != null) {
                aVar3.onAdClick(new com.smartdigimkt.f5.j().a(this.a, this.b).c(a.this.d.t.z0()));
            }
        }

        @Override // com.smartdigimkt.m3.g.d
        public void clickStartUI() {
            a.this.c();
        }

        @Override // com.smartdigimkt.m3.g.d
        public void deeplinkCallback(boolean z) {
            com.smartdigimkt.f5.a aVar;
            if (a.this.r) {
                return;
            }
            l lVar = a.this.c;
            if ((lVar == null || !lVar.U0() || a.this.c.i() == null || a.this.c.i().A() == 2) && (aVar = a.this.f) != null) {
                aVar.onDeeplinkCallback(z);
            }
        }

        @Override // com.smartdigimkt.m3.g.d
        public void clickEndUI() {
            com.smartdigimkt.w5.i.a().d();
        }
    }

    public class f implements a.c {
        public f() {
        }

        @Override // com.smartdigimkt.q5.a.c
        public com.smartdigimkt.v3.l a() {
            return a.this.a();
        }

        @Override // com.smartdigimkt.q5.a.c
        public com.smartdigimkt.v3.a b() {
            OwnNativeATView ownNativeATView = a.this.s;
            if (ownNativeATView != null) {
                return ownNativeATView.getAdClickRecord(13);
            }
            return null;
        }
    }

    public class g extends com.smartdigimkt.k7.a {
        @Override // com.smartdigimkt.k7.a, com.smartdigimkt.k7.b
        public int getImpressionMinPercentageViewed() {
            return 25;
        }

        public g() {
        }

        @Override // com.smartdigimkt.k7.a, com.smartdigimkt.k7.b
        public void recordImpression(View view) {
            a aVar = a.this;
            if (aVar.m == 0) {
                aVar.m = System.currentTimeMillis();
            }
        }
    }

    public class h extends b.a {
        public h(com.smartdigimkt.w6.f fVar) {
            super(fVar);
        }

        @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd.DataFetchListener
        public void onStatusChanged(String str) {
            WeakReference<View> weakReference = a.this.t;
            if (weakReference == null || weakReference.get() == null) {
                a.this.d();
            }
            WeakReference<View> weakReference2 = a.this.t;
            View view = weakReference2 != null ? weakReference2.get() : null;
            if (view == null || !(view instanceof TextView)) {
                return;
            }
            ((TextView) view).setText(str);
        }
    }

    public class i implements c.a {
        public i() {
        }

        @Override // com.smartdigimkt.w5.c.a
        public void a(int i, int i2) {
            a aVar = a.this;
            aVar.a(aVar.d(), i, i2);
        }
    }

    public class j extends com.smartdigimkt.w5.a {
        public j(ViewGroup viewGroup, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, int i, c.a aVar2) {
            super(viewGroup, fVar, aVar, i, aVar2);
        }

        @Override // com.smartdigimkt.w5.a
        public ViewGroup.LayoutParams d() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            if (a.this.s != null) {
                layoutParams.gravity = 81;
                layoutParams.setMargins(0, 0, 0, 0);
            }
            return layoutParams;
        }
    }

    public class k implements OwnNativeATView.a {
        public k() {
        }

        @Override // com.smartdigimkt.sdk.basead.ui.OwnNativeATView.a
        public void onPause() {
            a.this.a(111);
        }

        @Override // com.smartdigimkt.sdk.basead.ui.OwnNativeATView.a
        public void onResume() {
            a.this.a(110);
        }
    }

    public void a(View view, boolean z) {
        WeakReference<View> weakReference = this.t;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null && view == view2) {
            a(view, 1, 1, z);
        } else if (f() == null || !f().contains(view)) {
            a(view, 1, 2, z);
        } else {
            a(view, 1, 3, z);
        }
    }

    public void c() {
    }

    public abstract View d();

    public List<View> f() {
        return null;
    }

    private void g() {
        l lVar;
        com.smartdigimkt.v6.a aVar;
        OwnNativeATView ownNativeATView = this.s;
        if (ownNativeATView == null || (lVar = this.c) == null || (aVar = this.d) == null) {
            return;
        }
        this.x = new j(ownNativeATView, lVar, aVar, this.e ? 5 : 6, new i());
        this.B.put(g.a.c, this.f);
        this.x.a(this.B);
        this.s.setLifeCallback(new k());
        com.smartdigimkt.l5.a aVar2 = this.u;
        if (aVar2 != null) {
            aVar2.setATImproveClickViewController(this.x);
        }
        if (this.q) {
            a(114);
        }
    }

    @Override // com.smartdigimkt.b5.d
    public View b() {
        return this.s;
    }

    public OwnNativeATView e() {
        OwnNativeATView ownNativeATView = this.s;
        if (ownNativeATView != null) {
            ownNativeATView.releaseAllCallback();
            com.smartdigimkt.k5.d dVar = this.E;
            if (dVar != null) {
                dVar.a();
                this.E = null;
            }
        }
        OwnNativeATView ownNativeATView2 = new OwnNativeATView(this.b);
        ownNativeATView2.setClickRecordHelper(this.y);
        this.D = false;
        return ownNativeATView2;
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public long getVideoCurrentPosition() {
        com.smartdigimkt.l5.a aVar = this.u;
        if (aVar != null) {
            return aVar.getVideoCurrentPosition();
        }
        return 0L;
    }

    public void h() {
        if (this.q) {
            return;
        }
        this.q = true;
        l lVar = this.c;
        if (lVar != null && lVar.U0()) {
            com.smartdigimkt.i7.d.c(this.c, this.d, 3);
            this.r = true;
            return;
        }
        if (b() != null) {
            com.smartdigimkt.v3.l lVarA = a();
            if (lVarA != null) {
                com.smartdigimkt.m3.f.a(8, this.c, lVarA);
            }
            com.smartdigimkt.f5.a aVar = this.f;
            if (aVar != null) {
                aVar.onAdShow(new com.smartdigimkt.f5.j().c(this.d.t.z0()));
            }
        }
        a(114);
        a(this.c);
    }

    @Override // com.smartdigimkt.y4.a
    public void registerAdView(View view, List<View> list, List<View> list2, FrameLayout.LayoutParams layoutParams, View view2) {
        if (this.s == null || this.D) {
            return;
        }
        int iM1 = 1;
        this.D = true;
        com.smartdigimkt.k5.d dVar = this.E;
        if (dVar != null && view2 != null) {
            dVar.b(view2);
        }
        if (!this.q && this.A == null) {
            g gVar = new g();
            l lVar = this.c;
            if (lVar != null && lVar.i() != null) {
                iM1 = this.c.i().M1();
            }
            com.smartdigimkt.k7.c cVar = new com.smartdigimkt.k7.c(iM1, view.getContext(), 0);
            this.A = cVar;
            cVar.a(view, gVar);
            a(201);
        }
        l lVar2 = this.c;
        if (lVar2 != null && !lVar2.v0()) {
            a(view);
            if (list == null || list.size() <= 0) {
                a(view, this.F);
            } else {
                for (View view3 : list) {
                    if (view3 != null) {
                        view3.setOnClickListener(this.F);
                    }
                }
            }
            if (list2 != null && list2.size() > 0) {
                for (View view4 : list2) {
                    if (view4 != null) {
                        view4.setOnClickListener(this.G);
                    }
                }
            }
        }
        g();
        d();
    }

    public a(Context context, l lVar, com.smartdigimkt.v6.a aVar, boolean z) {
        super(context, lVar, aVar, z);
        this.p = a.class.getSimpleName();
        this.q = false;
        this.r = false;
        this.B = new HashMap<>();
        this.D = false;
        this.F = new c();
        this.G = new d();
        this.y = new com.smartdigimkt.a6.c(this.c);
        this.v = new f();
        this.E = new com.smartdigimkt.k5.d(lVar, aVar);
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void destroy() {
        super.destroy();
        a(112);
        OwnNativeATView ownNativeATView = this.s;
        if (ownNativeATView != null) {
            ownNativeATView.releaseAllCallback();
        }
        this.s = null;
        this.t = null;
        com.smartdigimkt.k5.d dVar = this.E;
        if (dVar != null) {
            dVar.a();
        }
        com.smartdigimkt.m3.g gVar = this.w;
        if (gVar != null) {
            gVar.a();
            this.w = null;
        }
        if (this.C != null) {
            com.smartdigimkt.k3.b.a().removeDataFetchListener(this.C);
        }
        com.smartdigimkt.l5.a aVar = this.u;
        if (aVar != null) {
            aVar.destroyPlayerView(3);
        }
        com.smartdigimkt.k7.c cVar = this.z;
        if (cVar != null) {
            cVar.b();
            this.z = null;
        }
        com.smartdigimkt.k7.c cVar2 = this.A;
        if (cVar2 != null) {
            cVar2.b();
            this.A = null;
        }
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void pauseVideo() {
        super.pauseVideo();
        com.smartdigimkt.l5.a aVar = this.u;
        if (aVar != null) {
            aVar.pauseVideo();
        }
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void resumeVideo() {
        super.resumeVideo();
        com.smartdigimkt.l5.a aVar = this.u;
        if (aVar != null) {
            aVar.resumeVideo();
        }
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void setMute(boolean z) {
        super.setMute(z);
        com.smartdigimkt.l5.a aVar = this.u;
        if (aVar != null) {
            aVar.setIsMuted(z);
        }
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void unregisterView() {
        super.unregisterView();
        com.smartdigimkt.k7.c cVar = this.z;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void a(View view, int i2, int i3) {
        a(view, i2, i3, false);
    }

    public void a(View view, int i2, int i3, boolean z) {
        if (this.s != null) {
            h();
            if (this.w == null) {
                this.w = new com.smartdigimkt.m3.g(com.smartdigimkt.m6.b.p().k(), this.d, this.c, this.s);
            }
            if (this.w.d()) {
                return;
            }
            if (this.c.s0() && ((i3 == 1 || i3 == 6) && this.c.g() == 4 && this.d.t.P1())) {
                com.smartdigimkt.k3.b.a().pause(this.c);
                return;
            }
            this.w.a(new e(i2, i3));
            com.smartdigimkt.v3.l lVarA = a();
            if (i2 == 1) {
                OwnNativeATView ownNativeATView = this.s;
                lVarA.i = ownNativeATView != null ? ownNativeATView.getAdClickRecord(i3) : null;
            } else {
                com.smartdigimkt.a6.c cVar = this.y;
                lVarA.i = cVar != null ? cVar.a(view, i2, i3) : null;
            }
            if (z) {
                lVarA.m = true;
            }
            this.w.a(lVarA);
            if (this.x != null) {
                HashMap map = new HashMap();
                map.put("click_type", Integer.valueOf(i2));
                map.put(g.a.g, Integer.valueOf(i3));
                this.x.a(map);
            }
            a(113);
        }
    }

    public void a(l lVar) {
        if (lVar == null || !lVar.s0()) {
            return;
        }
        this.C = new h(lVar);
        com.smartdigimkt.k3.b.a().addDataFetchListener(this.C);
    }

    public void a(int i2) {
        com.smartdigimkt.w5.a aVar = this.x;
        if (aVar != null) {
            aVar.a(i2);
        }
        com.smartdigimkt.k5.d dVar = this.E;
        if (dVar != null) {
            dVar.a(i2, this.s);
        }
    }

    private void a(View view, View.OnClickListener onClickListener) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                a(viewGroup.getChildAt(i2), onClickListener);
            }
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public void a(View view) {
        C0711a c0711a = new C0711a();
        if (this.z == null) {
            l lVar = this.c;
            this.z = new com.smartdigimkt.k7.c((lVar == null || lVar.i() == null) ? 1 : this.c.i().M1(), view.getContext(), this.d.t.i0() <= 0 ? 100 : this.d.t.i0());
        }
        this.z.a(view, c0711a);
    }

    public void a(com.smartdigimkt.l5.a aVar, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        this.u = aVar;
        aVar.initPlayerView(this.c, this.d, this.v, this.E);
        this.u.setIsMuted(this.g);
        this.u.setAutoPlay(this.h);
        this.u.setVideoListener(sDMNativeAdMediaViewListener);
        this.u.setPlayerOnClickListener(new b());
    }
}
