package p075L11I;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import iIi1.AbstractC3359il;
import iIi1.ILL;
import java.util.ArrayList;
import java.util.List;
import p152lIiI.L11I;
import p247il.I1I;
import p247il.IL;
import p247il.IL1Iii;
import p247il.iILLL1;
import p247il.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class IL1Iii implements IL1Iii.ILil, Ll1, lLi1LL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final p247il.IL1Iii f23368ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public p247il.IL1Iii f2284ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final C1750LLlI1 f23370Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final float[] f2286IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public p247il.IL1Iii f23371Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public float f23372LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final List f2287Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Paint f2288L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final p247il.IL1Iii f2290lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public I1I f2291llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final com.airbnb.lottie.model.layer.IL1Iii f2292lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final p247il.IL1Iii f2293il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final PathMeasure f23367IL1Iii = new PathMeasure();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Path f23369ILil = new Path();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Path f23366I1I = new Path();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final RectF f2285IL = new RectF();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final List f2289iILLL1 = new ArrayList();

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f23373IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final lL f23374ILil;

        public ILil(lL lLVar) {
            this.f23373IL1Iii = new ArrayList();
            this.f23374ILil = lLVar;
        }
    }

    public void I1I(Canvas canvas, Matrix matrix, int i) {
        com.airbnb.lottie.I1I.IL1Iii("StrokeContent#draw");
        if (ILL.m10114IiL(matrix)) {
            com.airbnb.lottie.I1I.ILil("StrokeContent#draw");
            return;
        }
        this.f2288L11I.setAlpha(AbstractC3359il.I1I((int) ((((i / 255.0f) * ((iILLL1) this.f23368ILL).LlLI1()) / 100.0f) * 255.0f), 0, 255));
        this.f2288L11I.setStrokeWidth(((IL) this.f2293il).LlLI1() * ILL.m10117iILLL1(matrix));
        if (this.f2288L11I.getStrokeWidth() <= 0.0f) {
            com.airbnb.lottie.I1I.ILil("StrokeContent#draw");
            return;
        }
        ILil(matrix);
        p247il.IL1Iii iL1Iii = this.f2284ILl;
        if (iL1Iii != null) {
            this.f2288L11I.setColorFilter((ColorFilter) iL1Iii.mo16391IiL());
        }
        p247il.IL1Iii iL1Iii2 = this.f23371Lil;
        if (iL1Iii2 != null) {
            float fFloatValue = ((Float) iL1Iii2.mo16391IiL()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f2288L11I.setMaskFilter(null);
            } else if (fFloatValue != this.f23372LlLI1) {
                this.f2288L11I.setMaskFilter(this.f2292lLi1LL.I11L(fFloatValue));
            }
            this.f23372LlLI1 = fFloatValue;
        }
        I1I i1i = this.f2291llL1ii;
        if (i1i != null) {
            i1i.IL1Iii(this.f2288L11I);
        }
        for (int i2 = 0; i2 < this.f2289iILLL1.size(); i2++) {
            ILil iLil = (ILil) this.f2289iILLL1.get(i2);
            if (iLil.f23374ILil != null) {
                m2756L11I(canvas, iLil, matrix);
            } else {
                com.airbnb.lottie.I1I.IL1Iii("StrokeContent#buildPath");
                this.f23369ILil.reset();
                for (int size = iLil.f23373IL1Iii.size() - 1; size >= 0; size--) {
                    this.f23369ILil.addPath(((InterfaceC1305ILl) iLil.f23373IL1Iii.get(size)).getPath(), matrix);
                }
                com.airbnb.lottie.I1I.ILil("StrokeContent#buildPath");
                com.airbnb.lottie.I1I.IL1Iii("StrokeContent#drawPath");
                canvas.drawPath(this.f23369ILil, this.f2288L11I);
                com.airbnb.lottie.I1I.ILil("StrokeContent#drawPath");
            }
        }
        com.airbnb.lottie.I1I.ILil("StrokeContent#draw");
    }

    @Override // p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        com.airbnb.lottie.I1I.IL1Iii("StrokeContent#getBounds");
        this.f23369ILil.reset();
        for (int i = 0; i < this.f2289iILLL1.size(); i++) {
            ILil iLil = (ILil) this.f2289iILLL1.get(i);
            for (int i2 = 0; i2 < iLil.f23373IL1Iii.size(); i2++) {
                this.f23369ILil.addPath(((InterfaceC1305ILl) iLil.f23373IL1Iii.get(i2)).getPath(), matrix);
            }
        }
        this.f23369ILil.computeBounds(this.f2285IL, false);
        float fLlLI1 = ((IL) this.f2293il).LlLI1();
        RectF rectF2 = this.f2285IL;
        float f = fLlLI1 / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.f2285IL);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.airbnb.lottie.I1I.ILil("StrokeContent#getBounds");
    }

    public final void ILil(Matrix matrix) {
        com.airbnb.lottie.I1I.IL1Iii("StrokeContent#applyDashPattern");
        if (this.f2287Ll1.isEmpty()) {
            com.airbnb.lottie.I1I.ILil("StrokeContent#applyDashPattern");
            return;
        }
        float fM10117iILLL1 = ILL.m10117iILLL1(matrix);
        for (int i = 0; i < this.f2287Ll1.size(); i++) {
            this.f2286IiL[i] = ((Float) ((p247il.IL1Iii) this.f2287Ll1.get(i)).mo16391IiL()).floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.f2286IiL;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f2286IiL;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.f2286IiL;
            fArr3[i] = fArr3[i] * fM10117iILLL1;
        }
        p247il.IL1Iii iL1Iii = this.f2290lIiI;
        this.f2288L11I.setPathEffect(new DashPathEffect(this.f2286IiL, iL1Iii == null ? 0.0f : fM10117iILLL1 * ((Float) iL1Iii.mo16391IiL()).floatValue()));
        com.airbnb.lottie.I1I.ILil("StrokeContent#applyDashPattern");
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        this.f23370Ilil.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2756L11I(android.graphics.Canvas r17, L丨1丨1丨I.IL1Iii.ILil r18, android.graphics.Matrix r19) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p075L11I.IL1Iii.m2756L11I(android.graphics.Canvas, L丨1丨1丨I.IL1Iii$ILil, android.graphics.Matrix):void");
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, iIlLiL.I1I i1i) {
        I1I i1i2;
        I1I i1i3;
        I1I i1i4;
        I1I i1i5;
        I1I i1i6;
        if (obj == L1l.f3587IL) {
            this.f23368ILL.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f24580iIi1) {
            this.f2293il.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f3586IIi) {
            p247il.IL1Iii iL1Iii = this.f2284ILl;
            if (iL1Iii != null) {
                this.f2292lLi1LL.m3724(iL1Iii);
            }
            if (i1i == null) {
                this.f2284ILl = null;
                return;
            }
            lIlii lilii = new lIlii(i1i);
            this.f2284ILl = lilii;
            lilii.IL1Iii(this);
            this.f2292lLi1LL.m3713L11I(this.f2284ILl);
            return;
        }
        if (obj == L1l.f3605il) {
            p247il.IL1Iii iL1Iii2 = this.f23371Lil;
            if (iL1Iii2 != null) {
                iL1Iii2.m16389ILl(i1i);
                return;
            }
            lIlii lilii2 = new lIlii(i1i);
            this.f23371Lil = lilii2;
            lilii2.IL1Iii(this);
            this.f2292lLi1LL.m3713L11I(this.f23371Lil);
            return;
        }
        if (obj == L1l.f24576Ilil && (i1i6 = this.f2291llL1ii) != null) {
            i1i6.ILil(i1i);
            return;
        }
        if (obj == L1l.f24582llI && (i1i5 = this.f2291llL1ii) != null) {
            i1i5.m16387lLi1LL(i1i);
            return;
        }
        if (obj == L1l.f3598l1IIi1 && (i1i4 = this.f2291llL1ii) != null) {
            i1i4.I1I(i1i);
            return;
        }
        if (obj == L1l.f3593L1l && (i1i3 = this.f2291llL1ii) != null) {
            i1i3.Ilil(i1i);
        } else {
            if (obj != L1l.f3604iILLl || (i1i2 = this.f2291llL1ii) == null) {
                return;
            }
            i1i2.m16386iILLL1(i1i);
        }
    }

    public IL1Iii(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, Paint.Cap cap, Paint.Join join, float f, L11I l11i, p152lIiI.iILLL1 iilll1, List list, p152lIiI.iILLL1 iilll12) {
        p032IiL.IL1Iii iL1Iii2 = new p032IiL.IL1Iii(1);
        this.f2288L11I = iL1Iii2;
        this.f23372LlLI1 = 0.0f;
        this.f23370Ilil = c1750LLlI1;
        this.f2292lLi1LL = iL1Iii;
        iL1Iii2.setStyle(Paint.Style.STROKE);
        iL1Iii2.setStrokeCap(cap);
        iL1Iii2.setStrokeJoin(join);
        iL1Iii2.setStrokeMiter(f);
        this.f23368ILL = l11i.IL1Iii();
        this.f2293il = iilll1.IL1Iii();
        if (iilll12 == null) {
            this.f2290lIiI = null;
        } else {
            this.f2290lIiI = iilll12.IL1Iii();
        }
        this.f2287Ll1 = new ArrayList(list.size());
        this.f2286IiL = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.f2287Ll1.add(((p152lIiI.iILLL1) list.get(i)).IL1Iii());
        }
        iL1Iii.m3713L11I(this.f23368ILL);
        iL1Iii.m3713L11I(this.f2293il);
        for (int i2 = 0; i2 < this.f2287Ll1.size(); i2++) {
            iL1Iii.m3713L11I((p247il.IL1Iii) this.f2287Ll1.get(i2));
        }
        p247il.IL1Iii iL1Iii3 = this.f2290lIiI;
        if (iL1Iii3 != null) {
            iL1Iii.m3713L11I(iL1Iii3);
        }
        this.f23368ILL.IL1Iii(this);
        this.f2293il.IL1Iii(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((p247il.IL1Iii) this.f2287Ll1.get(i3)).IL1Iii(this);
        }
        p247il.IL1Iii iL1Iii4 = this.f2290lIiI;
        if (iL1Iii4 != null) {
            iL1Iii4.IL1Iii(this);
        }
        if (iL1Iii.mo2380lL() != null) {
            p247il.IL1Iii IL1Iii2 = iL1Iii.mo2380lL().IL1Iii().IL1Iii();
            this.f23371Lil = IL1Iii2;
            IL1Iii2.IL1Iii(this);
            iL1Iii.m3713L11I(this.f23371Lil);
        }
        if (iL1Iii.llliI() != null) {
            this.f2291llL1ii = new I1I(this, iL1Iii, iL1Iii.llliI());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // p075L11I.I1I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ilil(java.util.List r8, java.util.List r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            L丨1丨1丨I.I1I r3 = (p075L11I.I1I) r3
            boolean r4 = r3 instanceof p075L11I.lL
            if (r4 == 0) goto L1f
            L丨1丨1丨I.丨lL r3 = (p075L11I.lL) r3
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r4 = r3.m2776il()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r5 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.ILil(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            L丨1丨1丨I.I1I r3 = (p075L11I.I1I) r3
            boolean r4 = r3 instanceof p075L11I.lL
            if (r4 == 0) goto L55
            r4 = r3
            L丨1丨1丨I.丨lL r4 = (p075L11I.lL) r4
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r5 = r4.m2776il()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r6 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List r3 = r7.f2289iILLL1
            r3.add(r0)
        L4c:
            L丨1丨1丨I.IL1Iii$ILil r0 = new L丨1丨1丨I.IL1Iii$ILil
            r0.<init>(r4)
            r4.ILil(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof p075L11I.InterfaceC1305ILl
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            L丨1丨1丨I.IL1Iii$ILil r0 = new L丨1丨1丨I.IL1Iii$ILil
            r0.<init>(r2)
        L60:
            java.util.List r4 = L丨1丨1丨I.IL1Iii.ILil.IL1Iii(r0)
            L丨1丨1丨I.IL丨丨l r3 = (p075L11I.InterfaceC1305ILl) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List r8 = r7.f2289iILLL1
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p075L11I.IL1Iii.Ilil(java.util.List, java.util.List):void");
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2719iILLL1(p070Ll1.IL il2, int i, List list, p070Ll1.IL il3) {
        AbstractC3359il.ILL(il2, i, list, il3, this);
    }
}
