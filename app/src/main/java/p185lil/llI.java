package p185lil;

import Il1iLLi.C1187il;
import LlIII.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p046LIIi.ILil;
import p178lLIL.IiL;
import p18811.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class llI extends lIIiIlL {

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public float f17943iI1II;

    @Override // p185lil.iI
    /* JADX INFO: renamed from: iL1丨1ll */
    public Lil mo14138iL11ll(C1187il c1187il) {
        return Lil.f18421ilILI;
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: ii丨丨LL */
    public void mo14139iiLL() {
        if (ILil.LL1IL('_', this.f17933I1l) > 0) {
            this.f17933I1l = ILil.m1940I1L11L(this.f17933I1l, '_');
        }
        try {
            try {
                float fFloatValue = Float.valueOf(String.valueOf(this.f17933I1l)).floatValue();
                if (fFloatValue > Float.MAX_VALUE) {
                    return;
                }
                if (fFloatValue < Float.MIN_VALUE) {
                    int i = 0;
                    boolean z = false;
                    while (true) {
                        char[] cArr = this.f17933I1l;
                        if (i >= cArr.length) {
                            break;
                        }
                        char c = cArr[i];
                        if (c != '.' && c != '0') {
                            if (c == 'P') {
                                break;
                            }
                            if (c != 'X') {
                                if (c == 'p') {
                                    break;
                                }
                                if (c != 'x') {
                                    switch (c) {
                                        case 'D':
                                        case 'E':
                                        case 'F':
                                            break;
                                        default:
                                            switch (c) {
                                                case 'd':
                                                case 'e':
                                                case 'f':
                                                    break;
                                                default:
                                                    return;
                                            }
                                            break;
                                    }
                                    if (z) {
                                        return;
                                    }
                                }
                            }
                            z = true;
                        }
                        i++;
                    }
                }
                this.f17943iI1II = fFloatValue;
                this.f32221I1LI11 = L11I.m15584l1IIi1(fFloatValue);
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            float fI1I = IL1Iii.I1I(this.f17933I1l);
            if (fI1I != Float.POSITIVE_INFINITY && !Float.isNaN(fI1I)) {
                this.f17943iI1II = fI1I;
                this.f32221I1LI11 = L11I.m15584l1IIi1(fI1I);
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        if (z) {
            iiL.m13869llI11I(this.f32221I1LI11, this.f32222LIIiL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    public llI(char[] cArr, int i, int i2) {
        super(cArr, i, i2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.LLlIiil(this, c1187il);
        iL1Iii.m1391LlLLL(this, c1187il);
    }
}
