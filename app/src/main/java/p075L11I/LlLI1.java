package p075L11I;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import iIi1.AbstractC3359il;
import iIlLiL.I1I;
import java.util.List;
import p014ILl.iILLL1;
import p247il.IL;
import p247il.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLI1 implements IL1Iii.ILil, Ll1, InterfaceC1305ILl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f23393I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f23395ILL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final C1750LLlI1 f23397Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f2317IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final IL1Iii f2318IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IL1Iii f2320iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final IL1Iii f2321lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Path f23394IL1Iii = new Path();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final RectF f23396ILil = new RectF();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ILil f2319L11I = new ILil();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL1Iii f2322il = null;

    private void ILil() {
        this.f23395ILL = false;
        this.f23397Ilil.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // p075L11I.I1I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ilil(java.util.List r5, java.util.List r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            int r0 = r5.size()
            if (r6 >= r0) goto L34
            java.lang.Object r0 = r5.get(r6)
            L丨1丨1丨I.I1I r0 = (p075L11I.I1I) r0
            boolean r1 = r0 instanceof p075L11I.lL
            if (r1 == 0) goto L25
            r1 = r0
            L丨1丨1丨I.丨lL r1 = (p075L11I.lL) r1
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r2 = r1.m2776il()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r3 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.SIMULTANEOUSLY
            if (r2 != r3) goto L25
            L丨1丨1丨I.ILil r0 = r4.f2319L11I
            r0.IL1Iii(r1)
            r1.ILil(r4)
            goto L31
        L25:
            boolean r1 = r0 instanceof p075L11I.lIlii
            if (r1 == 0) goto L31
            L丨1丨1丨I.lI丨lii r0 = (p075L11I.lIlii) r0
            丨il.IL1Iii r0 = r0.m2769iILLL1()
            r4.f2322il = r0
        L31:
            int r6 = r6 + 1
            goto L1
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p075L11I.LlLI1.Ilil(java.util.List, java.util.List):void");
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f23393I1I;
    }

    @Override // p075L11I.InterfaceC1305ILl
    public Path getPath() {
        IL1Iii iL1Iii;
        if (this.f23395ILL) {
            return this.f23394IL1Iii;
        }
        this.f23394IL1Iii.reset();
        if (this.f2317IL) {
            this.f23395ILL = true;
            return this.f23394IL1Iii;
        }
        PointF pointF = (PointF) this.f2320iILLL1.mo16391IiL();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        IL1Iii iL1Iii2 = this.f2318IiL;
        float fLlLI1 = iL1Iii2 == null ? 0.0f : ((IL) iL1Iii2).LlLI1();
        if (fLlLI1 == 0.0f && (iL1Iii = this.f2322il) != null) {
            fLlLI1 = Math.min(((Float) iL1Iii.mo16391IiL()).floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fLlLI1 > fMin) {
            fLlLI1 = fMin;
        }
        PointF pointF2 = (PointF) this.f2321lLi1LL.mo16391IiL();
        this.f23394IL1Iii.moveTo(pointF2.x + f, (pointF2.y - f2) + fLlLI1);
        this.f23394IL1Iii.lineTo(pointF2.x + f, (pointF2.y + f2) - fLlLI1);
        if (fLlLI1 > 0.0f) {
            RectF rectF = this.f23396ILil;
            float f3 = pointF2.x;
            float f4 = fLlLI1 * 2.0f;
            float f5 = pointF2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.f23394IL1Iii.arcTo(this.f23396ILil, 0.0f, 90.0f, false);
        }
        this.f23394IL1Iii.lineTo((pointF2.x - f) + fLlLI1, pointF2.y + f2);
        if (fLlLI1 > 0.0f) {
            RectF rectF2 = this.f23396ILil;
            float f6 = pointF2.x;
            float f7 = pointF2.y;
            float f8 = fLlLI1 * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.f23394IL1Iii.arcTo(this.f23396ILil, 90.0f, 90.0f, false);
        }
        this.f23394IL1Iii.lineTo(pointF2.x - f, (pointF2.y - f2) + fLlLI1);
        if (fLlLI1 > 0.0f) {
            RectF rectF3 = this.f23396ILil;
            float f9 = pointF2.x;
            float f10 = pointF2.y;
            float f11 = fLlLI1 * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.f23394IL1Iii.arcTo(this.f23396ILil, 180.0f, 90.0f, false);
        }
        this.f23394IL1Iii.lineTo((pointF2.x + f) - fLlLI1, pointF2.y - f2);
        if (fLlLI1 > 0.0f) {
            RectF rectF4 = this.f23396ILil;
            float f12 = pointF2.x;
            float f13 = fLlLI1 * 2.0f;
            float f14 = pointF2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.f23394IL1Iii.arcTo(this.f23396ILil, 270.0f, 90.0f, false);
        }
        this.f23394IL1Iii.close();
        this.f2319L11I.ILil(this.f23394IL1Iii);
        this.f23395ILL = true;
        return this.f23394IL1Iii;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, I1I i1i) {
        if (obj == L1l.f3592Ll1) {
            this.f2320iILLL1.m16389ILl(i1i);
        } else if (obj == L1l.f3585ILl) {
            this.f2321lLi1LL.m16389ILl(i1i);
        } else if (obj == L1l.f3599lIiI) {
            this.f2318IiL.m16389ILl(i1i);
        }
    }

    public LlLI1(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, iILLL1 iilll1) {
        this.f23393I1I = iilll1.I1I();
        this.f2317IL = iilll1.m350lLi1LL();
        this.f23397Ilil = c1750LLlI1;
        IL1Iii IL1Iii2 = iilll1.m349IL().IL1Iii();
        this.f2321lLi1LL = IL1Iii2;
        IL1Iii IL1Iii3 = iilll1.Ilil().IL1Iii();
        this.f2320iILLL1 = IL1Iii3;
        IL1Iii IL1Iii4 = iilll1.ILil().IL1Iii();
        this.f2318IiL = IL1Iii4;
        iL1Iii.m3713L11I(IL1Iii2);
        iL1Iii.m3713L11I(IL1Iii3);
        iL1Iii.m3713L11I(IL1Iii4);
        IL1Iii2.IL1Iii(this);
        IL1Iii3.IL1Iii(this);
        IL1Iii4.IL1Iii(this);
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        ILil();
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2719iILLL1(p070Ll1.IL il2, int i, List list, p070Ll1.IL il3) {
        AbstractC3359il.ILL(il2, i, list, il3, this);
    }
}
