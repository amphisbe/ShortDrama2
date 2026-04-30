package p075L11I;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import com.airbnb.lottie.model.content.GradientType;
import iIi1.AbstractC3359il;
import java.util.ArrayList;
import java.util.List;
import p014ILl.IL;
import p014ILl.lLi1LL;
import p247il.I1I;
import p247il.IL1Iii;
import p247il.lIlii;

/* JADX INFO: renamed from: L丨1丨1丨I.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class L11I implements lLi1LL, IL1Iii.ILil, Ll1 {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public I1I f23398I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.IL1Iii f23399I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f23400IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final IL1Iii f23401ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f23402ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final IL1Iii f2323ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final RectF f2325IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public IL1Iii f23404Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public lIlii f23405LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final IL1Iii f2326Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List f2327L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public IL1Iii f23406iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public float f23407iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Paint f2328iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final IL1Iii f2329lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final int f2330lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final C1750LLlI1 f2331llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Path f2332lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final GradientType f2333il;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final LongSparseArray f2324IL = new LongSparseArray();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final LongSparseArray f23403Ilil = new LongSparseArray();

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            I1I i1i = (I1I) list2.get(i);
            if (i1i instanceof InterfaceC1305ILl) {
                this.f2327L11I.add((InterfaceC1305ILl) i1i);
            }
        }
    }

    private int[] ILil(int[] iArr) {
        lIlii lilii = this.f23405LlLI1;
        if (lilii != null) {
            Integer[] numArr = (Integer[]) lilii.mo16391IiL();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    private int m2762L11I() {
        int iRound = Math.round(this.f2329lIiI.m16396lLi1LL() * this.f2330lIlii);
        int iRound2 = Math.round(this.f2323ILl.m16396lLi1LL() * this.f2330lIlii);
        int iRound3 = Math.round(this.f23401ILL.m16396lLi1LL() * this.f2330lIlii);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    @Override // p075L11I.lLi1LL
    public void I1I(Canvas canvas, Matrix matrix, int i) {
        if (this.f23402ILil) {
            return;
        }
        com.airbnb.lottie.I1I.IL1Iii("GradientFillContent#draw");
        this.f2332lLi1LL.reset();
        for (int i2 = 0; i2 < this.f2327L11I.size(); i2++) {
            this.f2332lLi1LL.addPath(((InterfaceC1305ILl) this.f2327L11I.get(i2)).getPath(), matrix);
        }
        this.f2332lLi1LL.computeBounds(this.f2325IiL, false);
        Shader shaderM2763il = this.f2333il == GradientType.LINEAR ? m2763il() : ILL();
        shaderM2763il.setLocalMatrix(matrix);
        this.f2328iILLL1.setShader(shaderM2763il);
        IL1Iii iL1Iii = this.f23404Lil;
        if (iL1Iii != null) {
            this.f2328iILLL1.setColorFilter((ColorFilter) iL1Iii.mo16391IiL());
        }
        IL1Iii iL1Iii2 = this.f23406iIi1;
        if (iL1Iii2 != null) {
            float fFloatValue = ((Float) iL1Iii2.mo16391IiL()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f2328iILLL1.setMaskFilter(null);
            } else if (fFloatValue != this.f23407iIlLiL) {
                this.f2328iILLL1.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f23407iIlLiL = fFloatValue;
        }
        I1I i1i = this.f23398I11li1;
        if (i1i != null) {
            i1i.IL1Iii(this.f2328iILLL1);
        }
        this.f2328iILLL1.setAlpha(AbstractC3359il.I1I((int) ((((i / 255.0f) * ((Integer) this.f2326Ll1.mo16391IiL()).intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f2332lLi1LL, this.f2328iILLL1);
        com.airbnb.lottie.I1I.ILil("GradientFillContent#draw");
    }

    @Override // p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        this.f2332lLi1LL.reset();
        for (int i = 0; i < this.f2327L11I.size(); i++) {
            this.f2332lLi1LL.addPath(((InterfaceC1305ILl) this.f2327L11I.get(i)).getPath(), matrix);
        }
        this.f2332lLi1LL.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        this.f2331llL1ii.invalidateSelf();
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f23400IL1Iii;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, iIlLiL.I1I i1i) {
        I1I i1i2;
        I1I i1i3;
        I1I i1i4;
        I1I i1i5;
        I1I i1i6;
        if (obj == L1l.f3587IL) {
            this.f2326Ll1.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f3586IIi) {
            IL1Iii iL1Iii = this.f23404Lil;
            if (iL1Iii != null) {
                this.f23399I1I.m3724(iL1Iii);
            }
            if (i1i == null) {
                this.f23404Lil = null;
                return;
            }
            lIlii lilii = new lIlii(i1i);
            this.f23404Lil = lilii;
            lilii.IL1Iii(this);
            this.f23399I1I.m3713L11I(this.f23404Lil);
            return;
        }
        if (obj == L1l.f3591LIll) {
            lIlii lilii2 = this.f23405LlLI1;
            if (lilii2 != null) {
                this.f23399I1I.m3724(lilii2);
            }
            if (i1i == null) {
                this.f23405LlLI1 = null;
                return;
            }
            this.f2324IL.clear();
            this.f23403Ilil.clear();
            lIlii lilii3 = new lIlii(i1i);
            this.f23405LlLI1 = lilii3;
            lilii3.IL1Iii(this);
            this.f23399I1I.m3713L11I(this.f23405LlLI1);
            return;
        }
        if (obj == L1l.f3605il) {
            IL1Iii iL1Iii2 = this.f23406iIi1;
            if (iL1Iii2 != null) {
                iL1Iii2.m16389ILl(i1i);
                return;
            }
            lIlii lilii4 = new lIlii(i1i);
            this.f23406iIi1 = lilii4;
            lilii4.IL1Iii(this);
            this.f23399I1I.m3713L11I(this.f23406iIi1);
            return;
        }
        if (obj == L1l.f24576Ilil && (i1i6 = this.f23398I11li1) != null) {
            i1i6.ILil(i1i);
            return;
        }
        if (obj == L1l.f24582llI && (i1i5 = this.f23398I11li1) != null) {
            i1i5.m16387lLi1LL(i1i);
            return;
        }
        if (obj == L1l.f3598l1IIi1 && (i1i4 = this.f23398I11li1) != null) {
            i1i4.I1I(i1i);
            return;
        }
        if (obj == L1l.f3593L1l && (i1i3 = this.f23398I11li1) != null) {
            i1i3.Ilil(i1i);
        } else {
            if (obj != L1l.f3604iILLl || (i1i2 = this.f23398I11li1) == null) {
                return;
            }
            i1i2.m16386iILLL1(i1i);
        }
    }

    public L11I(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, lLi1LL lli1ll) {
        Path path = new Path();
        this.f2332lLi1LL = path;
        this.f2328iILLL1 = new p032IiL.IL1Iii(1);
        this.f2325IiL = new RectF();
        this.f2327L11I = new ArrayList();
        this.f23407iIlLiL = 0.0f;
        this.f23399I1I = iL1Iii;
        this.f23400IL1Iii = lli1ll.m356lLi1LL();
        this.f23402ILil = lli1ll.m354L11I();
        this.f2331llL1ii = c1750LLlI1;
        this.f2333il = lli1ll.Ilil();
        path.setFillType(lli1ll.I1I());
        this.f2330lIlii = (int) (c1750LLlI1.m3814LLlI1().m3652IL() / 32.0f);
        IL1Iii IL1Iii2 = lli1ll.m352IL().IL1Iii();
        this.f23401ILL = IL1Iii2;
        IL1Iii2.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii2);
        IL1Iii IL1Iii3 = lli1ll.m355iILLL1().IL1Iii();
        this.f2326Ll1 = IL1Iii3;
        IL1Iii3.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii3);
        IL1Iii IL1Iii4 = lli1ll.m353IiL().IL1Iii();
        this.f2329lIiI = IL1Iii4;
        IL1Iii4.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii4);
        IL1Iii IL1Iii5 = lli1ll.ILil().IL1Iii();
        this.f2323ILl = IL1Iii5;
        IL1Iii5.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii5);
        if (iL1Iii.mo2380lL() != null) {
            IL1Iii IL1Iii6 = iL1Iii.mo2380lL().IL1Iii().IL1Iii();
            this.f23406iIi1 = IL1Iii6;
            IL1Iii6.IL1Iii(this);
            iL1Iii.m3713L11I(this.f23406iIi1);
        }
        if (iL1Iii.llliI() != null) {
            this.f23398I11li1 = new I1I(this, iL1Iii, iL1Iii.llliI());
        }
    }

    private RadialGradient ILL() {
        long jM2762L11I = m2762L11I();
        RadialGradient radialGradient = (RadialGradient) this.f23403Ilil.get(jM2762L11I);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f2329lIiI.mo16391IiL();
        PointF pointF2 = (PointF) this.f2323ILl.mo16391IiL();
        IL il2 = (IL) this.f23401ILL.mo16391IiL();
        int[] iArrILil = ILil(il2.IL1Iii());
        float[] fArrILil = il2.ILil();
        float f = pointF.x;
        float f2 = pointF.y;
        float fHypot = (float) Math.hypot(pointF2.x - f, pointF2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArrILil, fArrILil, Shader.TileMode.CLAMP);
        this.f23403Ilil.put(jM2762L11I, radialGradient2);
        return radialGradient2;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    private LinearGradient m2763il() {
        long jM2762L11I = m2762L11I();
        LinearGradient linearGradient = (LinearGradient) this.f2324IL.get(jM2762L11I);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f2329lIiI.mo16391IiL();
        PointF pointF2 = (PointF) this.f2323ILl.mo16391IiL();
        IL il2 = (IL) this.f23401ILL.mo16391IiL();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, ILil(il2.IL1Iii()), il2.ILil(), Shader.TileMode.CLAMP);
        this.f2324IL.put(jM2762L11I, linearGradient2);
        return linearGradient2;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2719iILLL1(p070Ll1.IL il2, int i, List list, p070Ll1.IL il3) {
        AbstractC3359il.ILL(il2, i, list, il3, this);
    }
}
