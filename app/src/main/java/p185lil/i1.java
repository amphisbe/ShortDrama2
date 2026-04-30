package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class i1 extends iIlL1 {

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public int f32054l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public int f17891I1IlL;

    public void Ili(C1187il c1187il, boolean z, boolean z2) {
        IIiI iIiIMo844IIi = c1187il.mo844IIi(this.f32058LIL);
        if (iIiIMo844IIi != null && iIiIMo844IIi.Lil() && (iIiIMo844IIi.f475i1iIiI & 1024) != 0) {
            this.f17825I1l = iIiIMo844IIi;
            if (z2) {
                iIiIMo844IIi.f21556Il1 = 1;
                return;
            }
            return;
        }
        if (z) {
            try {
                c1187il.mo559IlL1ll1().m16007iIIlIIL(this.f32058LIL, this.f32219ilIlIiI, this.f32218ILiL, ((ILLIi) c1187il).m5611().f32230ii1IlLLL);
            } catch (Exception unused) {
                c1187il.mo559IlL1ll1().m16007iIIlIIL(this.f32058LIL, this.f32219ilIlIiI, this.f32218ILiL, -1);
            }
        }
    }

    public i1(char[] cArr, long j, int i, int i2) {
        super(cArr, j);
        this.f17891I1IlL = i;
        this.f32054l11IL = i2;
        this.f18149lILiL |= 32768;
    }

    @Override // p185lil.iIlL1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.m1463ii111i(this, c1187il);
        iL1Iii.m1374LIl(this, c1187il);
    }

    @Override // p185lil.iIlL1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        iL1Iii.m1361I1ii(this, il2);
        iL1Iii.iI(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        Ili(c1187il, true, c1187il.m872IiL().f19136l);
    }
}
