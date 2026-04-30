package ilililIi;

import ilililIi.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL1Iii implements ILil {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ILil.L11I f15818IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ILil.IL1Iii f15819L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ILil.IL f30437LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ILil.iILLL1 f15820LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILil.lLi1LL f15821ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public ILil.I1I f15822lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ILil.InterfaceC1063ILil f15823;

    @Override // ilililIi.ILil
    public final void setOnTimedTextListener(ILil.IiL iiL) {
    }

    public final void I1I() {
        ILil.InterfaceC1063ILil interfaceC1063ILil = this.f15823;
        if (interfaceC1063ILil != null) {
            interfaceC1063ILil.mo10703LlLLL(this);
        }
    }

    public final boolean Ilil(int i, int i2) {
        ILil.IL il2 = this.f30437LLL;
        return il2 != null && il2.iIlLiL(this, i, i2);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m10698IL(int i, int i2) {
        ILil.I1I i1i = this.f15822lliiI1;
        return i1i != null && i1i.mo10702lIlii(this, i, i2);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m10699IiL(int i, int i2, int i3, int i4) {
        ILil.L11I l11i = this.f15818IIiI;
        if (l11i != null) {
            l11i.mo10704IiL(this, i, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m10700iILLL1() {
        ILil.iILLL1 iilll1 = this.f15820LlIl;
        if (iilll1 != null) {
            iilll1.I11li1(this);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10701lLi1LL() {
        ILil.lLi1LL lli1ll = this.f15821ill;
        if (lli1ll != null) {
            lli1ll.Lil(this);
        }
    }

    @Override // ilililIi.ILil
    public final void setOnBufferingUpdateListener(ILil.IL1Iii iL1Iii) {
        this.f15819L11 = iL1Iii;
    }

    @Override // ilililIi.ILil
    public final void setOnCompletionListener(ILil.InterfaceC1063ILil interfaceC1063ILil) {
        this.f15823 = interfaceC1063ILil;
    }

    @Override // ilililIi.ILil
    public final void setOnErrorListener(ILil.I1I i1i) {
        this.f15822lliiI1 = i1i;
    }

    @Override // ilililIi.ILil
    public final void setOnInfoListener(ILil.IL il2) {
        this.f30437LLL = il2;
    }

    @Override // ilililIi.ILil
    public final void setOnPreparedListener(ILil.lLi1LL lli1ll) {
        this.f15821ill = lli1ll;
    }

    @Override // ilililIi.ILil
    public final void setOnSeekCompleteListener(ILil.iILLL1 iilll1) {
        this.f15820LlIl = iilll1;
    }

    @Override // ilililIi.ILil
    public final void setOnVideoSizeChangedListener(ILil.L11I l11i) {
        this.f15818IIiI = l11i;
    }
}
