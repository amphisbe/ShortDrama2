package p167liiLIL;

import LlIII.C1;
import LlIII.l;
import p172ll1lLI.Ll1;

/* JADX INFO: renamed from: li丨丨iLIL.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IiL {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public LlIII.IiL f31378Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f17237IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31376IL1Iii = 100;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public l f31377ILil = new l(7);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Ll1 f31375I1I = new Ll1(7);

    public LlIII.IiL I1I(char[][] cArr, char[] cArr2, int i, LlIII.IiL iiL) {
        Object obj;
        ILil iLil;
        char[][] cArr3 = cArr;
        char[] cArr4 = cArr2;
        l lVar = this.f31377ILil;
        Object[] objArr = lVar.f2071ill;
        Object[] objArr2 = lVar.f2072;
        Object obj2 = null;
        if (i == 8 && cArr4 != null) {
            int length = objArr2.length;
            LlIII.IiL iiL2 = iiL;
            for (int i2 = 0; i2 < length; i2++) {
                LlIII.IiL iiL3 = (LlIII.IiL) objArr2[i2];
                if (iiL3 != null) {
                    int length2 = cArr3.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length2) {
                            Ll1 ll1 = (Ll1) iiL3.I1I(cArr3[i3]);
                            if (ll1 == null || !ll1.ILil(cArr4)) {
                                i3++;
                            } else {
                                if (iiL2 == null) {
                                    iiL2 = new LlIII.IiL(13);
                                }
                                ILil iLil2 = (ILil) iiL2.I1I(cArr4);
                                if (iLil2 == null) {
                                    iLil2 = new ILil(cArr4, null);
                                    iiL2.m2485IL(cArr4, iLil2);
                                }
                                iLil2.IL1Iii((String) objArr[i2]);
                            }
                        }
                    }
                }
            }
            return iiL2;
        }
        int length3 = objArr2.length;
        LlIII.IiL iiL4 = iiL;
        int i4 = 0;
        while (i4 < length3) {
            LlIII.IiL iiL5 = (LlIII.IiL) objArr2[i4];
            if (iiL5 != null) {
                int length4 = cArr3.length;
                int i5 = 0;
                while (i5 < length4) {
                    Ll1 ll12 = (Ll1) iiL5.I1I(cArr3[i5]);
                    if (ll12 != null) {
                        char[][] cArr5 = ll12.f31631IL1Iii;
                        int length5 = cArr5.length;
                        int i6 = 0;
                        while (i6 < length5) {
                            char[] cArr6 = cArr5[i6];
                            if (cArr6 != null && IL.m13284iILLL1(cArr4, cArr6, i)) {
                                if (iiL4 == null) {
                                    iiL4 = new LlIII.IiL(13);
                                }
                                ILil iLil3 = (ILil) iiL4.I1I(cArr6);
                                if (iLil3 == null) {
                                    iLil = new ILil(cArr6, null);
                                    iiL4.m2485IL(cArr6, iLil);
                                } else {
                                    iLil = iLil3;
                                }
                                iLil.IL1Iii((String) objArr[i4]);
                            }
                            i6++;
                            cArr4 = cArr2;
                        }
                        obj = null;
                    } else {
                        obj = obj2;
                    }
                    i5++;
                    cArr3 = cArr;
                    obj2 = obj;
                    cArr4 = cArr2;
                }
            }
            i4++;
            cArr3 = cArr;
            obj2 = obj2;
            cArr4 = cArr2;
        }
        return iiL4;
    }

    public void IL1Iii(String str, C1 c1) {
        l lVar = this.f31377ILil;
        Object[] objArr = lVar.f2071ill;
        Object[] objArr2 = lVar.f2072;
        if (str == null) {
            int length = objArr2.length;
            for (int i = 0; i < length; i++) {
                if (objArr2[i] != null) {
                    c1.IL1Iii(objArr[i]);
                }
            }
            return;
        }
        int length2 = objArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            if (objArr2[i2] != null && ((String) objArr[i2]).startsWith(str, 0)) {
                c1.IL1Iii(objArr[i2]);
            }
        }
    }

    public void ILil(char[] cArr, char[] cArr2, String str) {
        LlIII.IiL iiL;
        if (str.equals(this.f17237IL)) {
            iiL = this.f31378Ilil;
        } else {
            LlIII.IiL iiL2 = (LlIII.IiL) this.f31377ILil.ILil(str);
            if (iiL2 == null) {
                l lVar = this.f31377ILil;
                LlIII.IiL iiL3 = new LlIII.IiL(3);
                lVar.Ilil(str, iiL3);
                iiL2 = iiL3;
            }
            this.f17237IL = str;
            this.f31378Ilil = iiL2;
            iiL = iiL2;
        }
        Ll1 ll1 = (Ll1) iiL.I1I(cArr);
        if (ll1 == null) {
            ll1 = new Ll1(1);
            iiL.m2485IL(cArr, ll1);
        }
        ll1.IL1Iii(this.f31375I1I.IL1Iii(cArr2));
    }

    public void Ilil(String str) {
        if (str.equals(this.f17237IL)) {
            this.f17237IL = null;
            this.f31378Ilil = null;
        }
        this.f31377ILil.Ilil(str, null);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m13293IL() {
        return this.f31377ILil.f2069L11 > 0;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m13294lLi1LL() {
        return this.f31377ILil.f2069L11 >= this.f31376IL1Iii;
    }
}
