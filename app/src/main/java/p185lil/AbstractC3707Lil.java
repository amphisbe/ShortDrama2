package p185lil;

import Il1iLLi.C1187il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import p178lLIL.I1I;
import p178lLIL.IiL;

/* JADX INFO: renamed from: l丨丨il.Lil, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC3707Lil extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public char[] f32048I1LI11;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public iLiLI[] f32049LIIiL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public int f32050LlIILI = -1;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public I1I f32051liliiL1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public void mo14130l(C1187il c1187il, IiL iiL) {
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void mo141311iIl(C1187il c1187il, IiL iiL) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        mo141311iIl(c1187il, iiL);
        int i = iiL.f31764I11L;
        iLiLI[] ililiArr = this.f32049LIIiL;
        if (ililiArr != null) {
            int length = ililiArr.length;
            int i2 = 0;
            while (i2 < length) {
                C1187il c1187il2 = c1187il;
                IiL iiL2 = iiL;
                if (this.f32049LIIiL[i2].LIlLi(c1187il2, iiL2, this.f32051liliiL1, this.f32050LlIILI, null)) {
                    iiL2.m13849LlI1(i, this.f32219ilIlIiI);
                    iLiLI.m14153IillIi(this.f32049LIIiL, i2, iiL2);
                    int i3 = this.f32050LlIILI;
                    if (i3 != -1) {
                        iiL2.LIIL(c1187il2, i3);
                        iiL2.mo13726IL(c1187il2, this.f32050LlIILI);
                        return;
                    }
                    return;
                }
                i2++;
                c1187il = c1187il2;
                iiL = iiL2;
            }
        }
        C1187il c1187il3 = c1187il;
        IiL iiL3 = iiL;
        iiL3.i1iL1(this.f32051liliiL1);
        mo14130l(c1187il3, iiL3);
        iiL3.m13849LlI1(i, this.f32219ilIlIiI);
        iLiLI.m14153IillIi(this.f32049LIIiL, -1, iiL3);
        int i4 = this.f32050LlIILI;
        if (i4 != -1) {
            iiL3.LIIL(c1187il3, i4);
            iiL3.mo13726IL(c1187il3, this.f32050LlIILI);
        }
    }

    public AbstractC3707Lil(char[] cArr, int i, int i2) {
        this.f32048I1LI11 = cArr;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
    }
}
