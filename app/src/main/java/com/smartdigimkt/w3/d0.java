package com.smartdigimkt.w3;

import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.w3.h;
import com.smartdigimkt.w3.w;
import com.smartdigimkt.w3.x;
import com.smartdigimkt.x3.a;
import com.smartdigimkt.y3.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class d0 implements h, w.g, w.e {
    private static final String S = "SimpleExoPlayer";
    private final CopyOnWriteArraySet<com.smartdigimkt.q4.g> A;
    private final CopyOnWriteArraySet<com.smartdigimkt.e4.f> B;
    private final CopyOnWriteArraySet<com.smartdigimkt.q4.h> C;
    private final CopyOnWriteArraySet<com.smartdigimkt.y3.g> D;
    private final com.smartdigimkt.x3.a E;
    private m F;
    private m G;
    private Surface H;
    private boolean I;
    private int J;
    private SurfaceHolder K;
    private TextureView L;
    private com.smartdigimkt.z3.d M;
    private com.smartdigimkt.z3.d N;
    private int O;
    private com.smartdigimkt.y3.b P;
    private float Q;
    private com.smartdigimkt.j4.s R;
    protected final y[] w;
    private final h x;
    private final Handler y;
    private final b z;

    public final class b implements com.smartdigimkt.q4.h, com.smartdigimkt.y3.g, com.smartdigimkt.e4.f, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
        private b() {
        }

        @Override // com.smartdigimkt.q4.h
        public void a(String str, long j, long j2) {
            Iterator it = d0.this.C.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.q4.h) it.next()).a(str, j, j2);
            }
        }

        @Override // com.smartdigimkt.q4.h
        public void b(m mVar) {
            d0.this.F = mVar;
            Iterator it = d0.this.C.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.q4.h) it.next()).b(mVar);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // com.smartdigimkt.q4.h
        public void c(com.smartdigimkt.z3.d dVar) {
            Iterator it = d0.this.C.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.q4.h) it.next()).c(dVar);
            }
            d0.this.F = null;
            d0.this.M = null;
        }

        @Override // com.smartdigimkt.q4.h
        public void d(com.smartdigimkt.z3.d dVar) {
            d0.this.M = dVar;
            Iterator it = d0.this.C.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.q4.h) it.next()).d(dVar);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            d0.this.a(new Surface(surfaceTexture), true);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            d0.this.a((Surface) null, true);
            return true;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            d0.this.a(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            d0.this.a((Surface) null, false);
        }

        @Override // com.smartdigimkt.q4.h
        public void a(int i, long j) {
            Iterator it = d0.this.C.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.q4.h) it.next()).a(i, j);
            }
        }

        @Override // com.smartdigimkt.y3.g
        public void b(com.smartdigimkt.z3.d dVar) {
            d0.this.N = dVar;
            Iterator it = d0.this.D.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.y3.g) it.next()).b(dVar);
            }
        }

        @Override // com.smartdigimkt.q4.h
        public void a(int i, int i2, int i3, float f) {
            Iterator it = d0.this.A.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.q4.g) it.next()).a(i, i2, i3, f);
            }
            Iterator it2 = d0.this.C.iterator();
            while (it2.hasNext()) {
                ((com.smartdigimkt.q4.h) it2.next()).a(i, i2, i3, f);
            }
        }

        @Override // com.smartdigimkt.y3.g
        public void b(String str, long j, long j2) {
            Iterator it = d0.this.D.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.y3.g) it.next()).b(str, j, j2);
            }
        }

        @Override // com.smartdigimkt.q4.h
        public void a(Surface surface) {
            if (d0.this.H == surface) {
                Iterator it = d0.this.A.iterator();
                while (it.hasNext()) {
                    ((com.smartdigimkt.q4.g) it.next()).a();
                }
            }
            Iterator it2 = d0.this.C.iterator();
            while (it2.hasNext()) {
                ((com.smartdigimkt.q4.h) it2.next()).a(surface);
            }
        }

        @Override // com.smartdigimkt.y3.g
        public void a(int i) {
            d0.this.O = i;
            Iterator it = d0.this.D.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.y3.g) it.next()).a(i);
            }
        }

        @Override // com.smartdigimkt.y3.g
        public void a(m mVar) {
            d0.this.G = mVar;
            Iterator it = d0.this.D.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.y3.g) it.next()).a(mVar);
            }
        }

        @Override // com.smartdigimkt.y3.g
        public void a(int i, long j, long j2) {
            Iterator it = d0.this.D.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.y3.g) it.next()).a(i, j, j2);
            }
        }

        @Override // com.smartdigimkt.y3.g
        public void a(com.smartdigimkt.z3.d dVar) {
            Iterator it = d0.this.D.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.y3.g) it.next()).a(dVar);
            }
            d0.this.G = null;
            d0.this.N = null;
            d0.this.O = 0;
        }

        @Override // com.smartdigimkt.e4.f
        public void a(com.smartdigimkt.e4.a aVar) {
            Iterator it = d0.this.B.iterator();
            while (it.hasNext()) {
                ((com.smartdigimkt.e4.f) it.next()).a(aVar);
            }
        }
    }

    @Deprecated
    public interface c extends com.smartdigimkt.q4.g {
    }

    public d0(b0 b0Var, com.smartdigimkt.m4.h hVar, p pVar, @Nullable com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar) {
        this(b0Var, hVar, pVar, gVar, new a.C0906a());
    }

    @Override // com.smartdigimkt.w3.w.g
    public void C() {
        a((Surface) null);
    }

    @Override // com.smartdigimkt.w3.w
    public w.e G() {
        return this;
    }

    @Override // com.smartdigimkt.w3.w
    public w.g a() {
        return this;
    }

    @Override // com.smartdigimkt.w3.w
    public void stop() {
        c(false);
    }

    public d0(b0 b0Var, com.smartdigimkt.m4.h hVar, p pVar, @Nullable com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar, a.C0906a c0906a) {
        this(b0Var, hVar, pVar, gVar, c0906a, com.smartdigimkt.p4.c.a);
    }

    private void R() {
        TextureView textureView = this.L;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() == this.z) {
                this.L.setSurfaceTextureListener(null);
            }
            this.L = null;
        }
        SurfaceHolder surfaceHolder = this.K;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.z);
            this.K = null;
        }
    }

    @Override // com.smartdigimkt.w3.w.g
    public int A() {
        return this.J;
    }

    @Override // com.smartdigimkt.w3.w
    public boolean B() {
        return this.x.B();
    }

    @Override // com.smartdigimkt.w3.w
    public int D() {
        return this.x.D();
    }

    @Override // com.smartdigimkt.w3.w
    public com.smartdigimkt.m4.g E() {
        return this.x.E();
    }

    @Override // com.smartdigimkt.w3.w
    public long F() {
        return this.x.F();
    }

    public com.smartdigimkt.x3.a H() {
        return this.E;
    }

    public com.smartdigimkt.y3.b I() {
        return this.P;
    }

    public com.smartdigimkt.z3.d J() {
        return this.N;
    }

    public m K() {
        return this.G;
    }

    public int L() {
        return this.O;
    }

    @Deprecated
    public int M() {
        return f0.e(this.P.c);
    }

    public com.smartdigimkt.z3.d N() {
        return this.M;
    }

    public m O() {
        return this.F;
    }

    public float P() {
        return this.Q;
    }

    public void c(com.smartdigimkt.e4.f fVar) {
        this.B.remove(fVar);
    }

    @Deprecated
    public void d(com.smartdigimkt.e4.f fVar) {
        this.B.retainAll(Collections.singleton(this.E));
        if (fVar != null) {
            a(fVar);
        }
    }

    @Deprecated
    public void e(int i) {
        int iB = f0.b(i);
        a(new b.C0912b().c(iB).a(f0.a(i)).a());
    }

    @Override // com.smartdigimkt.w3.w
    public int f() {
        return this.x.f();
    }

    @Override // com.smartdigimkt.w3.w
    public Object g() {
        return this.x.g();
    }

    @Override // com.smartdigimkt.w3.w
    public long h() {
        return this.x.h();
    }

    @Override // com.smartdigimkt.w3.w
    public boolean i() {
        return this.x.i();
    }

    @Override // com.smartdigimkt.w3.w
    public int j() {
        return this.x.j();
    }

    @Override // com.smartdigimkt.w3.w
    public int k() {
        return this.x.k();
    }

    @Override // com.smartdigimkt.w3.w
    public int l() {
        return this.x.l();
    }

    @Override // com.smartdigimkt.w3.w
    public g m() {
        return this.x.m();
    }

    @Override // com.smartdigimkt.w3.h
    public Looper n() {
        return this.x.n();
    }

    @Override // com.smartdigimkt.w3.w
    public int o() {
        return this.x.o();
    }

    @Override // com.smartdigimkt.w3.w
    public boolean p() {
        return this.x.p();
    }

    @Override // com.smartdigimkt.w3.w
    public void q() {
        this.E.i();
        this.x.q();
    }

    @Override // com.smartdigimkt.w3.w
    public int r() {
        return this.x.r();
    }

    @Override // com.smartdigimkt.w3.w
    public void release() {
        this.x.release();
        R();
        Surface surface = this.H;
        if (surface != null) {
            if (this.I) {
                surface.release();
            }
            this.H = null;
        }
        com.smartdigimkt.j4.s sVar = this.R;
        if (sVar != null) {
            sVar.a(this.E);
        }
    }

    @Override // com.smartdigimkt.w3.w
    public int s() {
        return this.x.s();
    }

    @Override // com.smartdigimkt.w3.w
    public int t() {
        return this.x.t();
    }

    @Override // com.smartdigimkt.w3.w
    public boolean u() {
        return this.x.u();
    }

    @Override // com.smartdigimkt.w3.w
    public com.smartdigimkt.j4.f0 v() {
        return this.x.v();
    }

    @Override // com.smartdigimkt.w3.w
    public int w() {
        return this.x.w();
    }

    @Override // com.smartdigimkt.w3.w
    public long x() {
        try {
            return this.x.x();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.smartdigimkt.w3.w
    @Nullable
    public Object y() {
        return this.x.y();
    }

    @Override // com.smartdigimkt.w3.w
    public e0 z() {
        return this.x.z();
    }

    public d0(b0 b0Var, com.smartdigimkt.m4.h hVar, p pVar, @Nullable com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar, a.C0906a c0906a, com.smartdigimkt.p4.c cVar) {
        b bVar = new b();
        this.z = bVar;
        this.A = new CopyOnWriteArraySet<>();
        this.B = new CopyOnWriteArraySet<>();
        CopyOnWriteArraySet<com.smartdigimkt.q4.h> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this.C = copyOnWriteArraySet;
        CopyOnWriteArraySet<com.smartdigimkt.y3.g> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
        this.D = copyOnWriteArraySet2;
        Handler handler = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.y = handler;
        y[] yVarArrA = b0Var.a(handler, bVar, bVar, bVar, gVar);
        this.w = yVarArrA;
        this.Q = 1.0f;
        this.O = 0;
        this.P = com.smartdigimkt.y3.b.e;
        this.J = 1;
        h hVarA = a(yVarArrA, hVar, pVar, cVar);
        this.x = hVarA;
        com.smartdigimkt.x3.a aVarA = c0906a.a(hVarA, cVar);
        this.E = aVarA;
        a((w.c) aVarA);
        copyOnWriteArraySet.add(aVarA);
        copyOnWriteArraySet2.add(aVarA);
        a((com.smartdigimkt.e4.f) aVarA);
        if (gVar instanceof com.smartdigimkt.a4.d) {
            ((com.smartdigimkt.a4.d) gVar).a(handler, aVarA);
        }
    }

    public final boolean Q() {
        if (j() == 3 && i()) {
            return true;
        }
        return false;
    }

    @Deprecated
    public void c(com.smartdigimkt.q4.h hVar) {
        this.C.retainAll(Collections.singleton(this.E));
        if (hVar != null) {
            a(hVar);
        }
    }

    @Override // com.smartdigimkt.w3.w.g
    public void b(int i) {
        this.J = i;
        for (y yVar : this.w) {
            if (yVar.e() == 2) {
                this.x.a(yVar).a(4).a(Integer.valueOf(i)).l();
            }
        }
    }

    @Override // com.smartdigimkt.w3.w
    public boolean d() {
        return this.x.d();
    }

    @Deprecated
    public void c(com.smartdigimkt.y3.g gVar) {
        this.D.retainAll(Collections.singleton(this.E));
        if (gVar != null) {
            a(gVar);
        }
    }

    @Override // com.smartdigimkt.w3.w
    public int d(int i) {
        return this.x.d(i);
    }

    @Override // com.smartdigimkt.w3.w.g
    public void a(Surface surface) {
        R();
        a(surface, false);
    }

    @Override // com.smartdigimkt.w3.w
    public void c(int i) {
        this.x.c(i);
    }

    @Override // com.smartdigimkt.w3.w
    public long e() {
        return this.x.e();
    }

    @Override // com.smartdigimkt.w3.w
    public void c(boolean z) {
        this.x.c(z);
        com.smartdigimkt.j4.s sVar = this.R;
        if (sVar != null) {
            sVar.a(this.E);
            this.R = null;
            this.E.j();
        }
    }

    @Override // com.smartdigimkt.w3.w.g
    public void a(SurfaceHolder surfaceHolder) {
        R();
        this.K = surfaceHolder;
        Surface surface = null;
        if (surfaceHolder == null) {
            a((Surface) null, false);
            return;
        }
        surfaceHolder.addCallback(this.z);
        Surface surface2 = surfaceHolder.getSurface();
        if (surface2 != null && surface2.isValid()) {
            surface = surface2;
        }
        a(surface, false);
    }

    @Override // com.smartdigimkt.w3.w.g
    public void b(Surface surface) {
        if (surface == null || surface != this.H) {
            return;
        }
        a((Surface) null);
    }

    @Override // com.smartdigimkt.w3.w
    public boolean c() {
        return this.x.c();
    }

    @Override // com.smartdigimkt.w3.w.g
    public void b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null || surfaceHolder != this.K) {
            return;
        }
        a((SurfaceHolder) null);
    }

    @Override // com.smartdigimkt.w3.w.g
    public void a(SurfaceView surfaceView) {
        a(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.smartdigimkt.w3.w.g
    public void a(TextureView textureView) {
        if (textureView == null || textureView != this.L) {
            return;
        }
        b((TextureView) null);
    }

    @Override // com.smartdigimkt.w3.w.g
    public void b(SurfaceView surfaceView) {
        b(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.smartdigimkt.w3.w.g
    public void b(TextureView textureView) {
        R();
        this.L = textureView;
        if (textureView == null) {
            a((Surface) null, true);
            return;
        }
        textureView.getSurfaceTextureListener();
        textureView.setSurfaceTextureListener(this.z);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        a(surfaceTexture != null ? new Surface(surfaceTexture) : null, true);
    }

    public void a(com.smartdigimkt.x3.b bVar) {
        this.E.a(bVar);
    }

    public void a(com.smartdigimkt.y3.b bVar) {
        this.P = bVar;
        for (y yVar : this.w) {
            if (yVar.e() == 1) {
                this.x.a(yVar).a(3).a(bVar).l();
            }
        }
    }

    public void b(com.smartdigimkt.x3.b bVar) {
        this.E.b(bVar);
    }

    @Override // com.smartdigimkt.w3.w.g
    public void b(com.smartdigimkt.q4.g gVar) {
        this.A.remove(gVar);
    }

    @Deprecated
    public void b(c cVar) {
        this.A.clear();
        if (cVar != null) {
            a((com.smartdigimkt.q4.g) cVar);
        }
    }

    public void a(float f) {
        this.Q = f;
        for (y yVar : this.w) {
            if (yVar.e() == 1) {
                this.x.a(yVar).a(2).a(Float.valueOf(f)).l();
            }
        }
    }

    @Deprecated
    public void b(com.smartdigimkt.e4.f fVar) {
        c(fVar);
    }

    @Deprecated
    public void b(com.smartdigimkt.q4.h hVar) {
        this.C.remove(hVar);
    }

    @Deprecated
    public void b(com.smartdigimkt.y3.g gVar) {
        this.D.remove(gVar);
    }

    @Deprecated
    public void a(@Nullable PlaybackParams playbackParams) {
        v vVar;
        if (playbackParams != null) {
            playbackParams.allowDefaults();
            vVar = new v(playbackParams.getSpeed(), playbackParams.getPitch());
        } else {
            vVar = null;
        }
        a(vVar);
    }

    @Override // com.smartdigimkt.w3.w
    public void b(w.c cVar) {
        this.x.b(cVar);
    }

    @Override // com.smartdigimkt.w3.w
    public void b(boolean z) {
        this.x.b(z);
    }

    @Override // com.smartdigimkt.w3.w
    public v b() {
        return this.x.b();
    }

    @Override // com.smartdigimkt.w3.w.g
    public void a(com.smartdigimkt.q4.g gVar) {
        this.A.add(gVar);
    }

    @Override // com.smartdigimkt.w3.h
    public void b(h.c... cVarArr) {
        this.x.b(cVarArr);
    }

    @Deprecated
    public void a(c cVar) {
        b((com.smartdigimkt.q4.g) cVar);
    }

    public void a(com.smartdigimkt.e4.f fVar) {
        this.B.add(fVar);
    }

    @Deprecated
    public void a(com.smartdigimkt.q4.h hVar) {
        this.C.add(hVar);
    }

    @Deprecated
    public void a(com.smartdigimkt.y3.g gVar) {
        this.D.add(gVar);
    }

    @Override // com.smartdigimkt.w3.w
    public void a(w.c cVar) {
        this.x.a(cVar);
    }

    @Override // com.smartdigimkt.w3.h
    public void a(com.smartdigimkt.j4.s sVar) {
        a(sVar, true, true);
    }

    @Override // com.smartdigimkt.w3.h
    public void a(com.smartdigimkt.j4.s sVar, boolean z, boolean z2) {
        com.smartdigimkt.j4.s sVar2 = this.R;
        if (sVar2 != sVar) {
            if (sVar2 != null) {
                sVar2.a(this.E);
                this.E.j();
            }
            sVar.a(this.y, this.E);
            this.R = sVar;
        }
        this.x.a(sVar, z, z2);
    }

    @Override // com.smartdigimkt.w3.w
    public void a(boolean z) {
        this.x.a(z);
    }

    @Override // com.smartdigimkt.w3.w
    public void a(int i) {
        this.E.i();
        this.x.a(i);
    }

    @Override // com.smartdigimkt.w3.w
    public void a(long j) {
        this.E.i();
        this.x.a(j);
    }

    @Override // com.smartdigimkt.w3.w
    public void a(int i, long j) {
        this.E.i();
        this.x.a(i, j);
    }

    @Override // com.smartdigimkt.w3.w
    public void a(@Nullable v vVar) {
        this.x.a(vVar);
    }

    @Override // com.smartdigimkt.w3.h
    public void a(@Nullable c0 c0Var) {
        this.x.a(c0Var);
    }

    @Override // com.smartdigimkt.w3.h
    public x a(x.b bVar) {
        return this.x.a(bVar);
    }

    @Override // com.smartdigimkt.w3.h
    public void a(h.c... cVarArr) {
        this.x.a(cVarArr);
    }

    public h a(y[] yVarArr, com.smartdigimkt.m4.h hVar, p pVar, com.smartdigimkt.p4.c cVar) {
        return new j(yVarArr, hVar, pVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Surface surface, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (y yVar : this.w) {
            if (yVar.e() == 2) {
                arrayList.add(this.x.a(yVar).a(1).a(surface).l());
            }
        }
        Surface surface2 = this.H;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((x) it.next()).a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                this.x.c(false);
            }
            if (this.I) {
                this.H.release();
            }
        }
        this.H = surface;
        this.I = z;
    }
}
