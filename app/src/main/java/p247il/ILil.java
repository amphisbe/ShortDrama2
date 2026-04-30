package p247il;

import iIi1.AbstractC3359il;
import iIi1.IL;
import iIlLiL.I1I;
import iIlLiL.IL1Iii;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil extends IiL {
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int m16401llL1ii(IL1Iii iL1Iii, float f) {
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
        return IL.I1I(AbstractC3359il.ILil(f2, 0.0f, 1.0f), ((Integer) iL1Iii.f30010ILil).intValue(), ((Integer) iL1Iii.f30007I1I).intValue());
    }

    public ILil(List list) {
        super(list);
    }

    public int LlLI1() {
        return m16401llL1ii(ILil(), m16390IL());
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer mo16393L11I(IL1Iii iL1Iii, float f) {
        return Integer.valueOf(m16401llL1ii(iL1Iii, f));
    }
}
