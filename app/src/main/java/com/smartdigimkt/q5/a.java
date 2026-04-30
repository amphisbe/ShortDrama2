package com.smartdigimkt.q5;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.i7.d;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.p6.o;
import com.smartdigimkt.p6.p;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import com.smartdigimkt.sdk.basead.ui.RoundCornerRelativeLayout;
import com.smartdigimkt.sdk.basead.ui.animplayerview.AlbumScaleAnimPlayerView;
import com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.ui.animplayerview.EmptyAnimPlayer;
import com.smartdigimkt.sdk.basead.ui.animplayerview.GuideToClickAnimPlayerView;
import com.smartdigimkt.sdk.basead.ui.animplayerview.RedPacketAnimPlayerView;
import com.smartdigimkt.sdk.basead.ui.animplayerview.ViewPagerAnimPlayerView;
import com.smartdigimkt.sdk.basead.ui.animplayerview.WebLandpagePlayerView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebContainerView;
import com.smartdigimkt.v3.h;
import com.smartdigimkt.v3.l;
import com.smartdigimkt.v3.m;
import com.smartdigimkt.w5.g;
import com.smartdigimkt.w6.f;
import com.smartdigimkt.w6.n;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class a {
    public final String a;
    Context b;
    com.smartdigimkt.v6.a c;
    f d;
    int e;
    boolean f;
    com.smartdigimkt.w5.a g;
    BasePlayerView h;
    BasePlayerView.a i;
    c j;
    long k;
    long l;
    BasePlayerView.a m;
    private com.smartdigimkt.l3.a n;
    private boolean o;
    private View p;
    private WTWebContainerView q;
    private boolean r;
    ConcurrentHashMap<Integer, Boolean> s;

    /* JADX INFO: renamed from: com.smartdigimkt.q5.a$a, reason: collision with other inner class name */
    public class C0839a implements BasePlayerView.a {
        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void a(h hVar) {
            String str = a.this.a;
            hVar.c();
            if (a.this.g != null) {
                HashMap map = new HashMap();
                map.put(g.a.i, hVar.c());
                a.this.g.a(map);
            }
            a.this.a(108);
            a.this.v();
            BasePlayerView.a aVar = a.this.i;
            if (aVar != null) {
                aVar.a(hVar);
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void b() {
            a aVar = a.this;
            String str = aVar.a;
            aVar.a(101);
            a aVar2 = a.this;
            com.smartdigimkt.w5.a aVar3 = aVar2.g;
            if (aVar3 != null) {
                aVar3.a(aVar2.h.getVideoLength());
            }
            a.this.k = System.currentTimeMillis();
            a.this.t();
            BasePlayerView.a aVar4 = a.this.i;
            if (aVar4 != null) {
                aVar4.b();
                a.this.i.b(0L);
            }
        }

        public C0839a() {
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void c() {
            a aVar = a.this;
            String str = aVar.a;
            BasePlayerView.a aVar2 = aVar.i;
            if (aVar2 != null) {
                aVar2.c();
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void d() {
            a aVar = a.this;
            String str = aVar.a;
            aVar.a(107);
            a.this.r();
            BasePlayerView.a aVar2 = a.this.i;
            if (aVar2 != null) {
                aVar2.d();
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void e() {
            a aVar = a.this;
            String str = aVar.a;
            aVar.f(false);
            BasePlayerView.a aVar2 = a.this.i;
            if (aVar2 != null) {
                aVar2.e();
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void onVideoDownloadResume() {
            String str = a.this.a;
            com.smartdigimkt.g7.c.a().d(a.this.d.k0());
            BasePlayerView.a aVar = a.this.i;
            if (aVar != null) {
                aVar.onVideoDownloadResume();
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void a(int i) {
            a.this.g(i);
            BasePlayerView.a aVar = a.this.i;
            if (aVar != null) {
                aVar.a(i);
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void b(long j) {
            if (a.this.g != null) {
                HashMap map = new HashMap();
                map.put(g.a.k, Long.valueOf(j));
                a.this.g.a(map);
            }
            a.this.a(125);
            a.this.a(j);
            BasePlayerView.a aVar = a.this.i;
            if (aVar != null) {
                aVar.b(j);
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void a() {
            a aVar = a.this;
            String str = aVar.a;
            aVar.f(true);
            BasePlayerView.a aVar2 = a.this.i;
            if (aVar2 != null) {
                aVar2.a();
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void a(long j) {
            String str = a.this.a;
            if (a.this.g != null) {
                HashMap map = new HashMap();
                map.put("video_length", Long.valueOf(j));
                a.this.g.a(map);
            }
            a.this.a(123);
            a.this.y();
            BasePlayerView.a aVar = a.this.i;
            if (aVar != null) {
                aVar.a(j);
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView.a
        public void b(int i) {
            String str = a.this.a;
            a.this.x();
            BasePlayerView.a aVar = a.this.i;
            if (aVar != null) {
                aVar.b(i);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ int X;

        public b(int i) {
            this.X = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            long j;
            long jD;
            o oVarB;
            long jE = a.this.e();
            long jF = a.this.f();
            if (a.this.d == null || (oVarB = p.c().b(a.this.d.k0())) == null) {
                j = 0;
                jD = 0;
            } else {
                long jA = oVarB.a();
                jD = oVarB.d();
                j = jA;
            }
            a aVar = a.this;
            d.b(aVar.c, aVar.d, this.X, jE, j, jF, jD);
        }
    }

    public interface c {
        l a();

        com.smartdigimkt.v3.a b();
    }

    public a(View view, com.smartdigimkt.v6.a aVar, f fVar) {
        this(view, aVar, fVar, com.smartdigimkt.n8.c.K(view.getContext()));
    }

    public void f(int i) {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            basePlayerView.setVisibility(i);
        }
    }

    public boolean g() {
        BasePlayerView basePlayerView = this.h;
        return basePlayerView != null && (basePlayerView instanceof WebLandpagePlayerView);
    }

    public a(View view, com.smartdigimkt.v6.a aVar, f fVar, int i) {
        this.a = a.class.getSimpleName();
        this.r = true;
        Context context = view.getContext();
        this.b = context;
        this.c = aVar;
        this.d = fVar;
        this.e = i;
        this.h = (BasePlayerView) view.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_player_view_id", "id"));
        this.o = i.d(this.d, this.c);
        View viewFindViewById = view.findViewById(com.smartdigimkt.n8.h.a(this.b, "myoffer_player_view_container_id", "id"));
        this.p = viewFindViewById;
        if (viewFindViewById != null && (viewFindViewById instanceof RoundCornerRelativeLayout)) {
            ((RoundCornerRelativeLayout) viewFindViewById).setRadius(0);
        }
        this.r = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i) {
        c cVar = this.j;
        if (cVar != null) {
            l lVarA = cVar.a();
            if (i == 25) {
                com.smartdigimkt.m3.f.a(2, this.d, lVarA);
            } else if (i == 50) {
                com.smartdigimkt.m3.f.a(3, this.d, lVarA);
            } else {
                if (i != 75) {
                    return;
                }
                com.smartdigimkt.m3.f.a(4, this.d, lVarA);
            }
        }
    }

    private void m() {
        com.smartdigimkt.l3.a aVar = this.n;
        if (aVar != null) {
            aVar.a();
            this.n = null;
        }
    }

    private void o() {
        if (this.o) {
            if (this.n == null) {
                com.smartdigimkt.l3.a aVar = new com.smartdigimkt.l3.a();
                this.n = aVar;
                aVar.a(this.b);
            }
            this.n.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        c cVar = this.j;
        if (cVar != null) {
            l lVarA = cVar.a();
            com.smartdigimkt.m3.f.a(5, this.d, lVarA);
            com.smartdigimkt.m3.f.a(31, this.d, lVarA);
        }
    }

    private void s() {
        c cVar = this.j;
        if (cVar != null) {
            com.smartdigimkt.m3.f.a(11, this.d, cVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        c cVar = this.j;
        if (cVar != null) {
            com.smartdigimkt.m3.f.a(1, this.d, cVar.a());
        }
    }

    private void u() {
        if (this.j != null) {
            this.k = System.currentTimeMillis();
            long currentPosition = this.h.getCurrentPosition();
            this.l = currentPosition;
            if (currentPosition != 0) {
                com.smartdigimkt.m3.f.a(15, this.d, this.j.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        c cVar = this.j;
        if (cVar != null) {
            l lVarA = cVar.a();
            lVarA.j = a(false);
            com.smartdigimkt.m3.f.a(17, this.d, lVarA);
        }
    }

    private void w() {
        c cVar = this.j;
        if (cVar != null) {
            l lVarA = cVar.a();
            lVarA.i = this.j.b();
            com.smartdigimkt.m3.f.a(16, this.d, lVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        c cVar = this.j;
        if (cVar != null) {
            l lVarA = cVar.a();
            lVarA.i = this.j.b();
            com.smartdigimkt.m3.f.a(14, this.d, lVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        c cVar = this.j;
        if (cVar != null) {
            com.smartdigimkt.m3.f.a(35, this.d, cVar.a());
        }
    }

    public void b(boolean z) {
        this.r = z;
        k();
    }

    public void c(boolean z) {
        if (z) {
            this.r = z;
        }
        p();
    }

    public void d(boolean z) {
        if (!z) {
            o();
        }
        this.f = z;
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            basePlayerView.setMute(z);
        }
    }

    public void e(int i) {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            basePlayerView.setViewType(i);
        }
    }

    public boolean h() {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            return basePlayerView.isMute();
        }
        return false;
    }

    public boolean i() {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            return basePlayerView.isPlayCompletion();
        }
        return false;
    }

    public boolean j() {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            return basePlayerView.isPlaying();
        }
        return false;
    }

    public void k() {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            if (basePlayerView.isPlaying()) {
                s();
            }
            this.h.pause();
        }
    }

    public void l() {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            this.j = null;
            this.g = null;
            basePlayerView.setListener(this.m);
            this.h.rePlayVideo();
        }
    }

    public void n() {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView == null || basePlayerView.getParent() == null) {
            return;
        }
        ((ViewGroup) this.h.getParent()).removeView(this.h);
        this.h = null;
    }

    public void p() {
        BasePlayerView basePlayerView;
        if (this.r && (basePlayerView = this.h) != null && basePlayerView.hasVideo()) {
            if (!this.h.isPlaying()) {
                u();
            }
            this.h.start();
            if (this.f) {
                return;
            }
            o();
        }
    }

    public void q() {
        a(124);
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView == null || !basePlayerView.isPlaying()) {
            return;
        }
        this.h.stop();
        this.h.removeAllViews();
        w();
    }

    public long f() {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            return basePlayerView.getVideoLength();
        }
        return 0L;
    }

    public void b(int i) {
        boolean zJ = j();
        k();
        if (zJ) {
            com.smartdigimkt.l7.b.a().b((Runnable) new b(i), 8);
        }
    }

    public BasePlayerView c() {
        return this.h;
    }

    public long e() {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            return basePlayerView.getCurrentPosition();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(boolean z) {
        c cVar = this.j;
        if (cVar != null) {
            if (z) {
                l lVarA = cVar.a();
                lVarA.i = this.j.b();
                com.smartdigimkt.m3.f.a(12, this.d, lVarA);
            } else {
                l lVarA2 = cVar.a();
                lVarA2.i = this.j.b();
                com.smartdigimkt.m3.f.a(13, this.d, lVarA2);
            }
        }
    }

    public void a(BasePlayerView.a aVar) {
        this.i = aVar;
    }

    public void c(int i) {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            basePlayerView.release(i);
        }
    }

    public void a(c cVar) {
        this.j = cVar;
    }

    public void d(int i) {
        BasePlayerView webLandpagePlayerView;
        if (this.h != null) {
            Context context = this.b;
            if (i == 101) {
                webLandpagePlayerView = new WebLandpagePlayerView(context);
            } else if (i == 1) {
                webLandpagePlayerView = new EmptyAnimPlayer(context);
            } else if (i == 2) {
                webLandpagePlayerView = new GuideToClickAnimPlayerView(context);
            } else if (i == 3) {
                webLandpagePlayerView = new RedPacketAnimPlayerView(context);
            } else if (i == 4) {
                webLandpagePlayerView = new ViewPagerAnimPlayerView(context);
            } else if (i != 5) {
                webLandpagePlayerView = new EmptyAnimPlayer(context);
            } else {
                webLandpagePlayerView = new AlbumScaleAnimPlayerView(context);
            }
            webLandpagePlayerView.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.h.getParent();
            viewGroup.addView(webLandpagePlayerView, viewGroup.indexOfChild(this.h), this.h.getLayoutParams());
            viewGroup.removeView(this.h);
            this.h = webLandpagePlayerView;
        }
    }

    public void e(boolean z) {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null) {
            basePlayerView.setNeedInterruptRelease(z);
        }
    }

    public void a(com.smartdigimkt.w5.a aVar) {
        this.g = aVar;
    }

    public void b() {
        m();
    }

    public void a(WTWebContainerView wTWebContainerView) {
        this.q = wTWebContainerView;
    }

    public BasePlayerView a(boolean z, List<Bitmap> list, com.smartdigimkt.k5.d dVar) {
        this.f = z;
        if (this.h != null) {
            C0839a c0839a = new C0839a();
            this.m = c0839a;
            this.h.setListener(c0839a);
            this.h.init(this.d, this.c, this.f, list, dVar);
        }
        return this.h;
    }

    public void a(int i) {
        com.smartdigimkt.w5.a aVar = this.g;
        if (aVar != null) {
            aVar.a(i);
        }
        if (this.q != null) {
            com.smartdigimkt.w5.a aVar2 = this.g;
            this.q.notifyInnerAdEvent(i, aVar2 != null ? aVar2.c() : null);
        }
    }

    public boolean a() {
        BasePlayerView basePlayerView = this.h;
        return (basePlayerView == null || basePlayerView.getParent() == null || !(this.h.getParent() instanceof ViewGroup)) ? false : true;
    }

    public void a(int i, int i2, Intent intent) {
        if (g()) {
            ((WebLandpagePlayerView) this.h).onActivityResult(i, i2, intent);
        }
    }

    public View d() {
        return this.p;
    }

    public boolean a(String str, IOfferClickHandler iOfferClickHandler) {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView == null || !(basePlayerView instanceof WebLandpagePlayerView)) {
            return false;
        }
        return ((WebLandpagePlayerView) basePlayerView).openInternalWebView(str, iOfferClickHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        n nVarR0;
        Map<Integer, String[]> mapE0;
        f fVar = this.d;
        if (!(fVar instanceof com.smartdigimkt.w6.l) || (nVarR0 = ((com.smartdigimkt.w6.l) fVar).R0()) == null || (mapE0 = nVarR0.e0()) == null || mapE0.size() <= 0) {
            return;
        }
        if (this.s == null) {
            this.s = new ConcurrentHashMap<>();
        }
        long j2 = j / 1000;
        for (Integer num : mapE0.keySet()) {
            if (this.s.get(num) == null || !this.s.get(num).booleanValue()) {
                if (j2 >= num.intValue() && this.j != null) {
                    this.s.put(num, Boolean.TRUE);
                    l lVarA = this.j.a();
                    lVarA.j.i = num.intValue();
                    com.smartdigimkt.m3.f.a(32, this.d, lVarA);
                }
            }
        }
    }

    public m a(boolean z) {
        BasePlayerView basePlayerView = this.h;
        if (basePlayerView != null && !basePlayerView.hasVideo()) {
            return null;
        }
        m mVar = new m();
        mVar.j = this.e == 2 ? 4 : 1;
        mVar.l = 1;
        BasePlayerView basePlayerView2 = this.h;
        mVar.a = basePlayerView2 != null ? basePlayerView2.getVideoLength() / 1000 : 0L;
        mVar.b = this.l / 1000;
        BasePlayerView basePlayerView3 = this.h;
        mVar.c = basePlayerView3 != null ? basePlayerView3.getCurrentPosition() / 1000 : 0L;
        long j = this.l;
        mVar.d = j == 0 ? 1 : 0;
        mVar.k = j == 0 ? 1 : 2;
        BasePlayerView basePlayerView4 = this.h;
        mVar.e = (basePlayerView4 == null || basePlayerView4.getCurrentPosition() != this.h.getVideoLength()) ? 0 : 1;
        mVar.m = z ? 0 : 2;
        mVar.f = this.k;
        mVar.g = System.currentTimeMillis();
        BasePlayerView basePlayerView5 = this.h;
        mVar.h = basePlayerView5 != null ? basePlayerView5.getCurrentPosition() : 0L;
        mVar.toString();
        return mVar;
    }
}
