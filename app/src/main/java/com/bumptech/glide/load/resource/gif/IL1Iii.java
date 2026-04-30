package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.IiL;
import i1.lLi1LL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p048LIl.ILL;
import p048LIl.Ll1;
import p266.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f24928I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p278LLlI1.IL1Iii f24929IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f24930ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Handler f24931ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public L11I f4567ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final p073L1l.IL f24932Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final com.bumptech.glide.L11I f4568IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f4569IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public C0180IL1Iii f24933Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f24934LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public C0180IL1Iii f4570Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IiL f4571L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f4572iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Bitmap f4573lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f4574lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f4575llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f4576lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public C0180IL1Iii f4577il;

    public class I1I implements Handler.Callback {
        public I1I() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                IL1Iii.this.m4291lIiI((C0180IL1Iii) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            IL1Iii.this.f4568IL.Ilil((C0180IL1Iii) message.obj);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.gif.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0180IL1Iii extends iIilII1.I1I {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final long f4579L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Bitmap f4580LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Handler f4581ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f4582;

        @Override // iIilII1.ILL
        public void onLoadCleared(Drawable drawable) {
            this.f4580LlIl = null;
        }

        public Bitmap IL1Iii() {
            return this.f4580LlIl;
        }

        @Override // iIilII1.ILL
        public void onResourceReady(Bitmap bitmap, lLi1LL lli1ll) {
            this.f4580LlIl = bitmap;
            this.f4581ill.sendMessageAtTime(this.f4581ill.obtainMessage(1, this), this.f4579L11);
        }

        public C0180IL1Iii(Handler handler, int i, long j) {
            this.f4581ill = handler;
            this.f4582 = i;
            this.f4579L11 = j;
        }
    }

    public interface ILil {
        void IL1Iii();
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.gif.IL1Iii$I丨L, reason: invalid class name */
    public interface IL {
    }

    public IL1Iii(com.bumptech.glide.ILil iLil, p278LLlI1.IL1Iii iL1Iii, int i, int i2, L11I l11i, Bitmap bitmap) {
        this(iLil.m4181lLi1LL(), com.bumptech.glide.ILil.I11li1(iLil.m4177IiL()), iL1Iii, null, m4285L11I(com.bumptech.glide.ILil.I11li1(iLil.m4177IiL()), i, i2), l11i, bitmap);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m4291lIiI(C0180IL1Iii c0180IL1Iii) {
        this.f4572iILLL1 = false;
        if (this.f24930ILL) {
            this.f24931ILil.obtainMessage(2, c0180IL1Iii).sendToTarget();
            return;
        }
        if (!this.f4576lLi1LL) {
            if (this.f4569IiL) {
                this.f24931ILil.obtainMessage(2, c0180IL1Iii).sendToTarget();
                return;
            } else {
                this.f24933Lil = c0180IL1Iii;
                return;
            }
        }
        if (c0180IL1Iii.IL1Iii() != null) {
            m4287ILl();
            C0180IL1Iii c0180IL1Iii2 = this.f4577il;
            this.f4577il = c0180IL1Iii;
            for (int size = this.f24928I1I.size() - 1; size >= 0; size--) {
                ((ILil) this.f24928I1I.get(size)).IL1Iii();
            }
            if (c0180IL1Iii2 != null) {
                this.f24931ILil.obtainMessage(2, c0180IL1Iii2).sendToTarget();
            }
        }
        m4290Ll1();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m4293llL1ii() {
        this.f4576lLi1LL = false;
    }

    @VisibleForTesting
    public void setOnEveryFrameReadyListener(@Nullable IL il2) {
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static p266.ILil m4286iILLL1() {
        return new p121ili11.IL(Double.valueOf(Math.random()));
    }

    public Bitmap I1I() {
        C0180IL1Iii c0180IL1Iii = this.f4577il;
        return c0180IL1Iii != null ? c0180IL1Iii.IL1Iii() : this.f4573lIiI;
    }

    public void IL1Iii() {
        this.f24928I1I.clear();
        m4287ILl();
        m4293llL1ii();
        C0180IL1Iii c0180IL1Iii = this.f4577il;
        if (c0180IL1Iii != null) {
            this.f4568IL.Ilil(c0180IL1Iii);
            this.f4577il = null;
        }
        C0180IL1Iii c0180IL1Iii2 = this.f4570Ll1;
        if (c0180IL1Iii2 != null) {
            this.f4568IL.Ilil(c0180IL1Iii2);
            this.f4570Ll1 = null;
        }
        C0180IL1Iii c0180IL1Iii3 = this.f24933Lil;
        if (c0180IL1Iii3 != null) {
            this.f4568IL.Ilil(c0180IL1Iii3);
            this.f24933Lil = null;
        }
        this.f24929IL1Iii.clear();
        this.f24930ILL = true;
    }

    public int ILL() {
        return this.f4575llL1ii;
    }

    public ByteBuffer ILil() {
        return this.f24929IL1Iii.getData().asReadOnlyBuffer();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m4287ILl() {
        Bitmap bitmap = this.f4573lIiI;
        if (bitmap != null) {
            this.f24932Ilil.I1I(bitmap);
            this.f4573lIiI = null;
        }
    }

    public Bitmap Ilil() {
        return this.f4573lIiI;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m4288IL() {
        C0180IL1Iii c0180IL1Iii = this.f4577il;
        if (c0180IL1Iii != null) {
            return c0180IL1Iii.f4582;
        }
        return -1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m4289IiL() {
        return this.f4574lIlii;
    }

    public final void LlLI1() {
        if (this.f4576lLi1LL) {
            return;
        }
        this.f4576lLi1LL = true;
        this.f24930ILL = false;
        m4290Ll1();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m4290Ll1() {
        if (!this.f4576lLi1LL || this.f4572iILLL1) {
            return;
        }
        if (this.f4569IiL) {
            ILL.IL1Iii(this.f24933Lil == null, "Pending target must be null when starting from the first frame");
            this.f24929IL1Iii.ILil();
            this.f4569IiL = false;
        }
        C0180IL1Iii c0180IL1Iii = this.f24933Lil;
        if (c0180IL1Iii != null) {
            this.f24933Lil = null;
            m4291lIiI(c0180IL1Iii);
            return;
        }
        this.f4572iILLL1 = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f24929IL1Iii.mo17148IiL());
        this.f24929IL1Iii.mo17150lLi1LL();
        this.f4570Ll1 = new C0180IL1Iii(this.f24931ILil, this.f24929IL1Iii.I1I(), jUptimeMillis);
        this.f4571L11I.IL1Iii(p184li11.IL.m14008i(m4286iILLL1())).m4199iIIi1(this.f24929IL1Iii).m4195IL1iLI(this.f4570Ll1);
    }

    public void iIi1(ILil iLil) {
        this.f24928I1I.remove(iLil);
        if (this.f24928I1I.isEmpty()) {
            m4293llL1ii();
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m4292lIlii(ILil iLil) {
        if (this.f24930ILL) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f24928I1I.contains(iLil)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f24928I1I.isEmpty();
        this.f24928I1I.add(iLil);
        if (zIsEmpty) {
            LlLI1();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m4294lLi1LL() {
        return this.f24929IL1Iii.mo17149iILLL1();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m4295il() {
        return this.f24929IL1Iii.mo17147IL() + this.f24934LlLI1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static IiL m4285L11I(com.bumptech.glide.L11I l11i, int i, int i2) {
        return l11i.ILil().IL1Iii(((p184li11.IL) ((p184li11.IL) p184li11.IL.IIi1II(p143l1IIi1.ILL.f30920ILil).m13973Li1IL1(true)).m13984iil1(true)).m13981iI1LI(i, i2));
    }

    public void Lil(L11I l11i, Bitmap bitmap) {
        this.f4567ILl = (L11I) ILL.m2054IL(l11i);
        this.f4573lIiI = (Bitmap) ILL.m2054IL(bitmap);
        this.f4571L11I = this.f4571L11I.IL1Iii(new p184li11.IL().m13978iI1L1Ll(l11i));
        this.f24934LlLI1 = Ll1.m2064IiL(bitmap);
        this.f4575llL1ii = bitmap.getWidth();
        this.f4574lIlii = bitmap.getHeight();
    }

    public IL1Iii(p073L1l.IL il2, com.bumptech.glide.L11I l11i, p278LLlI1.IL1Iii iL1Iii, Handler handler, IiL iiL, L11I l11i2, Bitmap bitmap) {
        this.f24928I1I = new ArrayList();
        this.f4568IL = l11i;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new I1I()) : handler;
        this.f24932Ilil = il2;
        this.f24931ILil = handler;
        this.f4571L11I = iiL;
        this.f24929IL1Iii = iL1Iii;
        Lil(l11i2, bitmap);
    }
}
