package p247il;

import iIi1.AbstractC3359il;
import iIlLiL.I1I;
import iIlLiL.IL;
import iIlLiL.IL1Iii;
import java.util.List;

/* JADX INFO: renamed from: 丨il.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lIiI extends IiL {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final IL f19845L11I;

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public IL mo16393L11I(IL1Iii iL1Iii, float f) {
        Object obj;
        float f2;
        Object obj2 = iL1Iii.f30010ILil;
        if (obj2 == null || (obj = iL1Iii.f30007I1I) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        IL il2 = (IL) obj2;
        IL il3 = (IL) obj;
        I1I i1i = this.f33613Ilil;
        if (i1i != null) {
            f2 = f;
            IL il4 = (IL) i1i.ILil(iL1Iii.f15268iILLL1, iL1Iii.f15265IiL.floatValue(), il2, il3, f2, Ilil(), m16396lLi1LL());
            if (il4 != null) {
                return il4;
            }
        } else {
            f2 = f;
        }
        this.f19845L11I.m10166IL(AbstractC3359il.m10141L11I(il2.ILil(), il3.ILil(), f2), AbstractC3359il.m10141L11I(il2.I1I(), il3.I1I(), f2));
        return this.f19845L11I;
    }

    public lIiI(List list) {
        super(list);
        this.f19845L11I = new IL();
    }
}
