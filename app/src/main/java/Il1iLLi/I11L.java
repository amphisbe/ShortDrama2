package Il1iLLi;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I11L extends llliI {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1 f354iILLL1;

    @Override // Il1iLLi.llliI
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Collection mo473IL(IiL iiL) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1 llLI1 = this.f354iILLL1;
        int i = 0;
        if (llLI1 instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f21626IL1Iii;
            if (lil instanceof LIll) {
                return Collections.singletonList((LIll) lil);
            }
            if (lil.mo14779iILiiLl(iiL.f18411lIiI)) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL iillil = (org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) this.f354iILLL1;
                I1L11L i1l11lMo770iiIIi11 = this.f21626IL1Iii.mo770iiIIi11(iiL.f18411lIiI, true);
                HashSet hashSet = new HashSet();
                if (iillil.mo14570iiLL()) {
                    int length = i1l11lMo770iiIIi11.f21547LLl.length;
                    while (i < length) {
                        i1l11lMo770iiIIi11.f21547LLl[i].mo584l1IIi1(hashSet);
                        i++;
                    }
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = i1l11lMo770iiIIi11.f361II;
                if (lil2 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1) {
                    lil2.mo584l1IIi1(hashSet);
                }
                return hashSet;
            }
        } else if (llLI1 instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = this.f21626IL1Iii;
            if (lil3 instanceof LIll) {
                return Collections.singletonList((LIll) lil3);
            }
            if (lil3.mo14779iILiiLl(iiL.f18411lIiI)) {
                I1L11L i1l11lMo770iiIIi112 = this.f21626IL1Iii.mo770iiIIi11(iiL.f18411lIiI, true);
                HashSet hashSet2 = new HashSet();
                int length2 = i1l11lMo770iiIIi112.f21547LLl.length;
                while (i < length2) {
                    i1l11lMo770iiIIi112.f21547LLl[i].mo584l1IIi1(hashSet2);
                    i++;
                }
                i1l11lMo770iiIIi112.f361II.mo584l1IIi1(hashSet2);
                return hashSet2;
            }
        }
        return llliI.f21656Ilil;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    @Override // Il1iLLi.llliI
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo474lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL r14) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.I11L.mo474lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL):java.lang.Object");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append((char) 10216);
        this.f354iILLL1.mo14032LLil(4, stringBuffer);
        stringBuffer.append(" ⊆throws ");
        ILil(stringBuffer, this.f21626IL1Iii);
        stringBuffer.append((char) 10217);
        return stringBuffer.toString();
    }

    public I11L(org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1 llLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        this.f354iILLL1 = llLI1;
        this.f21626IL1Iii = lil;
        this.f21627ILil = 7;
    }

    @Override // Il1iLLi.llliI
    public /* bridge */ /* synthetic */ boolean I1I(llL1ii lll1ii, LIll[] lIllArr) {
        return super.I1I(lll1ii, lIllArr);
    }
}
