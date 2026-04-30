package L1IIlli;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import Il1iLLi.IillIi;
import Il1iLLi.LIiiILi;
import Il1iLLi.LL;
import Il1iLLi.Li1l;
import Il1iLLi.LlLLL;
import Il1iLLi.lI11lLL;
import LlIII.I11L;
import LlIII.llI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortMethod;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortType;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.ShouldNotImplement;
import p178lLIL.I11li1;
import p178lLIL.IiL;
import p178lLIL.L11I;
import p178lLIL.iIi1;
import p178lLIL.iIlLiL;
import p178lLIL.lIlii;
import p185lil.IL11L;
import p185lil.ILI1Ll;
import p185lil.L111;
import p185lil.L1iI1;
import p185lil.LIlLi;
import p185lil.iIl1il;
import p185lil.iIlL1;
import p185lil.iiIIi11;
import p185lil.iil1;
import p185lil.ill1LI1l;
import p185lil.lLi1LL;
import p185lil.li;
import p18811.IL;
import p18811.iILLL1;
import p18811.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ILil implements TypeConstants {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public byte[] f22080I1LI11;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public int f983I1l;

    /* JADX INFO: renamed from: ILiL, reason: collision with root package name */
    public IiL f22081ILiL;

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public Set f984ILi;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public int f985Ill;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public boolean f22082LIIiL;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public List f22083LIL;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public boolean f22084Ll11LL11;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public ILil f22085LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public byte[] f22086ii1IlLLL;

    /* JADX INFO: renamed from: ilIlIiI, reason: collision with root package name */
    public byte[] f22087ilIlIiI;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public int f986i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public Map f987iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public int f22088l11IL;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public long f22089l1LIiIl;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public int f22090liliiL1;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public List f988lIliI;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public boolean f989I1IlL;

    /* JADX INFO: renamed from: 丨Li, reason: contains not printable characters */
    public int f990Li;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public LL f991Lii;

    /* JADX INFO: renamed from: 丨l丨ILiL, reason: contains not printable characters */
    public L11I f992lILiL;

    public class I1I implements Comparator {
        public I1I() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((lIlii) obj).f31901IL1Iii - ((lIlii) obj2).f31901IL1Iii;
        }
    }

    public class IL1Iii implements Comparator {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) obj;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) obj2;
            Boolean bool = (Boolean) ILil.this.f987iI1II.get(obj);
            Boolean bool2 = (Boolean) ILil.this.f987iI1II.get(obj2);
            if (bool.booleanValue()) {
                if (!bool2.booleanValue()) {
                    return 1;
                }
            } else if (bool2.booleanValue()) {
                return -1;
            }
            return p046LIIi.ILil.m1947IiL(lil.mo549IIi(), lil2.mo549IIi());
        }

        public IL1Iii() {
        }
    }

    /* JADX INFO: renamed from: L1IIlli.ILil$ILil, reason: collision with other inner class name */
    public class C0034ILil implements Comparator {
        public C0034ILil() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return p046LIIi.ILil.m1947IiL(((org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) obj).mo549IIi(), ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) obj2).mo549IIi());
        }
    }

    public ILil(LL ll2) {
        this.f22083LIL = null;
        this.f989I1IlL = false;
        this.f988lIliI = null;
        this.f992lILiL = new L11I(this);
        IL ilM872IiL = ll2.f419lilli.m872IiL();
        this.f22089l1LIiIl = ilM872IiL.f32964ILL;
        this.f22088l11IL = ilM872IiL.f19100IL;
        this.f991Lii = ll2;
        this.f22084Ll11LL11 = ll2.m14865IillIi();
        long j = this.f22089l1LIiIl;
        if (j >= 3276800) {
            int i = this.f22088l11IL;
            this.f22088l11IL = i | 8;
            if (j >= 3407872) {
                this.f22088l11IL = i | 40;
                this.f22081ILiL = new iIlLiL(this);
                if (ilM872IiL.f32966Ilil) {
                    this.f22088l11IL |= 64;
                }
            } else {
                this.f22081ILiL = new iIi1(this);
            }
        } else if (j == 2949124) {
            this.f22089l1LIiIl = 2949123L;
            this.f22088l11IL |= 16;
            this.f22081ILiL = new iIi1(this);
        } else {
            this.f22081ILiL = new IiL(this);
        }
        L1li1(this.f991Lii.liIi().length + this.f991Lii.mo663I().length);
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static void m1489L11(IL11L il11l, IL il2) {
        m1492(il11l, null, il2);
    }

    public final int IIi1II(byte[] bArr, int i, int i2) {
        int i3 = i + i2;
        return (bArr[i3] << 8) + (bArr[i3 + 1] & 255);
    }

    public final int ILI1Ll(p178lLIL.IL1Iii[] iL1IiiArr, int i, int i2) {
        int i3;
        int length = iL1IiiArr.length;
        int i4 = this.f22090liliiL1;
        if (i2 == 0) {
            i3 = 0;
        } else {
            if (i4 + 10 >= this.f22080I1LI11.length) {
                IL1(10);
            }
            int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17547lIII);
            byte[] bArr = this.f22080I1LI11;
            int i5 = this.f22090liliiL1;
            int i6 = i5 + 1;
            this.f22090liliiL1 = i6;
            bArr[i5] = (byte) (iM13896L11I >> 8);
            int i7 = i5 + 2;
            this.f22090liliiL1 = i7;
            bArr[i6] = (byte) iM13896L11I;
            int i8 = i5 + 6;
            this.f22090liliiL1 = i5 + 8;
            int i9 = 0;
            for (int i10 = 0; i10 < length && i2 != 0; i10++) {
                p178lLIL.IL1Iii iL1Iii = iL1IiiArr[i10];
                if ((iL1Iii.f17534lLi1LL & 2) != 0) {
                    int i11 = this.f22090liliiL1;
                    li(iL1Iii, i11);
                    i2--;
                    if (this.f22090liliiL1 != i11) {
                        i9++;
                    }
                }
            }
            if (i9 != 0) {
                byte[] bArr2 = this.f22080I1LI11;
                bArr2[i8] = (byte) (i9 >> 8);
                bArr2[i5 + 7] = (byte) i9;
                int i12 = (this.f22090liliiL1 - i7) - 4;
                bArr2[i7] = (byte) (i12 >> 24);
                bArr2[i5 + 3] = (byte) (i12 >> 16);
                bArr2[i5 + 4] = (byte) (i12 >> 8);
                bArr2[i5 + 5] = (byte) i12;
                i3 = 1;
            } else {
                this.f22090liliiL1 = i4;
                i3 = 0;
            }
        }
        int i13 = this.f22090liliiL1;
        if (i == 0) {
            return i3;
        }
        if (i13 + 10 >= this.f22080I1LI11.length) {
            IL1(10);
        }
        int iM13896L11I2 = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17544LlLLL);
        byte[] bArr3 = this.f22080I1LI11;
        int i14 = this.f22090liliiL1;
        int i15 = i14 + 1;
        this.f22090liliiL1 = i15;
        bArr3[i14] = (byte) (iM13896L11I2 >> 8);
        int i16 = i14 + 2;
        this.f22090liliiL1 = i16;
        bArr3[i15] = (byte) iM13896L11I2;
        int i17 = i14 + 6;
        this.f22090liliiL1 = i14 + 8;
        int i18 = 0;
        for (int i19 = 0; i19 < length && i != 0; i19++) {
            p178lLIL.IL1Iii iL1Iii2 = iL1IiiArr[i19];
            if ((iL1Iii2.f17534lLi1LL & 1) != 0) {
                i--;
                int i20 = this.f22090liliiL1;
                li(iL1Iii2, i20);
                if (this.f22090liliiL1 != i20) {
                    i18++;
                }
            }
        }
        if (i18 == 0) {
            this.f22090liliiL1 = i13;
            return i3;
        }
        byte[] bArr4 = this.f22080I1LI11;
        bArr4[i17] = (byte) (i18 >> 8);
        bArr4[i14 + 7] = (byte) i18;
        int i21 = (this.f22090liliiL1 - i16) - 4;
        bArr4[i16] = (byte) (i21 >> 24);
        bArr4[i14 + 3] = (byte) (i21 >> 16);
        bArr4[i14 + 4] = (byte) (i21 >> 8);
        bArr4[i14 + 5] = (byte) i21;
        return i3 + 1;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m1503L111(org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr, List list) {
        int length = i1iArr.length;
        for (int i = 0; i < length; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I i1i = i1iArr[i];
            if ((i1i.f18149lILiL & 1048576) != 0) {
                i1i.m14506IillIi(22, i, list);
            }
        }
    }

    /* JADX INFO: renamed from: LLi丨l, reason: contains not printable characters */
    public final int m1506LLil(byte[] bArr, int i, int i2) {
        int i3 = i + i2;
        return ((bArr[i3] & 255) << 8) + (bArr[i3 + 1] & 255);
    }

    public void Li1l(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        m1555llI11I(null, 32768);
        int iLlliI = this.f992lILiL.llliI(TypeConstants.f32535LliLiLl);
        byte[] bArr = this.f22080I1LI11;
        int i = this.f22090liliiL1;
        int i2 = i + 1;
        this.f22090liliiL1 = i2;
        bArr[i] = (byte) (iLlliI >> 8);
        int i3 = i + 2;
        this.f22090liliiL1 = i3;
        bArr[i2] = (byte) iLlliI;
        this.f22081ILiL.f17569llL1ii = 0;
        int i4 = i + 3;
        this.f22090liliiL1 = i4;
        bArr[i3] = 0;
        int i5 = i + 4;
        this.f22090liliiL1 = i5;
        bArr[i4] = 0;
        int i6 = i + 5;
        this.f22090liliiL1 = i6;
        bArr[i5] = 0;
        int i7 = i + 6;
        this.f22090liliiL1 = i7;
        bArr[i6] = 0;
        int i8 = i + 7;
        this.f22090liliiL1 = i8;
        bArr[i7] = 0;
        int i9 = i + 8;
        this.f22090liliiL1 = i9;
        bArr[i8] = 0;
        int i10 = i + 9;
        this.f22090liliiL1 = i10;
        bArr[i9] = 0;
        this.f22090liliiL1 = i + 10;
        bArr[i10] = 0;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m1509LlIl(int[] iArr) {
        if (iArr == null) {
            if (this.f22090liliiL1 + 1 >= this.f22080I1LI11.length) {
                IL1(1);
            }
            byte[] bArr = this.f22080I1LI11;
            int i = this.f22090liliiL1;
            this.f22090liliiL1 = i + 1;
            bArr[i] = 0;
            return;
        }
        int length = iArr.length;
        if (this.f22090liliiL1 + length >= this.f22080I1LI11.length) {
            IL1(length + 1);
        }
        byte[] bArr2 = this.f22080I1LI11;
        int i2 = this.f22090liliiL1;
        this.f22090liliiL1 = i2 + 1;
        bArr2[i2] = (byte) (iArr.length / 2);
        for (int i3 : iArr) {
            byte[] bArr3 = this.f22080I1LI11;
            int i4 = this.f22090liliiL1;
            this.f22090liliiL1 = i4 + 1;
            bArr3[i4] = (byte) i3;
        }
    }

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public void m1511LllI11(LL ll2, IL il2) {
        if (ll2 != null) {
            this.f991Lii = ll2;
            this.f22084Ll11LL11 = ll2.m14865IillIi();
        } else {
            this.f991Lii = null;
            this.f22084Ll11LL11 = false;
        }
        long j = il2.f32964ILL;
        this.f22089l1LIiIl = j;
        int i = il2.f19100IL;
        this.f22088l11IL = i;
        if (j >= 3276800) {
            this.f22088l11IL = i | 8;
            if (j >= 3407872) {
                this.f22088l11IL = i | 40;
                if (!(this.f22081ILiL instanceof iIlLiL) && this.f991Lii != null) {
                    this.f22081ILiL = new iIlLiL(this);
                }
                if (il2.f32966Ilil) {
                    this.f22088l11IL |= 64;
                }
            }
        } else if (j == 2949124) {
            this.f22089l1LIiIl = 2949123L;
            this.f22088l11IL = i | 16;
        }
        this.f22087ilIlIiI = null;
        this.f992lILiL.m13900lIII();
        this.f22081ILiL.LIii1II(this);
        this.f990Li = 0;
        this.f22090liliiL1 = 0;
        this.f22082LIIiL = false;
        this.f22085LlIILI = null;
        this.f983I1l = 0;
        this.f986i1i = 0;
        this.f985Ill = 0;
        Map map = this.f987iI1II;
        if (map != null) {
            map.clear();
        }
        List list = this.f22083LIL;
        if (list != null) {
            list.clear();
        }
        this.f988lIliI = null;
        this.f984ILi = null;
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m1525iliiL(char[] cArr, AbstractC1188ili abstractC1188ili, boolean z) {
        Map map;
        Map map2;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = null;
        if (cArr.length == 1) {
            char c = cArr[0];
            if (c == 'F') {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18421ilILI;
            }
            if (c == 'S') {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32461lili;
            }
            if (c == 'Z') {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18420IlL;
            }
            if (c == 'I') {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
            }
            if (c == 'J') {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl;
            }
            switch (c) {
                case 'B':
                    return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18422i1iIiI;
                case 'C':
                    return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32455Il1;
                case 'D':
                    return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii;
                default:
                    return null;
            }
        }
        if (cArr[0] != '[') {
            if (!z) {
                cArr = p046LIIi.ILil.iI(cArr, 1, cArr.length - 1);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) abstractC1188ili.m889iI1LI(p046LIIi.ILil.m1962ili11(IOUtils.DIR_SEPARATOR_UNIX, cArr));
            if (!lil2.Lil()) {
                IillIi iillIi = (IillIi) lil2;
                if ((iillIi.mo605lIlii() & 4) != 0) {
                    return iillIi.llI();
                }
                if ((iillIi.mo605lIlii() & 1) != 0 && (map = this.f987iI1II) != null) {
                    for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 : map.keySet()) {
                        if (p046LIIi.ILil.I11li1(lil3.mo549IIi(), cArr)) {
                            return lil3;
                        }
                    }
                }
            }
            return lil2;
        }
        int iLLIL1 = lLIL1(cArr);
        if (cArr.length - iLLIL1 != 1) {
            char[] cArrII = p046LIIi.ILil.iI(cArr, iLLIL1 + 1, cArr.length - 1);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLlI = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) abstractC1188ili.m889iI1LI(p046LIIi.ILil.m1962ili11(IOUtils.DIR_SEPARATOR_UNIX, cArrII));
            if (!lilLlI.Lil()) {
                IillIi iillIi2 = (IillIi) lilLlI;
                if ((iillIi2.mo605lIlii() & 4) != 0) {
                    lilLlI = iillIi2.llI();
                } else if ((iillIi2.mo605lIlii() & 1) != 0 && (map2 = this.f987iI1II) != null) {
                    Iterator it = map2.keySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) it.next();
                        if (p046LIIi.ILil.I11li1(lil4.mo549IIi(), cArrII)) {
                            lilLlI = lil4;
                            break;
                        }
                    }
                }
            }
            return abstractC1188ili.m903lIiI(lilLlI, iLLIL1);
        }
        char c2 = cArr[cArr.length - 1];
        if (c2 == 'F') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18421ilILI;
        } else if (c2 == 'S') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32461lili;
        } else if (c2 == 'V') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1;
        } else if (c2 == 'Z') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18420IlL;
        } else if (c2 == 'I') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
        } else if (c2 != 'J') {
            switch (c2) {
                case 'B':
                    lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18422i1iIiI;
                    break;
                case 'C':
                    lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32455Il1;
                    break;
                case 'D':
                    lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii;
                    break;
            }
        } else {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl;
        }
        return abstractC1188ili.m903lIiI(lil, iLLIL1);
    }

    public void lI11lLL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        m1529iLI(lil, false);
    }

    public final int lLIL1(char[] cArr) {
        int i = 0;
        while (cArr[i] == '[') {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m1542ILI(char[] cArr, AbstractC1188ili abstractC1188ili) {
        Map map;
        Map map2;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        if (cArr[0] != '[') {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) abstractC1188ili.m889iI1LI(p046LIIi.ILil.m1962ili11(IOUtils.DIR_SEPARATOR_UNIX, cArr));
            if (!lil2.Lil()) {
                IillIi iillIi = (IillIi) lil2;
                if ((iillIi.mo605lIlii() & 4) != 0) {
                    return iillIi.llI();
                }
                if ((iillIi.mo605lIlii() & 1) != 0 && (map = this.f987iI1II) != null) {
                    for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 : map.keySet()) {
                        if (p046LIIi.ILil.I11li1(lil3.mo549IIi(), cArr)) {
                            return lil3;
                        }
                    }
                }
            }
            return lil2;
        }
        int iLLIL1 = lLIL1(cArr);
        if (cArr.length - iLLIL1 != 1) {
            char[] cArrII = p046LIIi.ILil.iI(cArr, iLLIL1 + 1, cArr.length - 1);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLlI = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) abstractC1188ili.m889iI1LI(p046LIIi.ILil.m1962ili11(IOUtils.DIR_SEPARATOR_UNIX, cArrII));
            if (!lilLlI.Lil()) {
                IillIi iillIi2 = (IillIi) lilLlI;
                if ((iillIi2.mo605lIlii() & 4) != 0) {
                    lilLlI = iillIi2.llI();
                } else if ((iillIi2.mo605lIlii() & 1) != 0 && (map2 = this.f987iI1II) != null) {
                    Iterator it = map2.keySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) it.next();
                        if (p046LIIi.ILil.I11li1(lil4.mo549IIi(), cArrII)) {
                            lilLlI = lil4;
                            break;
                        }
                    }
                }
            }
            return abstractC1188ili.m903lIiI(lilLlI, iLLIL1);
        }
        char c = cArr[cArr.length - 1];
        if (c == 'F') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18421ilILI;
        } else if (c == 'S') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32461lili;
        } else if (c == 'V') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1;
        } else if (c == 'Z') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18420IlL;
        } else if (c == 'I') {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
        } else if (c != 'J') {
            switch (c) {
                case 'B':
                    lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18422i1iIiI;
                    break;
                case 'C':
                    lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32455Il1;
                    break;
                case 'D':
                    lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii;
                    break;
                default:
                    lil = null;
                    break;
            }
        } else {
            lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl;
        }
        return abstractC1188ili.m903lIiI(lil, iLLIL1);
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public final int m1543IiIi(char[] cArr, int i, int i2) {
        int i3;
        if (i2 == 0) {
            this.f22090liliiL1 += 7;
            i3 = 11;
        } else {
            i3 = 4;
        }
        if (this.f22090liliiL1 + i3 > this.f22080I1LI11.length) {
            IL1(i3);
        }
        int iM13896L11I = cArr == null ? 0 : this.f992lILiL.m13896L11I(cArr);
        byte[] bArr = this.f22080I1LI11;
        int i4 = this.f22090liliiL1;
        int i5 = i4 + 1;
        this.f22090liliiL1 = i5;
        bArr[i4] = (byte) (iM13896L11I >> 8);
        int i6 = i4 + 2;
        this.f22090liliiL1 = i6;
        bArr[i5] = (byte) iM13896L11I;
        int i7 = 36880 & i;
        int i8 = i4 + 3;
        this.f22090liliiL1 = i8;
        bArr[i6] = (byte) (i7 >> 8);
        this.f22090liliiL1 = i4 + 4;
        bArr[i8] = (byte) i7;
        return i2 + 1;
    }

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public final long m1545IlL1ll1(byte[] bArr, int i, int i2) {
        int i3 = i + i2;
        int i4 = i3 + 2;
        return ((((long) bArr[i3]) & 255) << 24) + ((long) ((bArr[i3 + 1] & 255) << 16)) + ((long) ((bArr[i4] & 255) << 8)) + ((long) (bArr[i3 + 3] & 255));
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public final int m1546i(byte[] bArr, int i, int i2) {
        int i3 = i + i2;
        int i4 = i3 + 2;
        return ((bArr[i3] & 255) << 24) + ((bArr[i3 + 1] & 255) << 16) + ((bArr[i4] & 255) << 8) + (bArr[i3 + 3] & 255);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:51:0x0100. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0c9c  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0ccb  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0cf9  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0d26  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0d4d  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0d6c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0d8b  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0daa  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0dc9  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0de9  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0e09  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0e29  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0e49  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0e69  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0e89  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0ea9  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0ec9  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0ee9  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0f09  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0f29  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0f4e A[LOOP:1: B:19:0x0072->B:325:0x0f4e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0f49 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018c A[PHI: r3
  0x018c: PHI (r3v6 java.util.Map) = (r3v1 java.util.Map), (r3v270 java.util.Map) binds: [B:48:0x00f9, B:60:0x018a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List m1549iIIi1(Il1iLLi.I1L11L r37, int r38, byte[] r39, int r40, int r41, java.util.Map r42, boolean r43, Il1iLLi.AbstractC1188ili r44) {
        /*
            Method dump skipped, instruction units count: 4442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.ILil.m1549iIIi1(Il1iLLi.I1L丨11L, int, byte[], int, int, java.util.Map, boolean, Il1iLLi.丨ili丨):java.util.List");
    }

    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public final int m1559l1L(byte[] bArr, int i, int i2) {
        return bArr[i + i2] & 255;
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public static ILil m1490iI1L1Ll(LL ll2) {
        return ll2.f419lilli.llliI().f18605I1IlL.IL1Iii(ll2);
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public static IllegalArgumentException m1491IL1iLI(char[] cArr, int i) {
        return new IllegalArgumentException("\"" + String.valueOf(cArr) + "\" at " + i);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static void m1492(IL11L il11l, ILil iLil, IL il2) throws Throwable {
        boolean z;
        LL ll2 = il11l.f17837I1IlL;
        ILil iLilM1490iI1L1Ll = m1490iI1L1Ll(ll2);
        iLilM1490iI1L1Ll.m1496IL11L(ll2, iLil, true);
        if (ll2.ii1()) {
            for (AbstractC3741ILl abstractC3741ILl : ll2.f21600LIIL) {
                iLilM1490iI1L1Ll.lI11lLL(abstractC3741ILl);
            }
        }
        if (ll2.m14865IillIi()) {
            iLilM1490iI1L1Ll.lI11lLL(ll2);
        }
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1 : ll2.mo636iiLL()) {
            if ((llLI1.f18424ILlLl & 2048) != 0) {
                llI.I11L(iLilM1490iI1L1Ll, llLI1);
            }
        }
        LlLLL[] llLLLArrMo663I = ll2.mo663I();
        if (llLLLArrMo663I == null || llLLLArrMo663I == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32405ii1IlLLL) {
            if (iLilM1490iI1L1Ll.f22090liliiL1 + 2 >= iLilM1490iI1L1Ll.f22080I1LI11.length) {
                iLilM1490iI1L1Ll.IL1(2);
            }
            byte[] bArr = iLilM1490iI1L1Ll.f22080I1LI11;
            int i = iLilM1490iI1L1Ll.f22090liliiL1;
            int i2 = i + 1;
            iLilM1490iI1L1Ll.f22090liliiL1 = i2;
            bArr[i] = 0;
            iLilM1490iI1L1Ll.f22090liliiL1 = i + 2;
            bArr[i2] = 0;
        } else {
            iLilM1490iI1L1Ll.m1519iILLL1();
        }
        iLilM1490iI1L1Ll.lIlIl();
        p046LIIi.IL1Iii[] iL1IiiArrM1570lLi1LL = il2.m1570lLi1LL();
        if (iL1IiiArrM1570lLi1LL == null) {
            iL1IiiArrM1570lLi1LL = new p046LIIi.IL1Iii[0];
        }
        int length = iL1IiiArrM1570lLi1LL.length;
        p046LIIi.IL1Iii[] iL1IiiArr = new p046LIIi.IL1Iii[length];
        System.arraycopy(iL1IiiArrM1570lLi1LL, 0, iL1IiiArr, 0, length);
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil[] iLilArr = il11l.f17833i1i;
        if (iLilArr != null) {
            if (ll2.LII()) {
                z = ll2.f419lilli.m872IiL().f19110L11I < 3407872;
                iLilM1490iI1L1Ll.m1551il(iL1IiiArr);
            } else {
                z = false;
            }
            for (org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil2 : iLilArr) {
                I1L11L i1l11l = iLil2.f32231l11IL;
                if (i1l11l != null) {
                    if (z) {
                        i1l11l.f359lilIL = 1025;
                    }
                    if (i1l11l.i1()) {
                        if (!ll2.LII()) {
                            iLilM1490iI1L1Ll.ILL(iLil2, i1l11l, iL1IiiArr);
                        }
                    } else if (i1l11l.m510li11()) {
                        iLilM1490iI1L1Ll.ILil(iLil2, i1l11l);
                    } else {
                        iLilM1490iI1L1Ll.m1532lIiI(iLil2, i1l11l, iL1IiiArr);
                    }
                }
            }
            iLilM1490iI1L1Ll.m1501IL();
        }
        IL11L[] il11lArr = il11l.f17831Ill;
        if (il11lArr != null) {
            int length2 = il11lArr.length;
            for (int i3 = 0; i3 < length2; i3++) {
                IL11L il11l2 = il11l.f17831Ill[i3];
                if (il11l2.f17837I1IlL != null) {
                    m1492(il11l2, iLilM1490iI1L1Ll, il2);
                }
            }
        }
        iLilM1490iI1L1Ll.I1I();
        il2.m1561ILl(ll2.mo549IIi(), iLilM1490iI1L1Ll);
    }

    public final int I1(int i) {
        int i2 = this.f22090liliiL1;
        if (i2 + 12 >= this.f22080I1LI11.length) {
            IL1(12);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f31748I1I);
        byte[] bArr = this.f22080I1LI11;
        bArr[i2] = (byte) (iM13896L11I >> 8);
        bArr[i2 + 1] = (byte) iM13896L11I;
        bArr[i2 + 2] = 0;
        bArr[i2 + 3] = 0;
        bArr[i2 + 4] = 0;
        bArr[i2 + 5] = 6;
        bArr[i2 + 6] = 0;
        bArr[i2 + 7] = 1;
        bArr[i2 + 8] = 0;
        bArr[i2 + 9] = 0;
        bArr[i2 + 10] = (byte) (i >> 8);
        bArr[i2 + 11] = (byte) i;
        this.f22090liliiL1 = i2 + 12;
        return 1;
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public final void m1493I11IIi(boolean z, int i, lIlii lilii) {
        I11li1[] i11li1Arr = lilii.f17728IL;
        int length = i11li1Arr.length;
        for (int i2 = !z ? 1 : 0; i2 < length; i2++) {
            i11li1Arr[i2] = null;
        }
        int i3 = this.f22081ILiL.f31767IL1Iii;
        for (int i4 = 0; i4 < i3; i4++) {
            IIiI iIiI = this.f22081ILiL.f31773LlLI1[i4];
            if (iIiI != null) {
                int i5 = iIiI.f21560lili;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iIiI.f473ILlLl;
                int i6 = 0;
                while (true) {
                    if (i6 >= iIiI.f364IlL) {
                        break;
                    }
                    int[] iArr = iIiI.f21559iii;
                    int i7 = i6 << 1;
                    int i8 = iArr[i7];
                    int i9 = iArr[i7 + 1];
                    if (i >= i8 && i < i9) {
                        I11li1[] i11li1Arr2 = lilii.f17728IL;
                        if (i11li1Arr2[i5] == null) {
                            i11li1Arr2[i5] = new I11li1(lil);
                        }
                    } else {
                        i6++;
                    }
                }
            }
        }
    }

    public void I1I() {
        int iM1522iiIIi11;
        IL11L il11l;
        Annotation[] annotationArr;
        byte[] bArr = this.f22080I1LI11;
        int i = this.f985Ill;
        int i2 = i + 1;
        this.f985Ill = i2;
        int i3 = this.f986i1i;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i2] = (byte) i3;
        int i4 = this.f22090liliiL1;
        this.f22090liliiL1 = i4 + 2;
        if ((this.f22088l11IL & 1) != 0) {
            String strReplace = new String(this.f991Lii.f419lilli.Li().lL()).replace('\\', IOUtils.DIR_SEPARATOR_UNIX);
            int iLastIndexOf = strReplace.lastIndexOf(47);
            if (iLastIndexOf != -1) {
                strReplace = strReplace.substring(iLastIndexOf + 1, strReplace.length());
            }
            iM1522iiIIi11 = m15411iIl(strReplace);
        } else {
            iM1522iiIIi11 = 0;
        }
        if (this.f991Lii.LlLl111l()) {
            iM1522iiIIi11 += iIilII1();
        }
        char[] cArrM652Li = this.f991Lii.m652Li();
        if (cArrM652Li != null) {
            iM1522iiIIi11 += m1536l(cArrM652Li);
        }
        if (this.f22089l1LIiIl >= 3211264 && this.f991Lii.m14865IillIi() && !this.f991Lii.li()) {
            iM1522iiIIi11 += iI();
        }
        if (this.f22089l1LIiIl >= 3145728 && (il11l = this.f991Lii.f419lilli.f18404lLi1LL) != null && (annotationArr = il11l.f31975LlIILI) != null) {
            iM1522iiIIi11 += m15401(annotationArr, il11l.m14053IL11L() ? 8796093022208L : this.f991Lii.mo14730Ll1() ? 4466765987840L : 9007267974217728L);
        }
        if (this.f991Lii.m148621iIl()) {
            AbstractC3741ILl abstractC3741ILl = this.f991Lii.f406IIL;
            if (abstractC3741ILl != null) {
                this.f988lIliI = abstractC3741ILl.mo575L1l(this.f988lIliI);
            }
            for (AbstractC3741ILl abstractC3741ILl2 : this.f991Lii.mo589L()) {
                this.f988lIliI = abstractC3741ILl2.mo575L1l(this.f988lIliI);
            }
            iM1522iiIIi11 += m1499I();
        }
        List list = this.f22083LIL;
        if (list != null && !list.isEmpty()) {
            iM1522iiIIi11 += m1494I1L11L(this.f22083LIL);
        }
        Map map = this.f987iI1II;
        int size = map != null ? map.size() : 0;
        if (size != 0) {
            AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[size];
            this.f987iI1II.keySet().toArray(abstractC3741ILlArr);
            Arrays.sort(abstractC3741ILlArr, new IL1Iii());
            iM1522iiIIi11 += m1522iiIIi11(size, abstractC3741ILlArr);
        }
        if (this.f988lIliI != null) {
            m1517iIl1il();
            iM1522iiIIi11++;
        }
        int iM1544IillIi = iM1522iiIIi11 + m1544IillIi();
        if (this.f22089l1LIiIl >= 3604480) {
            iM1544IillIi += LL();
        }
        if (i4 + 2 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i4] = (byte) (iM1544IillIi >> 8);
        bArr2[i4 + 1] = (byte) iM1544IillIi;
        L11I l11i = this.f992lILiL;
        byte[] bArr3 = l11i.f17713lIiI;
        this.f22086ii1IlLLL = bArr3;
        this.f983I1l = l11i.f31891Lil;
        int i5 = l11i.f17707ILl;
        int i6 = this.f990Li;
        int i7 = i6 + 1;
        this.f990Li = i7;
        bArr3[i6] = (byte) (i5 >> 8);
        bArr3[i7] = (byte) i5;
    }

    public void I1IILIIL(I1L11L i1l11l, int i) {
        this.f986i1i++;
        if (this.f22090liliiL1 + 10 >= this.f22080I1LI11.length) {
            IL1(10);
        }
        if (this.f22089l1LIiIl < 3211264) {
            i &= -4225;
        }
        if ((i1l11l.f358ilILI & 512) != 0) {
            i &= -3;
        }
        byte[] bArr = this.f22080I1LI11;
        int i2 = this.f22090liliiL1;
        int i3 = i2 + 1;
        this.f22090liliiL1 = i3;
        bArr[i2] = (byte) (i >> 8);
        this.f22090liliiL1 = i2 + 2;
        bArr[i3] = (byte) i;
        int iM13896L11I = this.f992lILiL.m13896L11I(i1l11l.f360ILlLl);
        byte[] bArr2 = this.f22080I1LI11;
        int i4 = this.f22090liliiL1;
        int i5 = i4 + 1;
        this.f22090liliiL1 = i5;
        bArr2[i4] = (byte) (iM13896L11I >> 8);
        this.f22090liliiL1 = i4 + 2;
        bArr2[i5] = (byte) iM13896L11I;
        int iM13896L11I2 = this.f992lILiL.m13896L11I(i1l11l.mo499iil1(this));
        byte[] bArr3 = this.f22080I1LI11;
        int i6 = this.f22090liliiL1;
        int i7 = i6 + 1;
        this.f22090liliiL1 = i7;
        bArr3[i6] = (byte) (iM13896L11I2 >> 8);
        this.f22090liliiL1 = i6 + 2;
        bArr3[i7] = (byte) iM13896L11I2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0241  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1494I1L11L(java.util.List r20) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.ILil.m1494I1L11L(java.util.List):int");
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m1495IIiI(int i, p178lLIL.IL1Iii iL1Iii) {
        if (i == 0 || i == 1) {
            byte[] bArr = this.f22080I1LI11;
            int i2 = this.f22090liliiL1;
            this.f22090liliiL1 = i2 + 1;
            bArr[i2] = (byte) iL1Iii.f17531IL;
            return;
        }
        if (i == 22) {
            byte[] bArr2 = this.f22080I1LI11;
            int i3 = this.f22090liliiL1;
            this.f22090liliiL1 = i3 + 1;
            bArr2[i3] = (byte) iL1Iii.f17531IL;
            return;
        }
        if (i != 23) {
            switch (i) {
                case 16:
                    break;
                case 17:
                    byte[] bArr3 = this.f22080I1LI11;
                    int i4 = this.f22090liliiL1;
                    int i5 = i4 + 1;
                    this.f22090liliiL1 = i5;
                    bArr3[i4] = (byte) iL1Iii.f17531IL;
                    this.f22090liliiL1 = i4 + 2;
                    bArr3[i5] = (byte) iL1Iii.f31743Ilil;
                    break;
                case 18:
                    byte[] bArr4 = this.f22080I1LI11;
                    int i6 = this.f22090liliiL1;
                    int i7 = i6 + 1;
                    this.f22090liliiL1 = i7;
                    bArr4[i6] = (byte) iL1Iii.f17531IL;
                    this.f22090liliiL1 = i6 + 2;
                    bArr4[i7] = (byte) iL1Iii.f31743Ilil;
                    break;
                default:
                    switch (i) {
                        case 64:
                        case 65:
                            int i8 = this.f22090liliiL1;
                            IIiI iIiI = iL1Iii.f17533iILLL1;
                            int i9 = iIiI.f364IlL;
                            int i10 = (i9 * 6) + 2;
                            if (i8 + i10 >= this.f22080I1LI11.length) {
                                IL1(i10);
                            }
                            this.f22090liliiL1 += 2;
                            int i11 = 0;
                            for (int i12 = 0; i12 < i9; i12++) {
                                int[] iArr = iIiI.f21559iii;
                                int i13 = i12 << 1;
                                int i14 = iArr[i13];
                                int i15 = iArr[i13 + 1];
                                if (i14 != i15) {
                                    i11++;
                                    byte[] bArr5 = this.f22080I1LI11;
                                    int i16 = this.f22090liliiL1;
                                    int i17 = i16 + 1;
                                    this.f22090liliiL1 = i17;
                                    bArr5[i16] = (byte) (i14 >> 8);
                                    int i18 = i16 + 2;
                                    this.f22090liliiL1 = i18;
                                    bArr5[i17] = (byte) i14;
                                    int i19 = i15 - i14;
                                    int i20 = i16 + 3;
                                    this.f22090liliiL1 = i20;
                                    bArr5[i18] = (byte) (i19 >> 8);
                                    int i21 = i16 + 4;
                                    this.f22090liliiL1 = i21;
                                    bArr5[i20] = (byte) i19;
                                    int i22 = iIiI.f21560lili;
                                    int i23 = i16 + 5;
                                    this.f22090liliiL1 = i23;
                                    bArr5[i21] = (byte) (i22 >> 8);
                                    this.f22090liliiL1 = i16 + 6;
                                    bArr5[i23] = (byte) i22;
                                }
                            }
                            byte[] bArr6 = this.f22080I1LI11;
                            bArr6[i8] = (byte) (i11 >> 8);
                            bArr6[i8 + 1] = (byte) i11;
                            break;
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                            byte[] bArr7 = this.f22080I1LI11;
                            int i24 = this.f22090liliiL1;
                            int i25 = i24 + 1;
                            this.f22090liliiL1 = i25;
                            int i26 = iL1Iii.f17531IL;
                            bArr7[i24] = (byte) (i26 >> 8);
                            this.f22090liliiL1 = i24 + 2;
                            bArr7[i25] = (byte) i26;
                            break;
                        case 71:
                            byte[] bArr8 = this.f22080I1LI11;
                            int i27 = this.f22090liliiL1;
                            int i28 = i27 + 1;
                            this.f22090liliiL1 = i28;
                            int i29 = iL1Iii.f17531IL;
                            bArr8[i27] = (byte) (i29 >> 8);
                            int i30 = i27 + 2;
                            this.f22090liliiL1 = i30;
                            bArr8[i28] = (byte) i29;
                            this.f22090liliiL1 = i27 + 3;
                            bArr8[i30] = (byte) iL1Iii.f31743Ilil;
                            break;
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                            byte[] bArr9 = this.f22080I1LI11;
                            int i31 = this.f22090liliiL1;
                            int i32 = i31 + 1;
                            this.f22090liliiL1 = i32;
                            int i33 = iL1Iii.f17531IL;
                            bArr9[i31] = (byte) (i33 >> 8);
                            int i34 = i31 + 2;
                            this.f22090liliiL1 = i34;
                            bArr9[i32] = (byte) i33;
                            this.f22090liliiL1 = i31 + 3;
                            bArr9[i34] = (byte) iL1Iii.f31743Ilil;
                            break;
                    }
                    break;
            }
            return;
        }
        byte[] bArr10 = this.f22080I1LI11;
        int i35 = this.f22090liliiL1;
        int i36 = i35 + 1;
        this.f22090liliiL1 = i36;
        int i37 = iL1Iii.f17531IL;
        bArr10[i35] = (byte) (i37 >> 8);
        this.f22090liliiL1 = i35 + 2;
        bArr10[i36] = (byte) i37;
    }

    public final void IL1(int i) {
        byte[] bArr = this.f22080I1LI11;
        int length = bArr.length;
        if (length >= i) {
            i = length;
        }
        byte[] bArr2 = new byte[i + length];
        this.f22080I1LI11 = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, length);
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public void m1496IL11L(LL ll2, ILil iLil, boolean z) {
        int iLlliI;
        int iLLi = ll2.lLi();
        if (ll2.m14786LIL1li()) {
            iLLi &= -2;
        }
        if (ll2.m14789lL1()) {
            iLLi |= 1;
        }
        int i = iLLi & (-2351);
        if (!ll2.LII()) {
            i |= 32;
        }
        if (ll2.l1Lll()) {
            i &= -17;
        }
        if ((i & 1040) == 1040) {
            i &= -1041;
        }
        m1555llI11I(iLil, i);
        int iI11L = this.f992lILiL.I11L(ll2);
        byte[] bArr = this.f22080I1LI11;
        int i2 = this.f22090liliiL1;
        int i3 = i2 + 1;
        this.f22090liliiL1 = i3;
        bArr[i2] = (byte) (iI11L >> 8);
        this.f22090liliiL1 = i2 + 2;
        bArr[i3] = (byte) iI11L;
        long j = 0;
        int i4 = 0;
        if (ll2.LII()) {
            iLlliI = this.f992lILiL.llliI(L11I.f17645iLl);
        } else {
            AbstractC3741ILl abstractC3741ILl = ll2.f406IIL;
            iLlliI = abstractC3741ILl != null ? (abstractC3741ILl.f18424ILlLl & 128) != 0 ? this.f992lILiL.llliI(L11I.f17645iLl) : this.f992lILiL.I11L(abstractC3741ILl) : 0;
        }
        byte[] bArr2 = this.f22080I1LI11;
        int i5 = this.f22090liliiL1;
        int i6 = i5 + 1;
        this.f22090liliiL1 = i6;
        bArr2[i5] = (byte) (iLlliI >> 8);
        this.f22090liliiL1 = i5 + 2;
        bArr2[i6] = (byte) iLlliI;
        AbstractC3741ILl[] abstractC3741ILlArrMo589L = ll2.mo589L();
        int length = abstractC3741ILlArrMo589L.length;
        int i7 = this.f22090liliiL1;
        this.f22090liliiL1 = i7 + 2;
        int i8 = 0;
        while (i4 < length) {
            AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILlArrMo589L[i4];
            if ((abstractC3741ILl2.f18424ILlLl & 128) == j) {
                i8++;
                int iI11L2 = this.f992lILiL.I11L(abstractC3741ILl2);
                byte[] bArr3 = this.f22080I1LI11;
                int i9 = this.f22090liliiL1;
                int i10 = i9 + 1;
                this.f22090liliiL1 = i10;
                bArr3[i9] = (byte) (iI11L2 >> 8);
                this.f22090liliiL1 = i9 + 2;
                bArr3[i10] = (byte) iI11L2;
            }
            i4++;
            j = 0;
        }
        byte[] bArr4 = this.f22080I1LI11;
        bArr4[i7] = (byte) (i8 >> 8);
        bArr4[i7 + 1] = (byte) i8;
        this.f22082LIIiL = z;
        this.f22081ILiL.f17569llL1ii = ll2.f419lilli.IL1().m14800I().f17836lIliI;
    }

    public final void IL1Iii(Map map, lIlii lilii, AbstractC1188ili abstractC1188ili) {
        Integer numValueOf = Integer.valueOf(lilii.f31901IL1Iii);
        lIlii lilii2 = (lIlii) map.get(numValueOf);
        if (lilii2 == null) {
            map.put(numValueOf, lilii);
        } else {
            map.put(numValueOf, lilii2.m13927L11I(lilii, abstractC1188ili));
        }
    }

    public void ILL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil, I1L11L i1l11l, p046LIIi.IL1Iii[] iL1IiiArr) {
        String string;
        int i;
        if (i1l11l.f21552lili.LII()) {
            iLil.mo14064lLi1LL(8, null);
        }
        I1IILIIL(i1l11l, i1l11l.f359lilIL & (-3329));
        int i2 = this.f22090liliiL1;
        int i3 = 1;
        int iL1iI1 = L1iI1(i1l11l) + 1;
        int i4 = this.f22090liliiL1;
        m1497ILLIi();
        this.f22081ILiL.m13728IilL(iLil, this);
        if (iL1IiiArr != null) {
            int length = iL1IiiArr.length;
            StringBuffer stringBuffer = new StringBuffer(25);
            int i5 = 0;
            int i6 = 0;
            int iMo1981IiL = 0;
            while (i5 < length) {
                p046LIIi.IL1Iii iL1Iii = iL1IiiArr[i5];
                if (iL1Iii != null && iL1Iii.Ilil()) {
                    stringBuffer.append("\t" + iL1Iii.getMessage() + IOUtils.LINE_SEPARATOR_UNIX);
                    i6++;
                    if (iMo1981IiL == 0) {
                        iMo1981IiL = iL1Iii.mo1981IiL();
                    }
                }
                i5++;
                i3 = 1;
            }
            if (i6 > i3) {
                stringBuffer.insert(0, I11L.f23127I1I);
            } else {
                stringBuffer.insert(0, I11L.f23130ILil);
            }
            string = stringBuffer.toString();
            i = iMo1981IiL;
        } else {
            string = "";
            i = 0;
        }
        this.f22081ILiL.Li1l(string);
        m1513L1l(iLil, i1l11l, i4, ((LL) i1l11l.f21552lili).f419lilli.Li().f18235Ill.m1563IiL(), i);
        m1505LIll(i1l11l, i2, iL1iI1);
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m1497ILLIi() {
        if (this.f22090liliiL1 + 20 >= this.f22080I1LI11.length) {
            IL1(20);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17550lLi1LL);
        byte[] bArr = this.f22080I1LI11;
        int i = this.f22090liliiL1;
        int i2 = i + 1;
        this.f22090liliiL1 = i2;
        bArr[i] = (byte) (iM13896L11I >> 8);
        this.f22090liliiL1 = i + 2;
        bArr[i2] = (byte) iM13896L11I;
        this.f22090liliiL1 = i + 14;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1498ILl(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil, I1L11L i1l11l, p046LIIi.IL1Iii[] iL1IiiArr, int i) {
        this.f22090liliiL1 = i;
        this.f986i1i--;
        m1532lIiI(iLil, i1l11l, iL1IiiArr);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final int m1499I() {
        int i = this.f22090liliiL1;
        if (i + 6 >= this.f22080I1LI11.length) {
            IL1(6);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17552lL);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        bArr[i + 2] = 0;
        bArr[i + 3] = 0;
        bArr[i + 4] = 0;
        bArr[i + 5] = 0;
        this.f22090liliiL1 = i + 6;
        return 1;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m1500IIi(boolean z, LIiiILi lIiiILi, int i, int[] iArr, AbstractC1188ili abstractC1188ili) {
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        int i8;
        byte b;
        IiL iiL = this.f22081ILiL;
        byte[] bArr = iiL.f31769ILil;
        this.f22080I1LI11 = bArr;
        int i9 = iiL.f17559IL;
        int i10 = iiL.f175751;
        int i11 = i + 6;
        bArr[i11] = (byte) (i10 >> 8);
        bArr[i + 7] = (byte) i10;
        int i12 = iiL.f17568lIlii;
        bArr[i + 8] = (byte) (i12 >> 8);
        bArr[i + 9] = (byte) i12;
        int i13 = iiL.f31764I11L;
        bArr[i + 10] = (byte) (i13 >> 24);
        bArr[i + 11] = (byte) (i13 >> 16);
        bArr[i + 12] = (byte) (i13 >> 8);
        bArr[i + 13] = (byte) i13;
        if (i9 + 40 >= bArr.length) {
            IL1(40);
        }
        boolean z5 = (this.f22088l11IL & 8) != 0;
        int i14 = 2;
        if (z) {
            IiL iiL2 = this.f22081ILiL;
            p178lLIL.ILL[] illArr = iiL2.f17565iILLL1;
            int i15 = iiL2.f17560IiL;
            int i16 = 0;
            int iIL1Iii = 0;
            while (i16 < i15) {
                iIL1Iii += this.f22081ILiL.f17565iILLL1[i16].IL1Iii() / 2;
                i16++;
                z5 = z5;
            }
            int i17 = (iIL1Iii * 8) + 2;
            if (i17 + i9 >= this.f22080I1LI11.length) {
                IL1(i17);
            }
            byte[] bArr2 = this.f22080I1LI11;
            int i18 = i9 + 1;
            bArr2[i9] = (byte) (iIL1Iii >> 8);
            i4 = i9 + 2;
            bArr2[i18] = (byte) iIL1Iii;
            int i19 = this.f22081ILiL.f17560IiL;
            int i20 = 0;
            while (i20 < i19) {
                p178lLIL.ILL ill = illArr[i20];
                if (ill != null) {
                    int iIL1Iii2 = ill.IL1Iii();
                    if ((iIL1Iii2 & 1) != 0) {
                        b = 0;
                        i8 = i14;
                        z4 = z5;
                        this.f991Lii.f419lilli.mo559IlL1ll1().iIi1(I11L.ILil(I11L.f2010IiL, new String(lIiiILi.f360ILlLl), this.f991Lii.f419lilli.mo559IlL1ll1().f19728iILLL1));
                    } else {
                        z4 = z5;
                        i8 = i14;
                        b = 0;
                    }
                    int i21 = b;
                    while (i21 < iIL1Iii2) {
                        int[] iArr2 = ill.f31744I1I;
                        int i22 = i21 + 1;
                        int i23 = iArr2[i21];
                        int i24 = i21;
                        byte[] bArr3 = this.f22080I1LI11;
                        bArr3[i4] = (byte) (i23 >> 8);
                        bArr3[i4 + 1] = (byte) i23;
                        int i25 = i24 + 2;
                        int i26 = iArr2[i22];
                        bArr3[i4 + 2] = (byte) (i26 >> 8);
                        int i27 = i4 + 4;
                        bArr3[i4 + 3] = (byte) i26;
                        int i28 = ill.f31760ILil;
                        if (z4) {
                            ((iIi1) this.f22081ILiL).lI1(i28);
                        }
                        byte[] bArr4 = this.f22080I1LI11;
                        bArr4[i27] = (byte) (i28 >> 8);
                        int i29 = i4 + 6;
                        bArr4[i4 + 5] = (byte) i28;
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = ill.f31745Ilil;
                        if (lil == null) {
                            int i30 = i4 + 7;
                            bArr4[i29] = b;
                            i4 += 8;
                            bArr4[i30] = b;
                        } else {
                            int i31 = lil.f18423lilIL;
                            int iI11L = i31 != 7 ? i31 != 12 ? this.f992lILiL.I11L(lil) : this.f992lILiL.llliI(L11I.f17680iIIi1) : this.f992lILiL.llliI(L11I.f17702Lii);
                            byte[] bArr5 = this.f22080I1LI11;
                            int i32 = i4 + 7;
                            bArr5[i29] = (byte) (iI11L >> 8);
                            i4 += 8;
                            bArr5[i32] = (byte) iI11L;
                        }
                        i21 = i25;
                    }
                } else {
                    z4 = z5;
                    i8 = i14;
                }
                i20++;
                i14 = i8;
                z5 = z4;
            }
            z2 = z5;
            i2 = i14;
            z3 = true;
            i3 = 0;
        } else {
            z2 = z5;
            i2 = 2;
            z3 = true;
            i3 = 0;
            byte[] bArr6 = this.f22080I1LI11;
            int i33 = i9 + 1;
            bArr6[i9] = 0;
            i4 = i9 + 2;
            bArr6[i33] = 0;
        }
        int i34 = i4;
        int i35 = i34 + 2;
        if (i34 + 4 >= this.f22080I1LI11.length) {
            i5 = i2;
            IL1(i5);
        } else {
            i5 = i2;
        }
        this.f22090liliiL1 = i35;
        int iI1 = (this.f22088l11IL & i5) != 0 ? I1(llI.Lil(lIiiILi.f394I, iArr, i3, iArr.length - 1)) : i3;
        if ((this.f22088l11IL & 4) != 0) {
            iI1 += m1547i11i(i13, lIiiILi.m516i11LL(), z3);
        }
        if (z2) {
            i6 = i13;
            i7 = i12;
            iI1 += LIlLi(lIiiILi, i6, i, i7, false, abstractC1188ili);
        } else {
            i6 = i13;
            i7 = i12;
        }
        if ((this.f22088l11IL & 16) != 0) {
            iI1 += LII(lIiiILi, i6, i, i7, false, abstractC1188ili);
        }
        if (i35 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        byte[] bArr7 = this.f22080I1LI11;
        bArr7[i34] = (byte) (iI1 >> 8);
        bArr7[i34 + 1] = (byte) iI1;
        int i36 = this.f22090liliiL1 - i11;
        bArr7[i + 2] = (byte) (i36 >> 24);
        bArr7[i + 3] = (byte) (i36 >> 16);
        bArr7[i + 4] = (byte) (i36 >> 8);
        bArr7[i + 5] = (byte) i36;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m1501IL() {
        for (I1L11L i1l11l : this.f991Lii.I1LI11()) {
            l1Lll(i1l11l);
            m1505LIll(i1l11l, this.f22090liliiL1, L1iI1(i1l11l));
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m1502IiL(llliI lllii, I1L11L i1l11l, p046LIIi.IL1Iii iL1Iii, IL il2) {
        I1IILIIL(i1l11l, i1l11l.f359lilIL & (-3329));
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(i1l11l) + 1;
        int i2 = this.f22090liliiL1;
        m1497ILLIi();
        StringBuffer stringBuffer = new StringBuffer(25);
        stringBuffer.append("\t" + iL1Iii.getMessage() + IOUtils.LINE_SEPARATOR_UNIX);
        stringBuffer.insert(0, I11L.f23130ILil);
        String string = stringBuffer.toString();
        this.f22081ILiL.LiiLI(this);
        IiL iiL = this.f22081ILiL;
        iiL.f31776llliI = true;
        iiL.ii(i1l11l);
        this.f22081ILiL.Li1l(string);
        m1530l1IIi1(i1l11l, i2, il2.m1563IiL(), iL1Iii.mo1981IiL());
        m1505LIll(i1l11l, i, iL1iI1);
    }

    public int L1iI1(I1L11L i1l11l) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArrM14647IiILI;
        int iM1528iILiiLl;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr;
        int i = this.f22090liliiL1;
        this.f22090liliiL1 = i + 2;
        if (i + 4 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        AbstractC3741ILl[] abstractC3741ILlArr = i1l11l.f362i1iIiI;
        int iM1510LlLiLL = abstractC3741ILlArr != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL ? m1510LlLiLL(abstractC3741ILlArr) : 0;
        if (i1l11l.m488LlLiLL()) {
            iM1510LlLiLL += iIilII1();
        }
        if (this.f22089l1LIiIl < 3211264) {
            if (i1l11l.LiL1()) {
                iM1510LlLiLL += lI1I1();
            }
            if (i1l11l.LL()) {
                iM1510LlLiLL += iIlL1();
            }
        }
        char[] cArrM481IIi = i1l11l.m481IIi();
        if (cArrM481IIi != null) {
            iM1510LlLiLL += m1536l(cArrM481IIi);
        }
        if (this.f22089l1LIiIl >= 3145728) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLilLLIL1 = i1l11l.lLIL1();
            if (i1l11l instanceof LIiiILi) {
                LIiiILi lIiiILi = (LIiiILi) i1l11l;
                if (lIiiILi.f396lLILiL == 7 && p046LIIi.ILil.I11li1(lIiiILi.f360ILlLl, lIiiILi.f392iLLILi.f360ILlLl)) {
                    iLilLLIL1 = lIiiILi.f392iLLILi.lLIL1();
                }
            }
            if (iLilLLIL1 != null) {
                Annotation[] annotationArr = iLilLLIL1.f18150I1l;
                if (annotationArr != null) {
                    iM1510LlLiLL += m15401(annotationArr, i1l11l.i1() ? FileUtils.ONE_TB : 274877906944L);
                }
                if ((1024 & i1l11l.f358ilILI) != 0 && (i1iArr = iLilLLIL1.f32227LIL) != null) {
                    iM1528iILiiLl = m1528iILiiLl(i1iArr);
                    iM1510LlLiLL += iM1528iILiiLl;
                }
            } else {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL iillilMo513ILI = i1l11l.mo513ILI();
                if (iillilMo513ILI != null && (1024 & i1l11l.f358ilILI) != 0 && (i1iArrM14647IiILI = iillilMo513ILI.m14647IiILI()) != null) {
                    int length = i1l11l.f21547LLl.length;
                    int length2 = i1iArrM14647IiILI.length;
                    if (length > length2) {
                        int i2 = length - length2;
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[length];
                        System.arraycopy(i1iArrM14647IiILI, 0, i1iArr2, i2, length2);
                        for (int i3 = 0; i3 < i2; i3++) {
                            i1iArr2[i3] = new org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I(p046LIIi.ILil.f22451IL1Iii, 0L, null, 0);
                        }
                        i1iArrM14647IiILI = i1iArr2;
                    }
                    iM1528iILiiLl = m1528iILiiLl(i1iArrM14647IiILI);
                    iM1510LlLiLL += iM1528iILiiLl;
                }
            }
        }
        if ((i1l11l.f358ilILI & 128) != 0) {
            this.f988lIliI = i1l11l.m483L111(this.f988lIliI);
        }
        return iM1510LlLiLL;
    }

    public final void L1ii1(lIlii lilii, I1L11L i1l11l, int i, int i2) {
        int i3;
        if (i != 0) {
            boolean zI1 = i1l11l.i1();
            if (zI1 || !i1l11l.m516i11LL()) {
                IIiI iIiI = new IIiI(L11I.f31884llIl, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) i1l11l.f21552lili, 0, false);
                iIiI.f21560lili = 0;
                this.f22081ILiL.m13742LLLlI11(iIiI);
                iIiI.m529ill(0);
                iIiI.m527LIll(i2);
                lilii.m13929lIiI(0, new I11li1(zI1 ? 6 : 7, i1l11l.f21552lili));
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (!zI1) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11l.f21547LLl;
                if (lilArr != null) {
                    int length = lilArr.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i4];
                        IIiI iIiI2 = new IIiI((" synthetic" + i4).toCharArray(), lil, 0, true);
                        iIiI2.f21560lili = i4;
                        this.f22081ILiL.m13742LLLlI11(iIiI2);
                        iIiI2.m529ill(0);
                        iIiI2.m527LIll(i2);
                        lilii.m13929lIiI(i3, new I11li1(lil));
                        int i5 = lil.f18423lilIL;
                        i3 = (i5 == 7 || i5 == 8) ? i3 + 2 : i3 + 1;
                    }
                    return;
                }
                return;
            }
            if (i1l11l.f21552lili.mo14778i1I1I1l()) {
                IIiI iIiI3 = new IIiI(" name".toCharArray(), (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) this.f991Lii.f419lilli.l1Lll(), 0, false);
                iIiI3.f21560lili = i3;
                this.f22081ILiL.m13742LLLlI11(iIiI3);
                iIiI3.m529ill(0);
                iIiI3.m527LIll(i2);
                lilii.m13929lIiI(i3, new I11li1(this.f991Lii.f419lilli.l1Lll()));
                int i6 = i3 + 1;
                char[] charArray = " ordinal".toCharArray();
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
                IIiI iIiI4 = new IIiI(charArray, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) iLil, 0, false);
                iIiI4.f21560lili = i6;
                this.f22081ILiL.m13742LLLlI11(iIiI4);
                iIiI4.m529ill(0);
                iIiI4.m527LIll(i2);
                lilii.m13929lIiI(i6, new I11li1(iLil));
                i3 += 2;
            }
            if (!i1l11l.f21552lili.m14865IillIi()) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = i1l11l.f21547LLl;
                if (lilArr2 != null) {
                    for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 : lilArr2) {
                        lilii.m13929lIiI(i3, new I11li1(lil2));
                        int i7 = lil2.f18423lilIL;
                        i3 = (i7 == 7 || i7 == 8) ? i3 + 2 : i3 + 1;
                    }
                    return;
                }
                return;
            }
            AbstractC3741ILl[] abstractC3741ILlArrLl1i = i1l11l.f21552lili.ll1i();
            if (abstractC3741ILlArrLl1i != null) {
                int length2 = abstractC3741ILlArrLl1i.length;
                for (int i8 = 0; i8 < length2; i8++) {
                    IIiI iIiI5 = new IIiI((" enclosingType" + i8).toCharArray(), (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) abstractC3741ILlArrLl1i[i8], 0, false);
                    iIiI5.f21560lili = i3;
                    this.f22081ILiL.m13742LLLlI11(iIiI5);
                    iIiI5.m529ill(0);
                    iIiI5.m527LIll(i2);
                    lilii.m13929lIiI(i3, new I11li1(abstractC3741ILlArrLl1i[i8]));
                    i3++;
                }
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = i1l11l.f21547LLl;
            if (lilArr3 != null) {
                for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 : lilArr3) {
                    lilii.m13929lIiI(i3, new I11li1(lil3));
                    int i9 = lil3.f18423lilIL;
                    i3 = (i9 == 7 || i9 == 8) ? i3 + 2 : i3 + 1;
                }
            }
            lI11lLL[] li11lllArrMo763iLl = i1l11l.f21552lili.mo763iLl();
            if (li11lllArrMo763iLl != null) {
                int length3 = li11lllArrMo763iLl.length;
                for (int i10 = 0; i10 < length3; i10++) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = li11lllArrMo763iLl[i10].f473ILlLl;
                    IIiI iIiI6 = new IIiI((" synthetic" + i10).toCharArray(), lil4, 0, false);
                    iIiI6.f21560lili = i3;
                    this.f22081ILiL.m13742LLLlI11(iIiI6);
                    iIiI6.m529ill(0);
                    iIiI6.m527LIll(i2);
                    lilii.m13929lIiI(i3, new I11li1(lil4));
                    int i11 = lil4.f18423lilIL;
                    i3 = (i11 == 7 || i11 == 8) ? i3 + 2 : i3 + 1;
                }
            }
        }
    }

    public void L1li1(int i) {
        this.f22086ii1IlLLL = new byte[1500];
        this.f22080I1LI11 = new byte[i < 15 ? 400 : 1500];
    }

    public final int LI11(L1iI1 l1iI1) {
        char c;
        Li1l li1l = l1iI1.f32024l11IL;
        int i = this.f22090liliiL1;
        if (i + 10 >= this.f22080I1LI11.length) {
            IL1(10);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17546lIiI);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        int i2 = i + 2;
        bArr[i + 1] = (byte) iM13896L11I;
        int iIIlLiL = this.f992lILiL.iIlLiL(li1l.f18385lilIL);
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i + 6] = (byte) (iIIlLiL >> 8);
        bArr2[i + 7] = (byte) iIIlLiL;
        int i3 = l1iI1.f32019Ll & (-32769);
        bArr2[i + 8] = (byte) (i3 >> 8);
        int i4 = i + 10;
        bArr2[i + 9] = (byte) i3;
        String strL1Lll = l1iI1.l1Lll();
        byte b = 0;
        int iM13896L11I2 = strL1Lll == null ? 0 : this.f992lILiL.m13896L11I(strL1Lll.toCharArray());
        byte[] bArr3 = this.f22080I1LI11;
        bArr3[i4] = (byte) (iM13896L11I2 >> 8);
        int i5 = i + 12;
        bArr3[i + 11] = (byte) iM13896L11I2;
        int i6 = l1iI1.f32017LIL;
        int i7 = (i6 * 6) + 2;
        if (i5 + i7 >= bArr3.length) {
            IL1(i7);
        }
        int i8 = i + 14;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill = null;
        int i9 = 0;
        while (i9 < l1iI1.f32017LIL) {
            byte b2 = b;
            li liVar = l1iI1.f32027liliiL1[i9];
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill2 = liVar.f32101ii1IlLLL;
            if (p046LIIi.ILil.I11li1(ill2.f18385lilIL, TypeConstants.f32538i1IlIiLI)) {
                ill = ill2;
            }
            int iIIlLiL2 = this.f992lILiL.iIlLiL(ill2.f18385lilIL);
            byte[] bArr4 = this.f22080I1LI11;
            bArr4[i8] = (byte) (iIIlLiL2 >> 8);
            bArr4[i8 + 1] = (byte) iIIlLiL2;
            int i10 = liVar.f17941I1l;
            bArr4[i8 + 2] = (byte) (i10 >> 8);
            bArr4[i8 + 3] = (byte) i10;
            int i11 = i8 + 5;
            bArr4[i8 + 4] = b2;
            i8 += 6;
            bArr4[i11] = b2;
            i9++;
            b = b2;
        }
        int i12 = 6;
        if (!p046LIIi.ILil.I11li1(li1l.f18385lilIL, TypeConstants.f32538i1IlIiLI) && ill == null) {
            if (i8 + 6 >= this.f22080I1LI11.length) {
                IL1(6);
            }
            int iIIlLiL3 = this.f992lILiL.iIlLiL(li1l.f18379Il1Ll1.LIlLi().f18385lilIL);
            byte[] bArr5 = this.f22080I1LI11;
            bArr5[i8] = (byte) (iIIlLiL3 >> 8);
            bArr5[i8 + 1] = (byte) iIIlLiL3;
            bArr5[i8 + 2] = (byte) 128;
            bArr5[i8 + 3] = (byte) 32768;
            int i13 = i8 + 5;
            bArr5[i8 + 4] = b;
            i8 += 6;
            bArr5[i13] = b;
            i6++;
        }
        byte[] bArr6 = this.f22080I1LI11;
        bArr6[i5] = (byte) (i6 >> 8);
        bArr6[i + 13] = (byte) i6;
        int i14 = (i6 * 6) + 8;
        int i15 = (l1iI1.f17867iI1II * 6) + 2;
        if (i8 + i15 >= bArr6.length) {
            IL1(i15);
        }
        byte[] bArr7 = this.f22080I1LI11;
        int i16 = i8 + 1;
        int i17 = l1iI1.f17867iI1II;
        bArr7[i8] = (byte) (i17 >> 8);
        int i18 = i8 + 2;
        bArr7[i16] = (byte) i17;
        int i19 = b;
        while (true) {
            int i20 = l1iI1.f17867iI1II;
            c = IOUtils.DIR_SEPARATOR_UNIX;
            if (i19 >= i20) {
                break;
            }
            byte b3 = b;
            int i21 = i12;
            L111 l111 = l1iI1.f32014I1LI11[i19];
            if (i18 + 6 >= this.f22080I1LI11.length) {
                IL1((i20 - i19) * 6);
            }
            int iM13905lL = this.f992lILiL.m13905lL(p046LIIi.ILil.iIilII1(l111.f17876I1l, FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX));
            byte[] bArr8 = this.f22080I1LI11;
            bArr8[i18] = (byte) (iM13905lL >> 8);
            bArr8[i18 + 1] = (byte) iM13905lL;
            bArr8[i18 + 2] = b3;
            int i22 = i18 + 4;
            bArr8[i18 + 3] = b3;
            int length = l111.m14119iiIIi11() ? l111.f32032ii1IlLLL.length : b3;
            byte[] bArr9 = this.f22080I1LI11;
            int i23 = i18 + 5;
            bArr9[i22] = (byte) (length >> 8);
            i18 += 6;
            bArr9[i23] = (byte) length;
            if (length > 0) {
                int i24 = length * 2;
                if (i18 + i24 >= bArr9.length) {
                    IL1(i24);
                }
                for (int i25 = b3; i25 < length; i25++) {
                    int iIIlLiL4 = this.f992lILiL.iIlLiL(l111.f32032ii1IlLLL[i25].f32097LIIiL);
                    byte[] bArr10 = this.f22080I1LI11;
                    int i26 = i18 + 1;
                    bArr10[i18] = (byte) (iIIlLiL4 >> 8);
                    i18 += 2;
                    bArr10[i26] = (byte) iIIlLiL4;
                }
                i14 += i24;
            }
            i19++;
            b = b3;
            i12 = i21;
        }
        int i27 = i14 + i15;
        int i28 = (l1iI1.f17870I1IlL * i12) + 2;
        if (i18 + i28 >= this.f22080I1LI11.length) {
            IL1(i28);
        }
        byte[] bArr11 = this.f22080I1LI11;
        int i29 = i18 + 1;
        int i30 = l1iI1.f17870I1IlL;
        bArr11[i18] = (byte) (i30 >> 8);
        int i31 = i18 + 2;
        bArr11[i29] = (byte) i30;
        int i32 = b;
        while (true) {
            int i33 = l1iI1.f17870I1IlL;
            if (i32 >= i33) {
                break;
            }
            byte b4 = b;
            iIl1il iil1il = l1iI1.f32023ii1IlLLL[i32];
            if (i31 + 6 >= this.f22080I1LI11.length) {
                IL1((i33 - i32) * i12);
            }
            int iM13905lL2 = this.f992lILiL.m13905lL(p046LIIi.ILil.iIilII1(iil1il.f17876I1l, FilenameUtils.EXTENSION_SEPARATOR, c));
            byte[] bArr12 = this.f22080I1LI11;
            bArr12[i31] = (byte) (iM13905lL2 >> 8);
            bArr12[i31 + 1] = (byte) iM13905lL2;
            bArr12[i31 + 2] = b4;
            int i34 = i31 + 4;
            bArr12[i31 + 3] = b4;
            int length2 = iil1il.m14119iiIIi11() ? iil1il.f32032ii1IlLLL.length : b4;
            byte[] bArr13 = this.f22080I1LI11;
            int i35 = i31 + 5;
            int i36 = i12;
            bArr13[i34] = (byte) (length2 >> 8);
            i31 += 6;
            bArr13[i35] = (byte) length2;
            if (length2 > 0) {
                int i37 = length2 * 2;
                if (i31 + i37 >= bArr13.length) {
                    IL1(i37);
                }
                for (int i38 = b4; i38 < length2; i38++) {
                    int iIIlLiL5 = this.f992lILiL.iIlLiL(iil1il.f32032ii1IlLLL[i38].f32097LIIiL);
                    byte[] bArr14 = this.f22080I1LI11;
                    int i39 = i31 + 1;
                    bArr14[i31] = (byte) (iIIlLiL5 >> 8);
                    i31 += 2;
                    bArr14[i39] = (byte) iIIlLiL5;
                }
                i27 += i37;
            }
            i32++;
            b = b4;
            i12 = i36;
            c = IOUtils.DIR_SEPARATOR_UNIX;
        }
        int i40 = i27 + i28;
        int i41 = (l1iI1.f17866i1i * 2) + 2;
        if (i31 + i41 >= this.f22080I1LI11.length) {
            IL1(i41);
        }
        byte[] bArr15 = this.f22080I1LI11;
        int i42 = i31 + 1;
        int i43 = l1iI1.f17866i1i;
        bArr15[i31] = (byte) (i43 >> 8);
        int i44 = i31 + 2;
        bArr15[i42] = (byte) i43;
        int i45 = b;
        while (i45 < l1iI1.f17866i1i) {
            byte b5 = b;
            int iLlliI = this.f992lILiL.llliI(l1iI1.f32016LIIiL[i45].f32046LlIILI.f32223LlIILI.mo549IIi());
            byte[] bArr16 = this.f22080I1LI11;
            int i46 = i44 + 1;
            bArr16[i44] = (byte) (iLlliI >> 8);
            i44 += 2;
            bArr16[i46] = (byte) iLlliI;
            i45++;
            b = b5;
        }
        int i47 = i40 + i41;
        int i48 = (l1iI1.f17864Ill * 4) + 2;
        if (i44 + i48 >= this.f22080I1LI11.length) {
            IL1(i48);
        }
        byte[] bArr17 = this.f22080I1LI11;
        int i49 = i44 + 1;
        int i50 = l1iI1.f17864Ill;
        bArr17[i44] = (byte) (i50 >> 8);
        int i51 = i44 + 2;
        bArr17[i49] = (byte) i50;
        int i52 = b;
        int i53 = i47;
        while (true) {
            int i54 = l1iI1.f17864Ill;
            if (i52 >= i54) {
                int i55 = i53 + i48;
                byte[] bArr18 = this.f22080I1LI11;
                bArr18[i2] = (byte) (i55 >> 24);
                bArr18[i + 3] = (byte) (i55 >> 16);
                bArr18[i + 4] = (byte) (i55 >> 8);
                bArr18[i + 5] = (byte) i55;
                this.f22090liliiL1 = i51;
                return 1;
            }
            if (i51 + 4 >= this.f22080I1LI11.length) {
                IL1((i54 - i52) * 4);
            }
            int iLlliI2 = this.f992lILiL.llliI(l1iI1.f32021LlIILI[i52].f32060LlIILI.f32223LlIILI.mo549IIi());
            byte[] bArr19 = this.f22080I1LI11;
            bArr19[i51] = (byte) (iLlliI2 >> 8);
            bArr19[i51 + 1] = (byte) iLlliI2;
            TypeReference[] typeReferenceArr = l1iI1.f32021LlIILI[i52].f32061ii1IlLLL;
            int length3 = typeReferenceArr.length;
            int i56 = i51 + 3;
            bArr19[i51 + 2] = (byte) (length3 >> 8);
            i51 += 4;
            bArr19[i56] = (byte) length3;
            int i57 = length3 * 2;
            if (i51 + i57 >= bArr19.length) {
                IL1(i57);
            }
            int i58 = b;
            while (i58 < length3) {
                int iLlliI3 = this.f992lILiL.llliI(typeReferenceArr[i58].f32223LlIILI.mo549IIi());
                byte[] bArr20 = this.f22080I1LI11;
                int i59 = i51 + 1;
                bArr20[i51] = (byte) (iLlliI3 >> 8);
                i51 += 2;
                bArr20[i59] = (byte) iLlliI3;
                i58++;
                b = b;
            }
            i53 += i57;
            i52++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6 A[PHI: r10
  0x00a6: PHI (r10v1 byte) = (r10v0 byte), (r10v0 byte), (r10v4 byte) binds: [B:3:0x0012, B:9:0x0032, B:22:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int LII(Il1iLLi.I1L11L r23, int r24, int r25, int r26, boolean r27, Il1iLLi.AbstractC1188ili r28) {
        /*
            Method dump skipped, instruction units count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.ILil.LII(Il1iLLi.I1L丨11L, int, int, int, boolean, Il1iLLi.丨ili丨):int");
    }

    public final int LIiiILi(char[] cArr, int i) {
        char c = cArr[i];
        if (c != 'F') {
            if (c == 'L') {
                return p046LIIi.ILil.m1949L111(';', cArr, i + 1);
            }
            if (c != 'S' && c != 'I' && c != 'J' && c != 'Z') {
                if (c == '[') {
                    return LIiiILi(cArr, i + 1);
                }
                switch (c) {
                    case 'B':
                    case 'C':
                    case 'D':
                        break;
                    default:
                        throw m1491IL1iLI(cArr, i);
                }
            }
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:107:0x02af. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:129:0x0349. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6 A[PHI: r10
  0x00a6: PHI (r10v1 byte) = (r10v0 byte), (r10v0 byte), (r10v4 byte) binds: [B:3:0x0012, B:9:0x0032, B:23:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int LIlLi(Il1iLLi.I1L11L r24, int r25, int r26, int r27, boolean r28, Il1iLLi.AbstractC1188ili r29) {
        /*
            Method dump skipped, instruction units count: 1446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.ILil.LIlLi(Il1iLLi.I1L丨11L, int, int, int, boolean, Il1iLLi.丨ili丨):int");
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final void m1504LIl(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        LlLLL llLLL;
        if (lil == null) {
            this.f22090liliiL1 = i;
            return;
        }
        if (lil.mo14778i1I1I1l()) {
            if (this.f22090liliiL1 + 5 >= this.f22080I1LI11.length) {
                IL1(5);
            }
            byte[] bArr = this.f22080I1LI11;
            int i2 = this.f22090liliiL1;
            this.f22090liliiL1 = i2 + 1;
            bArr[i2] = 101;
            if (ill instanceof ILI1Ll) {
                llLLL = (LlLLL) ((ILI1Ll) ill).f17825I1l;
            } else if (ill instanceof iIlL1) {
                llLLL = (LlLLL) ((iIlL1) ill).f17825I1l;
            } else {
                this.f22090liliiL1 = i;
                llLLL = null;
            }
            if (llLLL != null) {
                int iM13896L11I = this.f992lILiL.m13896L11I(llLLL.f473ILlLl.Li());
                int iM13896L11I2 = this.f992lILiL.m13896L11I(llLLL.f474II);
                byte[] bArr2 = this.f22080I1LI11;
                int i3 = this.f22090liliiL1;
                int i4 = i3 + 1;
                this.f22090liliiL1 = i4;
                bArr2[i3] = (byte) (iM13896L11I >> 8);
                int i5 = i3 + 2;
                this.f22090liliiL1 = i5;
                bArr2[i4] = (byte) iM13896L11I;
                int i6 = i3 + 3;
                this.f22090liliiL1 = i6;
                bArr2[i5] = (byte) (iM13896L11I2 >> 8);
                this.f22090liliiL1 = i3 + 4;
                bArr2[i6] = (byte) iM13896L11I2;
                return;
            }
            return;
        }
        if (lil.mo14730Ll1()) {
            if (this.f22090liliiL1 + 1 >= this.f22080I1LI11.length) {
                IL1(1);
            }
            byte[] bArr3 = this.f22080I1LI11;
            int i7 = this.f22090liliiL1;
            this.f22090liliiL1 = i7 + 1;
            bArr3[i7] = 64;
            LLL((Annotation) ill, i);
            return;
        }
        if (!lil.I1IILIIL()) {
            if (this.f22090liliiL1 + 3 >= this.f22080I1LI11.length) {
                IL1(3);
            }
            byte[] bArr4 = this.f22080I1LI11;
            int i8 = this.f22090liliiL1;
            this.f22090liliiL1 = i8 + 1;
            bArr4[i8] = 99;
            if (!(ill instanceof p185lil.iIlLiL)) {
                this.f22090liliiL1 = i;
                return;
            }
            int iM13896L11I3 = this.f992lILiL.m13896L11I(((p185lil.iIlLiL) ill).f17899iI1II.Li());
            byte[] bArr5 = this.f22080I1LI11;
            int i9 = this.f22090liliiL1;
            int i10 = i9 + 1;
            this.f22090liliiL1 = i10;
            bArr5[i9] = (byte) (iM13896L11I3 >> 8);
            this.f22090liliiL1 = i9 + 2;
            bArr5[i10] = (byte) iM13896L11I3;
            return;
        }
        if (this.f22090liliiL1 + 3 >= this.f22080I1LI11.length) {
            IL1(3);
        }
        byte[] bArr6 = this.f22080I1LI11;
        int i11 = this.f22090liliiL1;
        int i12 = i11 + 1;
        this.f22090liliiL1 = i12;
        bArr6[i11] = 91;
        if (!(ill instanceof lLi1LL)) {
            this.f22090liliiL1 = i;
            return;
        }
        lLi1LL lli1ll = (lLi1LL) ill;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = lli1ll.f17944I1l;
        int length = illArr != null ? illArr.length : 0;
        int i13 = i11 + 2;
        this.f22090liliiL1 = i13;
        bArr6[i12] = (byte) (length >> 8);
        this.f22090liliiL1 = i11 + 3;
        bArr6[i13] = (byte) length;
        for (int i14 = 0; i14 < length; i14++) {
            m1524ili11(lli1ll.f17944I1l[i14], lil.IL1(), i);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m1505LIll(I1L11L i1l11l, int i, int i2) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr;
        if ((this.f22088l11IL & 32) != 0) {
            ArrayList arrayList = new ArrayList();
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLilLLIL1 = i1l11l.lLIL1();
            if (iLilLLIL1 != null) {
                if ((iLilLLIL1.f18149lILiL & 1048576) != 0) {
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr2 = iLilLLIL1.f32227LIL;
                    if (i1iArr2 != null) {
                        m1503L111(i1iArr2, arrayList);
                    }
                    LIlLi lIlLi = iLilLLIL1.f18154iI1II;
                    if (lIlLi != null) {
                        TypeReference typeReference = lIlLi.f17850Ill;
                        if ((typeReference.f18149lILiL & 1048576) != 0) {
                            typeReference.m14637IiILI(21, arrayList);
                        }
                    }
                }
                if (iLilLLIL1.f18150I1l != null && !iLilLLIL1.mo14540lIIiIlL() && (iLilLLIL1.mo14544i11LL() || i1l11l.f361II.f18423lilIL != 6)) {
                    iLilLLIL1.l1Lll(20, arrayList);
                }
                if (!iLilLLIL1.mo14544i11LL() && !iLilLLIL1.mo14540lIIiIlL() && i1l11l.f361II.f18423lilIL != 6) {
                    TypeReference typeReference2 = ((llliI) iLilLLIL1).f18287lilIL;
                    if ((typeReference2.f18149lILiL & 1048576) != 0) {
                        typeReference2.m14637IiILI(20, arrayList);
                    }
                }
                TypeReference[] typeReferenceArr = iLilLLIL1.f18153i1i;
                if (typeReferenceArr != null) {
                    int length = typeReferenceArr.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        typeReferenceArr[i3].m14639iIL(23, i3, arrayList);
                    }
                }
                iILLl[] iilllArrLI1I1 = iLilLLIL1.lI1I1();
                if (iilllArrLI1I1 != null) {
                    int length2 = iilllArrLI1I1.length;
                    for (int i4 = 0; i4 < length2; i4++) {
                        iILLl iilll = iilllArrLI1I1[i4];
                        if ((iilll.f18149lILiL & 1048576) != 0) {
                            iilll.LIlLi(1, i4, arrayList);
                        }
                    }
                }
            } else if (i1l11l.mo513ILI() != null) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL iillilMo513ILI = i1l11l.mo513ILI();
                if ((1048576 & iillilMo513ILI.f18149lILiL) != 0 && (i1iArr = iillilMo513ILI.f32329LLl) != null) {
                    m1503L111(i1iArr, arrayList);
                }
            }
            int size = arrayList.size();
            if (size != 0) {
                p178lLIL.IL1Iii[] iL1IiiArr = new p178lLIL.IL1Iii[size];
                arrayList.toArray(iL1IiiArr);
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    if ((iL1IiiArr[i7].f17534lLi1LL & 2) != 0) {
                        i6++;
                    } else {
                        i5++;
                    }
                }
                i2 += ILI1Ll(iL1IiiArr, i5, i6);
            }
        }
        if ((this.f22088l11IL & 64) != 0) {
            i2 += m1531lIIiIlL(i1l11l);
        }
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i2 >> 8);
        bArr[i + 1] = (byte) i2;
    }

    public final void LLL(Annotation annotation, int i) {
        if (this.f22090liliiL1 + 4 >= this.f22080I1LI11.length) {
            IL1(4);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = annotation.f32223LlIILI;
        if (lil == null) {
            this.f22090liliiL1 = i;
            return;
        }
        if (lil.li()) {
            lI11lLL(lil);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(lil.Li());
        byte[] bArr = this.f22080I1LI11;
        int i2 = this.f22090liliiL1;
        int i3 = i2 + 1;
        this.f22090liliiL1 = i3;
        bArr[i2] = (byte) (iM13896L11I >> 8);
        int i4 = i2 + 2;
        this.f22090liliiL1 = i4;
        bArr[i3] = (byte) iM13896L11I;
        if (!(annotation instanceof ill1LI1l)) {
            if (!(annotation instanceof iil1)) {
                int i5 = i2 + 3;
                this.f22090liliiL1 = i5;
                bArr[i4] = 0;
                this.f22090liliiL1 = i2 + 4;
                bArr[i5] = 0;
                return;
            }
            iil1 iil1Var = (iil1) annotation;
            int i6 = i2 + 3;
            this.f22090liliiL1 = i6;
            bArr[i4] = 0;
            this.f22090liliiL1 = i2 + 4;
            bArr[i6] = 1;
            if (i2 + 6 >= bArr.length) {
                IL1(2);
            }
            int iM13896L11I2 = this.f992lILiL.m13896L11I(TypeConstants.f32536i1);
            byte[] bArr2 = this.f22080I1LI11;
            int i7 = this.f22090liliiL1;
            int i8 = i7 + 1;
            this.f22090liliiL1 = i8;
            bArr2[i7] = (byte) (iM13896L11I2 >> 8);
            this.f22090liliiL1 = i7 + 2;
            bArr2[i8] = (byte) iM13896L11I2;
            I1L11L i1l11l = iil1Var.mo14095Lii1ii()[0].f32072LIIiL;
            if (i1l11l == null) {
                this.f22090liliiL1 = i;
                return;
            }
            int i9 = this.f22090liliiL1;
            try {
                m1524ili11(iil1Var.f32076l1LIiIl, i1l11l.f361II, i9);
                if (this.f22090liliiL1 == i9) {
                    this.f22090liliiL1 = i;
                    return;
                }
                return;
            } catch (ClassCastException | ShouldNotImplement unused) {
                this.f22090liliiL1 = i;
                return;
            }
        }
        iiIIi11[] iiiii11Arr = ((ill1LI1l) annotation).f32077l1LIiIl;
        if (iiiii11Arr == null) {
            int i10 = i2 + 3;
            this.f22090liliiL1 = i10;
            bArr[i4] = 0;
            this.f22090liliiL1 = i2 + 4;
            bArr[i10] = 0;
            return;
        }
        int i11 = i2 + 4;
        this.f22090liliiL1 = i11;
        int i12 = 0;
        for (iiIIi11 iiiii11 : iiiii11Arr) {
            if (this.f22090liliiL1 + 2 >= this.f22080I1LI11.length) {
                IL1(2);
            }
            int iM13896L11I3 = this.f992lILiL.m13896L11I(iiiii11.f32071I1LI11);
            byte[] bArr3 = this.f22080I1LI11;
            int i13 = this.f22090liliiL1;
            int i14 = i13 + 1;
            this.f22090liliiL1 = i14;
            bArr3[i13] = (byte) (iM13896L11I3 >> 8);
            this.f22090liliiL1 = i13 + 2;
            bArr3[i14] = (byte) iM13896L11I3;
            I1L11L i1l11l2 = iiiii11.f32072LIIiL;
            if (i1l11l2 == null) {
                this.f22090liliiL1 = i11;
            } else {
                try {
                    m1524ili11(iiiii11.f32074liliiL1, i1l11l2.f361II, i4);
                    int i15 = this.f22090liliiL1;
                    if (i15 == i4) {
                        byte[] bArr4 = this.f22080I1LI11;
                        int i16 = i15 + 1;
                        this.f22090liliiL1 = i16;
                        bArr4[i15] = 0;
                        this.f22090liliiL1 = i15 + 2;
                        bArr4[i16] = 0;
                        break;
                    }
                    i12++;
                    i11 = i15;
                } catch (ClassCastException | ShouldNotImplement unused2) {
                    this.f22090liliiL1 = i11;
                }
            }
        }
        byte[] bArr5 = this.f22080I1LI11;
        bArr5[i4] = (byte) (i12 >> 8);
        bArr5[i2 + 3] = (byte) i12;
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public final boolean m1507LL(long j, long j2) {
        return this.f22089l1LIiIl <= 3276800 && j2 == 8796093022208L && j != 0 && (j & 8796093022208L) == 0;
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public final char[] m1508Li1IL1(char[] cArr) {
        return p046LIIi.ILil.iI(cArr, p046LIIi.ILil.m1972iILLl(')', cArr) + 1, cArr.length);
    }

    public final int LiL1(char[] cArr) {
        int i = this.f22090liliiL1;
        if (i + 8 >= this.f22080I1LI11.length) {
            IL1(8);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17538ILl);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        bArr[i + 2] = (byte) 0;
        bArr[i + 3] = (byte) 0;
        bArr[i + 4] = (byte) 0;
        bArr[i + 5] = (byte) 2;
        int iLlliI = this.f992lILiL.llliI(cArr);
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i + 6] = (byte) (iLlliI >> 8);
        bArr2[i + 7] = (byte) iLlliI;
        this.f22090liliiL1 = i + 8;
        return 1;
    }

    public final int Liil1L1l(char[][] cArr) {
        int i = this.f22090liliiL1;
        int length = (cArr.length * 2) + 6;
        if (i + length >= this.f22080I1LI11.length) {
            IL1(length);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f31754Lil);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        int i2 = i + 2;
        bArr[i + 1] = (byte) iM13896L11I;
        int i3 = i + 6;
        int i4 = i + 8;
        int i5 = 0;
        for (char[] cArr2 : cArr) {
            if (cArr2 != null && cArr2.length != 0) {
                int iM13905lL = this.f992lILiL.m13905lL(cArr2);
                byte[] bArr2 = this.f22080I1LI11;
                int i6 = i4 + 1;
                bArr2[i4] = (byte) (iM13905lL >> 8);
                i4 += 2;
                bArr2[i6] = (byte) iM13905lL;
                i5++;
            }
        }
        byte[] bArr3 = this.f22080I1LI11;
        bArr3[i3] = (byte) (i5 >> 8);
        bArr3[i + 7] = (byte) i5;
        int i7 = (i5 * 2) + 2;
        bArr3[i2] = (byte) (i7 >> 24);
        bArr3[i + 3] = (byte) (i7 >> 16);
        bArr3[i + 4] = (byte) (i7 >> 8);
        bArr3[i + 5] = (byte) i7;
        this.f22090liliiL1 = i4;
        return 1;
    }

    public final I11li1 Ll1(int i, int i2) {
        int i3 = this.f22081ILiL.f31767IL1Iii;
        for (int i4 = 0; i4 < i3; i4++) {
            IIiI iIiI = this.f22081ILiL.f31773LlLI1[i4];
            if (iIiI != null && i2 == iIiI.f21560lili) {
                for (int i5 = 0; i5 < iIiI.f364IlL; i5++) {
                    int[] iArr = iIiI.f21559iii;
                    int i6 = i5 << 1;
                    int i7 = iArr[i6];
                    int i8 = iArr[i6 + 1];
                    if (i >= i7 && i < i8) {
                        return new I11li1(iIiI.f473ILlLl);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final int m1510LlLiLL(AbstractC3741ILl[] abstractC3741ILlArr) {
        int i = this.f22090liliiL1;
        int length = abstractC3741ILlArr.length;
        int i2 = length * 2;
        int i3 = i2 + 8;
        if (i3 + i >= this.f22080I1LI11.length) {
            IL1(i3);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17545iILLL1);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        int i4 = i2 + 2;
        bArr[i + 2] = (byte) (i4 >> 24);
        bArr[i + 3] = (byte) (i4 >> 16);
        bArr[i + 4] = (byte) (i4 >> 8);
        bArr[i + 5] = (byte) i4;
        int i5 = i + 7;
        bArr[i + 6] = (byte) (length >> 8);
        int i6 = i + 8;
        bArr[i5] = (byte) length;
        for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArr) {
            int iI11L = this.f992lILiL.I11L(abstractC3741ILl);
            byte[] bArr2 = this.f22080I1LI11;
            int i7 = i6 + 1;
            bArr2[i6] = (byte) (iI11L >> 8);
            i6 += 2;
            bArr2[i7] = (byte) iI11L;
        }
        this.f22090liliiL1 = i6;
        return 1;
    }

    public char[] Lli(byte[] bArr, int i, int i2) {
        char[] cArr = new char[i2];
        int i3 = i2;
        int i4 = 0;
        while (i3 != 0) {
            int i5 = i + 1;
            byte b = bArr[i];
            int i6 = b & 255;
            int i7 = i3 - 1;
            if ((b & 128) == 0) {
                i = i5;
                i3 = i7;
            } else if ((b & 32) != 0) {
                i3 -= 3;
                int i8 = i + 2;
                i += 3;
                i6 = ((bArr[i5] & 63) << 6) | ((b & 15) << 12) | (bArr[i8] & 63);
            } else {
                i3 -= 2;
                i += 2;
                i6 = ((b & 31) << 6) | (bArr[i5] & 63);
            }
            cArr[i4] = (char) i6;
            i4++;
        }
        if (i4 == i2) {
            return cArr;
        }
        char[] cArr2 = new char[i4];
        System.arraycopy(cArr, 0, cArr2, 0, i4);
        return cArr2;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m1512Ll1(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil, I1L11L i1l11l, p046LIIi.IL1Iii[] iL1IiiArr, int i) {
        this.f22090liliiL1 = i;
        this.f986i1i--;
        ILL(iLil, i1l11l, iL1IiiArr);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m1513L1l(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil, I1L11L i1l11l, int i, int[] iArr, int i2) {
        int iM1547i11i;
        IiL iiL = this.f22081ILiL;
        byte[] bArr = iiL.f31769ILil;
        this.f22080I1LI11 = bArr;
        int i3 = iiL.f17559IL;
        int i4 = iiL.f175751;
        int i5 = i + 6;
        bArr[i5] = (byte) (i4 >> 8);
        bArr[i + 7] = (byte) i4;
        int i6 = iiL.f17568lIlii;
        bArr[i + 8] = (byte) (i6 >> 8);
        bArr[i + 9] = (byte) i6;
        int i7 = iiL.f31764I11L;
        bArr[i + 10] = (byte) (i7 >> 24);
        bArr[i + 11] = (byte) (i7 >> 16);
        bArr[i + 12] = (byte) (i7 >> 8);
        bArr[i + 13] = (byte) i7;
        if (i3 + 50 >= bArr.length) {
            IL1(50);
        }
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i3] = 0;
        int i8 = i3 + 2;
        bArr2[i3 + 1] = 0;
        int i9 = i3 + 4;
        if (i3 + 6 >= bArr2.length) {
            IL1(2);
        }
        this.f22090liliiL1 = i9;
        if ((this.f22088l11IL & 2) != 0) {
            iM1547i11i = I1(i2 == 0 ? llI.Lil(i1l11l.m492iI1L1Ll(), iArr, 0, iArr.length - 1) : i2);
        } else {
            iM1547i11i = 0;
        }
        if ((this.f22088l11IL & 4) != 0) {
            iM1547i11i += m1547i11i(i7, this.f22081ILiL.f31774iIi1.mo14538i1I1I1l(), false);
        }
        int iLII = iM1547i11i;
        if ((this.f22088l11IL & 8) != 0) {
            iLII += LIlLi(i1l11l, i7, i, i6, false, null);
        }
        if ((this.f22088l11IL & 16) != 0) {
            iLII += LII(i1l11l, i7, i, i6, false, null);
        }
        if (i9 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        byte[] bArr3 = this.f22080I1LI11;
        bArr3[i8] = (byte) (iLII >> 8);
        bArr3[i3 + 3] = (byte) iLII;
        int i10 = this.f22090liliiL1 - i5;
        bArr3[i + 2] = (byte) (i10 >> 24);
        bArr3[i + 3] = (byte) (i10 >> 16);
        bArr3[i + 4] = (byte) (i10 >> 8);
        bArr3[i + 5] = (byte) i10;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1514L11I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill, Annotation[] annotationArr, org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i) {
        int iM15411iIl;
        int i = this.f22090liliiL1;
        this.f22090liliiL1 = i + 2;
        if ((this.f22088l11IL & 1) != 0) {
            String strReplace = new String(l11i.lL()).replace('\\', IOUtils.DIR_SEPARATOR_UNIX);
            int iLastIndexOf = strReplace.lastIndexOf(47);
            if (iLastIndexOf != -1) {
                strReplace = strReplace.substring(iLastIndexOf + 1, strReplace.length());
            }
            iM15411iIl = m15411iIl(strReplace);
        } else {
            iM15411iIl = 0;
        }
        int iLI11 = iM15411iIl + LI11(l11i.f32307LlIILI);
        if (annotationArr != null) {
            iLI11 += m15401(annotationArr, LockFreeTaskQueueCore.CLOSED_MASK);
        }
        char[] cArr = l11i.f32307LlIILI.f32024l11IL.f32425iii;
        if (cArr != null) {
            iLI11 += LiL1(p046LIIi.ILil.iIilII1(cArr, FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX));
        }
        char[][] cArrM14739I1L11L = l11i.f32307LlIILI.f32024l11IL.m14739I1L11L();
        if (cArrM14739I1L11L != null) {
            iLI11 += Liil1L1l(cArrM14739I1L11L);
        }
        if (i + 2 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iLI11 >> 8);
        bArr[i + 1] = (byte) iLI11;
        L11I l11i2 = this.f992lILiL;
        byte[] bArr2 = l11i2.f17713lIiI;
        this.f22086ii1IlLLL = bArr2;
        this.f983I1l = l11i2.f31891Lil;
        int i2 = l11i2.f17707ILl;
        int i3 = this.f990Li;
        int i4 = i3 + 1;
        this.f990Li = i4;
        bArr2[i3] = (byte) (i2 >> 8);
        bArr2[i4] = (byte) i2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i1(int i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, iILLL1 iilll1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (this.f22090liliiL1 + 3 >= this.f22080I1LI11.length) {
            IL1(3);
        }
        switch (lil.f18423lilIL) {
            case 2:
                byte[] bArr = this.f22080I1LI11;
                int i2 = this.f22090liliiL1;
                this.f22090liliiL1 = i2 + 1;
                bArr[i2] = 67;
                int iM13892IL = this.f992lILiL.m13892IL(iilll1.mo15562lIII());
                byte[] bArr2 = this.f22080I1LI11;
                int i3 = this.f22090liliiL1;
                int i4 = i3 + 1;
                this.f22090liliiL1 = i4;
                bArr2[i3] = (byte) (iM13892IL >> 8);
                this.f22090liliiL1 = i3 + 2;
                bArr2[i4] = (byte) iM13892IL;
                break;
            case 3:
                byte[] bArr3 = this.f22080I1LI11;
                int i5 = this.f22090liliiL1;
                this.f22090liliiL1 = i5 + 1;
                bArr3[i5] = 66;
                int iM13892IL2 = this.f992lILiL.m13892IL(iilll1.mo15562lIII());
                byte[] bArr4 = this.f22080I1LI11;
                int i6 = this.f22090liliiL1;
                int i7 = i6 + 1;
                this.f22090liliiL1 = i7;
                bArr4[i6] = (byte) (iM13892IL2 >> 8);
                this.f22090liliiL1 = i6 + 2;
                bArr4[i7] = (byte) iM13892IL2;
                break;
            case 4:
                byte[] bArr5 = this.f22080I1LI11;
                int i8 = this.f22090liliiL1;
                this.f22090liliiL1 = i8 + 1;
                bArr5[i8] = 83;
                int iM13892IL3 = this.f992lILiL.m13892IL(iilll1.mo15562lIII());
                byte[] bArr6 = this.f22080I1LI11;
                int i9 = this.f22090liliiL1;
                int i10 = i9 + 1;
                this.f22090liliiL1 = i10;
                bArr6[i9] = (byte) (iM13892IL3 >> 8);
                this.f22090liliiL1 = i9 + 2;
                bArr6[i10] = (byte) iM13892IL3;
                break;
            case 5:
                byte[] bArr7 = this.f22080I1LI11;
                int i11 = this.f22090liliiL1;
                this.f22090liliiL1 = i11 + 1;
                bArr7[i11] = 90;
                int iM13892IL4 = this.f992lILiL.m13892IL(iilll1.IL1Iii() ? 1 : 0);
                byte[] bArr8 = this.f22080I1LI11;
                int i12 = this.f22090liliiL1;
                int i13 = i12 + 1;
                this.f22090liliiL1 = i13;
                bArr8[i12] = (byte) (iM13892IL4 >> 8);
                this.f22090liliiL1 = i12 + 2;
                bArr8[i13] = (byte) iM13892IL4;
                break;
            case 7:
                byte[] bArr9 = this.f22080I1LI11;
                int i14 = this.f22090liliiL1;
                this.f22090liliiL1 = i14 + 1;
                bArr9[i14] = 74;
                int iIlil = this.f992lILiL.Ilil(iilll1.LL1IL());
                byte[] bArr10 = this.f22080I1LI11;
                int i15 = this.f22090liliiL1;
                int i16 = i15 + 1;
                this.f22090liliiL1 = i16;
                bArr10[i15] = (byte) (iIlil >> 8);
                this.f22090liliiL1 = i15 + 2;
                bArr10[i16] = (byte) iIlil;
                break;
            case 8:
                byte[] bArr11 = this.f22080I1LI11;
                int i17 = this.f22090liliiL1;
                this.f22090liliiL1 = i17 + 1;
                bArr11[i17] = 68;
                int iILil = this.f992lILiL.ILil(iilll1.mo15563l());
                byte[] bArr12 = this.f22080I1LI11;
                int i18 = this.f22090liliiL1;
                int i19 = i18 + 1;
                this.f22090liliiL1 = i19;
                bArr12[i18] = (byte) (iILil >> 8);
                this.f22090liliiL1 = i18 + 2;
                bArr12[i19] = (byte) iILil;
                break;
            case 9:
                byte[] bArr13 = this.f22080I1LI11;
                int i20 = this.f22090liliiL1;
                this.f22090liliiL1 = i20 + 1;
                bArr13[i20] = 70;
                int iI1I = this.f992lILiL.I1I(iilll1.mo155661());
                byte[] bArr14 = this.f22080I1LI11;
                int i21 = this.f22090liliiL1;
                int i22 = i21 + 1;
                this.f22090liliiL1 = i22;
                bArr14[i21] = (byte) (iI1I >> 8);
                this.f22090liliiL1 = i21 + 2;
                bArr14[i22] = (byte) iI1I;
                break;
            case 10:
                byte[] bArr15 = this.f22080I1LI11;
                int i23 = this.f22090liliiL1;
                this.f22090liliiL1 = i23 + 1;
                bArr15[i23] = 73;
                int iM13892IL5 = this.f992lILiL.m13892IL(iilll1.mo15562lIII());
                byte[] bArr16 = this.f22080I1LI11;
                int i24 = this.f22090liliiL1;
                int i25 = i24 + 1;
                this.f22090liliiL1 = i25;
                bArr16[i24] = (byte) (iM13892IL5 >> 8);
                this.f22090liliiL1 = i24 + 2;
                bArr16[i25] = (byte) iM13892IL5;
                break;
            case 11:
                byte[] bArr17 = this.f22080I1LI11;
                int i26 = this.f22090liliiL1;
                this.f22090liliiL1 = i26 + 1;
                bArr17[i26] = 115;
                int iM13896L11I = this.f992lILiL.m13896L11I(((llL1ii) iilll1).mo15565LLlI1().toCharArray());
                if (iM13896L11I != -1) {
                    byte[] bArr18 = this.f22080I1LI11;
                    int i27 = this.f22090liliiL1;
                    int i28 = i27 + 1;
                    this.f22090liliiL1 = i28;
                    bArr18[i27] = (byte) (iM13896L11I >> 8);
                    this.f22090liliiL1 = i27 + 2;
                    bArr18[i28] = (byte) iM13896L11I;
                } else if (!this.f22082LIIiL) {
                    this.f991Lii.f419lilli.f18404lLi1LL.f31979l11IL.mo559IlL1ll1().lLlliL(ill);
                } else {
                    this.f22090liliiL1 = i;
                }
                break;
        }
    }

    public final int iI() {
        byte b;
        I1L11L i1l11l;
        int i = this.f22090liliiL1;
        if (i + 10 >= this.f22080I1LI11.length) {
            IL1(10);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17542Ll1);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        byte b2 = 0;
        bArr[i + 2] = 0;
        bArr[i + 3] = 0;
        bArr[i + 4] = 0;
        bArr[i + 5] = 4;
        int iLlliI = this.f992lILiL.llliI(this.f991Lii.mo764lliiI1().mo549IIi());
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i + 6] = (byte) (iLlliI >> 8);
        int i2 = i + 8;
        bArr2[i + 7] = (byte) iLlliI;
        LL ll2 = this.f991Lii;
        if (!(ll2 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I) || (i1l11l = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I) ll2).f18440iL11l) == null) {
            b = 0;
        } else {
            int iI11li1 = this.f992lILiL.I11li1(i1l11l.f360ILlLl, i1l11l.mo499iil1(this));
            b2 = (byte) (iI11li1 >> 8);
            b = (byte) iI11li1;
        }
        byte[] bArr3 = this.f22080I1LI11;
        bArr3[i2] = b2;
        bArr3[i + 9] = b;
        this.f22090liliiL1 = i + 10;
        return 1;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final int m1516iI1iI(p185lil.IL il2, int i) {
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f31755LlLI1);
        if (this.f22090liliiL1 + 6 >= this.f22080I1LI11.length) {
            IL1(6);
        }
        byte[] bArr = this.f22080I1LI11;
        int i2 = this.f22090liliiL1;
        int i3 = i2 + 1;
        this.f22090liliiL1 = i3;
        bArr[i2] = (byte) (iM13896L11I >> 8);
        int i4 = i2 + 2;
        this.f22090liliiL1 = i4;
        bArr[i3] = (byte) iM13896L11I;
        this.f22090liliiL1 = i2 + 6;
        m1524ili11(il2.f17855II, il2.f32231l11IL.f361II, i);
        int i5 = this.f22090liliiL1;
        if (i5 == i) {
            return 0;
        }
        int i6 = (i5 - i4) - 4;
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i4] = (byte) (i6 >> 24);
        bArr2[i2 + 3] = (byte) (i6 >> 16);
        bArr2[i2 + 4] = (byte) (i6 >> 8);
        bArr2[i2 + 5] = (byte) i6;
        return 1;
    }

    public final int iIilII1() {
        int i = this.f22090liliiL1;
        if (i + 6 >= this.f22080I1LI11.length) {
            IL1(6);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17543L11I);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        bArr[i + 2] = 0;
        bArr[i + 3] = 0;
        bArr[i + 4] = 0;
        bArr[i + 5] = 0;
        this.f22090liliiL1 = i + 6;
        return 1;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public final void m1517iIl1il() {
        int size = this.f988lIliI.size();
        int[] iArr = new int[size];
        if (size > 1) {
            Collections.sort(this.f988lIliI, new C0034ILil());
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iI11L = this.f992lILiL.I11L((org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) this.f988lIliI.get(i3));
            if (i != iI11L) {
                iArr[i2] = iI11L;
                i2++;
                i = iI11L;
            }
        }
        int i4 = i2 * 2;
        int i5 = i4 + 2;
        if (this.f22090liliiL1 + i5 + 6 >= this.f22080I1LI11.length) {
            IL1(i4 + 8);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17553l);
        byte[] bArr = this.f22080I1LI11;
        int i6 = this.f22090liliiL1;
        int i7 = i6 + 1;
        this.f22090liliiL1 = i7;
        bArr[i6] = (byte) (iM13896L11I >> 8);
        int i8 = i6 + 2;
        this.f22090liliiL1 = i8;
        bArr[i7] = (byte) iM13896L11I;
        int i9 = i6 + 3;
        this.f22090liliiL1 = i9;
        bArr[i8] = (byte) (i5 >> 24);
        int i10 = i6 + 4;
        this.f22090liliiL1 = i10;
        bArr[i9] = (byte) (i5 >> 16);
        int i11 = i6 + 5;
        this.f22090liliiL1 = i11;
        bArr[i10] = (byte) (i5 >> 8);
        int i12 = i6 + 6;
        this.f22090liliiL1 = i12;
        bArr[i11] = (byte) i5;
        int i13 = i6 + 7;
        this.f22090liliiL1 = i13;
        bArr[i12] = (byte) (i2 >> 8);
        this.f22090liliiL1 = i6 + 8;
        bArr[i13] = (byte) i2;
        for (int i14 = 0; i14 < i2; i14++) {
            int i15 = iArr[i14];
            byte[] bArr2 = this.f22080I1LI11;
            int i16 = this.f22090liliiL1;
            int i17 = i16 + 1;
            this.f22090liliiL1 = i17;
            bArr2[i16] = (byte) (i15 >> 8);
            this.f22090liliiL1 = i16 + 2;
            bArr2[i17] = (byte) i15;
        }
    }

    public final int iIlL1() {
        int i = this.f22090liliiL1;
        if (i + 6 >= this.f22080I1LI11.length) {
            IL1(6);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f31746I11L);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        bArr[i + 2] = 0;
        bArr[i + 3] = 0;
        bArr[i + 4] = 0;
        bArr[i + 5] = 0;
        this.f22090liliiL1 = i + 6;
        return 1;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final int m1518iI1LI() {
        int i = this.f22090liliiL1;
        List listLIIiL = this.f991Lii.LIIiL();
        int size = listLIIiL != null ? listLIIiL.size() : 0;
        if (size == 0) {
            return 0;
        }
        int i2 = (size * 2) + 8;
        if (i2 + i >= this.f22080I1LI11.length) {
            IL1(i2);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17554LLlI1);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        int i3 = (size << 1) + 2;
        bArr[i + 2] = (byte) (i3 >> 24);
        bArr[i + 3] = (byte) (i3 >> 16);
        bArr[i + 4] = (byte) (i3 >> 8);
        bArr[i + 5] = (byte) i3;
        int i4 = i + 7;
        bArr[i + 6] = (byte) (size >> 8);
        int i5 = i + 8;
        bArr[i4] = (byte) size;
        for (int i6 = 0; i6 < size; i6++) {
            int iLlliI = this.f992lILiL.llliI(((String) listLIIiL.get(i6)).toCharArray());
            byte[] bArr2 = this.f22080I1LI11;
            int i7 = i5 + 1;
            bArr2[i5] = (byte) (iLlliI >> 8);
            i5 += 2;
            bArr2[i7] = (byte) iLlliI;
        }
        this.f22090liliiL1 = i5;
        return 1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1519iILLL1() {
        LL ll2 = this.f991Lii;
        LlLLL[] llLLLArrIl1 = ll2.Il1();
        int iLILIlI = ll2.lILIlI() + (llLLLArrIl1 == null ? 0 : llLLLArrIl1.length);
        if (iLILIlI > 65535) {
            this.f991Lii.f419lilli.mo559IlL1ll1().m15976LlilI(this.f991Lii.f419lilli.m14800I());
        }
        if (this.f22090liliiL1 + 2 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        byte[] bArr = this.f22080I1LI11;
        int i = this.f22090liliiL1;
        int i2 = i + 1;
        this.f22090liliiL1 = i2;
        bArr[i] = (byte) (iLILIlI >> 8);
        this.f22090liliiL1 = i + 2;
        bArr[i2] = (byte) iLILIlI;
        C3733ILl[] c3733ILlArr = ll2.f419lilli.f18404lLi1LL.f31971LIL;
        int length = c3733ILlArr == null ? 0 : c3733ILlArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            LlLLL llLLL = c3733ILlArr[i3].f18158I1IlL;
            if (llLLL != null) {
                m1537lLi1LL(llLLL);
            }
        }
        if (llLLLArrIl1 != null) {
            for (LlLLL llLLL2 : llLLLArrIl1) {
                m1537lLi1LL(llLLL2);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final int m1520iILilI() {
        int i = this.f22090liliiL1;
        IiL iiL = this.f22081ILiL;
        int[] iArr = iiL.f31765I11li1;
        int i2 = 0;
        if (iArr != null && iiL.f17572lL != 0) {
            int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f31748I1I);
            if (i + 8 >= this.f22080I1LI11.length) {
                IL1(8);
            }
            byte[] bArr = this.f22080I1LI11;
            bArr[i] = (byte) (iM13896L11I >> 8);
            int i3 = i + 2;
            bArr[i + 1] = (byte) iM13896L11I;
            int i4 = i + 8;
            int i5 = this.f22081ILiL.f17572lL;
            int i6 = 0;
            while (i2 < i5) {
                if (i4 + 4 >= this.f22080I1LI11.length) {
                    IL1(4);
                }
                int i7 = i2 + 1;
                int i8 = iArr[i2];
                byte[] bArr2 = this.f22080I1LI11;
                bArr2[i4] = (byte) (i8 >> 8);
                bArr2[i4 + 1] = (byte) i8;
                i2 += 2;
                int i9 = iArr[i7];
                int i10 = i4 + 3;
                bArr2[i4 + 2] = (byte) (i9 >> 8);
                i4 += 4;
                bArr2[i10] = (byte) i9;
                i6++;
            }
            int i11 = (i6 * 4) + 2;
            byte[] bArr3 = this.f22080I1LI11;
            bArr3[i3] = (byte) (i11 >> 24);
            bArr3[i + 3] = (byte) (i11 >> 16);
            bArr3[i + 4] = (byte) (i11 >> 8);
            bArr3[i + 5] = (byte) i11;
            bArr3[i + 6] = (byte) (i6 >> 8);
            bArr3[i + 7] = (byte) i6;
            i2 = 1;
            i = i4;
        }
        this.f22090liliiL1 = i;
        return i2;
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m1521iLiLI(char[] cArr, AbstractC1188ili abstractC1188ili) {
        Map map;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) abstractC1188ili.m889iI1LI(p046LIIi.ILil.m1962ili11(IOUtils.DIR_SEPARATOR_UNIX, cArr));
        if (!lil.Lil()) {
            IillIi iillIi = (IillIi) lil;
            if ((iillIi.mo605lIlii() & 4) != 0) {
                return iillIi.llI();
            }
            if ((iillIi.mo605lIlii() & 1) != 0 && (map = this.f987iI1II) != null) {
                for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 : map.keySet()) {
                    if (p046LIIi.ILil.I11li1(lil2.mo549IIi(), cArr)) {
                        return lil2;
                    }
                }
            }
        }
        return lil;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final int m1522iiIIi11(int i, AbstractC3741ILl[] abstractC3741ILlArr) {
        int i2;
        int i3;
        int i4 = this.f22090liliiL1;
        int i5 = (i * 8) + 8;
        if (i5 + i4 >= this.f22080I1LI11.length) {
            IL1(i5);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f31752Ilil);
        byte[] bArr = this.f22080I1LI11;
        bArr[i4] = (byte) (iM13896L11I >> 8);
        bArr[i4 + 1] = (byte) iM13896L11I;
        int i6 = (i << 3) + 2;
        bArr[i4 + 2] = (byte) (i6 >> 24);
        bArr[i4 + 3] = (byte) (i6 >> 16);
        bArr[i4 + 4] = (byte) (i6 >> 8);
        bArr[i4 + 5] = (byte) i6;
        int i7 = i4 + 7;
        bArr[i4 + 6] = (byte) (i >> 8);
        int i8 = i4 + 8;
        bArr[i7] = (byte) i;
        for (int i9 = 0; i9 < i; i9++) {
            AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArr[i9];
            int iLLi = abstractC3741ILl.lLi();
            int iLlliI = this.f992lILiL.llliI(abstractC3741ILl.mo549IIi());
            byte[] bArr2 = this.f22080I1LI11;
            bArr2[i8] = (byte) (iLlliI >> 8);
            int i10 = i8 + 2;
            bArr2[i8 + 1] = (byte) iLlliI;
            if (abstractC3741ILl.li()) {
                int iLlliI2 = this.f992lILiL.llliI(abstractC3741ILl.mo764lliiI1().mo549IIi());
                byte[] bArr3 = this.f22080I1LI11;
                int i11 = i8 + 3;
                bArr3[i10] = (byte) (iLlliI2 >> 8);
                i2 = i8 + 4;
                bArr3[i11] = (byte) iLlliI2;
            } else {
                byte[] bArr4 = this.f22080I1LI11;
                int i12 = i8 + 3;
                bArr4[i10] = 0;
                i2 = i8 + 4;
                bArr4[i12] = 0;
            }
            if (abstractC3741ILl.l1Lll()) {
                byte[] bArr5 = this.f22080I1LI11;
                int i13 = i2 + 1;
                bArr5[i2] = 0;
                i3 = i2 + 2;
                bArr5[i13] = 0;
            } else {
                int iM13896L11I2 = this.f992lILiL.m13896L11I(abstractC3741ILl.mo550LIIlL());
                byte[] bArr6 = this.f22080I1LI11;
                int i14 = i2 + 1;
                bArr6[i2] = (byte) (iM13896L11I2 >> 8);
                i3 = i2 + 2;
                bArr6[i14] = (byte) iM13896L11I2;
            }
            if (abstractC3741ILl.l1Lll()) {
                iLLi &= -17;
            } else if (abstractC3741ILl.li() && abstractC3741ILl.LII()) {
                iLLi |= 8;
            }
            byte[] bArr7 = this.f22080I1LI11;
            int i15 = i3 + 1;
            bArr7[i3] = (byte) (iLLi >> 8);
            i8 = i3 + 2;
            bArr7[i15] = (byte) iLLi;
        }
        this.f22090liliiL1 = i8;
        return 1;
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public int m1523iil1() {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1 i11li1;
        IiL iiL = this.f22081ILiL;
        List list = ((iIlLiL) iiL).f17725L11;
        int i = iiL.f31767IL1Iii;
        for (int i2 = 0; i2 < i; i2++) {
            IIiI iIiI = this.f22081ILiL.f31773LlLI1[i2];
            if (!iIiI.mo533() && (i11li1 = iIiI.f365ilILI) != null && ((!i11li1.iIlL1() || (i11li1.f18149lILiL & 536870912) != 0) && iIiI.f364IlL != 0 && (1048576 & i11li1.f18149lILiL) != 0)) {
                i11li1.m14505iil1((iIiI.f475i1iIiI & 8192) == 0 ? 64 : 65, iIiI, list);
            }
        }
        IiL iiL2 = this.f22081ILiL;
        p178lLIL.ILL[] illArr = iiL2.f17565iILLL1;
        int i3 = iiL2.f17560IiL;
        for (int i4 = 0; i4 < i3; i4++) {
            p178lLIL.ILL ill = illArr[i4];
            TypeReference typeReference = ill.f17537lLi1LL;
            if (typeReference != null && (typeReference.f18149lILiL & 1048576) != 0) {
                typeReference.LI1(66, i4, list, ill.f17536iILLL1);
            }
        }
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        p178lLIL.IL1Iii[] iL1IiiArr = new p178lLIL.IL1Iii[size];
        list.toArray(iL1IiiArr);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            if ((iL1IiiArr[i7].f17534lLi1LL & 2) != 0) {
                i6++;
            } else {
                i5++;
            }
        }
        return ILI1Ll(iL1IiiArr, i5, i6);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m1524ili11(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i) {
        iILLL1 iilll1 = ill.f32221I1LI11;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = ill.f32223LlIILI;
        if (lil2 == null) {
            this.f22090liliiL1 = i;
            return;
        }
        if (lil2.li()) {
            lI11lLL(lil2);
        }
        if (lil.li()) {
            lI11lLL(lil);
        }
        if (lil.I1IILIIL() && !lil2.I1IILIIL()) {
            if (this.f22090liliiL1 + 3 >= this.f22080I1LI11.length) {
                IL1(3);
            }
            byte[] bArr = this.f22080I1LI11;
            int i2 = this.f22090liliiL1;
            int i3 = i2 + 1;
            this.f22090liliiL1 = i3;
            bArr[i2] = 91;
            int i4 = i2 + 2;
            this.f22090liliiL1 = i4;
            bArr[i3] = 0;
            this.f22090liliiL1 = i2 + 3;
            bArr[i4] = 1;
        }
        if (iilll1 == null || iilll1 == iILLL1.f32995IL1Iii) {
            m1504LIl(ill, i, lil2);
        } else {
            i1(i, ill, iilll1, lil.IL1());
        }
    }

    public void ill1LI1l() {
        this.f986i1i++;
        if (this.f22090liliiL1 + 10 >= this.f22080I1LI11.length) {
            IL1(10);
        }
        byte[] bArr = this.f22080I1LI11;
        int i = this.f22090liliiL1;
        int i2 = i + 1;
        this.f22090liliiL1 = i2;
        bArr[i] = 0;
        this.f22090liliiL1 = i + 2;
        bArr[i2] = 8;
        int iM13896L11I = this.f992lILiL.m13896L11I(L11I.f17593IIi);
        byte[] bArr2 = this.f22080I1LI11;
        int i3 = this.f22090liliiL1;
        int i4 = i3 + 1;
        this.f22090liliiL1 = i4;
        bArr2[i3] = (byte) (iM13896L11I >> 8);
        this.f22090liliiL1 = i3 + 2;
        bArr2[i4] = (byte) iM13896L11I;
        int iM13896L11I2 = this.f992lILiL.m13896L11I(L11I.f17635ill);
        byte[] bArr3 = this.f22080I1LI11;
        int i5 = this.f22090liliiL1;
        int i6 = i5 + 1;
        this.f22090liliiL1 = i6;
        bArr3[i5] = (byte) (iM13896L11I2 >> 8);
        int i7 = i5 + 2;
        this.f22090liliiL1 = i7;
        bArr3[i6] = (byte) iM13896L11I2;
        int i8 = i5 + 3;
        this.f22090liliiL1 = i8;
        bArr3[i7] = 0;
        this.f22090liliiL1 = i5 + 4;
        bArr3[i8] = 1;
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final int m1527i1I1I1l() {
        LL llLiliiL1 = this.f991Lii.liliiL1();
        if (llLiliiL1 == null) {
            return 0;
        }
        int i = this.f22090liliiL1;
        if (i + 10 >= this.f22080I1LI11.length) {
            IL1(10);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17541L111);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        bArr[i + 2] = 0;
        bArr[i + 3] = 0;
        bArr[i + 4] = 0;
        bArr[i + 5] = 2;
        int iLlliI = this.f992lILiL.llliI(llLiliiL1.mo549IIi());
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i + 6] = (byte) (iLlliI >> 8);
        bArr2[i + 7] = (byte) iLlliI;
        this.f22090liliiL1 = i + 8;
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023a  */
    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1528iILiiLl(org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] r31) {
        /*
            Method dump skipped, instruction units count: 681
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.ILil.m1528iILiiLl(org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[]):int");
    }

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public void m1529iLI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, boolean z) {
        if (this.f987iI1II == null) {
            this.f987iI1II = new HashMap(5);
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lil;
        this.f987iI1II.put(abstractC3741ILl.mo569I1L11L().mo577iL11ll(), Boolean.valueOf(z));
        for (AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILl.mo764lliiI1(); abstractC3741ILlMo764lliiI1 != null && abstractC3741ILlMo764lliiI1.m14865IillIi(); abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1()) {
            this.f987iI1II.put(abstractC3741ILlMo764lliiI1.mo569I1L11L().mo577iL11ll(), Boolean.valueOf(z));
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m1530l1IIi1(I1L11L i1l11l, int i, int[] iArr, int i2) {
        IiL iiL = this.f22081ILiL;
        byte[] bArr = iiL.f31769ILil;
        this.f22080I1LI11 = bArr;
        int i3 = iiL.f17559IL;
        int i4 = iiL.f175751;
        int i5 = i + 6;
        bArr[i5] = (byte) (i4 >> 8);
        bArr[i + 7] = (byte) i4;
        int i6 = iiL.f17568lIlii;
        bArr[i + 8] = (byte) (i6 >> 8);
        bArr[i + 9] = (byte) i6;
        int i7 = iiL.f31764I11L;
        bArr[i + 10] = (byte) (i7 >> 24);
        bArr[i + 11] = (byte) (i7 >> 16);
        bArr[i + 12] = (byte) (i7 >> 8);
        bArr[i + 13] = (byte) i7;
        if (i3 + 50 >= bArr.length) {
            IL1(50);
        }
        byte[] bArr2 = this.f22080I1LI11;
        int iI1 = 0;
        bArr2[i3] = 0;
        int i8 = i3 + 2;
        bArr2[i3 + 1] = 0;
        int i9 = i3 + 4;
        if (i3 + 6 >= bArr2.length) {
            IL1(2);
        }
        this.f22090liliiL1 = i9;
        if ((this.f22088l11IL & 2) != 0) {
            iI1 = I1(i2 == 0 ? llI.Lil(i1l11l.m492iI1L1Ll(), iArr, 0, iArr.length - 1) : i2);
        }
        int iLII = iI1;
        if ((this.f22088l11IL & 8) != 0) {
            iLII += LIlLi(i1l11l, i7, i, i6, false, null);
        }
        if ((this.f22088l11IL & 16) != 0) {
            iLII += LII(i1l11l, i7, i, i6, false, null);
        }
        if (i9 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        byte[] bArr3 = this.f22080I1LI11;
        bArr3[i8] = (byte) (iLII >> 8);
        bArr3[i3 + 3] = (byte) iLII;
        int i10 = this.f22090liliiL1 - i5;
        bArr3[i + 2] = (byte) (i10 >> 24);
        bArr3[i + 3] = (byte) (i10 >> 16);
        bArr3[i + 4] = (byte) (i10 >> 8);
        bArr3[i + 5] = (byte) i10;
    }

    public void l1Lll(I1L11L i1l11l) {
        I1IILIIL(i1l11l, i1l11l.f359lilIL);
    }

    public final int lI1I1() {
        int i = this.f22090liliiL1;
        if (i + 6 >= this.f22080I1LI11.length) {
            IL1(6);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f31749IL1Iii);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        bArr[i + 2] = 0;
        bArr[i + 3] = 0;
        bArr[i + 4] = 0;
        bArr[i + 5] = 0;
        this.f22090liliiL1 = i + 6;
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1531lIIiIlL(Il1iLLi.I1L11L r20) {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.ILil.m1531lIIiIlL(Il1iLLi.I1L丨11L):int");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m1532lIiI(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil, I1L11L i1l11l, p046LIIi.IL1Iii[] iL1IiiArr) {
        String string;
        int i;
        p046LIIi.IL1Iii iL1Iii;
        p046LIIi.IL1Iii iL1Iii2 = null;
        if (i1l11l.m510li11() && i1l11l.f21552lili.LII()) {
            iLil.mo14064lLi1LL(8, null);
        }
        I1IILIIL(i1l11l, i1l11l.f359lilIL & (-3329));
        int i2 = this.f22090liliiL1;
        int i3 = 1;
        int iL1iI1 = L1iI1(i1l11l) + 1;
        int i4 = this.f22090liliiL1;
        m1497ILLIi();
        this.f22081ILiL.m13728IilL(iLil, this);
        if (iL1IiiArr != null) {
            int length = iL1IiiArr.length;
            StringBuffer stringBuffer = new StringBuffer(25);
            int i5 = 0;
            int i6 = 0;
            int iMo1981IiL = 0;
            while (i5 < length) {
                p046LIIi.IL1Iii iL1Iii3 = iL1IiiArr[i5];
                if (iL1Iii3 == null || !iL1Iii3.Ilil()) {
                    iL1Iii = iL1Iii2;
                } else {
                    iL1Iii = iL1Iii2;
                    if (iL1Iii3.mo1982iILLL1() >= iLil.f32226LIIiL && iL1Iii3.mo1980IL() <= iLil.f32229LlIILI) {
                        stringBuffer.append("\t" + iL1Iii3.getMessage() + IOUtils.LINE_SEPARATOR_UNIX);
                        i6++;
                        if (iMo1981IiL == 0) {
                            iMo1981IiL = iL1Iii3.mo1981IiL();
                        }
                        iL1IiiArr[i5] = iL1Iii;
                    }
                }
                i5++;
                iL1Iii2 = iL1Iii;
                i3 = 1;
            }
            if (i6 > i3) {
                stringBuffer.insert(0, I11L.f23127I1I);
            } else {
                stringBuffer.insert(0, I11L.f23130ILil);
            }
            string = stringBuffer.toString();
            i = iMo1981IiL;
        } else {
            string = "";
            i = 0;
        }
        this.f22081ILiL.Li1l(string);
        m1513L1l(iLil, i1l11l, i4, ((LL) i1l11l.f21552lili).f419lilli.Li().f18235Ill.m1563IiL(), i);
        m1505LIll(i1l11l, i2, iL1iI1);
    }

    public void lIlIl() {
        int i = this.f22090liliiL1;
        this.f985Ill = i;
        this.f22090liliiL1 = i + 2;
    }

    public final void li(p178lLIL.IL1Iii iL1Iii, int i) {
        Annotation annotationLI1 = iL1Iii.f31741IL1Iii.LI1();
        if (annotationLI1 == null || annotationLI1.f32223LlIILI == null) {
            return;
        }
        int i2 = iL1Iii.f31740I1I;
        int[] iArrM14489iIL = Annotation.m14489iIL(iL1Iii.f31742ILil, iL1Iii.f31741IL1Iii);
        if (this.f22090liliiL1 + 5 >= this.f22080I1LI11.length) {
            IL1(5);
        }
        byte[] bArr = this.f22080I1LI11;
        int i3 = this.f22090liliiL1;
        this.f22090liliiL1 = i3 + 1;
        bArr[i3] = (byte) i2;
        m1495IIiI(i2, iL1Iii);
        m1509LlIl(iArrM14489iIL);
        LLL(annotationLI1, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r20v0, types: [L1IIlli.ILil] */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r8v13, types: [int] */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v15, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16, types: [int] */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    public void llI(int i, AbstractC1188ili abstractC1188ili) {
        int i2;
        byte b;
        IiL iiL = this.f22081ILiL;
        this.f22080I1LI11 = iiL.f31769ILil;
        int i3 = iiL.f17559IL;
        int i4 = iiL.f31764I11L;
        if (i4 > 65535) {
            iiL.f31774iIi1.f32225I1LI11.mo559IlL1ll1().m16015iILilI(this.f22081ILiL.f31774iIi1.f32225I1LI11.lILIlI());
        }
        if (i3 + 20 >= this.f22080I1LI11.length) {
            IL1(20);
        }
        IiL iiL2 = this.f22081ILiL;
        int i5 = iiL2.f175751;
        byte[] bArr = this.f22080I1LI11;
        int i6 = i + 6;
        bArr[i6] = (byte) (i5 >> 8);
        bArr[i + 7] = (byte) i5;
        int i7 = iiL2.f17568lIlii;
        bArr[i + 8] = (byte) (i7 >> 8);
        bArr[i + 9] = (byte) i7;
        bArr[i + 10] = (byte) (i4 >> 24);
        bArr[i + 11] = (byte) (i4 >> 16);
        bArr[i + 12] = (byte) (i4 >> 8);
        bArr[i + 13] = (byte) i4;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = (this.f22088l11IL & 8) != 0;
        p178lLIL.ILL[] illArr = iiL2.f17565iILLL1;
        int i8 = iiL2.f17560IiL;
        int i9 = 0;
        int iIL1Iii = 0;
        while (true) {
            i2 = 2;
            if (i9 >= i8) {
                break;
            }
            boolean z4 = z ? 1 : 0;
            iIL1Iii += this.f22081ILiL.f17565iILLL1[i9].IL1Iii() / 2;
            i9++;
            z = z4 ? 1 : 0;
            z2 = true;
        }
        int i10 = (iIL1Iii * 8) + 2;
        if (i10 + i3 >= this.f22080I1LI11.length) {
            IL1(i10);
        }
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i3] = (byte) (iIL1Iii >> 8);
        bArr2[i3 + 1] = (byte) iIL1Iii;
        int i11 = this.f22081ILiL.f17560IiL;
        int i12 = i3 + 2;
        int i13 = z ? 1 : 0;
        ?? r6 = z;
        while (i13 < i11) {
            p178lLIL.ILL ill = illArr[i13 == true ? 1 : 0];
            if (ill != null) {
                int iIL1Iii2 = ill.IL1Iii();
                if ((iIL1Iii2 & 1) != 0) {
                    b = r6;
                    this.f22081ILiL.f31774iIi1.f32225I1LI11.mo559IlL1ll1().iIlLiL(I11L.IL1Iii(I11L.f2010IiL, new String(this.f22081ILiL.f31774iIi1.f32233liliiL1)), this.f22081ILiL.f31774iIi1);
                } else {
                    b = r6;
                }
                int i14 = b;
                while (i14 < iIL1Iii2) {
                    int[] iArr = ill.f31744I1I;
                    int i15 = i14 + 1;
                    int i16 = iArr[i14];
                    int i17 = i2;
                    byte[] bArr3 = this.f22080I1LI11;
                    boolean z5 = i13 == true ? 1 : 0;
                    bArr3[i12] = (byte) (i16 >> 8);
                    bArr3[i12 + 1] = (byte) i16;
                    i14 += 2;
                    int i18 = iArr[i15];
                    bArr3[i12 + 2] = (byte) (i18 >> 8);
                    bArr3[i12 + 3] = (byte) i18;
                    int i19 = ill.f31760ILil;
                    bArr3[i12 + 4] = (byte) (i19 >> 8);
                    int i20 = i12 + 6;
                    bArr3[i12 + 5] = (byte) i19;
                    if (z3) {
                        ((iIi1) this.f22081ILiL).lI1(i19);
                    }
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = ill.f31745Ilil;
                    if (lil == null) {
                        byte[] bArr4 = this.f22080I1LI11;
                        int i21 = i12 + 7;
                        bArr4[i20] = b;
                        i12 += 8;
                        bArr4[i21] = b;
                    } else {
                        int iLlliI = lil == org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII ? this.f992lILiL.llliI(L11I.f17680iIIi1) : this.f992lILiL.I11L(lil);
                        byte[] bArr5 = this.f22080I1LI11;
                        int i22 = i12 + 7;
                        bArr5[i20] = (byte) (iLlliI >> 8);
                        i12 += 8;
                        bArr5[i22] = (byte) iLlliI;
                    }
                    i2 = i17;
                    i13 = z5 ? 1 : 0;
                }
            } else {
                b = r6;
            }
            int i23 = i2;
            i13 = (i13 == true ? 1 : 0) + 1;
            r6 = b;
            i2 = i23;
            z2 = true;
        }
        int i24 = i12 + 2;
        if (i12 + 4 >= this.f22080I1LI11.length) {
            IL1(i2);
        }
        this.f22090liliiL1 = i24;
        ?? M1520iILilI = (this.f22088l11IL & i2) != 0 ? m1520iILilI() : r6;
        ?? M1547i11i = M1520iILilI;
        if ((this.f22088l11IL & 4) != 0) {
            M1547i11i = M1520iILilI + m1547i11i(i4, z2, r6);
        }
        ?? r8 = M1547i11i;
        ?? LIlLi2 = r8;
        if ((this.f22088l11IL & 8) != 0) {
            LIlLi2 = r8 + LIlLi(null, i4, i, i7, true, abstractC1188ili);
        }
        ?? LII2 = LIlLi2;
        if ((this.f22088l11IL & 16) != 0) {
            LII2 = LIlLi2 + LII(null, i4, i, i7, true, abstractC1188ili);
        }
        ?? M1523iil1 = LII2;
        if ((this.f22088l11IL & 32) != 0) {
            M1523iil1 = LII2 + m1523iil1();
        }
        if (i24 >= this.f22080I1LI11.length) {
            IL1(i2);
        }
        byte[] bArr6 = this.f22080I1LI11;
        bArr6[i12] = (byte) (M1523iil1 >> 8);
        bArr6[i12 + 1] = (byte) M1523iil1;
        int i25 = this.f22090liliiL1 - i6;
        bArr6[i + 2] = (byte) (i25 >> 24);
        bArr6[i + 3] = (byte) (i25 >> 16);
        bArr6[i + 4] = (byte) (i25 >> 8);
        bArr6[i + 5] = (byte) i25;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1535llL1ii() {
        boolean z;
        m1548i11LL(this.f991Lii.f419lilli.m14800I().f31973Ll, this.f991Lii.f419lilli.Li().f18235Ill);
        for (I1L11L i1l11l : this.f991Lii.I1LI11()) {
            l1Lll(i1l11l);
            m1505LIll(i1l11l, this.f22090liliiL1, L1iI1(i1l11l));
        }
        LIiiILi lIiiILi = null;
        int i = 0;
        boolean z2 = true;
        while (z2) {
            LIiiILi[] lIiiILiArrILl = this.f991Lii.iLl();
            int length = lIiiILiArrILl == null ? 0 : lIiiILiArrILl.length;
            if (i != length) {
                boolean z3 = false;
                for (int i2 = i; i2 < length; i2++) {
                    LIiiILi lIiiILi2 = lIiiILiArrILl[i2];
                    switch (lIiiILi2.f396lLILiL) {
                        case 1:
                        case 3:
                            m15601(lIiiILi2);
                            break;
                        case 2:
                        case 4:
                            m1515LlLLL(lIiiILi2);
                            break;
                        case 5:
                        case 7:
                        case 8:
                            m1533lIII(lIiiILi2);
                            break;
                        case 6:
                            iIlLiL(lIiiILi2);
                            break;
                        case 9:
                            llliI(lIiiILi2);
                            break;
                        case 10:
                            I11L(lIiiILi2);
                            break;
                        case 11:
                            LL1IL(lIiiILi2);
                            break;
                        case 12:
                            m1553lL(lIiiILi2);
                            break;
                        case 13:
                            lIiiILi2.f391i1lil.m14659I(this.f991Lii.f419lilli, this);
                            z3 = true;
                            break;
                        case 14:
                            iIi1(lIiiILi2);
                            break;
                        case 15:
                            m1534lIlii(lIiiILi2);
                            break;
                        case 16:
                            m1556l(lIiiILi2);
                            break;
                        case 17:
                            lIiiILi = lIiiILi2;
                            break;
                    }
                }
                z2 = z3;
                i = length;
            } else {
                z2 = false;
            }
        }
        if (lIiiILi != null) {
            this.f22081ILiL.f17574LLlI1 = false;
            int i3 = 0;
            do {
                try {
                    i3 = this.f22090liliiL1;
                    I11li1(lIiiILi, this.f991Lii.iLl());
                    z = false;
                } catch (AbortMethod e) {
                    if (e.compilationResult != IiL.f31763llI) {
                        throw new AbortType(this.f991Lii.f419lilli.f18404lLi1LL.f31972LLl, e.problem);
                    }
                    this.f22090liliiL1 = i3;
                    this.f986i1i--;
                    this.f22081ILiL.mo13784ilI1ILI();
                    z = true;
                }
            } while (z);
        }
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final int m1536l(char[] cArr) {
        int i = this.f22090liliiL1;
        if (i + 8 >= this.f22080I1LI11.length) {
            IL1(8);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17551il);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        bArr[i + 2] = 0;
        bArr[i + 3] = 0;
        bArr[i + 4] = 0;
        bArr[i + 5] = 2;
        int iM13896L11I2 = this.f992lILiL.m13896L11I(cArr);
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i + 6] = (byte) (iM13896L11I2 >> 8);
        bArr2[i + 7] = (byte) iM13896L11I2;
        this.f22090liliiL1 = i + 8;
        return 1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1537lLi1LL(LlLLL llLLL) {
        if (this.f22090liliiL1 + 8 >= this.f22080I1LI11.length) {
            IL1(8);
        }
        int iM714L1l = llLLL.m714L1l();
        if (this.f22089l1LIiIl < 3211264) {
            iM714L1l &= -4097;
        }
        byte[] bArr = this.f22080I1LI11;
        int i = this.f22090liliiL1;
        int i2 = i + 1;
        this.f22090liliiL1 = i2;
        bArr[i] = (byte) (iM714L1l >> 8);
        this.f22090liliiL1 = i + 2;
        bArr[i2] = (byte) iM714L1l;
        int iM13896L11I = this.f992lILiL.m13896L11I(llLLL.f474II);
        byte[] bArr2 = this.f22080I1LI11;
        int i3 = this.f22090liliiL1;
        int i4 = i3 + 1;
        this.f22090liliiL1 = i4;
        bArr2[i3] = (byte) (iM13896L11I >> 8);
        this.f22090liliiL1 = i3 + 2;
        bArr2[i4] = (byte) iM13896L11I;
        int iM13898iILLL1 = this.f992lILiL.m13898iILLL1(llLLL.f473ILlLl);
        byte[] bArr3 = this.f22080I1LI11;
        int i5 = this.f22090liliiL1;
        int i6 = i5 + 1;
        this.f22090liliiL1 = i6;
        bArr3[i5] = (byte) (iM13898iILLL1 >> 8);
        int i7 = i5 + 2;
        this.f22090liliiL1 = i7;
        bArr3[i6] = (byte) iM13898iILLL1;
        this.f22090liliiL1 = i5 + 4;
        int iIlil = Ilil(llLLL, i7);
        if (this.f22090liliiL1 + 2 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        byte[] bArr4 = this.f22080I1LI11;
        bArr4[i7] = (byte) (iIlil >> 8);
        bArr4[i5 + 3] = (byte) iIlil;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final int m1539li11(iILLL1 iilll1, LlLLL llLLL, int i) {
        int i2 = this.f22090liliiL1;
        if (i2 + 8 >= this.f22080I1LI11.length) {
            IL1(8);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f31751ILil);
        byte[] bArr = this.f22080I1LI11;
        bArr[i2] = (byte) (iM13896L11I >> 8);
        bArr[i2 + 1] = (byte) iM13896L11I;
        int i3 = 0;
        bArr[i2 + 2] = 0;
        bArr[i2 + 3] = 0;
        bArr[i2 + 4] = 0;
        int i4 = i2 + 6;
        bArr[i2 + 5] = 2;
        switch (iilll1.mo15564()) {
            case 2:
            case 3:
            case 4:
            case 10:
                int iM13892IL = this.f992lILiL.m13892IL(iilll1.mo15562lIII());
                byte[] bArr2 = this.f22080I1LI11;
                bArr2[i4] = (byte) (iM13892IL >> 8);
                i4 = i2 + 8;
                bArr2[i2 + 7] = (byte) iM13892IL;
                i3 = 1;
                break;
            case 5:
                int iM13892IL2 = this.f992lILiL.m13892IL(iilll1.IL1Iii() ? 1 : 0);
                byte[] bArr3 = this.f22080I1LI11;
                bArr3[i4] = (byte) (iM13892IL2 >> 8);
                i4 = i2 + 8;
                bArr3[i2 + 7] = (byte) iM13892IL2;
                i3 = 1;
                break;
            case 6:
            default:
                i3 = 1;
                break;
            case 7:
                int iIlil = this.f992lILiL.Ilil(iilll1.LL1IL());
                byte[] bArr4 = this.f22080I1LI11;
                bArr4[i4] = (byte) (iIlil >> 8);
                i4 = i2 + 8;
                bArr4[i2 + 7] = (byte) iIlil;
                i3 = 1;
                break;
            case 8:
                int iILil = this.f992lILiL.ILil(iilll1.mo15563l());
                byte[] bArr5 = this.f22080I1LI11;
                bArr5[i4] = (byte) (iILil >> 8);
                i4 = i2 + 8;
                bArr5[i2 + 7] = (byte) iILil;
                i3 = 1;
                break;
            case 9:
                int iI1I = this.f992lILiL.I1I(iilll1.mo155661());
                byte[] bArr6 = this.f22080I1LI11;
                bArr6[i4] = (byte) (iI1I >> 8);
                i4 = i2 + 8;
                bArr6[i2 + 7] = (byte) iI1I;
                i3 = 1;
                break;
            case 11:
                int iM13903lLi1LL = this.f992lILiL.m13903lLi1LL(((llL1ii) iilll1).mo15565LLlI1());
                if (iM13903lLi1LL != -1) {
                    byte[] bArr7 = this.f22080I1LI11;
                    bArr7[i4] = (byte) (iM13903lLi1LL >> 8);
                    i4 = i2 + 8;
                    bArr7[i2 + 7] = (byte) iM13903lLi1LL;
                } else if (this.f22082LIIiL) {
                    this.f22090liliiL1 = i;
                } else {
                    IL11L il11l = this.f991Lii.f419lilli.f18404lLi1LL;
                    C3733ILl[] c3733ILlArr = il11l.f31971LIL;
                    int length = c3733ILlArr == null ? 0 : c3733ILlArr.length;
                    while (i3 < length) {
                        if (c3733ILlArr[i3].f18158I1IlL == llLLL) {
                            il11l.f31979l11IL.mo559IlL1ll1().lLlliL(c3733ILlArr[i3]);
                        }
                        i3++;
                    }
                }
                i3 = 1;
                break;
        }
        this.f22090liliiL1 = i4;
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0190 A[RETURN] */
    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m15401(org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation[] r28, long r29) {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.ILil.m15401(org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation[], long):int");
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final int m15411iIl(String str) {
        int i = this.f22090liliiL1;
        if (i + 8 >= this.f22080I1LI11.length) {
            IL1(8);
        }
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17540IiL);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM13896L11I >> 8);
        bArr[i + 1] = (byte) iM13896L11I;
        bArr[i + 2] = 0;
        bArr[i + 3] = 0;
        bArr[i + 4] = 0;
        bArr[i + 5] = 2;
        int iM13896L11I2 = this.f992lILiL.m13896L11I(str.toCharArray());
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i + 6] = (byte) (iM13896L11I2 >> 8);
        bArr2[i + 7] = (byte) iM13896L11I2;
        this.f22090liliiL1 = i + 8;
        return 1;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public final int m1544IillIi() {
        IL11L il11l = this.f991Lii.f419lilli.f18404lLi1LL;
        if ((il11l.f18149lILiL & 1048576) == 0) {
            return 0;
        }
        TypeReference typeReference = il11l.f17829I1l;
        ArrayList arrayList = new ArrayList();
        if (typeReference != null && (typeReference.f18149lILiL & 1048576) != 0) {
            typeReference.m14639iIL(16, -1, arrayList);
        }
        TypeReference[] typeReferenceArr = il11l.f17834iI1II;
        if (typeReferenceArr != null) {
            for (int i = 0; i < typeReferenceArr.length; i++) {
                TypeReference typeReference2 = typeReferenceArr[i];
                if ((typeReference2.f18149lILiL & 1048576) != 0) {
                    typeReference2.m14639iIL(16, i, arrayList);
                }
            }
        }
        iILLl[] iilllArr = il11l.f31978iii;
        if (iilllArr != null) {
            int length = iilllArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                iILLl iilll = iilllArr[i2];
                if ((iilll.f18149lILiL & 1048576) != 0) {
                    iilll.LIlLi(0, i2, arrayList);
                }
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return 0;
        }
        p178lLIL.IL1Iii[] iL1IiiArr = new p178lLIL.IL1Iii[size];
        arrayList.toArray(iL1IiiArr);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            p178lLIL.IL1Iii iL1Iii = iL1IiiArr[i5];
            if ((iL1Iii.f17534lLi1LL & 2) != 0) {
                i4++;
                arrayList.add(iL1Iii);
            } else {
                i3++;
                arrayList.add(iL1Iii);
            }
        }
        return ILI1Ll(iL1IiiArr, i3, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final int m1547i11i(int i, boolean z, boolean z2) {
        int i2;
        LL ll2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = i;
        int i8 = this.f22090liliiL1;
        int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17539IL);
        int i9 = ((!z ? 1 : 0) * 10) + 8;
        byte b = 0;
        int i10 = 0;
        while (true) {
            IiL iiL = this.f22081ILiL;
            if (i10 >= iiL.f31767IL1Iii) {
                break;
            }
            i9 += iiL.f31773LlLI1[i10].f364IlL * 10;
            i10++;
            i7 = i;
        }
        if (i8 + i9 >= this.f22080I1LI11.length) {
            IL1(i9);
        }
        byte[] bArr = this.f22080I1LI11;
        bArr[i8] = (byte) (iM13896L11I >> 8);
        int i11 = i8 + 2;
        bArr[i8 + 1] = (byte) iM13896L11I;
        int i12 = i8 + 8;
        IIiI[] iIiIArr = null;
        byte b2 = 1;
        if (z || z2) {
            i2 = 0;
            ll2 = null;
        } else {
            bArr[i12] = 0;
            bArr[i8 + 9] = 0;
            bArr[i8 + 10] = (byte) (i7 >> 8);
            bArr[i8 + 11] = (byte) i7;
            int iM13896L11I2 = this.f992lILiL.m13896L11I(L11I.f31884llIl);
            byte[] bArr2 = this.f22080I1LI11;
            bArr2[i8 + 12] = (byte) (iM13896L11I2 >> 8);
            int i13 = i8 + 14;
            bArr2[i8 + 13] = (byte) iM13896L11I2;
            IiL iiL2 = this.f22081ILiL;
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil = iiL2.f31774iIi1;
            LL ll3 = (LL) (iLil != null ? iLil.f32231l11IL : iiL2.f31775iIlLiL.f32265LIL).f21552lili;
            int iM13896L11I3 = this.f992lILiL.m13896L11I(ll3.Li());
            byte[] bArr3 = this.f22080I1LI11;
            bArr3[i13] = (byte) (iM13896L11I3 >> 8);
            bArr3[i8 + 15] = (byte) iM13896L11I3;
            bArr3[i8 + 16] = 0;
            i12 = i8 + 18;
            bArr3[i8 + 17] = 0;
            ll2 = ll3;
            i2 = 1;
        }
        int i14 = this.f22081ILiL.f31767IL1Iii;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i16 < i14) {
            byte b3 = b;
            IIiI iIiI = this.f22081ILiL.f31773LlLI1[i16];
            int i18 = iIiI.f364IlL;
            if (i18 != 0 && iIiI.f365ilILI != null) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iIiI.f473ILlLl;
                byte b4 = (lil.iIlL1() || lil.mo14863IL1iLI()) ? b2 : b3;
                if (b4 != 0) {
                    if (iIiIArr == null) {
                        iIiIArr = new IIiI[i14];
                    }
                    iIiIArr[i15] = iIiI;
                    i3 = i15 + 1;
                } else {
                    i3 = i15;
                }
                IIiI[] iIiIArr2 = iIiIArr;
                int i19 = b3;
                while (i19 < i18) {
                    int[] iArr = iIiI.f21559iii;
                    int i20 = i19 << 1;
                    byte b5 = b2;
                    int i21 = iArr[i20];
                    int i22 = iArr[i20 + 1];
                    if (i21 != i22) {
                        if (i22 == -1) {
                            i4 = i8;
                            i5 = i12;
                            i6 = i2;
                            iIiI.f21558iLl.mo559IlL1ll1().iIlLiL(I11L.IL1Iii(I11L.f2013iILLL1, new String(iIiI.f474II)), (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) iIiI.f21558iLl.m924llI11I().f370lL);
                        } else {
                            i4 = i8;
                            i5 = i12;
                            i6 = i2;
                        }
                        if (b4 != 0) {
                            i17++;
                        }
                        i2 = i6 + 1;
                        byte[] bArr4 = this.f22080I1LI11;
                        bArr4[i5] = (byte) (i21 >> 8);
                        bArr4[i5 + 1] = (byte) i21;
                        int i23 = i22 - i21;
                        bArr4[i5 + 2] = (byte) (i23 >> 8);
                        bArr4[i5 + 3] = (byte) i23;
                        int iM13896L11I4 = this.f992lILiL.m13896L11I(iIiI.f474II);
                        byte[] bArr5 = this.f22080I1LI11;
                        bArr5[i5 + 4] = (byte) (iM13896L11I4 >> 8);
                        bArr5[i5 + 5] = (byte) iM13896L11I4;
                        int iM13896L11I5 = this.f992lILiL.m13896L11I(lil.Li());
                        byte[] bArr6 = this.f22080I1LI11;
                        bArr6[i5 + 6] = (byte) (iM13896L11I5 >> 8);
                        bArr6[i5 + 7] = (byte) iM13896L11I5;
                        int i24 = iIiI.f21560lili;
                        bArr6[i5 + 8] = (byte) (i24 >> 8);
                        bArr6[i5 + 9] = (byte) i24;
                        i12 = i5 + 10;
                    } else {
                        i4 = i8;
                    }
                    i19++;
                    i7 = i;
                    i8 = i4;
                    b2 = b5;
                }
                iIiIArr = iIiIArr2;
                i15 = i3;
            }
            i16++;
            b = b3;
        }
        int i25 = (i2 * 10) + 2;
        byte[] bArr7 = this.f22080I1LI11;
        byte b6 = b;
        bArr7[i11] = (byte) (i25 >> 24);
        bArr7[i8 + 3] = (byte) (i25 >> 16);
        bArr7[i8 + 4] = (byte) (i25 >> 8);
        bArr7[i8 + 5] = (byte) i25;
        bArr7[i8 + 6] = (byte) (i2 >> 8);
        bArr7[i8 + 7] = (byte) i2;
        byte b7 = (z || ll2 == null || ll2.f409LLil1iI == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i) ? b6 : b2;
        if (i15 != 0 || b7 != 0) {
            int i26 = i17 + b7;
            int i27 = i26 * 10;
            int i28 = i27 + 8;
            if (i12 + i28 >= bArr7.length) {
                IL1(i28);
            }
            int iM13896L11I6 = this.f992lILiL.m13896L11I(p178lLIL.ILil.f31750ILL);
            byte[] bArr8 = this.f22080I1LI11;
            bArr8[i12] = (byte) (iM13896L11I6 >> 8);
            bArr8[i12 + 1] = (byte) iM13896L11I6;
            int i29 = i27 + 2;
            bArr8[i12 + 2] = (byte) (i29 >> 24);
            bArr8[i12 + 3] = (byte) (i29 >> 16);
            bArr8[i12 + 4] = (byte) (i29 >> 8);
            bArr8[i12 + 5] = (byte) i29;
            bArr8[i12 + 6] = (byte) (i26 >> 8);
            int i30 = i12 + 8;
            bArr8[i12 + 7] = (byte) i26;
            if (b7 != 0) {
                bArr8[i30] = b6;
                bArr8[i12 + 9] = b6;
                bArr8[i12 + 10] = (byte) (i7 >> 8);
                bArr8[i12 + 11] = (byte) i7;
                int iM13896L11I7 = this.f992lILiL.m13896L11I(L11I.f31884llIl);
                byte[] bArr9 = this.f22080I1LI11;
                bArr9[i12 + 12] = (byte) (iM13896L11I7 >> 8);
                bArr9[i12 + 13] = (byte) iM13896L11I7;
                int iM13896L11I8 = this.f992lILiL.m13896L11I(ll2.mo578ili11());
                byte[] bArr10 = this.f22080I1LI11;
                bArr10[i12 + 14] = (byte) (iM13896L11I8 >> 8);
                bArr10[i12 + 15] = (byte) iM13896L11I8;
                bArr10[i12 + 16] = b6;
                i30 = i12 + 18;
                bArr10[i12 + 17] = b6;
            }
            i12 = i30;
            for (int i31 = b6; i31 < i15; i31++) {
                IIiI iIiI2 = iIiIArr[i31];
                for (int i32 = b6; i32 < iIiI2.f364IlL; i32++) {
                    int[] iArr2 = iIiI2.f21559iii;
                    int i33 = i32 << 1;
                    int i34 = iArr2[i33];
                    int i35 = iArr2[i33 + b2];
                    if (i34 != i35) {
                        byte[] bArr11 = this.f22080I1LI11;
                        bArr11[i12] = (byte) (i34 >> 8);
                        bArr11[i12 + 1] = (byte) i34;
                        int i36 = i35 - i34;
                        bArr11[i12 + 2] = (byte) (i36 >> 8);
                        bArr11[i12 + 3] = (byte) i36;
                        int iM13896L11I9 = this.f992lILiL.m13896L11I(iIiI2.f474II);
                        byte[] bArr12 = this.f22080I1LI11;
                        bArr12[i12 + 4] = (byte) (iM13896L11I9 >> 8);
                        bArr12[i12 + 5] = (byte) iM13896L11I9;
                        int iM13896L11I10 = this.f992lILiL.m13896L11I(iIiI2.f473ILlLl.mo578ili11());
                        byte[] bArr13 = this.f22080I1LI11;
                        bArr13[i12 + 6] = (byte) (iM13896L11I10 >> 8);
                        bArr13[i12 + 7] = (byte) iM13896L11I10;
                        int i37 = iIiI2.f21560lili;
                        int i38 = i12 + 9;
                        bArr13[i12 + 8] = (byte) (i37 >> 8);
                        i12 += 10;
                        bArr13[i38] = (byte) i37;
                    }
                }
            }
            b2 = 2;
        }
        this.f22090liliiL1 = i12;
        return b2;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m1548i11LL(llliI[] llliiArr, IL il2) {
        if (llliiArr != null) {
            IL11L il11l = this.f991Lii.f419lilli.f18404lLi1LL;
            int iI1I = il11l.I1I();
            int iM145241 = il11l.m145241();
            for (llliI lllii : llliiArr) {
                I1L11L i1l11l = lllii.f32231l11IL;
                String str = new String(i1l11l.iIi1());
                p046LIIi.IL1Iii[] iL1IiiArr = il2.f22096IL1Iii;
                int i = il2.f22095I1I;
                for (int i2 = 0; i2 < i; i2++) {
                    p046LIIi.IL1Iii iL1Iii = iL1IiiArr[i2];
                    if (iL1Iii != null && iL1Iii.ILil() == 67109264 && iL1Iii.getMessage().indexOf(str) != -1 && iL1Iii.mo1982iILLL1() >= iI1I && iL1Iii.mo1980IL() <= iM145241) {
                        m1502IiL(lllii, i1l11l, iL1Iii, il2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m1550iILLl(LIiiILi lIiiILi, int i, int[] iArr) {
        m1500IIi(false, lIiiILi, i, iArr, ((LL) lIiiILi.f21552lili).f419lilli);
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public final int m1552ili(char[] cArr) {
        int iLL1IL = p046LIIi.ILil.LL1IL('(', cArr) + 1;
        int i = 0;
        if (cArr[iLL1IL] == ')') {
            return 0;
        }
        while (true) {
            char c = cArr[iLL1IL];
            if (c == ')') {
                return i;
            }
            if (c != 'F') {
                if (c == 'L') {
                    iLL1IL = p046LIIi.ILil.m1949L111(';', cArr, iLL1IL + 1);
                } else if (c != 'S' && c != 'I' && c != 'J' && c != 'Z') {
                    if (c != '[') {
                        switch (c) {
                            case 'B':
                            case 'C':
                            case 'D':
                                break;
                            default:
                                throw new IllegalArgumentException("Invalid starting type character : " + c);
                        }
                    } else {
                        iLL1IL = LIiiILi(cArr, iLL1IL + 1);
                    }
                }
            }
            i++;
            iLL1IL++;
        }
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public int m1554li1Ii1i(org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1 llLI1) {
        if (this.f22083LIL == null) {
            this.f22083LIL = new ArrayList();
        }
        if (llLI1 instanceof LL1IL) {
            for (int i = 0; i < this.f22083LIL.size(); i++) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1 llLI12 = (org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1) this.f22083LIL.get(i);
                if (llLI12.f32265LIL == llLI1.f32265LIL && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(llLI12.mo14552lIIiIlL(), llLI1.mo14552lIIiIlL())) {
                    llLI1.f32266Ll11LL11 = i;
                    return i;
                }
            }
        }
        this.f22083LIL.add(llLI1);
        int size = this.f22083LIL.size() - 1;
        llLI1.f32266Ll11LL11 = size;
        return size;
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public final void m1555llI11I(ILil iLil, int i) {
        byte[] bArr = this.f22086ii1IlLLL;
        int i2 = this.f983I1l;
        int i3 = i2 + 1;
        this.f983I1l = i3;
        bArr[i2] = -54;
        int i4 = i2 + 2;
        this.f983I1l = i4;
        bArr[i3] = -2;
        int i5 = i2 + 3;
        this.f983I1l = i5;
        bArr[i4] = -70;
        int i6 = i2 + 4;
        this.f983I1l = i6;
        bArr[i5] = -66;
        long j = this.f22089l1LIiIl;
        int i7 = i2 + 5;
        this.f983I1l = i7;
        bArr[i6] = (byte) (j >> 8);
        int i8 = i2 + 6;
        this.f983I1l = i8;
        bArr[i7] = (byte) j;
        int i9 = i2 + 7;
        this.f983I1l = i9;
        bArr[i8] = (byte) (j >> 24);
        int i10 = i2 + 8;
        this.f983I1l = i10;
        bArr[i9] = (byte) (j >> 16);
        this.f990Li = i10;
        this.f983I1l = i2 + 10;
        this.f992lILiL.IL1Iii(this);
        this.f22085LlIILI = iLil;
        byte[] bArr2 = this.f22080I1LI11;
        int i11 = this.f22090liliiL1;
        int i12 = i11 + 1;
        this.f22090liliiL1 = i12;
        bArr2[i11] = (byte) (i >> 8);
        this.f22090liliiL1 = i11 + 2;
        bArr2[i12] = (byte) i;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m1557(int i, int i2, ILLIi iLLIi) {
        IiL iiL = this.f22081ILiL;
        this.f22080I1LI11 = iiL.f31769ILil;
        int i3 = iiL.f17559IL;
        int i4 = iiL.f31764I11L;
        if (i4 > 65535) {
            iiL.f31774iIi1.f32225I1LI11.mo559IlL1ll1().m16015iILilI(this.f22081ILiL.f31774iIi1.f32225I1LI11.lILIlI());
        }
        if (i3 + 20 >= this.f22080I1LI11.length) {
            IL1(20);
        }
        IiL iiL2 = this.f22081ILiL;
        int i5 = iiL2.f175751;
        byte[] bArr = this.f22080I1LI11;
        int i6 = i + 6;
        bArr[i6] = (byte) (i5 >> 8);
        bArr[i + 7] = (byte) i5;
        int i7 = iiL2.f17568lIlii;
        bArr[i + 8] = (byte) (i7 >> 8);
        bArr[i + 9] = (byte) i7;
        bArr[i + 10] = (byte) (i4 >> 24);
        bArr[i + 11] = (byte) (i4 >> 16);
        bArr[i + 12] = (byte) (i4 >> 8);
        bArr[i + 13] = (byte) i4;
        bArr[i3] = 0;
        int i8 = i3 + 2;
        bArr[i3 + 1] = 0;
        int i9 = i3 + 4;
        if (i3 + 6 >= bArr.length) {
            IL1(2);
        }
        this.f22090liliiL1 = i9;
        int iI1 = (this.f22088l11IL & 2) != 0 ? I1(i2) : 0;
        int i10 = this.f22090liliiL1;
        if ((this.f22088l11IL & 4) != 0) {
            int iM13896L11I = this.f992lILiL.m13896L11I(p178lLIL.ILil.f17539IL);
            if (i10 + 8 >= this.f22080I1LI11.length) {
                IL1(8);
            }
            byte[] bArr2 = this.f22080I1LI11;
            bArr2[i10] = (byte) (iM13896L11I >> 8);
            bArr2[i10 + 1] = (byte) iM13896L11I;
            bArr2[i10 + 2] = 0;
            bArr2[i10 + 3] = 0;
            bArr2[i10 + 4] = 0;
            bArr2[i10 + 5] = 2;
            int i11 = i10 + 7;
            bArr2[i10 + 6] = 0;
            i10 += 8;
            bArr2[i11] = 0;
            iI1++;
        }
        int iM1523iil1 = iI1;
        this.f22090liliiL1 = i10;
        if ((this.f22088l11IL & 8) != 0) {
            iM1523iil1 += LIlLi(null, i4, i, i7, true, iLLIi);
        }
        if ((this.f22088l11IL & 16) != 0) {
            iM1523iil1 += LII(null, i4, i, i7, true, iLLIi);
        }
        if ((this.f22088l11IL & 32) != 0) {
            iM1523iil1 += m1523iil1();
        }
        if (i9 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        byte[] bArr3 = this.f22080I1LI11;
        bArr3[i8] = (byte) (iM1523iil1 >> 8);
        bArr3[i3 + 3] = (byte) iM1523iil1;
        int i12 = this.f22090liliiL1 - i6;
        bArr3[i + 2] = (byte) (i12 >> 24);
        bArr3[i + 3] = (byte) (i12 >> 16);
        bArr3[i + 4] = (byte) (i12 >> 8);
        bArr3[i + 5] = (byte) i12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r20v0, types: [L1IIlli.ILil] */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r8v13, types: [int] */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v15, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16, types: [int] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m1558LLlI1(int i, ILLIi iLLIi) {
        int i2;
        byte b;
        IiL iiL = this.f22081ILiL;
        this.f22080I1LI11 = iiL.f31769ILil;
        int i3 = iiL.f17559IL;
        int i4 = iiL.f31764I11L;
        if (i4 > 65535) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil = iiL.f31774iIi1;
            if (iLil != null) {
                iLil.f32225I1LI11.mo559IlL1ll1().I1(this.f22081ILiL.f31774iIi1);
            } else {
                iiL.f31775iIlLiL.f32333iLl.mo559IlL1ll1().m16201i11i(this.f22081ILiL.f31775iIlLiL);
            }
        }
        if (i3 + 20 >= this.f22080I1LI11.length) {
            IL1(20);
        }
        IiL iiL2 = this.f22081ILiL;
        int i5 = iiL2.f175751;
        byte[] bArr = this.f22080I1LI11;
        int i6 = i + 6;
        bArr[i6] = (byte) (i5 >> 8);
        bArr[i + 7] = (byte) i5;
        int i7 = iiL2.f17568lIlii;
        bArr[i + 8] = (byte) (i7 >> 8);
        bArr[i + 9] = (byte) i7;
        bArr[i + 10] = (byte) (i4 >> 24);
        bArr[i + 11] = (byte) (i4 >> 16);
        bArr[i + 12] = (byte) (i4 >> 8);
        bArr[i + 13] = (byte) i4;
        boolean z = false;
        boolean z2 = (this.f22088l11IL & 8) != 0;
        p178lLIL.ILL[] illArr = iiL2.f17565iILLL1;
        int i8 = iiL2.f17560IiL;
        int i9 = 0;
        int iIL1Iii = 0;
        while (true) {
            i2 = 2;
            if (i9 >= i8) {
                break;
            }
            boolean z3 = z ? 1 : 0;
            iIL1Iii += this.f22081ILiL.f17565iILLL1[i9].IL1Iii() / 2;
            i9++;
            z = z3 ? 1 : 0;
        }
        int i10 = (iIL1Iii * 8) + 2;
        if (i10 + i3 >= this.f22080I1LI11.length) {
            IL1(i10);
        }
        byte[] bArr2 = this.f22080I1LI11;
        bArr2[i3] = (byte) (iIL1Iii >> 8);
        bArr2[i3 + 1] = (byte) iIL1Iii;
        int i11 = this.f22081ILiL.f17560IiL;
        int i12 = i3 + 2;
        int i13 = z ? 1 : 0;
        ?? r6 = z;
        while (i13 < i11) {
            p178lLIL.ILL ill = illArr[i13 == true ? 1 : 0];
            if (ill != null) {
                int iIL1Iii2 = ill.IL1Iii();
                if ((iIL1Iii2 & 1) != 0) {
                    IiL iiL3 = this.f22081ILiL;
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil2 = iiL3.f31774iIi1;
                    if (iLil2 != null) {
                        b = r6;
                        iLil2.f32225I1LI11.mo559IlL1ll1().iIlLiL(I11L.IL1Iii(I11L.f2010IiL, new String(this.f22081ILiL.f31774iIi1.f32233liliiL1)), this.f22081ILiL.f31774iIi1);
                    } else {
                        b = r6;
                        iiL3.f31775iIlLiL.f32333iLl.mo559IlL1ll1().iIlLiL(I11L.IL1Iii(I11L.f2010IiL, new String(this.f22081ILiL.f31775iIlLiL.f32265LIL.f360ILlLl)), this.f22081ILiL.f31775iIlLiL);
                    }
                } else {
                    b = r6;
                }
                int i14 = b;
                while (i14 < iIL1Iii2) {
                    int[] iArr = ill.f31744I1I;
                    int i15 = i14 + 1;
                    int i16 = iArr[i14];
                    int i17 = i2;
                    byte[] bArr3 = this.f22080I1LI11;
                    boolean z4 = i13 == true ? 1 : 0;
                    bArr3[i12] = (byte) (i16 >> 8);
                    bArr3[i12 + 1] = (byte) i16;
                    i14 += 2;
                    int i18 = iArr[i15];
                    bArr3[i12 + 2] = (byte) (i18 >> 8);
                    int i19 = i12 + 4;
                    bArr3[i12 + 3] = (byte) i18;
                    int i20 = ill.f31760ILil;
                    if (z2) {
                        ((iIi1) this.f22081ILiL).lI1(i20);
                    }
                    byte[] bArr4 = this.f22080I1LI11;
                    bArr4[i19] = (byte) (i20 >> 8);
                    int i21 = i12 + 6;
                    bArr4[i12 + 5] = (byte) i20;
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = ill.f31745Ilil;
                    if (lil == null) {
                        int i22 = i12 + 7;
                        bArr4[i21] = b;
                        i12 += 8;
                        bArr4[i22] = b;
                    } else {
                        int iLlliI = lil == org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII ? this.f992lILiL.llliI(L11I.f17680iIIi1) : this.f992lILiL.I11L(lil);
                        byte[] bArr5 = this.f22080I1LI11;
                        int i23 = i12 + 7;
                        bArr5[i21] = (byte) (iLlliI >> 8);
                        i12 += 8;
                        bArr5[i23] = (byte) iLlliI;
                    }
                    i2 = i17;
                    i13 = z4 ? 1 : 0;
                }
            } else {
                b = r6;
            }
            int i24 = i2;
            i13 = (i13 == true ? 1 : 0) + 1;
            r6 = b;
            i2 = i24;
        }
        int i25 = i12 + 2;
        if (i12 + 4 >= this.f22080I1LI11.length) {
            IL1(i2);
        }
        this.f22090liliiL1 = i25;
        ?? M1520iILilI = (this.f22088l11IL & i2) != 0 ? m1520iILilI() : r6;
        ?? M1547i11i = M1520iILilI;
        if ((this.f22088l11IL & 4) != 0) {
            IiL iiL4 = this.f22081ILiL;
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil3 = iiL4.f31774iIi1;
            M1547i11i = M1520iILilI + m1547i11i(i4, iLil3 != null ? iLil3.mo14538i1I1I1l() : iiL4.f31775iIlLiL.f32265LIL.m516i11LL(), r6);
        }
        ?? r8 = M1547i11i;
        ?? LIlLi2 = r8;
        if (z2) {
            IiL iiL5 = this.f22081ILiL;
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil4 = iiL5.f31774iIi1;
            LIlLi2 = r8 + LIlLi(iLil4 != null ? iLil4.f32231l11IL : iiL5.f31775iIlLiL.f32265LIL, i4, i, i7, false, iLLIi);
        }
        ?? LII2 = LIlLi2;
        if ((this.f22088l11IL & 16) != 0) {
            IiL iiL6 = this.f22081ILiL;
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil5 = iiL6.f31774iIi1;
            LII2 = LIlLi2 + LII(iLil5 != null ? iLil5.f32231l11IL : iiL6.f31775iIlLiL.f32265LIL, i4, i, i7, false, iLLIi);
        }
        ?? M1523iil1 = LII2;
        if ((this.f22088l11IL & 32) != 0) {
            M1523iil1 = LII2 + m1523iil1();
        }
        byte[] bArr6 = this.f22080I1LI11;
        bArr6[i12] = (byte) (M1523iil1 >> 8);
        bArr6[i12 + 1] = (byte) M1523iil1;
        int i26 = this.f22090liliiL1 - i6;
        bArr6[i + 2] = (byte) (i26 >> 24);
        bArr6[i + 3] = (byte) (i26 >> 16);
        bArr6[i + 4] = (byte) (i26 >> 8);
        bArr6[i + 5] = (byte) i26;
    }

    public void I11L(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int iM1531lIIiIlL = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.Li(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        if ((this.f22088l11IL & 64) != 0) {
            iM1531lIIiIlL += m1531lIIiIlL(lIiiILi);
        }
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (iM1531lIIiIlL >> 8);
        bArr[i + 1] = (byte) iM1531lIIiIlL;
    }

    public void I11li1(LIiiILi lIiiILi, LIiiILi[] lIiiILiArr) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.Lli(lIiiILi, lIiiILiArr);
        if (this.f22081ILiL.f31764I11L > 65535) {
            this.f991Lii.f419lilli.mo559IlL1ll1().m16030iiIIi11(lIiiILi, this.f991Lii.lili(), this.f991Lii.m656i1iIiI());
        }
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    public void ILil(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil, I1L11L i1l11l) {
        l1Lll(i1l11l);
        m1505LIll(i1l11l, this.f22090liliiL1, L1iI1(i1l11l));
    }

    public final int Ilil(LlLLL llLLL, int i) {
        int iILI1Ll;
        C3733ILl c3733ILlM708I1L11L;
        iILLL1 iilll1I11L = llLLL.I11L();
        if (iilll1I11L != iILLL1.f32995IL1Iii) {
            iILI1Ll = m1539li11(iilll1I11L, llLLL, i);
        } else {
            iILI1Ll = 0;
        }
        if (this.f22089l1LIiIl < 3211264 && llLLL.m713LlIl()) {
            iILI1Ll += lI1I1();
        }
        if (llLLL.m719iILLl()) {
            iILI1Ll += iIilII1();
        }
        char[] cArrM717l1IIi1 = llLLL.m717l1IIi1();
        if (cArrM717l1IIi1 != null) {
            iILI1Ll += m1536l(cArrM717l1IIi1);
        }
        if (this.f22089l1LIiIl >= 3145728 && (c3733ILlM708I1L11L = llLLL.m708I1L11L()) != null) {
            Annotation[] annotationArr = c3733ILlM708I1L11L.f31994LIL;
            if (annotationArr != null) {
                iILI1Ll += m15401(annotationArr, 137438953472L);
            }
            if ((this.f22088l11IL & 32) != 0) {
                ArrayList arrayList = new ArrayList();
                if (annotationArr != null && (c3733ILlM708I1L11L.f18149lILiL & 1048576) != 0) {
                    c3733ILlM708I1L11L.LIlLi(19, arrayList);
                }
                TypeReference typeReference = c3733ILlM708I1L11L.f17850Ill;
                if (typeReference != null && (typeReference.f18149lILiL & 1048576) != 0) {
                    typeReference.m14637IiILI(19, arrayList);
                }
                int size = arrayList.size();
                if (size != 0) {
                    p178lLIL.IL1Iii[] iL1IiiArr = new p178lLIL.IL1Iii[size];
                    arrayList.toArray(iL1IiiArr);
                    int i2 = 0;
                    int i3 = 0;
                    for (int i4 = 0; i4 < size; i4++) {
                        p178lLIL.IL1Iii iL1Iii = iL1IiiArr[i4];
                        if ((iL1Iii.f17534lLi1LL & 2) != 0) {
                            i3++;
                            arrayList.add(iL1Iii);
                        } else {
                            i2++;
                            arrayList.add(iL1Iii);
                        }
                    }
                    iILI1Ll += ILI1Ll(iL1IiiArr, i2, i3);
                }
            }
        }
        if ((llLLL.f475i1iIiI & 128) != 0) {
            this.f988lIliI = llLLL.f473ILlLl.mo575L1l(this.f988lIliI);
        }
        return iILI1Ll;
    }

    public final int LL() {
        return m1518iI1LI() + m1527i1I1I1l();
    }

    public void LL1IL(LIiiILi lIiiILi) {
        C1118 c1118;
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13801iLl(lIiiILi);
        if (this.f22081ILiL.f31764I11L > 65535 && (c1118 = lIiiILi.f390IIiI) != null) {
            c1118.f32361LIL.mo559IlL1ll1().L1iI1(c1118);
        }
        m1500IIi(true, lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL(), ((LL) lIiiILi.f21552lili).f419lilli);
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    public final void Lil(Set set, int i) {
        set.add(Integer.valueOf(i));
    }

    public final void LlLI1(Set set, int i, Map map, lIlii lilii, AbstractC1188ili abstractC1188ili) {
        set.add(Integer.valueOf(i));
        IL1Iii(map, lilii, abstractC1188ili);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m1515LlLLL(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13792i1lL1l(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    public void iIi1(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13744LLil(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    public void iIlLiL(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13836IlL1ll1(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final lIlii m1526ill(int i, lIlii lilii, boolean z, I1L11L i1l11l) {
        boolean zM516i11LL;
        lIlii liliiILil = lilii.ILil();
        liliiILil.f31901IL1Iii = i;
        if (z) {
            zM516i11LL = true;
        } else {
            zM516i11LL = i1l11l.m516i11LL();
        }
        m1493I11IIi(zM516i11LL, i, liliiILil);
        return liliiILil;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m1533lIII(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13883Lii(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m1534lIlii(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13886l1L(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    public int lL(I1L11L i1l11l, p185lil.IL il2) {
        int iL1iI1 = L1iI1(i1l11l);
        int i = this.f22090liliiL1;
        if ((il2.f32230ii1IlLLL & 131072) != 0) {
            return iL1iI1 + m1516iI1iI(il2, i);
        }
        return iL1iI1;
    }

    public void llliI(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13736LIIlL(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final List m1538lliiI1(Set set, Map map, int i) {
        set.remove(Integer.valueOf(i));
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            lIlii lilii = (lIlii) map.get((Integer) it.next());
            if (lilii != null) {
                arrayList.add(lilii);
            }
        }
        Collections.sort(arrayList, new I1I());
        return arrayList;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m1551il(p046LIIi.IL1Iii[] iL1IiiArr) {
        String string;
        int iMo1981IiL;
        ill1LI1l();
        int i = this.f22090liliiL1;
        int i2 = i - 2;
        this.f22090liliiL1 = i;
        m1497ILLIi();
        this.f22081ILiL.m13706I1IL(this);
        if (iL1IiiArr != null) {
            int length = iL1IiiArr.length;
            StringBuffer stringBuffer = new StringBuffer(25);
            int i3 = 0;
            iMo1981IiL = 0;
            for (int i4 = 0; i4 < length; i4++) {
                p046LIIi.IL1Iii iL1Iii = iL1IiiArr[i4];
                if (iL1Iii != null && iL1Iii.Ilil()) {
                    stringBuffer.append("\t" + iL1Iii.getMessage() + IOUtils.LINE_SEPARATOR_UNIX);
                    i3++;
                    if (iMo1981IiL == 0) {
                        iMo1981IiL = iL1Iii.mo1981IiL();
                    }
                    iL1IiiArr[i4] = null;
                }
            }
            if (i3 > 1) {
                stringBuffer.insert(0, I11L.f23127I1I);
            } else {
                stringBuffer.insert(0, I11L.f23130ILil);
            }
            string = stringBuffer.toString();
        } else {
            string = "";
            iMo1981IiL = 0;
        }
        this.f22081ILiL.Li1l(string);
        m1557(i, iMo1981IiL, null);
        if (this.f22090liliiL1 + 2 >= this.f22080I1LI11.length) {
            IL1(2);
        }
        byte[] bArr = this.f22080I1LI11;
        bArr[i2] = (byte) 0;
        bArr[i - 1] = (byte) 1;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m1553lL(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13834IiIi(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m1556l(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13719IliLL1i(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m15601(LIiiILi lIiiILi) {
        l1Lll(lIiiILi);
        int i = this.f22090liliiL1;
        int iL1iI1 = L1iI1(lIiiILi);
        int i2 = this.f22090liliiL1;
        int i3 = iL1iI1 + 1;
        m1497ILLIi();
        this.f22081ILiL.LiiLI(this);
        this.f22081ILiL.m13838L(lIiiILi);
        m1550iILLl(lIiiILi, i2, ((LL) lIiiILi.f21552lili).f419lilli.Li().f18235Ill.m1563IiL());
        byte[] bArr = this.f22080I1LI11;
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
    }

    public ILil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill, IL il2) {
        this.f22083LIL = null;
        this.f989I1IlL = false;
        this.f988lIliI = null;
        this.f992lILiL = new L11I(this);
        this.f22089l1LIiIl = il2.f32964ILL;
        this.f22088l11IL = 1;
        this.f22084Ll11LL11 = false;
        this.f22081ILiL = new iIi1(this);
        L1li1(0);
    }
}
