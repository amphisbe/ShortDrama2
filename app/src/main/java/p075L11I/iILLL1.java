package p075L11I;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import iIi1.AbstractC3359il;
import iIlLiL.I1I;
import java.util.List;
import p014ILl.ILil;
import p070Ll1.IL;
import p247il.IL1Iii;

/* JADX INFO: renamed from: L丨1丨1丨I.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iILLL1 implements InterfaceC1305ILl, IL1Iii.ILil, Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final C1750LLlI1 f23412I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f23414ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final IL1Iii f23415Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f2337IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f2338IiL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ILil f2340lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Path f23413IL1Iii = new Path();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ILil f2339iILLL1 = new ILil();

    public final void ILil() {
        this.f2338IiL = false;
        this.f23412I1I.invalidateSelf();
    }

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            I1I i1i = (I1I) list.get(i);
            if (i1i instanceof lL) {
                lL lLVar = (lL) i1i;
                if (lLVar.m2776il() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f2339iILLL1.IL1Iii(lLVar);
                    lLVar.ILil(this);
                }
            }
        }
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f23414ILil;
    }

    @Override // p075L11I.InterfaceC1305ILl
    public Path getPath() {
        if (this.f2338IiL) {
            return this.f23413IL1Iii;
        }
        this.f23413IL1Iii.reset();
        if (this.f2340lLi1LL.Ilil()) {
            this.f2338IiL = true;
            return this.f23413IL1Iii;
        }
        PointF pointF = (PointF) this.f2337IL.mo16391IiL();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.f23413IL1Iii.reset();
        if (this.f2340lLi1LL.m344lLi1LL()) {
            float f5 = -f2;
            this.f23413IL1Iii.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.f23413IL1Iii.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.f23413IL1Iii.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.f23413IL1Iii.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.f23413IL1Iii.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.f23413IL1Iii.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.f23413IL1Iii.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.f23413IL1Iii.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.f23413IL1Iii.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.f23413IL1Iii.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.f23415Ilil.mo16391IiL();
        this.f23413IL1Iii.offset(pointF2.x, pointF2.y);
        this.f23413IL1Iii.close();
        this.f2339iILLL1.ILil(this.f23413IL1Iii);
        this.f2338IiL = true;
        return this.f23413IL1Iii;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, I1I i1i) {
        if (obj == L1l.f24574ILL) {
            this.f2337IL.m16389ILl(i1i);
        } else if (obj == L1l.f3585ILl) {
            this.f23415Ilil.m16389ILl(i1i);
        }
    }

    public iILLL1(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, ILil iLil) {
        this.f23414ILil = iLil.ILil();
        this.f23412I1I = c1750LLlI1;
        IL1Iii IL1Iii2 = iLil.m343IL().IL1Iii();
        this.f2337IL = IL1Iii2;
        IL1Iii IL1Iii3 = iLil.I1I().IL1Iii();
        this.f23415Ilil = IL1Iii3;
        this.f2340lLi1LL = iLil;
        iL1Iii.m3713L11I(IL1Iii2);
        iL1Iii.m3713L11I(IL1Iii3);
        IL1Iii2.IL1Iii(this);
        IL1Iii3.IL1Iii(this);
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        ILil();
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2719iILLL1(IL il2, int i, List list, IL il3) {
        AbstractC3359il.ILL(il2, i, list, il3, this);
    }
}
