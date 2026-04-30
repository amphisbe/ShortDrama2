package p135ii1LI1;

import Il1iLLi.LiL1;
import L1IIlli.LlLI1;
import L1IIlli.lIiI;
import LlIII.InterfaceC0066;
import liLi.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.env.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.core.C3748LLlI1;
import p149lIIlil.IL1Iii;
import p165lil.LlIl;
import p18811.AbstractC3760il;
import p18811.IL;
import p18811.ILL;
import p259llii.iILLL1;

/* JADX INFO: renamed from: i丨i1丨LI1.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class lIlii extends IL1Iii implements ILL, InterfaceC0066 {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public iILLL1 f16100IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public IL f16101L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public lIiI f16102LlIl;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public IL1Iii f16103lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public C3742il f16104;

    @Override // p18811.ILL
    public void IL1Iii(iILLl[] iilllArr, LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        iILLl iilllLI11 = iilllArr[0];
        while (iilllLI11.LI11() != null) {
            iilllLI11 = iilllLI11.LI11();
        }
        ILil((org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii) ((C3748LLlI1) iilllLI11).m152031iIl().m14463lIiI(), iL1Iii);
    }

    @Override // p18811.ILL
    /* JADX INFO: renamed from: I丨L */
    public /* synthetic */ void mo1634IL(l lVar, C3742il c3742il) {
        AbstractC3760il.IL1Iii(this, lVar, c3742il);
    }

    @Override // p18811.ILL
    public void I1I(Lil lil, LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        this.f16104.m14924LlLLL(lil, liL1, iL1Iii);
    }

    @Override // p18811.ILL
    public void ILil(org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii lilii, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        L11I l11iM16875Il1 = this.f16100IIiI.m16875Il1(lilii, new L1IIlli.IL(lilii, 1, 1, this.f16101L11.f19126llL1ii));
        this.f16104.m14929iILLL1(l11iM16875Il1, iL1Iii);
        this.f16104.m14921Ll1(l11iM16875Il1, true);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m110341() {
        char[] cArrI1I;
        char[] charArray;
        String strM17119lLi1LL = this.f16061ill.m17119lLi1LL();
        LlLI1 llLI1Ilil = this.f16061ill.Ilil();
        if (llLI1Ilil == null) {
            new LlIl(strM17119lLi1LL);
            iI1Lll.Lil.I1I();
            throw null;
        }
        llLI1Ilil.m1586Ii111(this.f16102LlIl);
        try {
            cArrI1I = this.f16061ill.I1I();
        } catch (Exception unused) {
            cArrI1I = null;
        }
        try {
            charArray = strM17119lLi1LL.toCharArray();
        } catch (Exception unused2) {
            charArray = null;
        }
        if (cArrI1I == null || charArray == null) {
            return;
        }
        IL1Iii iL1Iii = new IL1Iii(cArrI1I, charArray);
        this.f16103lliiI1 = iL1Iii;
        try {
            if (llLI1Ilil.m1593LlliII(iL1Iii, true, null).I1IILIIL()) {
                this.f16061ill.m17116IiL();
            }
        } catch (Exception e) {
            if (I1I.f17103ILLIi) {
                e.printStackTrace();
            }
        }
    }

    public lIlii(p274Il1.I1I i1i) {
        super(i1i);
        this.f16102LlIl = new iIi1(this);
    }
}
