package p247il;

import iIi1.AbstractC3359il;
import iIlLiL.I1I;
import iIlLiL.IL1Iii;
import java.util.List;

/* JADX INFO: renamed from: 丨il.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL extends IiL {
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public float m16404llL1ii(IL1Iii iL1Iii, float f) {
        float f2;
        if (iL1Iii.f30010ILil == null || iL1Iii.f30007I1I == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        I1I i1i = this.f33613Ilil;
        if (i1i != null) {
            f2 = f;
            Float f3 = (Float) i1i.ILil(iL1Iii.f15268iILLL1, iL1Iii.f15265IiL.floatValue(), (Float) iL1Iii.f30010ILil, (Float) iL1Iii.f30007I1I, f2, Ilil(), m16396lLi1LL());
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        return AbstractC3359il.m10141L11I(iL1Iii.m10161lLi1LL(), iL1Iii.I1I(), f2);
    }

    public IL(List list) {
        super(list);
    }

    public float LlLI1() {
        return m16404llL1ii(ILil(), m16390IL());
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Float mo16393L11I(IL1Iii iL1Iii, float f) {
        return Float.valueOf(m16404llL1ii(iL1Iii, f));
    }
}
