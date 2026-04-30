package p075L11I;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import iIi1.AbstractC3359il;
import java.util.ArrayList;
import java.util.List;
import p014ILl.ILL;
import p070Ll1.IL;
import p247il.I1I;
import p247il.IL1Iii;
import p247il.ILil;
import p247il.lIlii;

/* JADX INFO: renamed from: L丨1丨1丨I.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IiL implements lLi1LL, IL1Iii.ILil, Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.IL1Iii f23381I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Path f23382IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public IL1Iii f23383ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Paint f23384ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final boolean f23385Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f2300IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final IL1Iii f2301IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public float f2302Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii f2303L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IL1Iii f2304iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public I1I f2305lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List f2306lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final C1750LLlI1 f2307il;

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            I1I i1i = (I1I) list2.get(i);
            if (i1i instanceof InterfaceC1305ILl) {
                this.f2306lLi1LL.add((InterfaceC1305ILl) i1i);
            }
        }
    }

    @Override // p075L11I.lLi1LL
    public void I1I(Canvas canvas, Matrix matrix, int i) {
        if (this.f23385Ilil) {
            return;
        }
        com.airbnb.lottie.I1I.IL1Iii("FillContent#draw");
        this.f23384ILil.setColor((AbstractC3359il.I1I((int) ((((i / 255.0f) * ((Integer) this.f2301IiL.mo16391IiL()).intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((ILil) this.f2304iILLL1).LlLI1() & ViewCompat.MEASURED_SIZE_MASK));
        IL1Iii iL1Iii = this.f2303L11I;
        if (iL1Iii != null) {
            this.f23384ILil.setColorFilter((ColorFilter) iL1Iii.mo16391IiL());
        }
        IL1Iii iL1Iii2 = this.f23383ILL;
        if (iL1Iii2 != null) {
            float fFloatValue = ((Float) iL1Iii2.mo16391IiL()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f23384ILil.setMaskFilter(null);
            } else if (fFloatValue != this.f2302Ll1) {
                this.f23384ILil.setMaskFilter(this.f23381I1I.I11L(fFloatValue));
            }
            this.f2302Ll1 = fFloatValue;
        }
        I1I i1i = this.f2305lIiI;
        if (i1i != null) {
            i1i.IL1Iii(this.f23384ILil);
        }
        this.f23382IL1Iii.reset();
        for (int i2 = 0; i2 < this.f2306lLi1LL.size(); i2++) {
            this.f23382IL1Iii.addPath(((InterfaceC1305ILl) this.f2306lLi1LL.get(i2)).getPath(), matrix);
        }
        canvas.drawPath(this.f23382IL1Iii, this.f23384ILil);
        com.airbnb.lottie.I1I.ILil("FillContent#draw");
    }

    @Override // p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        this.f23382IL1Iii.reset();
        for (int i = 0; i < this.f2306lLi1LL.size(); i++) {
            this.f23382IL1Iii.addPath(((InterfaceC1305ILl) this.f2306lLi1LL.get(i)).getPath(), matrix);
        }
        this.f23382IL1Iii.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        this.f2307il.invalidateSelf();
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f2300IL;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, iIlLiL.I1I i1i) {
        I1I i1i2;
        I1I i1i3;
        I1I i1i4;
        I1I i1i5;
        I1I i1i6;
        if (obj == L1l.f24573IL1Iii) {
            this.f2304iILLL1.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f3587IL) {
            this.f2301IiL.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f3586IIi) {
            IL1Iii iL1Iii = this.f2303L11I;
            if (iL1Iii != null) {
                this.f23381I1I.m3724(iL1Iii);
            }
            if (i1i == null) {
                this.f2303L11I = null;
                return;
            }
            lIlii lilii = new lIlii(i1i);
            this.f2303L11I = lilii;
            lilii.IL1Iii(this);
            this.f23381I1I.m3713L11I(this.f2303L11I);
            return;
        }
        if (obj == L1l.f3605il) {
            IL1Iii iL1Iii2 = this.f23383ILL;
            if (iL1Iii2 != null) {
                iL1Iii2.m16389ILl(i1i);
                return;
            }
            lIlii lilii2 = new lIlii(i1i);
            this.f23383ILL = lilii2;
            lilii2.IL1Iii(this);
            this.f23381I1I.m3713L11I(this.f23383ILL);
            return;
        }
        if (obj == L1l.f24576Ilil && (i1i6 = this.f2305lIiI) != null) {
            i1i6.ILil(i1i);
            return;
        }
        if (obj == L1l.f24582llI && (i1i5 = this.f2305lIiI) != null) {
            i1i5.m16387lLi1LL(i1i);
            return;
        }
        if (obj == L1l.f3598l1IIi1 && (i1i4 = this.f2305lIiI) != null) {
            i1i4.I1I(i1i);
            return;
        }
        if (obj == L1l.f3593L1l && (i1i3 = this.f2305lIiI) != null) {
            i1i3.Ilil(i1i);
        } else {
            if (obj != L1l.f3604iILLl || (i1i2 = this.f2305lIiI) == null) {
                return;
            }
            i1i2.m16386iILLL1(i1i);
        }
    }

    public IiL(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, ILL ill) {
        Path path = new Path();
        this.f23382IL1Iii = path;
        this.f23384ILil = new p032IiL.IL1Iii(1);
        this.f2306lLi1LL = new ArrayList();
        this.f23381I1I = iL1Iii;
        this.f2300IL = ill.m341IL();
        this.f23385Ilil = ill.m342lLi1LL();
        this.f2307il = c1750LLlI1;
        if (iL1Iii.mo2380lL() != null) {
            IL1Iii IL1Iii2 = iL1Iii.mo2380lL().IL1Iii().IL1Iii();
            this.f23383ILL = IL1Iii2;
            IL1Iii2.IL1Iii(this);
            iL1Iii.m3713L11I(this.f23383ILL);
        }
        if (iL1Iii.llliI() != null) {
            this.f2305lIiI = new I1I(this, iL1Iii, iL1Iii.llliI());
        }
        if (ill.ILil() != null && ill.Ilil() != null) {
            path.setFillType(ill.I1I());
            IL1Iii IL1Iii3 = ill.ILil().IL1Iii();
            this.f2304iILLL1 = IL1Iii3;
            IL1Iii3.IL1Iii(this);
            iL1Iii.m3713L11I(IL1Iii3);
            IL1Iii IL1Iii4 = ill.Ilil().IL1Iii();
            this.f2301IiL = IL1Iii4;
            IL1Iii4.IL1Iii(this);
            iL1Iii.m3713L11I(IL1Iii4);
            return;
        }
        this.f2304iILLL1 = null;
        this.f2301IiL = null;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2719iILLL1(IL il2, int i, List list, IL il3) {
        AbstractC3359il.ILL(il2, i, list, il3, this);
    }
}
