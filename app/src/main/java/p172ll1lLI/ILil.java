package p172ll1lLI;

import L1IIlli.iILLL1;
import java.util.Locale;
import java.util.Map;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3735il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import p046LIIi.IL1Iii;
import p077Li1.LlLLL;
import p18811.IL;
import p234LI.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public C3696il f31618IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f31619ILil;

    public ILL I1I(char[] cArr, int i, int i2, Map map, boolean z) {
        if (cArr == null) {
            throw new IllegalArgumentException();
        }
        IL il2 = new IL(map);
        LlLI1 llLI1 = new LlLI1(iILLL1.m1617IL(), il2, new p234LI.ILil(Locale.getDefault()));
        I1I i1i = new I1I(llLI1, false);
        L1IIlli.IL il3 = new L1IIlli.IL(new LlLLL(cArr, "", il2.f19108Ll1), 0, 0, il2.f19126llL1ii);
        L11I l11i = new L11I(llLI1, il3, cArr.length);
        ILL illLli = i1i.lli(cArr, i, i2, l11i, true);
        if (z) {
            this.f31618IL1Iii = IL1Iii(il3, l11i.f32308ii1IlLLL);
        }
        return illLli;
    }

    public final C3696il IL1Iii(L1IIlli.IL il2, int[][] iArr) {
        IL1Iii[] iL1IiiArr;
        int i = il2.f22095I1I;
        if (i != 0) {
            iL1IiiArr = il2.f22096IL1Iii;
            if (iL1IiiArr.length != i) {
                IL1Iii[] iL1IiiArr2 = new IL1Iii[i];
                System.arraycopy(iL1IiiArr, 0, iL1IiiArr2, 0, i);
                iL1IiiArr = iL1IiiArr2;
            }
        } else {
            iL1IiiArr = null;
        }
        return new C3696il(iL1IiiArr, il2.m1563IiL(), iArr);
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii[] ILil(char[] cArr, int i, int i2, Map map, boolean z, boolean z2) {
        if (cArr == null) {
            throw new IllegalArgumentException();
        }
        IL il2 = new IL(map);
        il2.f19104LIl = this.f31619ILil;
        LlLI1 llLI1 = new LlLI1(iILLL1.m1617IL(), il2, new p234LI.ILil(Locale.getDefault()));
        I1I i1i = new I1I(llLI1, false);
        i1i.m16676LIiII(false);
        i1i.m16679LILli(z2);
        L1IIlli.IL il3 = new L1IIlli.IL(new LlLLL(cArr, "", il2.f19108Ll1), 0, 0, il2.f19126llL1ii);
        L11I l11i = new L11I(llLI1, il3, cArr.length);
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii[] iL1IiiArrM16876LL1i1 = i1i.m16876LL1i1(cArr, i, i2, l11i);
        if (z) {
            this.f31618IL1Iii = IL1Iii(il3, l11i.f32308ii1IlLLL);
        }
        return iL1IiiArrM16876LL1i1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public C3735il m13623IL(char[] cArr, int i, int i2, Map map, boolean z, boolean z2) {
        if (cArr == null) {
            throw new IllegalArgumentException();
        }
        IL il2 = new IL(map);
        LlLI1 llLI1 = new LlLI1(iILLL1.m1617IL(), il2, new p234LI.ILil(Locale.getDefault()));
        I1I i1i = new I1I(llLI1, false);
        i1i.m16676LIiII(false);
        i1i.m16679LILli(z2);
        L1IIlli.IL il3 = new L1IIlli.IL(new LlLLL(cArr, "", il2.f19108Ll1), 0, 0, il2.f19126llL1ii);
        L11I l11i = new L11I(llLI1, il3, i2);
        C3735il c3735il = new C3735il(il3);
        c3735il.f32218ILiL = -1;
        int i3 = i2 + i;
        int i4 = i3 - 1;
        c3735il.f32229LlIILI = i4;
        c3735il.f32232l1LIiIl = i;
        c3735il.f18155lIliI = i4;
        i1i.f33865IL1Iii.LL(il3);
        i1i.f33865IL1Iii.L1iI1(i, i3);
        i1i.m16771lLili(c3735il, l11i, true);
        if (z) {
            this.f31618IL1Iii = IL1Iii(il3, l11i.f32308ii1IlLLL);
        }
        return c3735il;
    }

    public ILil(boolean z) {
        this.f31619ILil = z;
    }
}
