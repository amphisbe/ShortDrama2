package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p178lLIL.IiL;
import p185lil.LlLiLL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class l1IIi1 extends LlLiLL {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public static final char[] f18277I1l = {'t', 'r', AbstractJsonLexerKt.UNICODE_ESC, 'e'};

    @Override // p185lil.iI
    /* JADX INFO: renamed from: ii丨丨LL */
    public void mo14139iiLL() {
        this.f32221I1LI11 = p18811.IL1Iii.m15567l1IIi1(true);
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: Lil丨I丨 */
    public char[] mo14137LilI() {
        return f18277I1l;
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: iL1丨1ll */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14138iL11ll(C1187il c1187il) {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18420IlL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public void lLIL1(C1187il c1187il, IiL iiL, p178lLIL.I1I i1i, p178lLIL.I1I i1i2, boolean z) {
        int i = iiL.f31764I11L;
        if (z && i1i2 == null && i1i != null) {
            iiL.i1iL1(i1i);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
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

    public l1IIi1(int i, int i2) {
        super(i, i2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.m1413i1i(this, c1187il);
        iL1Iii.m1407iiLL(this, c1187il);
    }
}
