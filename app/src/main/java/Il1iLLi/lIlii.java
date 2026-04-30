package Il1iLLi;

import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: renamed from: Il1iLLi.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lIlii extends iIi1 {

    /* JADX INFO: renamed from: II1l, reason: collision with root package name */
    public char[] f21649II1l;

    /* JADX INFO: renamed from: ll1丨111i, reason: contains not printable characters */
    public int f454ll1111i;

    /* JADX INFO: renamed from: 丨II丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f455II;

    /* JADX INFO: renamed from: 丨il1, reason: contains not printable characters */
    public lIlii f456il1;

    /* JADX INFO: renamed from: Il1iLLi.lI丨lii$IL1Iii */
    public class IL1Iii implements li1Ii1i {

        /* JADX INFO: renamed from: ILiL, reason: collision with root package name */
        public final /* synthetic */ lIlii f21650ILiL;

        @Override // Il1iLLi.li1Ii1i
        /* JADX INFO: renamed from: l丨Li1LL */
        public boolean mo603lLi1LL() {
            return false;
        }

        public IL1Iii(lIlii lilii) {
            this.f21650ILiL = lilii;
        }

        @Override // Il1iLLi.li1Ii1i
        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IL1Iii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1) {
            return llLI1 == lIlii.this ? this.f21650ILiL : llLI1;
        }

        @Override // Il1iLLi.li1Ii1i
        public C3742il Ilil() {
            return lIlii.this.f18432lilli;
        }
    }

    public lIlii(AbstractC3741ILl abstractC3741ILl, char[] cArr, char[] cArr2, int i, int i2, int i3, C3742il c3742il) {
        super(abstractC3741ILl, cArr, i, i2, i3, c3742il);
        this.f454ll1111i = 0;
        this.f21649II1l = cArr2;
        this.f456il1 = this;
    }

    @Override // Il1iLLi.iIi1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Lil丨I丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo573LilI(AbstractC1188ili abstractC1188ili) {
        return this;
    }

    @Override // Il1iLLi.iIi1
    public void i1IlIiLI(AbstractC1188ili abstractC1188ili, lIiI liii) {
    }

    @Override // Il1iLLi.iIi1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨iiL丨 */
    public boolean mo579iliiL(boolean z) {
        if (!z) {
            return false;
        }
        if (this.f32463LIii1II) {
            return true;
        }
        this.f32463LIii1II = true;
        try {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f439LL1L11;
            if (lil != null && !lil.mo579iliiL(z)) {
                return false;
            }
            if (this.f455II != null) {
                int i = 0;
                while (true) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f455II;
                    if (i >= lilArr.length) {
                        break;
                    }
                    if (!lilArr[i].mo579iliiL(z)) {
                        return false;
                    }
                    i++;
                }
            }
            return true;
        } finally {
            this.f32463LIii1II = false;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I1L丨11L */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo569I1L11L() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f455II;
        if (lilArr == null || lilArr.length <= 1) {
            return this.f18429LLi1 == null ? this.f18432lilli.m14953i11LL(TypeConstants.f18510iLI) : super.mo569I1L11L();
        }
        AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[lilArr.length];
        int i = 0;
        boolean z = false;
        while (true) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f455II;
            if (i >= lilArr2.length) {
                break;
            }
            AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lilArr2[i].mo569I1L11L();
            abstractC3741ILlArr[i] = abstractC3741ILl;
            if (i > 0 && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILlArr[0], abstractC3741ILl)) {
                z = true;
            }
            i++;
        }
        return !z ? abstractC3741ILlArr[0] : this.f18432lilli.m14960LLlI1(abstractC3741ILlArr);
    }

    public boolean ILiL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, AbstractC3741ILl abstractC3741ILl) {
        this.f455II = lilArr;
        if (lilArr.length > 0) {
            this.f18430Lilil = lilArr[0];
        }
        if (!AbstractC3741ILl.ii(lilArr)) {
            return false;
        }
        int i = 0;
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : lilArr) {
            if (!(lil instanceof AbstractC3741ILl)) {
                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lil.IL1(), this)) {
                    return false;
                }
            } else if (this.f18429LLi1 == null && lil.LiL1()) {
                this.f18429LLi1 = (AbstractC3741ILl) lil;
            } else if (lil.LII()) {
                i++;
            }
        }
        this.f32462LIIL = new AbstractC3741ILl[i];
        int i2 = 0;
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 : lilArr) {
            if (lil2.LII()) {
                this.f32462LIIL[i2] = (AbstractC3741ILl) lil2;
                i2++;
            }
        }
        if (this.f18429LLi1 != null) {
            return true;
        }
        this.f18429LLi1 = abstractC3741ILl;
        return true;
    }

    @Override // Il1iLLi.iIi1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Il丨iLL1i */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo571IliLL1i(LIll lIll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        boolean zLIlIl;
        AbstractC3741ILl[] abstractC3741ILlArr;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr;
        if (this.f32463LIii1II) {
            return this;
        }
        this.f32463LIii1II = true;
        try {
            AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
            if (abstractC3741ILl != null) {
                abstractC3741ILl = (AbstractC3741ILl) abstractC3741ILl.mo571IliLL1i(lIll, lil);
                zLIlIl = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILl, this.f18429LLi1);
            } else {
                zLIlIl = false;
            }
            AbstractC3741ILl[] abstractC3741ILlArr2 = this.f32462LIIL;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo571IliLL1i = null;
            if (abstractC3741ILlArr2 != null) {
                int length = abstractC3741ILlArr2.length;
                if (zLIlIl) {
                    abstractC3741ILlArr = new AbstractC3741ILl[length];
                    System.arraycopy(abstractC3741ILlArr2, 0, abstractC3741ILlArr, 0, length);
                } else {
                    abstractC3741ILlArr = null;
                }
                for (int i = 0; i < length; i++) {
                    AbstractC3741ILl abstractC3741ILl2 = this.f32462LIIL[i];
                    if (abstractC3741ILl2 != null) {
                        AbstractC3741ILl abstractC3741ILl3 = (AbstractC3741ILl) abstractC3741ILl2.mo571IliLL1i(lIll, lil);
                        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILl3, this.f32462LIIL[i])) {
                            if (abstractC3741ILlArr == null) {
                                abstractC3741ILlArr = new AbstractC3741ILl[length];
                                System.arraycopy(this.f32462LIIL, 0, abstractC3741ILlArr, 0, length);
                            }
                            abstractC3741ILlArr[i] = abstractC3741ILl3;
                            zLIlIl = true;
                        }
                    }
                }
            } else {
                abstractC3741ILlArr = null;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f455II;
            if (lilArr2 != null) {
                int length2 = lilArr2.length;
                if (zLIlIl) {
                    lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length2];
                    System.arraycopy(lilArr2, 0, lilArr, 0, length2);
                } else {
                    lilArr = null;
                }
                for (int i2 = 0; i2 < length2; i2++) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f455II[i2];
                    if (lil2 != null) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo571IliLL1i2 = lil2.mo571IliLL1i(lIll, lil);
                        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lilMo571IliLL1i2, this.f455II[i2])) {
                            if (lilArr == null) {
                                lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length2];
                                System.arraycopy(this.f455II, 0, lilArr, 0, length2);
                            }
                            lilArr[i2] = lilMo571IliLL1i2;
                            zLIlIl = true;
                        }
                    }
                }
            } else {
                lilArr = null;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = this.f18430Lilil;
            if (lil3 != null) {
                lilMo571IliLL1i = lil3.mo571IliLL1i(lIll, lil);
                zLIlIl |= org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(this.f18430Lilil, lilMo571IliLL1i);
            }
            if (!zLIlIl) {
                this.f32463LIii1II = false;
                return this;
            }
            lIlii lilii = (lIlii) mo598(mo764lliiI1());
            lilii.f18424ILlLl = this.f18424ILlLl;
            IL1Iii iL1Iii = new IL1Iii(lilii);
            if (lilMo571IliLL1i != null) {
                lilii.f18430Lilil = AbstractC1188ili.m858i1lL1l(iL1Iii, lilMo571IliLL1i);
            }
            lilii.f18429LLi1 = (AbstractC3741ILl) AbstractC1188ili.m858i1lL1l(iL1Iii, abstractC3741ILl);
            lilii.f32462LIIL = AbstractC1188ili.m864Lii(iL1Iii, abstractC3741ILlArr);
            lilii.f455II = AbstractC1188ili.m860iLl(iL1Iii, lilArr);
            this.f32463LIii1II = false;
            return lilii;
        } catch (Throwable th) {
            this.f32463LIii1II = false;
            throw th;
        }
    }

    @Override // Il1iLLi.iIi1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(TypeConstants.f18579);
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
        stringBuffer.append(this.f21621lii1);
        stringBuffer.append('#');
        stringBuffer.append(this.f435I1IL);
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
        stringBuffer.append(';');
        int length = stringBuffer.length();
        char[] cArr = new char[length];
        stringBuffer.getChars(0, length, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public I1L11L[] mo632LlLiLL(char[] cArr) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f455II;
        if (lilArr.length == 1) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[0];
            if (lil instanceof AbstractC3741ILl) {
                return ((AbstractC3741ILl) lil).mo632LlLiLL(cArr);
            }
        }
        return super.mo632LlLiLL(cArr);
    }

    @Override // Il1iLLi.iIi1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        if (this.f439LL1L11 != null || (lil = this.f18430Lilil) == null) {
            return super.iIi1();
        }
        lIlii lilii = this.f456il1;
        int i = lilii.f454ll1111i;
        if (i >= 2) {
            return this.f21649II1l;
        }
        try {
            lilii.f454ll1111i = i + 1;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f455II;
            if (lilArr == null || lilArr.length <= 1) {
                return lil.iIi1();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f455II[0].iIi1());
            for (int i2 = 1; i2 < this.f455II.length; i2++) {
                stringBuffer.append(Typography.amp);
                stringBuffer.append(this.f455II[i2].iIi1());
            }
            int length = stringBuffer.length();
            char[] cArr = new char[length];
            stringBuffer.getChars(0, length, cArr, 0);
            return cArr;
        } finally {
            this.f456il1.f454ll1111i--;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil iIilII1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f455II;
        if (lilArr != null && lilArr.length > 1) {
            int i = 0;
            while (true) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f455II;
                if (i >= lilArr2.length) {
                    break;
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIilII1 = lilArr2[i].iIilII1(lil);
                if (lilIIilII1 != null) {
                    return lilIIilII1;
                }
                i++;
            }
        }
        return super.iIilII1(lil);
    }

    @Override // Il1iLLi.iIi1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        if (this.f439LL1L11 != null || (lil = this.f18430Lilil) == null) {
            return super.mo520lL();
        }
        lIlii lilii = this.f456il1;
        int i = lilii.f454ll1111i;
        if (i >= 2) {
            return this.f21649II1l;
        }
        try {
            lilii.f454ll1111i = i + 1;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f455II;
            if (lilArr == null || lilArr.length <= 1) {
                return lil.mo520lL();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f455II[0].mo520lL());
            for (int i2 = 1; i2 < this.f455II.length; i2++) {
                stringBuffer.append(Typography.amp);
                stringBuffer.append(this.f455II[i2].mo520lL());
            }
            int length = stringBuffer.length();
            char[] cArr = new char[length];
            stringBuffer.getChars(0, length, cArr, 0);
            return cArr;
        } finally {
            this.f456il1.f454ll1111i--;
        }
    }

    @Override // Il1iLLi.iIi1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo598(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return new lIlii(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:9:0x0010, B:11:0x0014, B:13:0x001d, B:15:0x0023, B:17:0x002e, B:25:0x0043, B:30:0x004a, B:35:0x0055, B:37:0x005d, B:38:0x0060, B:42:0x0067, B:22:0x003a), top: B:51:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r10, Il1iLLi.AbstractC1188ili r11) {
        /*
            r9 = this;
            boolean r0 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r9, r10)
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = r9.f32463LIii1II
            if (r0 == 0) goto Ld
            return r1
        Ld:
            r9.f32463LIii1II = r1
            r0 = 0
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r2 = r9.f455II     // Catch: java.lang.Throwable -> L33
            if (r2 == 0) goto L77
            int r2 = r2.length     // Catch: java.lang.Throwable -> L33
            int r3 = r10.mo507llL1ii()     // Catch: java.lang.Throwable -> L33
            r4 = 8196(0x2004, float:1.1485E-41)
            if (r3 != r4) goto L35
            int r4 = r10.mo585lIII()     // Catch: java.lang.Throwable -> L33
            if (r4 != r1) goto L35
            r3 = r10
            Il1iLLi.Il丨iLL1i r3 = (Il1iLLi.IliLL1i) r3     // Catch: java.lang.Throwable -> L33
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r3 = r3.m5861ILLL1()     // Catch: java.lang.Throwable -> L33
            boolean r4 = r3 instanceof Il1iLLi.C0018     // Catch: java.lang.Throwable -> L33
            if (r4 == 0) goto L40
            Il1iLLi.丨丨丨丨 r3 = (Il1iLLi.C0018) r3     // Catch: java.lang.Throwable -> L33
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r3 = r3.f526IIL     // Catch: java.lang.Throwable -> L33
            goto L41
        L33:
            r10 = move-exception
            goto L7a
        L35:
            r4 = 32772(0x8004, float:4.5923E-41)
            if (r3 != r4) goto L40
            r3 = r10
            Il1iLLi.丨丨丨丨 r3 = (Il1iLLi.C0018) r3     // Catch: java.lang.Throwable -> L33
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r3 = r3.f526IIL     // Catch: java.lang.Throwable -> L33
            goto L41
        L40:
            r3 = 0
        L41:
            if (r3 == 0) goto L63
            int r10 = r3.length     // Catch: java.lang.Throwable -> L33
            r2 = r0
        L45:
            if (r2 < r10) goto L4a
            r9.f32463LIii1II = r0
            return r1
        L4a:
            r4 = r3[r2]     // Catch: java.lang.Throwable -> L33
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r5 = r9.f455II     // Catch: java.lang.Throwable -> L33
            int r6 = r5.length     // Catch: java.lang.Throwable -> L33
            r7 = r0
        L50:
            if (r7 < r6) goto L55
            r9.f32463LIii1II = r0
            return r0
        L55:
            r8 = r5[r7]     // Catch: java.lang.Throwable -> L33
            boolean r8 = r8.LL(r4, r11)     // Catch: java.lang.Throwable -> L33
            if (r8 == 0) goto L60
            int r2 = r2 + 1
            goto L45
        L60:
            int r7 = r7 + 1
            goto L50
        L63:
            r3 = r0
        L64:
            if (r3 < r2) goto L67
            goto L77
        L67:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r4 = r9.f455II     // Catch: java.lang.Throwable -> L33
            r4 = r4[r3]     // Catch: java.lang.Throwable -> L33
            boolean r4 = r4.LL(r10, r11)     // Catch: java.lang.Throwable -> L33
            if (r4 == 0) goto L74
            r9.f32463LIii1II = r0
            return r1
        L74:
            int r3 = r3 + 1
            goto L64
        L77:
            r9.f32463LIii1II = r0
            return r0
        L7a:
            r9.f32463LIii1II = r0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.lIlii.LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, Il1iLLi.丨ili丨):boolean");
    }

    @Override // Il1iLLi.iIi1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iI丨1LI */
    public boolean mo635iI1LI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this, lil)) {
            return true;
        }
        if (lil == null || this.f455II == null) {
            return false;
        }
        int i = 0;
        while (true) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f455II;
            if (i >= lilArr.length) {
                return true;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArr[i];
            if (lil2 != null && lil2.I1IILIIL()) {
                if (!lil2.Liil1L1l(lil)) {
                    return false;
                }
            } else {
                int iMo507llL1ii = lil.mo507llL1ii();
                if ((iMo507llL1ii == 516 || iMo507llL1ii == 8196) && !((IliLL1i) lil).m583ili(lil2)) {
                    return false;
                }
            }
            i++;
        }
    }

    public lIlii(lIlii lilii) {
        super(lilii);
        this.f454ll1111i = 0;
        this.f32434iIL = p046LIIi.ILil.IL1Iii(lilii.f32434iIL, '\'');
        this.f21649II1l = lilii.f21649II1l;
        this.f455II = lilii.f455II;
        this.f456il1 = lilii.f456il1;
    }
}
