package p185lil;

import Il1iLLi.AbstractC1185IiIi;
import Il1iLLi.AbstractC1188ili;
import Il1iLLi.InterfaceC1178LlIl;
import Il1iLLi.L11;
import Il1iLLi.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortMethod;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class I1IILIIL extends lI1I1 implements InterfaceC1178LlIl {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public I1I f17825I1l;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public Lil f17826iI1II;

    public abstract char[][] I1i1LL1();

    @Override // Il1iLLi.InterfaceC1178LlIl
    public IiL Ilil(AbstractC1188ili abstractC1188ili) {
        return null;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo695L111(int i) {
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean iIlLiL() {
        return false;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨II */
    public /* synthetic */ int mo698lIII() {
        return L11.ILil(this);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public /* synthetic */ int llliI() {
        return L11.IL1Iii(this);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean IL1Iii() {
        I1I i1i = this.f17825I1l;
        return i1i == null || (i1i instanceof AbstractC3741ILl);
    }

    @Override // p185lil.lI1I1
    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public LlLLL mo14043IlLLl() {
        if ((this.f18149lILiL & 7) == 1) {
            return mo14044LilI();
        }
        return null;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: I丨iL */
    public void mo694IiL(AbstractC3741ILl abstractC3741ILl) {
        if (abstractC3741ILl == null) {
            return;
        }
        this.f17826iI1II = abstractC3741ILl;
    }

    @Override // p185lil.lI1I1
    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public LlLLL mo14044LilI() {
        return (LlLLL) this.f17825I1l;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public boolean mo14045LllI11() {
        return this.f17825I1l instanceof AbstractC3741ILl;
    }

    public void illl(AbstractC1185IiIi abstractC1185IiIi, AbstractC1188ili abstractC1188ili) {
        if ((this.f18149lILiL & 524288) == 0 || abstractC1185IiIi.m831LlLLL() || abstractC1185IiIi.m8341()) {
            return;
        }
        abstractC1188ili.mo559IlL1ll1().m16057iILiiLl(abstractC1185IiIi, this);
        throw new AbortMethod(abstractC1188ili.Li().f18235Ill, null);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: 丨lL */
    public void mo701lL(int i) {
        int i2 = this.f18149lILiL & (-8161);
        this.f18149lILiL = i2;
        if (i > 0) {
            this.f18149lILiL = ((i & 255) << 5) | i2;
        }
    }

    public I1IILIIL() {
        this.f18149lILiL |= 7;
    }
}
