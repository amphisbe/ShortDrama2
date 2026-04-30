package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: renamed from: l丨丨il.I11II丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I11IIi {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static /* synthetic */ int[] f31956Ilil;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Lil f31957I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final TypeConstants.DangerousMethod f31958IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Lil f31959ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Lil f17810IL;

    public static I11IIi I1I(Lil lil, AbstractC1188ili abstractC1188ili, char[] cArr, Lil lil2, Lil[] lilArr, Lil lil3) {
        TypeConstants.DangerousMethod dangerousMethodDetectSelector;
        if (lilArr.length != 2) {
            return null;
        }
        int i = lilArr[0].m14868l1L().f18423lilIL;
        int i2 = lilArr[1].m14868l1L().f18423lilIL;
        if (i == 1 && i2 == 1 && (dangerousMethodDetectSelector = TypeConstants.DangerousMethod.detectSelector(cArr)) != null && lil3.f18423lilIL == 74 && dangerousMethodDetectSelector == TypeConstants.DangerousMethod.Equals) {
            return new I11IIi(dangerousMethodDetectSelector, lil, lil2, lil2);
        }
        return null;
    }

    public static I11IIi ILil(Lil lil, AbstractC1188ili abstractC1188ili, char[] cArr, Lil lil2, Lil[] lilArr) {
        TypeConstants.DangerousMethod dangerousMethodDetectSelector;
        int i;
        int i2;
        AbstractC3741ILl abstractC3741ILlM14860li11;
        AbstractC3741ILl abstractC3741ILlM14860li112;
        AbstractC3741ILl abstractC3741ILlM14860li113;
        if (lilArr.length != 1) {
            return null;
        }
        int i3 = lilArr[0].m14868l1L().f18423lilIL;
        if ((i3 != 1 && i3 != 59) || (dangerousMethodDetectSelector = TypeConstants.DangerousMethod.detectSelector(cArr)) == null) {
            return null;
        }
        if (lil2.L1iI1(256) && i3 == 1) {
            int i4 = IL1Iii()[dangerousMethodDetectSelector.ordinal()];
            if (i4 == 2 || i4 == 6 || i4 == 7) {
                AbstractC3741ILl abstractC3741ILlM14860li114 = lil2.m14860li11(91, false);
                if (abstractC3741ILlM14860li114 != null && abstractC3741ILlM14860li114.iIlL1()) {
                    return new I11IIi(dangerousMethodDetectSelector, lil, ((lIiI) abstractC3741ILlM14860li114).mo14858ii1()[0], abstractC3741ILlM14860li114);
                }
            } else if (i4 == 8 && (abstractC3741ILlM14860li113 = lil2.m14860li11(91, false)) != null && abstractC3741ILlM14860li113.iIlL1()) {
                return new I11IIi(dangerousMethodDetectSelector, lil, ((lIiI) abstractC3741ILlM14860li113).mo14858ii1()[1], abstractC3741ILlM14860li113);
            }
        }
        if (lil2.L1iI1(512)) {
            if (i3 == 1) {
                int i5 = IL1Iii()[dangerousMethodDetectSelector.ordinal()];
                if ((i5 == 1 || i5 == 2) && (abstractC3741ILlM14860li112 = lil2.m14860li11(59, false)) != null && abstractC3741ILlM14860li112.iIlL1()) {
                    return new I11IIi(dangerousMethodDetectSelector, lil, ((lIiI) abstractC3741ILlM14860li112).mo14858ii1()[0], abstractC3741ILlM14860li112);
                }
            } else if (i3 == 59 && ((i = IL1Iii()[dangerousMethodDetectSelector.ordinal()]) == 3 || i == 4 || i == 5)) {
                AbstractC3741ILl abstractC3741ILlM14860li115 = lil2.m14860li11(59, false);
                AbstractC3741ILl abstractC3741ILlM14860li116 = lil.m14860li11(59, false);
                if (abstractC3741ILlM14860li115 != null && abstractC3741ILlM14860li116 != null && abstractC3741ILlM14860li116.m14864ILI() && abstractC3741ILlM14860li115.m14864ILI()) {
                    return new I11IIi(dangerousMethodDetectSelector, ((lIiI) abstractC3741ILlM14860li116).mo14858ii1()[0], ((lIiI) abstractC3741ILlM14860li115).mo14858ii1()[0], abstractC3741ILlM14860li115);
                }
            }
            if (lil2.L1iI1(1024) && i3 == 1 && (((i2 = IL1Iii()[dangerousMethodDetectSelector.ordinal()]) == 9 || i2 == 10) && (abstractC3741ILlM14860li11 = lil2.m14860li11(92, false)) != null && abstractC3741ILlM14860li11.iIlL1())) {
                return new I11IIi(dangerousMethodDetectSelector, lil, ((lIiI) abstractC3741ILlM14860li11).mo14858ii1()[0], abstractC3741ILlM14860li11);
            }
        }
        if (i3 == 1 && dangerousMethodDetectSelector == TypeConstants.DangerousMethod.Equals) {
            return new I11IIi(dangerousMethodDetectSelector, lil, lil2, lil2);
        }
        return null;
    }

    public static /* synthetic */ int[] IL1Iii() {
        int[] iArr = f31956Ilil;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[TypeConstants.DangerousMethod.valuesCustom().length];
        try {
            iArr2[TypeConstants.DangerousMethod.Contains.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.ContainsAll.ordinal()] = 4;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.ContainsKey.ordinal()] = 7;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.ContainsValue.ordinal()] = 8;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.Equals.ordinal()] = 11;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.Get.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.IndexOf.ordinal()] = 9;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.LastIndexOf.ordinal()] = 10;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.Remove.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.RemoveAll.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[TypeConstants.DangerousMethod.RetainAll.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        f31956Ilil = iArr2;
        return iArr2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m14021IL(C1187il c1187il) {
        Lil lilMo569I1L11L = this.f31959ILil;
        if (lilMo569I1L11L.ill1LI1l()) {
            lilMo569I1L11L = c1187il.I1I(lilMo569I1L11L);
        }
        Lil lilMo569I1L11L2 = this.f31957I1I;
        if (lilMo569I1L11L2.ill1LI1l()) {
            lilMo569I1L11L2 = c1187il.I1I(lilMo569I1L11L2);
        }
        if (this.f31958IL1Iii != TypeConstants.DangerousMethod.Equals && c1187il.m872IiL().f19132i11LL) {
            return !lilMo569I1L11L.LL(lilMo569I1L11L2, c1187il);
        }
        if (lilMo569I1L11L.LI11() || !lilMo569I1L11L.mo14863IL1iLI() || lilMo569I1L11L2.LI11() || !lilMo569I1L11L2.mo14863IL1iLI()) {
            lilMo569I1L11L = lilMo569I1L11L.mo569I1L11L();
            lilMo569I1L11L2 = lilMo569I1L11L2.mo569I1L11L();
        }
        return (lilMo569I1L11L.LL(lilMo569I1L11L2, c1187il) || lilMo569I1L11L2.LL(lilMo569I1L11L, c1187il)) ? false : true;
    }

    public I11IIi(TypeConstants.DangerousMethod dangerousMethod, Lil lil, Lil lil2, Lil lil3) {
        this.f31958IL1Iii = dangerousMethod;
        this.f31959ILil = lil;
        this.f31957I1I = lil2;
        this.f17810IL = lil3;
    }
}
