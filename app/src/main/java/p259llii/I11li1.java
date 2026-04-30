package p259llii;

import p185lil.C3710lL;
import p185lil.IIi;
import p185lil.LI11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class I11li1 extends iIi1 {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public lIlii[] f19956IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f19957L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public lIiI f19958iILLL1;

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il ILil(IIi iIi, int i) {
        this.f19958iILLL1 = new lIiI(iIi, this, i);
        return this;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public LI11 m16507() {
        LI11 li11 = (LI11) this.f20157lLi1LL;
        lIiI liii = this.f19958iILLL1;
        if (liii != null) {
            li11.f32031LlIILI = liii.m16889LLlI1();
        }
        int i = this.f19957L11I;
        if (i <= 0) {
            return li11;
        }
        C3710lL[] c3710lLArr = li11.f32032ii1IlLLL;
        int length = c3710lLArr != null ? c3710lLArr.length : 0;
        C3710lL[] c3710lLArr2 = new C3710lL[i + length];
        if (length > 0) {
            System.arraycopy(c3710lLArr, 0, c3710lLArr2, 0, length);
        }
        if (this.f19957L11I <= 0) {
            li11.f32032ii1IlLLL = c3710lLArr2;
            return li11;
        }
        lIlii lilii = this.f19956IiL[0];
        throw null;
    }

    public I11li1(LI11 li11, AbstractC3813il abstractC3813il, int i) {
        super(li11, abstractC3813il, i);
        this.f19957L11I = 0;
    }

    @Override // p259llii.iIi1, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void mo16506lIII() {
        m16507();
    }
}
