package Il1iLLi;

import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;

/* JADX INFO: renamed from: Il1iLLi.i丨LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iLI extends I1L11L {

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public C3742il f21641iIL;

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public AbstractC3741ILl f452iLLILi;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public I1L11L f21642l1;

    public iLI(I1L11L i1l11l, C3742il c3742il, AbstractC3741ILl abstractC3741ILl) {
        super(i1l11l.f359lilIL | 8, TypeConstants.f32537i11LI, null, null, null, i1l11l.f21552lili);
        this.f21641iIL = c3742il;
        this.f21642l1 = i1l11l;
        this.f452iLLILi = abstractC3741ILl;
    }

    public I1L11L IIi1II() {
        return this.f21642l1;
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public iI1LI m775iliiL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2, boolean z, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        I1L11L[] i1l11lArrLiIi = (lilArr == null ? this.f21641iIL.m14919LlIl(this.f21552lili, this.f452iLLILi) : this.f21641iIL.m14918LIll(this.f21552lili, lilArr, this.f452iLLILi)).liIi();
        int length = i1l11lArrLiIi.length;
        int i = 0;
        while (i < length) {
            I1L11L i1l11l = i1l11lArrLiIi[i];
            if (i1l11l.mo503iILiiLl() == this.f21642l1) {
                return (lilArr2.length > 0 || z) ? this.f21641iIL.m14912IIi(i1l11l, lilArr2, z, false, lil) : (iI1LI) i1l11l;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = lilArr2;
            boolean z2 = z;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lil;
            if (i1l11l instanceof LIlLi) {
                I1L11L i1l11l2 = ((LIlLi) i1l11l).f21583iIL;
                if ((i1l11l2 instanceof iI1LI) && i1l11l2.mo503iILiiLl() == this.f21642l1) {
                    return (iI1LI) i1l11l2;
                }
            }
            i++;
            lilArr2 = lilArr3;
            z = z2;
            lil = lil2;
        }
        throw new IllegalArgumentException("Type doesn't have its own method?");
    }
}
