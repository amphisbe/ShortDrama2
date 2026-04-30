package p178lLIL;

import Il1iLLi.I1L11L;
import L1IIlli.ILil;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iIlLiL extends iIi1 {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public List f17725L11;

    @Override // p178lLIL.IiL
    public void Ilii(int i, int i2, int i3, char[] cArr, char[] cArr2, boolean z, TypeReference typeReference, TypeReference[] typeReferenceArr) {
        if (typeReference != null && (typeReference.f18149lILiL & 1048576) != 0) {
            if (z) {
                LiI1III(typeReference, this.f31764I11L, 0, 69);
            } else {
                LiI1III(typeReference, this.f31764I11L, 0, 70);
            }
        }
        if (typeReferenceArr != null) {
            int i4 = z ? 74 : 75;
            int length = typeReferenceArr.length;
            for (int i5 = 0; i5 < length; i5++) {
                TypeReference typeReference2 = typeReferenceArr[i5];
                if ((typeReference2.f18149lILiL & 1048576) != 0) {
                    LiI1III(typeReference2, this.f31764I11L, i5, i4);
                }
            }
        }
        super.Ilii(i, i2, i3, cArr, cArr2, z, typeReference, typeReferenceArr);
    }

    public final void IllIli1(TypeReference typeReference, int i, int i2, IL il2) {
        il2.m14547iiLL(i2, i, this.f17725L11);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: I丨Ii丨I */
    public void mo13725IIiI(TypeReference typeReference, Lil lil) {
        if (typeReference != null && (typeReference.f18149lILiL & 1048576) != 0) {
            m13917Li(typeReference, this.f31764I11L, 68);
        }
        super.mo13725IIiI(typeReference, lil);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: I丨lL */
    public void mo13729IlL(TypeReference typeReference, IL il2, IL1Iii iL1Iii) {
        if (typeReference != null && (typeReference.f18149lILiL & 1048576) != 0) {
            IllIli1(typeReference, this.f31764I11L, 68, il2);
        }
        super.mo13729IlL(typeReference, il2, iL1Iii);
    }

    @Override // p178lLIL.IiL
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo13734L111(TypeReference typeReference, Lil lil, int i) {
        if (typeReference == null) {
            super.mo13734L111(null, lil, i);
            return;
        }
        TypeReference[] typeReferenceArrMo14159I = typeReference.mo14159I();
        for (int length = typeReferenceArrMo14159I.length - 1; length >= 0; length--) {
            TypeReference typeReference2 = typeReferenceArrMo14159I[length];
            if (typeReference2 != null) {
                if ((typeReference2.f18149lILiL & 1048576) != 0) {
                    if (typeReference2.f32223LlIILI.ill1LI1l()) {
                        LiI1III(typeReference2, i, length, 71);
                    } else {
                        LiI1III(typeReference2, this.f31764I11L, length, 71);
                    }
                }
                if (!typeReference2.f32223LlIILI.ill1LI1l()) {
                    super.mo13734L111(typeReference2, typeReference2.f32223LlIILI, i);
                }
            }
        }
    }

    @Override // p178lLIL.IiL
    public void LLL1(TypeReference typeReference, Lil lil) {
        if (typeReference != null && (typeReference.f18149lILiL & 1048576) != 0) {
            m13917Li(typeReference, this.f31764I11L, 67);
        }
        super.LLL1(typeReference, lil);
    }

    public final void LiI1III(TypeReference typeReference, int i, int i2, int i3) {
        typeReference.I1i1LL1(i3, i, i2, this.f17725L11);
    }

    /* JADX INFO: renamed from: L丨i, reason: contains not printable characters */
    public final void m13917Li(TypeReference typeReference, int i, int i2) {
        typeReference.m14639iIL(i2, i, this.f17725L11);
    }

    @Override // p178lLIL.IiL
    public void iIli(byte b, I1L11L i1l11l, Lil lil, TypeReference[] typeReferenceArr) {
        if (typeReferenceArr != null) {
            int i = i1l11l.i1() ? 72 : 73;
            int length = typeReferenceArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                TypeReference typeReference = typeReferenceArr[i2];
                if ((typeReference.f18149lILiL & 1048576) != 0) {
                    LiI1III(typeReference, this.f31764I11L, i2, i);
                }
            }
        }
        super.iIli(b, i1l11l, lil, typeReferenceArr);
    }

    @Override // p178lLIL.IiL
    public void iii(TypeReference typeReference, Lil lil, int i, IL il2) {
        if (typeReference != null && (typeReference.f18149lILiL & 1048576) != 0) {
            IllIli1(typeReference, this.f31764I11L, 68, il2);
        }
        super.iii(typeReference, lil, i, il2);
    }

    public iIlLiL(ILil iLil) {
        super(iLil);
        this.f17563L11I |= 32;
        this.f17725L11 = new ArrayList();
    }

    @Override // p178lLIL.iIi1, p178lLIL.IiL
    public void LIii1II(ILil iLil) {
        super.LIii1II(iLil);
        this.f17725L11 = new ArrayList();
    }

    @Override // p178lLIL.iIi1, p178lLIL.IiL
    public void LiiLI(ILil iLil) {
        super.LiiLI(iLil);
        this.f17725L11 = new ArrayList();
    }
}
