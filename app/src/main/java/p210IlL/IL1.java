package p210IlL;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;
import org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL;
import p2841.AbstractC3824IiL;
import p2841.AbstractC3828Ll1;
import p2841.C3851I;
import p2841.L1li1;
import p2841.LIl;
import p2841.LIlLi;
import p2841.iI;
import p2841.iIi1;
import p2841.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1 extends AbstractC3828Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f33165IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lI11lLL f33166ILil;

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(C3851I c3851i) {
        if (c3851i.m17318lIlii().m17302ILl() == 0) {
            return;
        }
        I1I(c3851i, c3851i.m17718lIIiIlL(), c3851i.ill1LI1l(), this.f33166ILil.f33258LLii1I);
    }

    public final void I1I(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, List list, String str) {
        int iM15304Ll1 = abstractC3824IiL2 == null ? this.f33165IL1Iii.m15304Ll1(abstractC3824IiL, 49) : this.f33165IL1Iii.m15316il(abstractC3824IiL2, 49);
        int iLL1IL = this.f33165IL1Iii.LL1IL(abstractC3824IiL, 33);
        ILil(iM15304Ll1, iLL1IL, iLL1IL, list, str);
    }

    public final void ILil(int i, int i2, int i3, List list, String str) {
        if ("one_line_never".equals(str)) {
            return;
        }
        if ("one_line_if_empty".equals(str) && !list.isEmpty()) {
            return;
        }
        if ("one_line_if_single_item".equals(str) && list.size() > 1) {
            return;
        }
        if ("one_line_preserve".equals(str)) {
            lLi1LL lli1ll = this.f33165IL1Iii;
            if (lli1ll.Ilil(lli1ll.LlLI1(i), this.f33165IL1Iii.LlLI1(i3)) > 0) {
                return;
            }
        }
        Set<Integer> set = (Set) list.stream().map(new Function() { // from class: 丨IlL丨.Lll丨I11
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(this.f33176IL1Iii.f33165IL1Iii.m15304Ll1((AbstractC3824IiL) obj, -1));
            }
        }).collect(Collectors.toSet());
        int i4 = i + 1;
        set.add(Integer.valueOf(i4));
        set.add(Integer.valueOf(i2));
        Token tokenLlLI1 = this.f33165IL1Iii.LlLI1(i);
        int iM15317lL = this.f33165IL1Iii.m15317lL(i);
        int iIIlLiL = this.f33165IL1Iii.iIlLiL(tokenLlLI1, iM15317lL) + iM15317lL;
        int i5 = i4;
        while (true) {
            if (i5 > i3) {
                if (!list.isEmpty()) {
                    if (((AbstractC3824IiL) list.get(0)).m17318lIlii().m17318lIlii() instanceof LIlLi) {
                        iIIlLiL -= iM15317lL;
                    }
                    if (iIIlLiL > this.f33166ILil.f19425LlllL) {
                        return;
                    }
                }
                for (Integer num : set) {
                    this.f33165IL1Iii.LlLI1(num.intValue() - 1).I1I();
                    Token tokenLlLI12 = this.f33165IL1Iii.LlLI1(num.intValue());
                    tokenLlLI12.m15274IL();
                    if (!list.isEmpty()) {
                        tokenLlLI12.m15275L11();
                    }
                }
                return;
            }
            Token tokenLlLI13 = this.f33165IL1Iii.LlLI1(i5);
            int iIlil = this.f33165IL1Iii.Ilil(tokenLlLI1, tokenLlLI13);
            if (this.f33166ILil.f33286iI1ILI > 0 && iIlil > 1) {
                return;
            }
            boolean z = tokenLlLI1.I11L() || tokenLlLI13.llliI();
            if (tokenLlLI1.iIi1() || tokenLlLI13.iIi1()) {
                if (iIlil > 0) {
                    return;
                }
                char cI1I = this.f33165IL1Iii.I1I(tokenLlLI13.f32804IL1Iii - 1);
                z = z || cI1I == ' ' || cI1I == '\t';
            }
            if (tokenLlLI1.m15286lIiI() > 0 || tokenLlLI13.m15272ILl() > 0) {
                if (!set.contains(Integer.valueOf(i5))) {
                    return;
                } else {
                    z = (!z && i5 == i2 && i5 == i4) ? false : true;
                }
            }
            if (z) {
                iIIlLiL++;
            }
            iIIlLiL += this.f33165IL1Iii.iIlLiL(tokenLlLI13, iIIlLiL);
            i5++;
            tokenLlLI1 = tokenLlLI13;
        }
    }

    public IL1(lLi1LL lli1ll, lI11lLL li11lll) {
        this.f33165IL1Iii = lli1ll;
        this.f33166ILil = li11lll;
    }

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(iI iIVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(iIVar.ill1LI1l());
        arrayList.addAll(iIVar.m17445iI1LI());
        I1I(iIVar, iIVar.m17718lIIiIlL(), arrayList, this.f33166ILil.f19374IiL);
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean preVisit2(AbstractC3824IiL abstractC3824IiL) {
        boolean z;
        if ((abstractC3824IiL.m17317lIiI() & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(llL1ii lll1ii) {
        I1I(lll1ii, lll1ii.m17718lIIiIlL(), lll1ii.ill1LI1l(), this.f33166ILil.f33314l1ILIl);
    }

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(iIi1 iii1) {
        if (iii1.m17318lIlii() instanceof LIl) {
            I1I(iii1, null, iii1.iI(), this.f33166ILil.f33243LIIIiI);
        } else {
            I1I(iii1, null, iii1.iI(), this.f33166ILil.f33231Ili);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    @Override // p2841.AbstractC3828Ll1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void endVisit(p2841.LlLLL r11) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p210IlL.IL1.endVisit(丨丨丨1.L丨lLLL):void");
    }

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(L1li1 l1li1) {
        I1I(l1li1, l1li1.m17352I(), l1li1.m17354iILilI(), this.f33166ILil.f33258LLii1I);
    }
}
