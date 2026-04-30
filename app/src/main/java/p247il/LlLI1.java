package p247il;

import com.airbnb.lottie.model.DocumentData;
import iIlLiL.I1I;
import iIlLiL.ILil;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLI1 extends IiL {

    public class IL1Iii extends I1I {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ I1I f33622Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ ILil f19841IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ DocumentData f19843lLi1LL;

        public IL1Iii(ILil iLil, I1I i1i, DocumentData documentData) {
            this.f19841IL = iLil;
            this.f33622Ilil = i1i;
            this.f19843lLi1LL = documentData;
        }

        @Override // iIlLiL.I1I
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public DocumentData IL1Iii(ILil iLil) {
            this.f19841IL.m10163IiL(iLil.m10165lLi1LL(), iLil.IL1Iii(), ((DocumentData) iLil.m10164iILLL1()).f24610IL1Iii, ((DocumentData) iLil.ILil()).f24610IL1Iii, iLil.m10162IL(), iLil.I1I(), iLil.Ilil());
            String str = (String) this.f33622Ilil.IL1Iii(this.f19841IL);
            DocumentData documentData = (DocumentData) (iLil.I1I() == 1.0f ? iLil.ILil() : iLil.m10164iILLL1());
            this.f19843lLi1LL.IL1Iii(str, documentData.f24612ILil, documentData.f24609I1I, documentData.f3627IL, documentData.f24613Ilil, documentData.f3631lLi1LL, documentData.f3630iILLL1, documentData.f3628IiL, documentData.f3629L11I, documentData.f3632il, documentData.f24611ILL);
            return this.f19843lLi1LL;
        }
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public DocumentData mo16393L11I(iIlLiL.IL1Iii iL1Iii, float f) {
        Object obj;
        I1I i1i = this.f33613Ilil;
        if (i1i == null) {
            return (f != 1.0f || (obj = iL1Iii.f30007I1I) == null) ? (DocumentData) iL1Iii.f30010ILil : (DocumentData) obj;
        }
        float f2 = iL1Iii.f15268iILLL1;
        Float f3 = iL1Iii.f15265IiL;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        Object obj2 = iL1Iii.f30010ILil;
        DocumentData documentData = (DocumentData) obj2;
        Object obj3 = iL1Iii.f30007I1I;
        return (DocumentData) i1i.ILil(f2, fFloatValue, documentData, obj3 == null ? (DocumentData) obj2 : (DocumentData) obj3, f, m16390IL(), m16396lLi1LL());
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m16407llL1ii(I1I i1i) {
        super.m16389ILl(new IL1Iii(new ILil(), i1i, new DocumentData()));
    }

    public LlLI1(List list) {
        super(list);
    }
}
