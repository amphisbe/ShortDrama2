package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.IiL;
import p18811.I1I;
import p259llii.AbstractC3814LLlI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iIi1 extends lIIiIlL {

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public char f17895iI1II;

    public final void IliI() {
        char[] cArr = this.f17933I1l;
        char c = cArr[1];
        this.f17895iI1II = c;
        if (c != '\\') {
            return;
        }
        char c2 = cArr[2];
        if (c2 == '\"') {
            this.f17895iI1II = '\"';
            return;
        }
        if (c2 == '\'') {
            this.f17895iI1II = '\'';
            return;
        }
        if (c2 == '\\') {
            this.f17895iI1II = '\\';
            return;
        }
        if (c2 == 'b') {
            this.f17895iI1II = '\b';
            return;
        }
        if (c2 == 'f') {
            this.f17895iI1II = '\f';
            return;
        }
        if (c2 == 'n') {
            this.f17895iI1II = '\n';
            return;
        }
        if (c2 == 'r') {
            this.f17895iI1II = '\r';
            return;
        }
        if (c2 == 't') {
            this.f17895iI1II = '\t';
            return;
        }
        int iI1I = AbstractC3814LLlI1.I1I(c2);
        char c3 = this.f17933I1l[3];
        if (c3 == '\'') {
            char c4 = (char) iI1I;
            this.f17895iI1II = c4;
            this.f32221I1LI11 = I1I.m15559l1IIi1(c4);
        } else {
            int iI1I2 = (iI1I * 8) + AbstractC3814LLlI1.I1I(c3);
            char c5 = this.f17933I1l[4];
            if (c5 != '\'') {
                iI1I2 = (iI1I2 * 8) + AbstractC3814LLlI1.I1I(c5);
            }
            this.f17895iI1II = (char) iI1I2;
        }
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: iL1丨1ll */
    public Lil mo14138iL11ll(C1187il c1187il) {
        return Lil.f32455Il1;
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: ii丨丨LL */
    public void mo14139iiLL() {
        this.f32221I1LI11 = I1I.m15559l1IIi1(this.f17895iI1II);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        if (z) {
            iiL.m13869llI11I(this.f32221I1LI11, this.f32222LIIiL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    public iIi1(char[] cArr, int i, int i2) {
        super(cArr, i, i2);
        IliI();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.LLii1I(this, c1187il);
        iL1Iii.Lil(this, c1187il);
    }
}
