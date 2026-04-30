package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1189lL;
import Il1iLLi.I1L11L;
import Il1iLLi.IlL1ll1;
import Il1iLLi.IliLL1i;
import Il1iLLi.LIlLi;
import Il1iLLi.LIll;
import Il1iLLi.LlLLL;
import Il1iLLi.i1I1I1l;
import Il1iLLi.iI1LI;
import Il1iLLi.iil1;
import Il1iLLi.lI11lLL;
import Il1iLLi.li1Ii1i;
import androidx.mediarouter.media.MediaRouter;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.text.Typography;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3734lIII;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p18811.IL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lIiI extends AbstractC3741ILl implements li1Ii1i {

    /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
    public AbstractC3741ILl f18580IIL;

    /* JADX INFO: renamed from: I丨ilL丨丨, reason: contains not printable characters */
    public I1L11L[] f18581IilL;

    /* JADX INFO: renamed from: LIIL, reason: collision with root package name */
    public AbstractC3741ILl f32586LIIL;

    /* JADX INFO: renamed from: LIii1II, reason: collision with root package name */
    public AbstractC3741ILl[] f32587LIii1II;

    /* JADX INFO: renamed from: LL丨il1iI, reason: contains not printable characters */
    public AbstractC3741ILl[] f18582LLil1iI;

    /* JADX INFO: renamed from: 丨LL1L11丨, reason: contains not printable characters */
    public AbstractC3741ILl f18583LL1L11;

    /* JADX INFO: renamed from: 丨LLi1丨丨, reason: contains not printable characters */
    public char[] f18584LLi1;

    /* JADX INFO: renamed from: 丨Li丨lil, reason: contains not printable characters */
    public C3742il f18585Lilil;

    /* JADX INFO: renamed from: 丨LlI丨1, reason: contains not printable characters */
    public Lil[] f18586LlI1;

    /* JADX INFO: renamed from: 丨li丨lli, reason: contains not printable characters */
    public LlLLL[] f18587lilli;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public I1L11L[] I1LilL(AbstractC1188ili abstractC1188ili, boolean z, boolean z2) {
        if (z) {
            Lil[] lilArrM14898ll = m14898ll(abstractC1188ili);
            if (lilArrM14898ll == null) {
                return new I1L11L[]{new LIlLi(TypeConstants.f18551i11LL, null, 18)};
            }
            for (int i = 0; i < lilArrM14898ll.length; i++) {
                if (Lil.lIlIl(lilArrM14898ll[i], this.f18586LlI1[i])) {
                    C3742il c3742ilLlliI = abstractC1188ili.llliI();
                    AbstractC3741ILl abstractC3741ILl = this.f18580IIL;
                    lIiI liiiM14918LIll = c3742ilLlliI.m14918LIll(abstractC3741ILl, lilArrM14898ll, abstractC3741ILl.mo764lliiI1());
                    LlLI1[] llLI1ArrMo636iiLL = this.f18580IIL.mo636iiLL();
                    int length = llLI1ArrMo636iiLL.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (!llLI1ArrMo636iiLL[i2].m14876ili(liiiM14918LIll, lilArrM14898ll[i2], abstractC1188ili, null).isOKbyJLS()) {
                            return new I1L11L[]{new LIlLi(TypeConstants.f18551i11LL, null, 18)};
                        }
                    }
                    return liiiM14918LIll.I1LilL(abstractC1188ili, z, z2);
                }
            }
        }
        return super.I1LilL(abstractC1188ili, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    @Override // Il1iLLi.li1Ii1i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IL1Iii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 r5) {
        /*
            r4 = this;
            r0 = r4
        L1:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r1 = r0.f18580IIL
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] r1 = r1.mo636iiLL()
            int r2 = r1.length
            int r3 = r5.f18431LlI1
            if (r3 >= r2) goto L2c
            r1 = r1[r3]
            boolean r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r1, r5)
            if (r1 == 0) goto L2c
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r1 = r0.f18586LlI1
            if (r1 != 0) goto L1b
            r0.LIii()
        L1b:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r1 = r0.f18586LlI1
            if (r1 == 0) goto L2c
            int r0 = r1.length
            if (r0 != 0) goto L23
            goto L3b
        L23:
            int r0 = r5.f18431LlI1
            r0 = r1[r0]
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r5 = r5.ilii(r0)
            return r5
        L2c:
            boolean r1 = r0.mo14788llI11I()
            if (r1 == 0) goto L33
            goto L3b
        L33:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r0.mo764lliiI1()
            boolean r1 = r0 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI
            if (r1 != 0) goto L3c
        L3b:
            return r5
        L3c:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIi丨I r0 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI) r0
            goto L1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI.IL1Iii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    public void LIii() {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: Lii1i丨i */
    public I1L11L mo631Lii1ii(Lil[] lilArr) throws Throwable {
        int length = lilArr.length;
        if ((this.f18424ILlLl & 32768) != 0) {
            long jI1i1LL1 = AbstractC3741ILl.I1i1LL1(TypeConstants.f32553ilii, this.f18581IilL);
            if (jI1i1LL1 < 0) {
                return null;
            }
            int i = (int) (jI1i1LL1 >> 32);
            I1L11L i1l11l = null;
            for (int i2 = (int) jI1i1LL1; i2 <= i; i2++) {
                I1L11L i1l11l2 = this.f18581IilL[i2];
                Lil[] lilArr2 = i1l11l2.f21547LLl;
                if (lilArr2.length == length) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            if (i1l11l != null) {
                                return null;
                            }
                            i1l11l = i1l11l2;
                        } else {
                            if (Lil.lIlIl(lilArr2[i3], lilArr[i3])) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
            return i1l11l;
        }
        I1L11L[] i1l11lArrMo632LlLiLL = mo632LlLiLL(TypeConstants.f32553ilii);
        int length2 = i1l11lArrMo632LlLiLL.length;
        I1L11L i1l11l3 = null;
        while (true) {
            length2--;
            if (length2 < 0) {
                return i1l11l3;
            }
            I1L11L i1l11l4 = i1l11lArrMo632LlLiLL[length2];
            Lil[] lilArr3 = i1l11l4.f21547LLl;
            if (lilArr3.length == length) {
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        if (i1l11l3 != null) {
                            return null;
                        }
                        i1l11l3 = i1l11l4;
                    } else {
                        if (Lil.lIlIl(lilArr3[i4], lilArr[i4])) {
                            break;
                        }
                        i4++;
                    }
                }
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return Ii(true);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean iIlL1() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iiIIi丨11 */
    public I1L11L mo770iiIIi11(AbstractC1188ili abstractC1188ili, boolean z) {
        return m14895il(abstractC1188ili, z, -1, -1);
    }

    /* JADX INFO: renamed from: i丨l, reason: contains not printable characters */
    public I1L11L m14895il(AbstractC1188ili abstractC1188ili, boolean z, int i, int i2) {
        int i3 = 0;
        char c = z ? i2 < 0 ? (char) 0 : (char) 1 : (char) 2;
        I1L11L[] i1l11lArr = this.f18400l;
        if (i1l11lArr != null) {
            I1L11L i1l11l = i1l11lArr[c];
            if (i1l11l != null) {
                return i1l11l;
            }
        } else {
            this.f18400l = new I1L11L[3];
        }
        if (!Lil()) {
            return null;
        }
        AbstractC3741ILl abstractC3741ILlIlii = ilii();
        I1L11L i1l11lMo770iiIIi11 = abstractC3741ILlIlii.mo770iiIIi11(abstractC1188ili, z);
        if (i1l11lMo770iiIIi11 == null || !i1l11lMo770iiIIi11.Lil()) {
            this.f18400l[c] = i1l11lMo770iiIIi11;
            return i1l11lMo770iiIIi11;
        }
        Lil[] lilArrM14898ll = this.f18586LlI1;
        if (z) {
            lilArrM14898ll = m14898ll(abstractC1188ili);
            if (lilArrM14898ll == null) {
                I1L11L[] i1l11lArr2 = this.f18400l;
                LIlLi lIlLi = new LIlLi(TypeConstants.f18551i11LL, null, 18);
                i1l11lArr2[c] = lIlLi;
                return lIlLi;
            }
        } else if (lilArrM14898ll == null) {
            lilArrM14898ll = I1I.f18369Li;
        }
        if (i2 >= 0) {
            int length = lilArrM14898ll.length;
            for (int i4 = 0; i4 < length; i4++) {
                lilArrM14898ll[i4] = lilArrM14898ll[i4].mo773LLlI1(abstractC1188ili, i, i2);
            }
        }
        lIiI liiiM14918LIll = abstractC1188ili.llliI().m14918LIll(abstractC3741ILlIlii, lilArrM14898ll, abstractC3741ILlIlii.mo764lliiI1());
        LlLI1[] llLI1ArrMo636iiLL = abstractC3741ILlIlii.mo636iiLL();
        int length2 = llLI1ArrMo636iiLL.length;
        for (int i5 = 0; i5 < length2; i5++) {
            if (!llLI1ArrMo636iiLL[i5].m14876ili(liiiM14918LIll, lilArrM14898ll[i5], abstractC1188ili, null).isOKbyJLS()) {
                I1L11L[] i1l11lArr3 = this.f18400l;
                LIlLi lIlLi2 = new LIlLi(TypeConstants.f18551i11LL, null, 18);
                i1l11lArr3[c] = lIlLi2;
                return lIlLi2;
            }
        }
        I1L11L[] i1l11lArrMo632LlLiLL = ((AbstractC3741ILl) liiiM14918LIll.iIilII1(i1l11lMo770iiIIi11.f21552lili)).mo632LlLiLL(i1l11lMo770iiIIi11.f360ILlLl);
        int length3 = i1l11lArrMo632LlLiLL.length;
        while (true) {
            if (i3 >= length3) {
                break;
            }
            I1L11L i1l11l2 = i1l11lArrMo632LlLiLL[i3];
            if (!i1l11l2.m510li11() || i1l11l2.ILI1Ll(abstractC1188ili)) {
                i3++;
            } else {
                if (i1l11l2.mo605lIlii() == 25) {
                    i1l11l2 = ((LIlLi) i1l11l2).f21583iIL;
                }
                this.f18400l[c] = i1l11l2;
            }
        }
        return this.f18400l[c];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        return MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        return iiLIL(true);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public char[] I1Iili1() {
        return this.f18580IIL.I1Iili1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I1L丨11L */
    public Lil mo569I1L11L() {
        return this.f18580IIL.mo569I1L11L();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public char[] Ii(boolean z) {
        Lil[] lilArr;
        StringBuffer stringBuffer = new StringBuffer(10);
        if (li()) {
            stringBuffer.append(p046LIIi.ILil.m1965lIiI(mo764lliiI1().Ii(z && !mo14788llI11I()), this.f32434iIL, FilenameUtils.EXTENSION_SEPARATOR));
        } else {
            stringBuffer.append(p046LIIi.ILil.Lil(this.f18580IIL.f32435l1, FilenameUtils.EXTENSION_SEPARATOR));
        }
        if (z && (lilArr = this.f18586LlI1) != null && lilArr.length > 0) {
            stringBuffer.append(Typography.less);
            int length = this.f18586LlI1.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(this.f18586LlI1[i].iIi1());
            }
            stringBuffer.append(Typography.greater);
        }
        int length2 = stringBuffer.length();
        char[] cArr = new char[length2];
        stringBuffer.getChars(0, length2, cArr, 0);
        return cArr;
    }

    @Override // Il1iLLi.li1Ii1i
    public C3742il Ilil() {
        return this.f18585Lilil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Il丨iLL1i */
    public Lil mo571IliLL1i(LIll lIll, Lil lil) {
        AbstractC3741ILl abstractC3741ILl;
        AbstractC3741ILl abstractC3741ILl2 = this.f18583LL1L11;
        if (!mo14788llI11I() && (abstractC3741ILl = this.f18583LL1L11) != null) {
            abstractC3741ILl2 = (AbstractC3741ILl) abstractC3741ILl.mo571IliLL1i(lIll, lil);
        }
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr != null) {
            int length = lilArr.length;
            Lil[] lilArr2 = null;
            for (int i = 0; i < length; i++) {
                Lil lil2 = this.f18586LlI1[i];
                Lil lilMo571IliLL1i = lil2.mo571IliLL1i(lIll, lil);
                if (Lil.lIlIl(lilMo571IliLL1i, lil2)) {
                    if (lilArr2 == null) {
                        Lil[] lilArr3 = new Lil[length];
                        System.arraycopy(this.f18586LlI1, 0, lilArr3, 0, length);
                        lilArr2 = lilArr3;
                    }
                    lilArr2[i] = lilMo571IliLL1i;
                }
            }
            if (lilArr2 != null) {
                return this.f18585Lilil.m14918LIll(this.f18580IIL, lilArr2, abstractC3741ILl2);
            }
        } else if (Lil.lIlIl(abstractC3741ILl2, this.f18583LL1L11)) {
            return this.f18585Lilil.m14918LIll(this.f18580IIL, this.f18586LlI1, abstractC3741ILl2);
        }
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: I丨1丨丨丨ii */
    public boolean mo572I1ii() {
        return (this.f32586LIIL == null || this.f18582LLil1iI == null) ? false : true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨Ii */
    public char[] mo549IIi() {
        return this.f18580IIL.mo549IIi();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public char[] mo482IiL(boolean r7) {
        /*
            r6 = this;
            java.lang.StringBuffer r7 = new java.lang.StringBuffer
            r0 = 10
            r7.<init>(r0)
            boolean r0 = r6.li()
            r1 = 0
            if (r0 == 0) goto L35
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r6.mo764lliiI1()
            boolean r2 = r0.iIlL1()
            if (r2 != 0) goto L1e
            boolean r2 = r0.m14851IL11L()
            if (r2 == 0) goto L35
        L1e:
            char[] r0 = r0.mo482IiL(r1)
            int r2 = r0.length
            int r2 = r2 + (-1)
            r7.append(r0, r1, r2)
            r0 = 46
            r7.append(r0)
            char[] r0 = r6.mo550LIIlL()
            r7.append(r0)
            goto L6e
        L35:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r6.f18580IIL
            boolean r0 = r0.lI1I1()
            if (r0 == 0) goto L62
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r6.f18580IIL
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.L丨1丨1丨I r0 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I) r0
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r2 = r0.mo764lliiI1()
        L45:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r3 = r2.mo764lliiI1()
            if (r3 != 0) goto L60
            char[] r2 = r2.mo482IiL(r1)
            int r3 = r2.length
            int r3 = r3 + (-1)
            r7.append(r2, r1, r3)
            r2 = 36
            r7.append(r2)
            int r0 = r0.f18441iLi
            r7.append(r0)
            goto L6e
        L60:
            r2 = r3
            goto L45
        L62:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r6.f18580IIL
            char[] r0 = r0.mo482IiL(r1)
            int r2 = r0.length
            int r2 = r2 + (-1)
            r7.append(r0, r1, r2)
        L6e:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r0 = r6.f18586LlI1
            r2 = 0
            if (r0 == 0) goto L9a
            r0 = 60
            r7.append(r0)
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r0 = r6.f18586LlI1
            int r0 = r0.length
            r3 = r1
        L7c:
            if (r3 < r0) goto L84
            r0 = 62
            r7.append(r0)
            goto L9a
        L84:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r4 = r6.f18586LlI1
            r4 = r4[r3]
            char[] r5 = r4.mo482IiL(r1)
            r7.append(r5)
            boolean r5 = r4 instanceof Il1iLLi.iIi1
            if (r5 == 0) goto L97
            Il1iLLi.iIi1 r4 = (Il1iLLi.iIi1) r4
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r2 = r4.f437ilI1ILI
        L97:
            int r3 = r3 + 1
            goto L7c
        L9a:
            r0 = 59
            r7.append(r0)
            if (r2 == 0) goto Lb5
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = r6.f18580IIL
            boolean r0 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(r2, r0)
            if (r0 == 0) goto Lb5
            java.lang.String r0 = "&"
            r7.insert(r1, r0)
            char[] r0 = r2.mo482IiL(r1)
            r7.insert(r1, r0)
        Lb5:
            int r0 = r7.length()
            char[] r2 = new char[r0]
            r7.getChars(r1, r0, r2, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI.mo482IiL(boolean):char[]");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIIiI */
    public AbstractC3741ILl mo725LlIl(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        Lil[] lilArr2 = this.f18586LlI1;
        if (lilArr2 == null) {
            return this;
        }
        Lil[] lilArr3 = new Lil[lilArr2.length];
        int length = lilArr2.length;
        for (int i = 0; i < length; i++) {
            Lil lil = lilArr2[i];
            int iMo507llL1ii = lil.mo507llL1ii();
            if (!lil.Ll1(lilArr, -1)) {
                lilArr3[i] = lil;
            } else {
                if (iMo507llL1ii != 516) {
                    return null;
                }
                IliLL1i iliLL1i = (IliLL1i) lil;
                if (iliLL1i.mo585lIII() == 1) {
                    Lil lilMo725LlIl = iliLL1i.mo576LlLLL().mo725LlIl(abstractC1188ili, lilArr);
                    if (lilMo725LlIl == null) {
                        return null;
                    }
                    lilArr3[i] = Ilil().LLL(null, 0, lilMo725LlIl, null, 1);
                } else {
                    if (iliLL1i.mo585lIII() != 2) {
                        return null;
                    }
                    lilArr3[i] = Ilil().LLL(null, 0, iliLL1i.mo576LlLLL().IliI(abstractC1188ili, lilArr), null, 2);
                }
            }
        }
        return this.f18585Lilil.m14918LIll(this.f18580IIL, lilArr3, this.f18583LL1L11);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIl丨丨L */
    public char[] mo550LIIlL() {
        return this.f18580IIL.mo550LIIlL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LL1IL() {
        return (this.f18424ILlLl & FileUtils.ONE_GB) == 0 && super.LL1IL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public I1L11L LLIIllII(char[] cArr, Lil[] lilArr, C1189lL c1189lL) throws Throwable {
        boolean z;
        I1L11L i1l11l;
        Lil[] lilArr2;
        int length = lilArr.length;
        int i = 0;
        if ((this.f18424ILlLl & 32768) != 0) {
            long jI1i1LL1 = AbstractC3741ILl.I1i1LL1(cArr, this.f18581IilL);
            if (jI1i1LL1 >= 0) {
                int i2 = (int) jI1i1LL1;
                int i3 = (int) (jI1i1LL1 >> 32);
                z = true;
                i1l11l = null;
                while (i2 <= i3) {
                    I1L11L i1l11l2 = this.f18581IilL[i2];
                    Lil[] lilArr3 = i1l11l2.f21547LLl;
                    if (lilArr3.length == length) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                if (i1l11l != null) {
                                    return null;
                                }
                                i1l11l = i1l11l2;
                            } else {
                                if (Lil.lIlIl(lilArr3[i4], lilArr[i4])) {
                                    break;
                                }
                                i4++;
                            }
                        }
                    }
                    i2++;
                    z = false;
                }
            } else {
                z = true;
                i1l11l = null;
            }
        } else {
            I1L11L[] i1l11lArrMo632LlLiLL = mo632LlLiLL(cArr);
            z = i1l11lArrMo632LlLiLL == I1I.f18362I1l;
            int length2 = i1l11lArrMo632LlLiLL.length;
            i1l11l = null;
            while (true) {
                length2--;
                if (length2 < 0) {
                    break;
                }
                I1L11L i1l11l3 = i1l11lArrMo632LlLiLL[length2];
                Lil[] lilArr4 = i1l11l3.f21547LLl;
                if (lilArr4.length == length) {
                    int i5 = i;
                    while (i5 < length) {
                        if (!Lil.lIlIl(lilArr4[i5], lilArr[i5])) {
                            i5++;
                            i = 0;
                        }
                    }
                    if (i1l11l != null) {
                        return null;
                    }
                    i1l11l = i1l11l3;
                }
                i = 0;
            }
        }
        if (i1l11l != null) {
            if (i1l11l.mo479ILLIi()) {
                return null;
            }
            return i1l11l;
        }
        if (z && ((lilArr2 = this.f18586LlI1) == null || lilArr2.length <= 1)) {
            if (LII()) {
                if (mo589L().length == 1) {
                    if (c1189lL != null) {
                        c1189lL.LLlIiil(this.f18582LLil1iI[i]);
                    }
                    return this.f18582LLil1iI[i].LLIIllII(cArr, lilArr, c1189lL);
                }
            } else if (mo581i1lL1l() != null) {
                if (c1189lL != null) {
                    c1189lL.LLlIiil(this.f32586LIIL);
                }
                return this.f32586LIIL.LLIIllII(cArr, lilArr, c1189lL);
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public LlLLL LLlIiil(char[] cArr, boolean z) {
        if ((this.f18424ILlLl & 8192) == 0) {
            AbstractC3741ILl abstractC3741ILl = this.f18580IIL;
            if ((abstractC3741ILl.f18424ILlLl & 4096) != 0 && AbstractC3741ILl.m14764iIL(cArr, abstractC3741ILl.mo6601l1()) == null) {
                return null;
            }
        }
        mo663I();
        return AbstractC3741ILl.m14764iIL(cArr, this.f18587lilli);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public char[] Li() {
        if (this.f32432I1iIi == null) {
            this.f32432I1iIi = this.f18580IIL.Li();
        }
        return this.f32432I1iIi;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Lil丨I丨 */
    public Lil mo573LilI(AbstractC1188ili abstractC1188ili) {
        if ((this.f18424ILlLl & LockFreeTaskQueueCore.CLOSED_MASK) == 0) {
            return this;
        }
        Lil[] lilArr = this.f18586LlI1;
        int length = lilArr == null ? 0 : lilArr.length;
        Lil[] lilArr2 = new Lil[length];
        for (int i = 0; i < length; i++) {
            lilArr2[i] = this.f18586LlI1[i].mo573LilI(abstractC1188ili);
        }
        C3742il c3742ilLlliI = abstractC1188ili.llliI();
        AbstractC3741ILl abstractC3741ILl = this.f18580IIL;
        AbstractC3741ILl abstractC3741ILl2 = this.f18583LL1L11;
        return c3742ilLlliI.m14935ill(abstractC3741ILl, lilArr2, (AbstractC3741ILl) (abstractC3741ILl2 != null ? abstractC3741ILl2.mo573LilI(abstractC1188ili) : null), this.f18425II);
    }

    public iI1LI Ll11(I1L11L i1l11l) {
        return new iI1LI(this, i1l11l);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public I1L11L[] mo632LlLiLL(char[] cArr) throws Throwable {
        I1L11L[] i1l11lArr = this.f18581IilL;
        if (i1l11lArr != null) {
            long jI1i1LL1 = AbstractC3741ILl.I1i1LL1(cArr, i1l11lArr);
            if (jI1i1LL1 >= 0) {
                int i = (int) jI1i1LL1;
                int i2 = (((int) (jI1i1LL1 >> 32)) - i) + 1;
                I1L11L[] i1l11lArr2 = new I1L11L[i2];
                System.arraycopy(this.f18581IilL, i, i1l11lArr2, 0, i2);
                return i1l11lArr2;
            }
        }
        if ((this.f18424ILlLl & 32768) != 0) {
            return I1I.f18362I1l;
        }
        I1L11L[] i1l11lArr3 = null;
        try {
            I1L11L[] i1l11lArrMo632LlLiLL = this.f18580IIL.mo632LlLiLL(cArr);
            int length = i1l11lArrMo632LlLiLL.length;
            if (length == 0) {
                I1L11L[] i1l11lArr4 = I1I.f18362I1l;
                this.f18581IilL = i1l11lArr4;
                return i1l11lArr4;
            }
            I1L11L[] i1l11lArr5 = new I1L11L[length];
            try {
                boolean zM14956ili = this.f18585Lilil.m14956ili();
                for (int i3 = 0; i3 < length; i3++) {
                    iI1LI ii1liLl11 = Ll11(i1l11lArrMo632LlLiLL[i3]);
                    i1l11lArr5[i3] = ii1liLl11;
                    if (zM14956ili) {
                        i1l11lArr5[i3] = NullAnnotationMatching.m14627lLi1LL(ii1liLl11, null, null);
                    }
                }
                I1L11L[] i1l11lArr6 = this.f18581IilL;
                if (i1l11lArr6 == null) {
                    I1L11L[] i1l11lArr7 = new I1L11L[length];
                    System.arraycopy(i1l11lArr5, 0, i1l11lArr7, 0, length);
                    this.f18581IilL = i1l11lArr7;
                    return i1l11lArr5;
                }
                int length2 = i1l11lArr6.length + length;
                I1L11L[] i1l11lArr8 = new I1L11L[length2];
                System.arraycopy(i1l11lArr5, 0, i1l11lArr8, 0, length);
                I1L11L[] i1l11lArr9 = this.f18581IilL;
                System.arraycopy(i1l11lArr9, 0, i1l11lArr8, length, i1l11lArr9.length);
                if (length2 > 1) {
                    AbstractC3741ILl.lI(i1l11lArr8, 0, length2);
                }
                this.f18581IilL = i1l11lArr8;
                return i1l11lArr5;
            } catch (Throwable th) {
                th = th;
                i1l11lArr3 = i1l11lArr5;
                if (i1l11lArr3 == null) {
                    this.f18581IilL = I1I.f18362I1l;
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: L丨1l */
    public List mo575L1l(List list) {
        if ((this.f18424ILlLl & 128) != 0) {
            AbstractC3741ILl abstractC3741ILl = this.f18583LL1L11;
            if (abstractC3741ILl != null) {
                list = abstractC3741ILl.mo575L1l(list);
            }
            list = ilii().mo575L1l(list);
            Lil[] lilArr = this.f18586LlI1;
            if (lilArr != null) {
                int length = lilArr.length;
                for (int i = 0; i < length; i++) {
                    list = this.f18586LlI1[i].mo575L1l(list);
                }
                return list;
            }
        }
        return list;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public long mo490L11I() {
        return this.f18580IIL.mo490L11I();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public boolean ii1() {
        return this.f18580IIL.ii1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public char[] iiLIL(boolean z) {
        Lil[] lilArr;
        StringBuffer stringBuffer = new StringBuffer(10);
        if (li()) {
            stringBuffer.append(p046LIIi.ILil.m1965lIiI(mo764lliiI1().iiLIL(z && !mo14788llI11I()), this.f32434iIL, FilenameUtils.EXTENSION_SEPARATOR));
        } else {
            stringBuffer.append(this.f18580IIL.f32434iIL);
        }
        if (z && (lilArr = this.f18586LlI1) != null && lilArr.length > 0) {
            stringBuffer.append(Typography.less);
            int length = this.f18586LlI1.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(this.f18586LlI1[i].mo520lL());
            }
            stringBuffer.append(Typography.greater);
        }
        int length2 = stringBuffer.length();
        char[] cArr = new char[length2];
        stringBuffer.getChars(0, length2, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ii丨1 */
    public Lil[] mo14858ii1() {
        return this.f18586LlI1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ii丨丨LL */
    public LlLI1[] mo636iiLL() {
        return this.f18586LlI1 == null ? this.f18580IIL.mo636iiLL() : I1I.f18365i1i;
    }

    public AbstractC3741ILl ilii() {
        AbstractC3741ILl abstractC3741ILl = this.f18580IIL;
        if (abstractC3741ILl instanceof IlL1ll1) {
            ((IlL1ll1) abstractC3741ILl).m838ili(this.f18585Lilil, false);
        }
        return this.f18580IIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ili丨11 */
    public char[] mo578ili11() {
        if (this.f18584LLi1 == null) {
            if ((this.f18398iLLILi & 1073741824) == 0) {
                this.f18584LLi1 = this.f18580IIL.Li();
            } else {
                StringBuffer stringBuffer = new StringBuffer(10);
                if (!li() || mo14788llI11I()) {
                    stringBuffer.append(this.f18580IIL.Li(), 0, r1.length - 1);
                } else {
                    AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
                    stringBuffer.append(abstractC3741ILlMo764lliiI1.mo578ili11(), 0, r4.length - 1);
                    if ((1073741824 & abstractC3741ILlMo764lliiI1.f18398iLLILi) != 0) {
                        stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    } else {
                        stringBuffer.append(Typography.dollar);
                    }
                    stringBuffer.append(mo550LIIlL());
                }
                if (this.f18586LlI1 != null) {
                    stringBuffer.append(Typography.less);
                    int length = this.f18586LlI1.length;
                    for (int i = 0; i < length; i++) {
                        stringBuffer.append(this.f18586LlI1[i].mo578ili11());
                    }
                    stringBuffer.append(Typography.greater);
                }
                stringBuffer.append(';');
                int length2 = stringBuffer.length();
                char[] cArr = new char[length2];
                this.f18584LLi1 = cArr;
                stringBuffer.getChars(0, length2, cArr, 0);
            }
        }
        return this.f18584LLi1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨iiL丨 */
    public boolean mo579iliiL(boolean z) {
        if (this.f18586LlI1 != null) {
            int i = 0;
            while (true) {
                Lil[] lilArr = this.f18586LlI1;
                if (i >= lilArr.length) {
                    break;
                }
                if (!lilArr[i].mo579iliiL(z)) {
                    return false;
                }
                i++;
            }
        }
        return super.mo579iliiL(z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨1lL1l */
    public AbstractC3741ILl mo581i1lL1l() {
        if (this.f32586LIIL == null) {
            AbstractC3741ILl abstractC3741ILlMo581i1lL1l = this.f18580IIL.mo581i1lL1l();
            if (abstractC3741ILlMo581i1lL1l == null) {
                return null;
            }
            AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) AbstractC1188ili.m858i1lL1l(this, abstractC3741ILlMo581i1lL1l);
            this.f32586LIIL = abstractC3741ILl;
            int i = (abstractC3741ILl.f32433IiIllLI & 1811) | this.f32433IiIllLI;
            this.f32433IiIllLI = i;
            if ((i & 3) != 0) {
                this.f32433IiIllLI = i | l1L();
            }
        }
        return this.f32586LIIL;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨li丨, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI mo773LLlI1(Il1iLLi.AbstractC1188ili r17, int r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            long r1 = r0.f18424ILlLl
            r3 = 1073741824(0x40000000, double:5.304989477E-315)
            long r1 = r1 & r3
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto Lf
            return r0
        Lf:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r1 = r0.f18586LlI1
            int r2 = r1.length
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r3 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[r2]
            Il1iLLi.LL丨 r4 = r17.m922lL()
            if (r4 == 0) goto L1e
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r4 = r4.m14774LiI1()
        L1e:
            r7 = r4
            Il1iLLi.丨lL r4 = r17.m890iILLL1()
            org.greenrobot.eclipse.jdt.internal.compiler.ast.L丨1丨1丨I r10 = r4.f505iILLL1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r5 = r0.f18585Lilil
            丨11.I丨L r5 = r5.f18600i1i
            long r5 = r5.f19110L11I
            r8 = 3407872(0x340000, double:1.6837125E-317)
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            r12 = 0
            r13 = 1
            if (r5 < 0) goto L36
            r14 = r13
            goto L37
        L36:
            r14 = r12
        L37:
            r15 = r12
        L38:
            if (r15 < r2) goto L60
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r1 = r0.f18585Lilil
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r4 = r0.f18580IIL
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r5 = r0.mo764lliiI1()
            Il1iLLi.ILil[] r6 = r0.f18425II
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIi丨I r5 = r1.m14935ill(r4, r3, r5, r6)
        L48:
            if (r12 < r2) goto L4b
            return r5
        L4b:
            r1 = r3[r12]
            boolean r4 = r1.LI11()
            if (r4 == 0) goto L5b
            Il1iLLi.iIi1 r1 = (Il1iLLi.iIi1) r1
            r6 = r17
            r1.i1IlIiLI(r6, r5)
            goto L5d
        L5b:
            r6 = r17
        L5d:
            int r12 = r12 + 1
            goto L48
        L60:
            r6 = r17
            r5 = r1[r15]
            int r8 = r5.mo507llL1ii()
            r9 = 516(0x204, float:7.23E-43)
            if (r8 != r9) goto La1
            Il1iLLi.Il丨iLL1i r5 = (Il1iLLi.IliLL1i) r5
            int r8 = r5.f378LLil1iI
            r9 = 2
            if (r8 != r9) goto L7c
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r8 = r5.f381Lilil
            int r9 = r8.f18423lilIL
            if (r9 != r13) goto L7c
            r3[r15] = r8
            goto La3
        L7c:
            if (r14 == 0) goto L90
            r6 = r5
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r5 = r0.f18585Lilil
            int r11 = r4.LIIIiI()
            r8 = r18
            r9 = r19
            Il1iLLi.iIi1 r5 = r5.LL1IL(r6, r7, r8, r9, r10, r11)
            r3[r15] = r5
            goto La3
        L90:
            r6 = r5
            Il1iLLi.iIi1 r5 = new Il1iLLi.iIi1
            int r11 = r4.LIIIiI()
            r8 = r18
            r9 = r19
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r3[r15] = r5
            goto La3
        La1:
            r3[r15] = r5
        La3:
            int r15 = r15 + 1
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI.mo773LLlI1(Il1iLLi.丨ili丨, int, int):org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIi丨I");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l1IIi1丨 */
    public void mo584l1IIi1(Set set) {
        AbstractC3741ILl abstractC3741ILl;
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr != null) {
            int length = lilArr.length;
            for (int i = 0; i < length; i++) {
                if (Lil.lIlIl(this.f18586LlI1[i], this)) {
                    this.f18586LlI1[i].mo584l1IIi1(set);
                }
            }
        }
        if (mo14788llI11I() || (abstractC3741ILl = this.f18583LL1L11) == null) {
            return;
        }
        abstractC3741ILl.mo584l1IIi1(set);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public boolean mo14859lIIiIlL() {
        return (this.f18424ILlLl & 8388608) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: lI丨lii */
    public int mo605lIlii() {
        return this.f18580IIL.mo605lIlii();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public void lL() {
        this.f18580IIL.lL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public I1L11L[] liIi() {
        if ((this.f18424ILlLl & 32768) != 0) {
            return this.f18581IilL;
        }
        try {
            I1L11L[] i1l11lArrLiIi = this.f18580IIL.liIi();
            int length = i1l11lArrLiIi.length;
            I1L11L[] i1l11lArr = new I1L11L[length];
            boolean zM14956ili = this.f18585Lilil.m14956ili();
            for (int i = 0; i < length; i++) {
                iI1LI ii1liLl11 = Ll11(i1l11lArrLiIi[i]);
                i1l11lArr[i] = ii1liLl11;
                if (zM14956ili) {
                    i1l11lArr[i] = NullAnnotationMatching.m14627lLi1LL(ii1liLl11, null, null);
                }
            }
            this.f18581IilL = i1l11lArr;
            this.f18424ILlLl |= 32768;
            return this.f18581IilL;
        } catch (Throwable th) {
            if (this.f18581IilL == null) {
                this.f18581IilL = I1I.f18362I1l;
            }
            this.f18424ILlLl = 32768 | this.f18424ILlLl;
            throw th;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: li丨 */
    public char[] mo14782li(IL il2) {
        StringBuffer stringBuffer = new StringBuffer(10);
        if (li()) {
            stringBuffer.append(mo764lliiI1().mo591iIIi1(il2, true));
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            mo14771IlLLl(stringBuffer, il2);
            stringBuffer.append(this.f32434iIL);
        } else {
            mo14771IlLLl(stringBuffer, il2);
            AbstractC3741ILl abstractC3741ILl = this.f18580IIL;
            char[] cArr = abstractC3741ILl.f32434iIL;
            if (cArr != null) {
                stringBuffer.append(cArr);
            } else {
                stringBuffer.append(abstractC3741ILl.mo520lL());
            }
        }
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr != null && lilArr.length > 0 && !m14851IL11L()) {
            stringBuffer.append(Typography.less);
            int length = this.f18586LlI1.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(this.f18586LlI1[i].mo591iIIi1(il2, true));
            }
            stringBuffer.append(Typography.greater);
        }
        int length2 = stringBuffer.length();
        char[] cArr2 = new char[length2];
        stringBuffer.getChars(0, length2, cArr2, 0);
        return cArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public char[] llIl(IL il2) {
        StringBuffer stringBuffer = new StringBuffer(10);
        if (li()) {
            stringBuffer.append(mo764lliiI1().mo591iIIi1(il2, false));
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            mo14771IlLLl(stringBuffer, il2);
            stringBuffer.append(this.f32434iIL);
        } else {
            char[][] cArr = this.f18580IIL.f32435l1;
            if (cArr != null) {
                int length = cArr.length;
                int i = 0;
                while (i < length - 1) {
                    stringBuffer.append(this.f18580IIL.f32435l1[i]);
                    stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    i++;
                }
                mo14771IlLLl(stringBuffer, il2);
                stringBuffer.append(this.f18580IIL.f32435l1[i]);
            } else {
                mo14771IlLLl(stringBuffer, il2);
                AbstractC3741ILl abstractC3741ILl = this.f18580IIL;
                char[] cArr2 = abstractC3741ILl.f32434iIL;
                if (cArr2 != null) {
                    stringBuffer.append(cArr2);
                } else {
                    stringBuffer.append(abstractC3741ILl.iIi1());
                }
            }
        }
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr != null && lilArr.length > 0 && !m14851IL11L()) {
            stringBuffer.append(Typography.less);
            int length2 = this.f18586LlI1.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (i2 > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(this.f18586LlI1[i2].mo591iIIi1(il2, false));
            }
            stringBuffer.append(Typography.greater);
        }
        int length3 = stringBuffer.length();
        char[] cArr3 = new char[length3];
        stringBuffer.getChars(0, length3, cArr3, 0);
        return cArr3;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public AbstractC3741ILl llliI() {
        return this.f18580IIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l丨liiI1 */
    public AbstractC3741ILl mo764lliiI1() {
        AbstractC3741ILl abstractC3741ILl = this.f18580IIL;
        if ((abstractC3741ILl instanceof IlL1ll1) && ((IlL1ll1) abstractC3741ILl).mo840() > 0) {
            ((IlL1ll1) this.f18580IIL).m838ili(this.f18585Lilil, false);
        }
        return this.f18583LL1L11;
    }

    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public void m148961ILLL1(AbstractC1188ili abstractC1188ili, TypeReference[] typeReferenceArr) {
        if ((this.f18424ILlLl & 4194304) == 0) {
            LlLI1[] llLI1ArrMo636iiLL = this.f18580IIL.mo636iiLL();
            boolean z = false;
            if (this.f18586LlI1 != null && llLI1ArrMo636iiLL != null) {
                int length = llLI1ArrMo636iiLL.length;
                boolean z2 = false;
                for (int i = 0; i < length; i++) {
                    TypeConstants.BoundCheckStatus boundCheckStatusM14876ili = llLI1ArrMo636iiLL[i].m14876ili(this, this.f18586LlI1[i], abstractC1188ili, typeReferenceArr[i]);
                    z2 |= boundCheckStatusM14876ili != TypeConstants.BoundCheckStatus.OK;
                    if (!boundCheckStatusM14876ili.isOKbyJLS() && (this.f18586LlI1[i].f18424ILlLl & 128) == 0) {
                        abstractC1188ili.mo559IlL1ll1().m15978L11i(this.f18586LlI1[i], llLI1ArrMo636iiLL[i], this.f18580IIL, typeReferenceArr[i]);
                    }
                }
                z = z2;
            }
            if (z) {
                return;
            }
            this.f18424ILlLl |= 4194304;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨L */
    public AbstractC3741ILl[] mo589L() {
        if (this.f18582LLil1iI == null) {
            if (this.f18580IIL.m14787ii111i()) {
                return I1I.f18366iI1II;
            }
            AbstractC3741ILl[] abstractC3741ILlArrM864Lii = AbstractC1188ili.m864Lii(this, this.f18580IIL.mo589L());
            this.f18582LLil1iI = abstractC3741ILlArrM864Lii;
            if (abstractC3741ILlArrM864Lii != null) {
                int length = abstractC3741ILlArrM864Lii.length;
                while (true) {
                    length--;
                    if (length < 0) {
                        break;
                    }
                    int i = this.f32433IiIllLI | (this.f18582LLil1iI[length].f32433IiIllLI & 1811);
                    this.f32433IiIllLI = i;
                    if ((i & 3) != 0) {
                        this.f32433IiIllLI = i | LIlIlIL();
                    }
                }
            }
        }
        return this.f18582LLil1iI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: 丨Lill丨IL */
    public AbstractC3741ILl[] mo654LillIL() {
        if (this.f32587LIii1II == null) {
            try {
                AbstractC3741ILl[] abstractC3741ILlArrMo654LillIL = this.f18580IIL.mo654LillIL();
                int length = abstractC3741ILlArrMo654LillIL.length;
                AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[length];
                for (int i = 0; i < length; i++) {
                    abstractC3741ILlArr[i] = abstractC3741ILlArrMo654LillIL[i].mo14788llI11I() ? abstractC3741ILlArrMo654LillIL[i] : this.f18585Lilil.m14918LIll(abstractC3741ILlArrMo654LillIL[i], null, this);
                }
                this.f32587LIii1II = abstractC3741ILlArr;
            } catch (Throwable th) {
                if (this.f32587LIii1II == null) {
                    this.f32587LIii1II = I1I.f32402LIL;
                }
                throw th;
            }
        }
        return this.f32587LIii1II;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iIli1 */
    public long mo590iIli1() {
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr != null) {
            for (Lil lil : lilArr) {
                this.f18424ILlLl |= lil.mo590iIli1();
            }
        }
        return super.mo590iIli1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public char[] mo591iIIi1(IL il2, boolean z) {
        return z ? mo14782li(il2) : llIl(il2);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo592iILLl(Il1iLLi.AbstractC1188ili r10, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r11, Il1iLLi.iILLl r12, int r13) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI.mo592iILLl(Il1iLLi.丨ili丨, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, Il1iLLi.丨iI丨丨LLl, int):void");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨lI */
    public AbstractC3741ILl IliI(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        Lil[] lilArr2 = this.f18586LlI1;
        if (lilArr2 != null) {
            Lil[] lilArr3 = new Lil[lilArr2.length];
            int length = lilArr2.length;
            for (int i = 0; i < length; i++) {
                Lil lil = lilArr2[i];
                int iMo507llL1ii = lil.mo507llL1ii();
                if (!lil.Ll1(lilArr, -1)) {
                    lilArr3[i] = lil;
                } else if (iMo507llL1ii != 516) {
                    Lil lilIliI = lil.IliI(abstractC1188ili, lilArr);
                    LlLI1[] llLI1ArrMo636iiLL = this.f18580IIL.mo636iiLL();
                    if (llLI1ArrMo636iiLL != null && llLI1ArrMo636iiLL.length != 0) {
                        Lil lilM14871LLIl11l = llLI1ArrMo636iiLL[i].m14871LLIl11l();
                        if (lilIliI.f18423lilIL == 1 || (!lilM14871LLIl11l.Ll1(lilArr2, -1) && lilM14871LLIl11l.mo769I11IIi(lilIliI, false))) {
                            Lil lilMo725LlIl = lil.mo725LlIl(abstractC1188ili, lilArr);
                            if (lilMo725LlIl != null) {
                                lilArr3[i] = Ilil().LLL(ilii(), i, lilMo725LlIl, null, 2);
                            } else {
                                lilArr3[i] = Ilil().LLL(ilii(), i, null, null, 0);
                            }
                        } else {
                            lilArr3[i] = Ilil().LLL(ilii(), i, lilIliI, null, 1);
                        }
                    }
                } else {
                    IliLL1i iliLL1i = (IliLL1i) lil;
                    if (iliLL1i.mo585lIII() == 1) {
                        lilArr3[i] = Ilil().LLL(null, 0, iliLL1i.mo576LlLLL().IliI(abstractC1188ili, lilArr), null, 1);
                    } else if (iliLL1i.mo585lIII() == 2) {
                        Lil lilMo725LlIl2 = iliLL1i.mo576LlLLL().mo725LlIl(abstractC1188ili, lilArr);
                        if (lilMo725LlIl2 != null) {
                            lilArr3[i] = Ilil().LLL(null, 0, lilMo725LlIl2, null, 2);
                        } else {
                            lilArr3[i] = Ilil().LLL(null, 0, null, null, 0);
                        }
                    }
                }
            }
            return this.f18585Lilil.m14918LIll(this.f18580IIL, lilArr3, this.f18583LL1L11);
        }
        return this;
    }

    /* JADX INFO: renamed from: 丨li, reason: contains not printable characters */
    public void m14897li(AbstractC3741ILl abstractC3741ILl, Lil[] lilArr) {
        this.f18580IIL = abstractC3741ILl;
        this.f32434iIL = abstractC3741ILl.f32434iIL;
        this.f32435l1 = abstractC3741ILl.f32435l1;
        this.f18399lll = abstractC3741ILl.f18399lll;
        this.f18397i1lil = abstractC3741ILl.f18397i1lil;
        int i = abstractC3741ILl.f18398iLLILi & (-1073741825);
        this.f18398iLLILi = i;
        if (lilArr != null) {
            this.f18398iLLILi = i | 1073741824;
        } else {
            AbstractC3741ILl abstractC3741ILl2 = this.f18583LL1L11;
            if (abstractC3741ILl2 != null) {
                this.f18398iLLILi = i | (1073741824 & abstractC3741ILl2.f18398iLLILi);
                this.f18424ILlLl |= abstractC3741ILl2.f18424ILlLl & 2305843009750564992L;
            }
        }
        if (lilArr != null) {
            this.f18586LlI1 = lilArr;
            for (Lil lil : lilArr) {
                int iMo507llL1ii = lil.mo507llL1ii();
                if (iMo507llL1ii == 516) {
                    long j = this.f18424ILlLl;
                    this.f18424ILlLl = FileUtils.ONE_GB | j;
                    if (((IliLL1i) lil).f378LLil1iI != 0) {
                        this.f18424ILlLl = j | 1082130432;
                    }
                } else if (iMo507llL1ii != 8196) {
                    this.f18424ILlLl |= 8388608;
                } else {
                    this.f18424ILlLl |= 1082130432;
                }
                this.f18424ILlLl |= lil.f18424ILlLl & 2305843009750567040L;
            }
        }
        this.f18424ILlLl = ((abstractC3741ILl.f18424ILlLl & 2413929400270588060L) | this.f18424ILlLl) & (-40961);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨l丨l, reason: contains not printable characters */
    public Lil[] m14898ll(AbstractC1188ili abstractC1188ili) {
        int i;
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr == null) {
            return I1I.f18369Li;
        }
        LlLI1[] llLI1ArrMo636iiLL = ilii().mo636iiLL();
        Lil[] lilArr2 = new Lil[lilArr.length];
        int length = lilArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            Lil lil = lilArr[i2];
            if (lil.mo507llL1ii() != 516) {
                lilArr2[i2] = lil;
            } else {
                if (llLI1ArrMo636iiLL[i2].Ll1(llLI1ArrMo636iiLL, i2)) {
                    return null;
                }
                IliLL1i iliLL1i = (IliLL1i) lil;
                int i3 = iliLL1i.f378LLil1iI;
                if (i3 == 0) {
                    Lil lil2 = llLI1ArrMo636iiLL[i2].f18430Lilil;
                    lilArr2[i2] = lil2;
                    if (lil2 == null) {
                        lilArr2[i2] = llLI1ArrMo636iiLL[i2].f18429LLi1;
                    }
                } else {
                    if (i3 == 1) {
                        Lil[] lilArr3 = iliLL1i.f380LLi1;
                        Lil[] lilArrM14874iiIiiL = llLI1ArrMo636iiLL[i2].m14874iiIiiL();
                        int length2 = (lilArr3 != null ? lilArr3.length : 0) + 1 + lilArrM14874iiIiiL.length;
                        if (llLI1ArrMo636iiLL[i2].f18430Lilil != null) {
                            length2++;
                        }
                        Lil[] lilArr4 = new Lil[length2];
                        lilArr4[0] = iliLL1i.f381Lilil;
                        if (lilArr3 != null) {
                            int i4 = 0;
                            i = 1;
                            while (i4 < lilArr3.length) {
                                lilArr4[i] = lilArr3[i4];
                                i4++;
                                i++;
                            }
                        } else {
                            i = 1;
                        }
                        Lil lil3 = llLI1ArrMo636iiLL[i2].f18430Lilil;
                        if (lil3 != null) {
                            lilArr4[i] = lil3;
                            i++;
                        }
                        int i5 = 0;
                        while (i5 < lilArrM14874iiIiiL.length) {
                            lilArr4[i] = lilArrM14874iiIiiL[i5];
                            i5++;
                            i++;
                        }
                        Lil[] lilArrM859iILiiLl = AbstractC1188ili.m859iILiiLl(lilArr4, null, this.f18585Lilil);
                        if (lilArrM859iILiiLl != null && lilArrM859iILiiLl.length != 0) {
                            if (lilArrM859iILiiLl.length == 1) {
                                lilArr2[i2] = lilArrM859iILiiLl[0];
                            } else {
                                try {
                                    AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[lilArrM859iILiiLl.length];
                                    System.arraycopy(lilArrM859iILiiLl, 0, abstractC3741ILlArr, 0, lilArrM859iILiiLl.length);
                                    lilArr2[i2] = this.f18585Lilil.m14960LLlI1(abstractC3741ILlArr);
                                } catch (ArrayStoreException unused) {
                                    abstractC1188ili.mo559IlL1ll1().iIli("Cannot compute glb of " + Arrays.toString(lilArrM859iILiiLl), null);
                                }
                            }
                        }
                        return null;
                    }
                    if (i3 == 2) {
                        lilArr2[i2] = iliLL1i.f381Lilil;
                    }
                }
            }
        }
        return lilArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public Lil mo598(Lil lil) {
        return new lIiI(this.f18580IIL, this.f18586LlI1, (AbstractC3741ILl) lil, this.f18585Lilil);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: 丨丨1l1丨 */
    public LlLLL[] mo6601l1() {
        return this.f18587lilli;
    }

    /* JADX INFO: renamed from: 丨丨1lIii, reason: contains not printable characters */
    public AbstractC3741ILl m148991lIii() {
        long j = this.f18424ILlLl;
        if ((16777216 & j) != 0) {
            this.f18424ILlLl = j & (-16777217);
            AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) BinaryTypeBinding.m14714iIlI(this.f18580IIL, this.f18585Lilil, false);
            long j2 = (abstractC3741ILl.f18424ILlLl & 2048) | this.f18424ILlLl;
            this.f18424ILlLl = j2;
            Lil[] lilArr = this.f18586LlI1;
            if (lilArr != null) {
                int length = lilArr.length;
                if ((this.f18580IIL.f18424ILlLl & 128) == 0) {
                    long j3 = j2 & (-129);
                    this.f18424ILlLl = j3;
                    AbstractC3741ILl abstractC3741ILl2 = this.f18583LL1L11;
                    if (abstractC3741ILl2 != null) {
                        this.f18424ILlLl = j3 | (abstractC3741ILl2.f18424ILlLl & 128);
                    }
                }
                for (int i = 0; i < length; i++) {
                    Lil lilM14714iIlI = BinaryTypeBinding.m14714iIlI(this.f18586LlI1[i], this.f18585Lilil, true);
                    this.f18586LlI1[i] = lilM14714iIlI;
                    this.f18424ILlLl = (lilM14714iIlI.f18424ILlLl & 2176) | this.f18424ILlLl;
                }
            }
        }
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: 丨丨I丨 */
    public LlLLL[] mo663I() {
        if ((this.f18424ILlLl & 8192) != 0) {
            return this.f18587lilli;
        }
        try {
            LlLLL[] llLLLArrMo663I = this.f18580IIL.mo663I();
            int length = llLLLArrMo663I.length;
            LlLLL[] llLLLArr = new LlLLL[length];
            for (int i = 0; i < length; i++) {
                llLLLArr[i] = new i1I1I1l(this, llLLLArrMo663I[i]);
            }
            this.f18587lilli = llLLLArr;
            this.f18424ILlLl |= 8192;
            return this.f18587lilli;
        } catch (Throwable th) {
            if (this.f18587lilli == null) {
                this.f18587lilli = I1I.f32405ii1IlLLL;
            }
            this.f18424ILlLl = 8192 | this.f18424ILlLl;
            throw th;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨Li丨i */
    public void mo599Lii(IlL1ll1 ilL1ll1, AbstractC3741ILl abstractC3741ILl, C3742il c3742il) {
        boolean z;
        if (this.f18580IIL == ilL1ll1) {
            this.f18580IIL = abstractC3741ILl;
            AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILl.mo764lliiI1();
            if (abstractC3741ILlMo764lliiI1 != null) {
                if (!abstractC3741ILl.mo14788llI11I()) {
                    abstractC3741ILlMo764lliiI1 = (AbstractC3741ILl) c3742il.iIlLiL(abstractC3741ILlMo764lliiI1);
                }
                this.f18583LL1L11 = abstractC3741ILlMo764lliiI1;
            }
            z = true;
        } else {
            z = false;
        }
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr != null) {
            int length = lilArr.length;
            for (int i = 0; i < length; i++) {
                Lil[] lilArr2 = this.f18586LlI1;
                if (lilArr2[i] == ilL1ll1) {
                    lilArr2[i] = c3742il.iIlLiL(abstractC3741ILl);
                    z = true;
                }
            }
        }
        if (z) {
            m14897li(this.f18580IIL, this.f18586LlI1);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public String mo6001() {
        StringBuffer stringBuffer = new StringBuffer(super.mo6001());
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr != null && lilArr.length > 0) {
            stringBuffer.append(Typography.less);
            int length = this.f18586LlI1.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(this.f18586LlI1[i].mo6001());
            }
            stringBuffer.append(Typography.greater);
        }
        return stringBuffer.toString();
    }

    public lIiI(AbstractC3741ILl abstractC3741ILl, Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2, C3742il c3742il) {
        this.f18585Lilil = c3742il;
        this.f18583LL1L11 = abstractC3741ILl2;
        if (!abstractC3741ILl.m14772LI1l() && lilArr == null && !(this instanceof iil1)) {
            throw new IllegalStateException();
        }
        m14897li(abstractC3741ILl, lilArr);
        if (abstractC3741ILl instanceof IlL1ll1) {
            ((IlL1ll1) abstractC3741ILl).m8391ILLL1(this, c3742il);
        }
        if (lilArr != null) {
            int length = lilArr.length;
            for (int i = 0; i < length; i++) {
                Lil lil = lilArr[i];
                if (lil instanceof IlL1ll1) {
                    ((IlL1ll1) lil).m8391ILLL1(this, c3742il);
                }
                if (lilArr[i].I1()) {
                    this.f18424ILlLl |= 1048576;
                }
            }
        }
        if (abstractC3741ILl2 != null && abstractC3741ILl2.I1()) {
            this.f18424ILlLl |= 1048576;
        }
        this.f18424ILlLl |= 16777216;
        this.f32433IiIllLI = abstractC3741ILl.f32433IiIllLI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public Lil IlILI() {
        if (!I1()) {
            return this;
        }
        return this.f18585Lilil.m14935ill((AbstractC3741ILl) this.f18585Lilil.ILI1Ll(this.f18580IIL), this.f18586LlI1, this.f18583LL1L11, this.f18585Lilil.m14908I1L11L(this.f18425II));
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean L1iI1(int i) {
        Lil lilMo569I1L11L = mo569I1L11L();
        if (lilMo569I1L11L instanceof AbstractC3741ILl) {
            return ((AbstractC3741ILl) lilMo569I1L11L).L1iI1(i);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public int LLI() {
        return ilii().LLI();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean Ll1(Lil[] lilArr, int i) {
        if (super.Ll1(lilArr, i)) {
            return true;
        }
        Lil[] lilArr2 = this.f18586LlI1;
        if (lilArr2 != null) {
            int length = lilArr2.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (Lil.lIlIl(this.f18586LlI1[i2], this) && this.f18586LlI1[i2].Ll1(lilArr, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iI丨1LI */
    public boolean mo635iI1LI(Lil lil) {
        AbstractC3741ILl abstractC3741ILlMo764lliiI1;
        if (Lil.m14849iI1iI(this, lil)) {
            return true;
        }
        if (lil == null) {
            return false;
        }
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 260) {
            if (iMo507llL1ii != 516) {
                if (iMo507llL1ii != 1028) {
                    if (iMo507llL1ii != 8196) {
                        if (Lil.m14849iI1iI(mo569I1L11L(), lil)) {
                            return true;
                        }
                        return false;
                    }
                } else {
                    return Lil.m14849iI1iI(mo569I1L11L(), lil.mo569I1L11L());
                }
            }
            return ((IliLL1i) lil).m583ili(this);
        }
        lIiI liii = (lIiI) lil;
        if (Lil.lIlIl(this.f18580IIL, liii.f18580IIL)) {
            return false;
        }
        if (!mo14788llI11I() && (abstractC3741ILlMo764lliiI1 = mo764lliiI1()) != null) {
            AbstractC3741ILl abstractC3741ILlMo764lliiI12 = liii.mo764lliiI1();
            if (abstractC3741ILlMo764lliiI12 == null) {
                return false;
            }
            if ((abstractC3741ILlMo764lliiI12.f18424ILlLl & FileUtils.ONE_GB) == 0) {
                if (Lil.lIlIl(abstractC3741ILlMo764lliiI1, abstractC3741ILlMo764lliiI12)) {
                    return false;
                }
            } else if (!abstractC3741ILlMo764lliiI1.mo635iI1LI(liii.mo764lliiI1())) {
                return false;
            }
        }
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr != C3734lIII.f18279lIliI) {
            if (lilArr == null) {
                if (liii.f18586LlI1 == null) {
                    return true;
                }
                return false;
            }
            int length = lilArr.length;
            Lil[] lilArr2 = liii.f18586LlI1;
            if (lilArr2 == null || lilArr2.length != length) {
                return false;
            }
            for (int i = 0; i < length; i++) {
                if (!this.f18586LlI1[i].m14853LL(lilArr2[i])) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iL1丨1ll */
    public Lil mo577iL11ll() {
        if (m14866i11i()) {
            return this.f18585Lilil.ILI1Ll(this);
        }
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public int il() {
        return ilii().il();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨l丨 */
    public String mo580ill() {
        if (m14866i11i()) {
            return mo6001();
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        AbstractC3741ILl abstractC3741ILl = this.f18580IIL;
        if (abstractC3741ILl instanceof IlL1ll1) {
            stringBuffer.append(abstractC3741ILl);
        } else {
            stringBuffer.append(abstractC3741ILl.mo550LIIlL());
        }
        Lil[] lilArr = this.f18586LlI1;
        if (lilArr != null && lilArr.length > 0) {
            stringBuffer.append(Typography.less);
            int length = this.f18586LlI1.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(this.f18586LlI1[i].mo580ill());
            }
            stringBuffer.append(Typography.greater);
        }
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨丨Ll */
    public lI11lLL[] mo763iLl() {
        return ilii().mo763iLl();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public AbstractC3741ILl[] ll1i() {
        return ilii().ll1i();
    }

    @Override // Il1iLLi.li1Ii1i
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo603lLi1LL() {
        return m14851IL11L();
    }

    public String toString() {
        String strMo580ill;
        String string;
        String string2;
        String strMo580ill2;
        if (m14866i11i()) {
            return mo6001();
        }
        StringBuffer stringBuffer = new StringBuffer(30);
        if (this.f18580IIL instanceof IlL1ll1) {
            stringBuffer.append(mo580ill());
        } else {
            if (LlLl111l()) {
                stringBuffer.append("deprecated ");
            }
            if (m14781l1iII()) {
                stringBuffer.append("public ");
            }
            if (m14789lL1()) {
                stringBuffer.append("protected ");
            }
            if (m14786LIL1li()) {
                stringBuffer.append("private ");
            }
            if (m14767II1LL() && LiL1()) {
                stringBuffer.append("abstract ");
            }
            if (mo14788llI11I() && m14865IillIi()) {
                stringBuffer.append("static ");
            }
            if (ililL1L1()) {
                stringBuffer.append("final ");
            }
            if (mo14778i1I1I1l()) {
                stringBuffer.append("enum ");
            } else if (mo14730Ll1()) {
                stringBuffer.append("@interface ");
            } else if (LiL1()) {
                stringBuffer.append("class ");
            } else {
                stringBuffer.append("interface ");
            }
            stringBuffer.append(mo580ill());
            stringBuffer.append("\n\textends ");
            AbstractC3741ILl abstractC3741ILl = this.f32586LIIL;
            if (abstractC3741ILl == null) {
                strMo580ill = "NULL TYPE";
            } else {
                strMo580ill = abstractC3741ILl.mo580ill();
            }
            stringBuffer.append(strMo580ill);
            AbstractC3741ILl[] abstractC3741ILlArr = this.f18582LLil1iI;
            if (abstractC3741ILlArr != null) {
                if (abstractC3741ILlArr != I1I.f18366iI1II) {
                    stringBuffer.append("\n\timplements : ");
                    int length = this.f18582LLil1iI.length;
                    for (int i = 0; i < length; i++) {
                        if (i > 0) {
                            stringBuffer.append(", ");
                        }
                        AbstractC3741ILl abstractC3741ILl2 = this.f18582LLil1iI[i];
                        if (abstractC3741ILl2 == null) {
                            strMo580ill2 = "NULL TYPE";
                        } else {
                            strMo580ill2 = abstractC3741ILl2.mo580ill();
                        }
                        stringBuffer.append(strMo580ill2);
                    }
                }
            } else {
                stringBuffer.append("NULL SUPERINTERFACES");
            }
            if (mo764lliiI1() != null) {
                stringBuffer.append("\n\tenclosing type : ");
                stringBuffer.append(mo764lliiI1().mo580ill());
            }
            LlLLL[] llLLLArr = this.f18587lilli;
            if (llLLLArr != null) {
                if (llLLLArr != I1I.f32405ii1IlLLL) {
                    stringBuffer.append("\n/*   fields   */");
                    int length2 = this.f18587lilli.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        stringBuffer.append('\n');
                        LlLLL llLLL = this.f18587lilli[i2];
                        if (llLLL != null) {
                            string2 = llLLL.toString();
                        } else {
                            string2 = "NULL FIELD";
                        }
                        stringBuffer.append(string2);
                    }
                }
            } else {
                stringBuffer.append("NULL FIELDS");
            }
            I1L11L[] i1l11lArr = this.f18581IilL;
            if (i1l11lArr != null) {
                if (i1l11lArr != I1I.f18362I1l) {
                    stringBuffer.append("\n/*   methods   */");
                    int length3 = this.f18581IilL.length;
                    for (int i3 = 0; i3 < length3; i3++) {
                        stringBuffer.append('\n');
                        I1L11L i1l11l = this.f18581IilL[i3];
                        if (i1l11l != null) {
                            string = i1l11l.toString();
                        } else {
                            string = "NULL METHOD";
                        }
                        stringBuffer.append(string);
                    }
                }
            } else {
                stringBuffer.append("NULL METHODS");
            }
            stringBuffer.append("\n\n");
        }
        return stringBuffer.toString();
    }
}
