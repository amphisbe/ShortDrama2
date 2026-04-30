package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.C3377ill;
import iiiL.LI11;
import iiiL.iI1LI;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LIll;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.core.C3743ILl;
import p172ll1lLI.IL;
import p172ll1lLI.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iIi1 extends LI11 {

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final LIll[] f18754iI1iI = new LIll[0];

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public IL1Iii f32716LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public IL1Iii f18755lliiI1;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static void m15113iI1LI(String[] strArr, lLi1LL lli1ll) {
        for (int length = strArr.length - 1; length > 0; length--) {
            if (lli1ll.m13665IL(strArr, length) == null) {
                String[] strArr2 = new String[length];
                System.arraycopy(strArr, 0, strArr2, 0, length);
                lli1ll.m13666L11I(strArr2, f18754iI1iI);
                strArr = strArr2;
            }
        }
    }

    public void LIlLi() {
        this.f18755lliiI1 = null;
        this.f32716LLL = null;
    }

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Map f32717I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public LIll[] f32718IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public lLi1LL f32719ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Map f18756IL;

        public IL1Iii(LIll[] lIllArr, Map map, Map map2) {
            this.f32718IL1Iii = lIllArr;
            this.f18756IL = map;
            this.f32717I1I = map2;
        }
    }

    public IL1Iii ILI1Ll(lIlii lilii, boolean z) {
        LIll[] lIllArrM15153LllL;
        IL1Iii iL1Iii = z ? this.f32716LLL : this.f18755lliiI1;
        if (iL1Iii != null) {
            LIll[] lIllArr = iL1Iii.f32718IL1Iii;
            int length = lIllArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                LlLLL llLLLMo14419i11LL = lIllArr[i].mo14419i11LL();
                if (llLLLMo14419i11LL != this && !llLLLMo14419i11LL.exists()) {
                    iL1Iii = null;
                    break;
                }
                i++;
            }
        }
        if (iL1Iii != null) {
            return iL1Iii;
        }
        HashMap map = new HashMap(3);
        try {
            lIllArrM15153LllL = lilii.m15153LllL(map, z);
        } catch (JavaModelException unused) {
            lIllArrM15153LllL = new LIll[0];
            map.clear();
        }
        LIll[] lIllArr2 = lIllArrM15153LllL;
        Map map2 = JavaModelManager.m15021().f18709LLlI1.f18765IiL;
        HashMap map3 = new HashMap();
        int length2 = lIllArr2.length;
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        for (int i2 = 0; i2 < length2; i2++) {
            LIll lIll = lIllArr2[i2];
            C3743ILl.ILil iLil = (C3743ILl.ILil) map2.get(lIll.getPath());
            if (iLil == null || iLil.f32644I1I.equals(lilii)) {
                LIll lIll2 = (LIll) javaModelManagerM15021.llI(lIll);
                lIllArr2[i2] = lIll2;
                IL il2 = new IL();
                m151141iIl(lIll2, il2);
                map3.put(lIll2, il2);
            }
        }
        IL1Iii iL1Iii2 = new IL1Iii(lIllArr2, map, map3);
        if (z) {
            this.f32716LLL = iL1Iii2;
        } else {
            this.f18755lliiI1 = iL1Iii2;
        }
        return iL1Iii2;
    }

    public llliI LII(lIlii lilii, org.greenrobot.eclipse.jdt.core.LlLI1[] llLI1Arr, boolean z) {
        IL il2;
        iIi1 iii1 = this;
        boolean z2 = z;
        IL1Iii iL1IiiILI1Ll = iii1.ILI1Ll(lilii, z2);
        if (iL1IiiILI1Ll.f32719ILil == null) {
            Map map = JavaModelManager.m15021().f18709LLlI1.f18765IiL;
            LIll[] lIllArr = iL1IiiILI1Ll.f32718IL1Iii;
            int length = lIllArr.length;
            lLi1LL lli1ll = new lLi1LL();
            int i = 0;
            while (i < length) {
                LIll lIll = lIllArr[i];
                C3743ILl.ILil iLil = (C3743ILl.ILil) map.get(lIll.getPath());
                lIlii lilii2 = iLil == null ? lilii : iLil.f32644I1I;
                if (lilii2.equals(lilii)) {
                    il2 = (IL) iL1IiiILI1Ll.f32717I1I.get(lIll);
                } else {
                    try {
                        il2 = (IL) lilii2.L11LlL(z2).f32717I1I.get(lIll);
                    } catch (JavaModelException unused) {
                    }
                }
                if (il2 == null) {
                    il2 = new IL();
                    iii1.m151141iIl(lIll, il2);
                }
                for (Object[] objArr : il2.f17441ill) {
                    String[] strArr = (String[]) objArr;
                    if (strArr != null) {
                        Object objILil = lli1ll.ILil(strArr);
                        if (objILil == null || objILil == f18754iI1iI) {
                            lli1ll.m13666L11I(strArr, lIll);
                            m15113iI1LI(strArr, lli1ll);
                        } else if (objILil instanceof C1) {
                            lli1ll.m13666L11I(strArr, new LIll[]{(C1) objILil, lIll});
                        } else {
                            LIll[] lIllArr2 = (LIll[]) objILil;
                            int length2 = lIllArr2.length;
                            LIll[] lIllArr3 = new LIll[length2 + 1];
                            System.arraycopy(lIllArr2, 0, lIllArr3, 0, length2);
                            lIllArr3[length2] = lIll;
                            lli1ll.m13666L11I(strArr, lIllArr3);
                        }
                    }
                }
                i++;
                iii1 = this;
                z2 = z;
            }
            iL1IiiILI1Ll.f32719ILil = lli1ll;
        }
        return new llliI(lilii, iL1IiiILI1Ll.f32718IL1Iii, iL1IiiILI1Ll.f32719ILil, llLI1Arr, iL1IiiILI1Ll.f18756IL);
    }

    public iIi1() {
        this.f15568IIiI = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final void m151141iIl(LIll lIll, IL il2) {
        org.greenrobot.eclipse.jdt.core.I11L[] children;
        LI11 ii1li;
        try {
            if (!lIll.isOpen()) {
                if (lIll.mo14462iILilI()) {
                    ii1li = new C3377ill();
                } else {
                    ii1li = new iI1LI();
                }
                ((LlLI1) lIll).lI11lLL();
                ((C1) lIll).l11(ii1li, null);
                children = ii1li.f15571;
            } else {
                children = lIll.getChildren();
            }
            for (org.greenrobot.eclipse.jdt.core.I11L i11l : children) {
                if (i11l instanceof l) {
                    il2.IL1Iii(((l) i11l).f32770iIilII1);
                }
            }
        } catch (JavaModelException unused) {
        }
    }
}
