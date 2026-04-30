package p014ILl;

import android.graphics.PointF;
import iIi1.AbstractC3359il;
import iIi1.iILLL1;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p070Ll1.IL1Iii;

/* JADX INFO: renamed from: IL丨丨l.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C1166il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f21403I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f21404IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public PointF f21405ILil;

    public C1166il(PointF pointF, boolean z, List list) {
        this.f21405ILil = pointF;
        this.f21403I1I = z;
        this.f21404IL1Iii = new ArrayList(list);
    }

    public void I1I(C1166il c1166il, C1166il c1166il2, float f) {
        if (this.f21405ILil == null) {
            this.f21405ILil = new PointF();
        }
        this.f21403I1I = c1166il.m357IL() || c1166il2.m357IL();
        if (c1166il.IL1Iii().size() != c1166il2.IL1Iii().size()) {
            iILLL1.I1I("Curves must have the same number of control points. Shape 1: " + c1166il.IL1Iii().size() + "\tShape 2: " + c1166il2.IL1Iii().size());
        }
        int iMin = Math.min(c1166il.IL1Iii().size(), c1166il2.IL1Iii().size());
        if (this.f21404IL1Iii.size() < iMin) {
            for (int size = this.f21404IL1Iii.size(); size < iMin; size++) {
                this.f21404IL1Iii.add(new IL1Iii());
            }
        } else if (this.f21404IL1Iii.size() > iMin) {
            for (int size2 = this.f21404IL1Iii.size() - 1; size2 >= iMin; size2--) {
                List list = this.f21404IL1Iii;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFILil = c1166il.ILil();
        PointF pointFILil2 = c1166il2.ILil();
        m358lLi1LL(AbstractC3359il.m10141L11I(pointFILil.x, pointFILil2.x, f), AbstractC3359il.m10141L11I(pointFILil.y, pointFILil2.y, f));
        for (int size3 = this.f21404IL1Iii.size() - 1; size3 >= 0; size3--) {
            IL1Iii iL1Iii = (IL1Iii) c1166il.IL1Iii().get(size3);
            IL1Iii iL1Iii2 = (IL1Iii) c1166il2.IL1Iii().get(size3);
            PointF pointFIL1Iii = iL1Iii.IL1Iii();
            PointF pointFILil3 = iL1Iii.ILil();
            PointF pointFI1I = iL1Iii.I1I();
            PointF pointFIL1Iii2 = iL1Iii2.IL1Iii();
            PointF pointFILil4 = iL1Iii2.ILil();
            PointF pointFI1I2 = iL1Iii2.I1I();
            ((IL1Iii) this.f21404IL1Iii.get(size3)).m2711IL(AbstractC3359il.m10141L11I(pointFIL1Iii.x, pointFIL1Iii2.x, f), AbstractC3359il.m10141L11I(pointFIL1Iii.y, pointFIL1Iii2.y, f));
            ((IL1Iii) this.f21404IL1Iii.get(size3)).Ilil(AbstractC3359il.m10141L11I(pointFILil3.x, pointFILil4.x, f), AbstractC3359il.m10141L11I(pointFILil3.y, pointFILil4.y, f));
            ((IL1Iii) this.f21404IL1Iii.get(size3)).m2712lLi1LL(AbstractC3359il.m10141L11I(pointFI1I.x, pointFI1I2.x, f), AbstractC3359il.m10141L11I(pointFI1I.y, pointFI1I2.y, f));
        }
    }

    public List IL1Iii() {
        return this.f21404IL1Iii;
    }

    public PointF ILil() {
        return this.f21405ILil;
    }

    public void Ilil(boolean z) {
        this.f21403I1I = z;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m357IL() {
        return this.f21403I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m358lLi1LL(float f, float f2) {
        if (this.f21405ILil == null) {
            this.f21405ILil = new PointF();
        }
        this.f21405ILil.set(f, f2);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f21404IL1Iii.size() + "closed=" + this.f21403I1I + AbstractJsonLexerKt.END_OBJ;
    }

    public C1166il() {
        this.f21404IL1Iii = new ArrayList();
    }
}
