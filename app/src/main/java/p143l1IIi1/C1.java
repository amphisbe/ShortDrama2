package p143l1IIi1;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import com.bumptech.glide.load.data.lLi1LL;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p049LIll.Lil;
import p143l1IIi1.iILLL1;
import p266.ILil;

/* JADX INFO: renamed from: l1IIi1丨.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C1 implements iILLL1, iILLL1.IL1Iii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public volatile Object f16851IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public volatile int f16852L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public volatile IL f31004LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public volatile I1I f16853LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final IiL f16854ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public volatile Lil.IL1Iii f16855lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final iILLL1.IL1Iii f16856;

    /* JADX INFO: renamed from: l1IIi1丨.丨丨丨1丨$IL1Iii */
    public class IL1Iii implements IL.IL1Iii {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Lil.IL1Iii f16857ill;

        public IL1Iii(Lil.IL1Iii iL1Iii) {
            this.f16857ill = iL1Iii;
        }

        @Override // com.bumptech.glide.load.data.IL.IL1Iii
        public void Ilil(Object obj) {
            if (C1.this.m12840iILLL1(this.f16857ill)) {
                C1.this.m12838IiL(this.f16857ill, obj);
            }
        }

        @Override // com.bumptech.glide.load.data.IL.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo2105lLi1LL(Exception exc) {
            if (C1.this.m12840iILLL1(this.f16857ill)) {
                C1.this.m12839L11I(this.f16857ill, exc);
            }
        }
    }

    @Override // p143l1IIi1.iILLL1.IL1Iii
    public void I1I(ILil iLil, Object obj, IL il2, DataSource dataSource, ILil iLil2) {
        this.f16856.I1I(iLil, obj, il2, this.f16855lliiI1.f22593I1I.I1I(), iLil);
    }

    @Override // p143l1IIi1.iILLL1
    public boolean IL1Iii() {
        if (this.f16851IIiI != null) {
            Object obj = this.f16851IIiI;
            this.f16851IIiI = null;
            try {
                if (!Ilil(obj)) {
                    return true;
                }
            } catch (IOException unused) {
                Log.isLoggable("SourceGenerator", 3);
            }
        }
        if (this.f16853LlIl != null && this.f16853LlIl.IL1Iii()) {
            return true;
        }
        this.f16853LlIl = null;
        this.f16855lliiI1 = null;
        boolean z = false;
        while (!z && m12841lLi1LL()) {
            List listM12791iILLL1 = this.f16854ill.m12791iILLL1();
            int i = this.f16852L11;
            this.f16852L11 = i + 1;
            this.f16855lliiI1 = (Lil.IL1Iii) listM12791iILLL1.get(i);
            if (this.f16855lliiI1 != null && (this.f16854ill.Ilil().I1I(this.f16855lliiI1.f22593I1I.I1I()) || this.f16854ill.I11li1(this.f16855lliiI1.f22593I1I.IL1Iii()))) {
                m12842il(this.f16855lliiI1);
                z = true;
            }
        }
        return z;
    }

    @Override // p143l1IIi1.iILLL1.IL1Iii
    public void ILil(ILil iLil, Exception exc, IL il2, DataSource dataSource) {
        this.f16856.ILil(iLil, exc, il2, this.f16855lliiI1.f22593I1I.I1I());
    }

    public final boolean Ilil(Object obj) throws Throwable {
        Throwable th;
        long jILil = p048LIl.iILLL1.ILil();
        boolean z = false;
        try {
            lLi1LL lli1llLil = this.f16854ill.Lil(obj);
            Object objIL1Iii = lli1llLil.IL1Iii();
            p266.IL1Iii iL1IiiM12794llL1ii = this.f16854ill.m12794llL1ii(objIL1Iii);
            lLi1LL lli1ll = new lLi1LL(iL1IiiM12794llL1ii, objIL1Iii, this.f16854ill.ILL());
            IL il2 = new IL(this.f16855lliiI1.f22594IL1Iii, this.f16854ill.LlLI1());
            p243iILLl.IL1Iii iL1IiiM12787IL = this.f16854ill.m12787IL();
            iL1IiiM12787IL.ILil(il2, lli1ll);
            if (Log.isLoggable("SourceGenerator", 2)) {
                il2.toString();
                Objects.toString(obj);
                Objects.toString(iL1IiiM12794llL1ii);
                p048LIl.iILLL1.IL1Iii(jILil);
            }
            if (iL1IiiM12787IL.IL1Iii(il2) != null) {
                this.f31004LLL = il2;
                this.f16853LlIl = new I1I(Collections.singletonList(this.f16855lliiI1.f22594IL1Iii), this.f16854ill, this);
                this.f16855lliiI1.f22593I1I.ILil();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f31004LLL);
                Objects.toString(obj);
            }
            try {
                this.f16856.I1I(this.f16855lliiI1.f22594IL1Iii, lli1llLil.IL1Iii(), this.f16855lliiI1.f22593I1I, this.f16855lliiI1.f22593I1I.I1I(), this.f16855lliiI1.f22594IL1Iii);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.f16855lliiI1.f22593I1I.ILil();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // p143l1IIi1.iILLL1.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public void mo12806IL() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m12838IiL(Lil.IL1Iii iL1Iii, Object obj) {
        ILL illIlil = this.f16854ill.Ilil();
        if (obj != null && illIlil.I1I(iL1Iii.f22593I1I.I1I())) {
            this.f16851IIiI = obj;
            this.f16856.mo12806IL();
        } else {
            iILLL1.IL1Iii iL1Iii2 = this.f16856;
            ILil iLil = iL1Iii.f22594IL1Iii;
            IL il2 = iL1Iii.f22593I1I;
            iL1Iii2.I1I(iLil, obj, il2, il2.I1I(), this.f31004LLL);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m12839L11I(Lil.IL1Iii iL1Iii, Exception exc) {
        iILLL1.IL1Iii iL1Iii2 = this.f16856;
        IL il2 = this.f31004LLL;
        IL il3 = iL1Iii.f22593I1I;
        iL1Iii2.ILil(il2, exc, il3, il3.I1I());
    }

    @Override // p143l1IIi1.iILLL1
    public void cancel() {
        Lil.IL1Iii iL1Iii = this.f16855lliiI1;
        if (iL1Iii != null) {
            iL1Iii.f22593I1I.cancel();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m12840iILLL1(Lil.IL1Iii iL1Iii) {
        Lil.IL1Iii iL1Iii2 = this.f16855lliiI1;
        return iL1Iii2 != null && iL1Iii2 == iL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m12841lLi1LL() {
        return this.f16852L11 < this.f16854ill.m12791iILLL1().size();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m12842il(Lil.IL1Iii iL1Iii) {
        this.f16855lliiI1.f22593I1I.mo2083IL(this.f16854ill.m12789Ll1(), new IL1Iii(iL1Iii));
    }

    public C1(IiL iiL, iILLL1.IL1Iii iL1Iii) {
        this.f16854ill = iiL;
        this.f16856 = iL1Iii;
    }
}
