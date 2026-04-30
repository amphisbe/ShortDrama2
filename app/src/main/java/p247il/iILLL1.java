package p247il;

import iIi1.AbstractC3359il;
import iIlLiL.I1I;
import iIlLiL.IL1Iii;
import java.util.List;

/* JADX INFO: renamed from: 丨il.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iILLL1 extends IiL {
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int m16411llL1ii(IL1Iii iL1Iii, float f) {
        float f2;
        if (iL1Iii.f30010ILil == null || iL1Iii.f30007I1I == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        I1I i1i = this.f33613Ilil;
        if (i1i != null) {
            f2 = f;
            Integer num = (Integer) i1i.ILil(iL1Iii.f15268iILLL1, iL1Iii.f15265IiL.floatValue(), (Integer) iL1Iii.f30010ILil, (Integer) iL1Iii.f30007I1I, f2, Ilil(), m16396lLi1LL());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f2 = f;
        }
        return AbstractC3359il.m10144il(iL1Iii.m10160iILLL1(), iL1Iii.m10158IL(), f2);
    }

    public iILLL1(List list) {
        super(list);
    }

    public int LlLI1() {
        return m16411llL1ii(ILil(), m16390IL());
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer mo16393L11I(IL1Iii iL1Iii, float f) {
        return Integer.valueOf(m16411llL1ii(iL1Iii, f));
    }
}
