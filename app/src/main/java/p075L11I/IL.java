package p075L11I;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C1750LLlI1;
import iIi1.ILL;
import java.util.ArrayList;
import java.util.List;
import p014ILl.I1I;
import p014ILl.Ll1;
import p070Ll1.lLi1LL;
import p247il.IL1Iii;
import p247il.llL1ii;

/* JADX INFO: renamed from: L丨1丨1丨I.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL implements lLi1LL, InterfaceC1305ILl, IL1Iii.ILil, lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Matrix f23376I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Paint f23377IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public llL1ii f23378ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final RectF f23379ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final RectF f23380Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Path f2294IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final List f2295IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final C1750LLlI1 f2296L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f2297iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f2298lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List f2299il;

    public IL(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, Ll1 ll1) {
        this(c1750LLlI1, iL1Iii, ll1.I1I(), ll1.m348IL(), ILil(c1750LLlI1, iL1Iii, ll1.ILil()), m2757L11I(ll1.ILil()));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static p152lIiI.llL1ii m2757L11I(List list) {
        for (int i = 0; i < list.size(); i++) {
            I1I i1i = (I1I) list.get(i);
            if (i1i instanceof p152lIiI.llL1ii) {
                return (p152lIiI.llL1ii) i1i;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m2758Ll1() {
        int i = 0;
        for (int i2 = 0; i2 < this.f2295IiL.size(); i2++) {
            if ((this.f2295IiL.get(i2) instanceof lLi1LL) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public static List ILil(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            I1I i1iIL1Iii = ((I1I) list.get(i)).IL1Iii(c1750LLlI1, iL1Iii);
            if (i1iIL1Iii != null) {
                arrayList.add(i1iIL1Iii);
            }
        }
        return arrayList;
    }

    @Override // p075L11I.lLi1LL
    public void I1I(Canvas canvas, Matrix matrix, int i) {
        if (this.f2297iILLL1) {
            return;
        }
        this.f23376I1I.set(matrix);
        llL1ii lll1ii = this.f23378ILL;
        if (lll1ii != null) {
            this.f23376I1I.preConcat(lll1ii.m16416lLi1LL());
            i = (int) (((((this.f23378ILL.m16413IiL() == null ? 100 : ((Integer) this.f23378ILL.m16413IiL().mo16391IiL()).intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.f2296L11I.m3793ili11() && m2758Ll1() && i != 255;
        if (z) {
            this.f23379ILil.set(0.0f, 0.0f, 0.0f, 0.0f);
            IL1Iii(this.f23379ILil, this.f23376I1I, true);
            this.f23377IL1Iii.setAlpha(i);
            ILL.m10118lIiI(canvas, this.f23379ILil, this.f23377IL1Iii);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.f2295IiL.size() - 1; size >= 0; size--) {
            Object obj = this.f2295IiL.get(size);
            if (obj instanceof lLi1LL) {
                ((lLi1LL) obj).I1I(canvas, this.f23376I1I, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        this.f23376I1I.set(matrix);
        llL1ii lll1ii = this.f23378ILL;
        if (lll1ii != null) {
            this.f23376I1I.preConcat(lll1ii.m16416lLi1LL());
        }
        this.f23380Ilil.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f2295IiL.size() - 1; size >= 0; size--) {
            I1I i1i = (I1I) this.f2295IiL.get(size);
            if (i1i instanceof lLi1LL) {
                ((lLi1LL) i1i).IL1Iii(this.f23380Ilil, this.f23376I1I, z);
                rectF.union(this.f23380Ilil);
            }
        }
    }

    public Matrix ILL() {
        llL1ii lll1ii = this.f23378ILL;
        if (lll1ii != null) {
            return lll1ii.m16416lLi1LL();
        }
        this.f23376I1I.reset();
        return this.f23376I1I;
    }

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f2295IiL.size());
        arrayList.addAll(list);
        for (int size = this.f2295IiL.size() - 1; size >= 0; size--) {
            I1I i1i = (I1I) this.f2295IiL.get(size);
            i1i.Ilil(arrayList, this.f2295IiL.subList(0, size));
            arrayList.add(i1i);
        }
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        this.f2296L11I.invalidateSelf();
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f2298lLi1LL;
    }

    @Override // p075L11I.InterfaceC1305ILl
    public Path getPath() {
        this.f23376I1I.reset();
        llL1ii lll1ii = this.f23378ILL;
        if (lll1ii != null) {
            this.f23376I1I.set(lll1ii.m16416lLi1LL());
        }
        this.f2294IL.reset();
        if (this.f2297iILLL1) {
            return this.f2294IL;
        }
        for (int size = this.f2295IiL.size() - 1; size >= 0; size--) {
            I1I i1i = (I1I) this.f2295IiL.get(size);
            if (i1i instanceof InterfaceC1305ILl) {
                this.f2294IL.addPath(((InterfaceC1305ILl) i1i).getPath(), this.f23376I1I);
            }
        }
        return this.f2294IL;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, iIlLiL.I1I i1i) {
        llL1ii lll1ii = this.f23378ILL;
        if (lll1ii != null) {
            lll1ii.I1I(obj, i1i);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m2759il() {
        if (this.f2299il == null) {
            this.f2299il = new ArrayList();
            for (int i = 0; i < this.f2295IiL.size(); i++) {
                I1I i1i = (I1I) this.f2295IiL.get(i);
                if (i1i instanceof InterfaceC1305ILl) {
                    this.f2299il.add((InterfaceC1305ILl) i1i);
                }
            }
        }
        return this.f2299il;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2719iILLL1(p070Ll1.IL il2, int i, List list, p070Ll1.IL il3) {
        if (il2.m2717iILLL1(getName(), i) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                il3 = il3.IL1Iii(getName());
                if (il2.I1I(getName(), i)) {
                    list.add(il3.m2716L11I(this));
                }
            }
            if (il2.m2715IiL(getName(), i)) {
                int iIlil = i + il2.Ilil(getName(), i);
                for (int i2 = 0; i2 < this.f2295IiL.size(); i2++) {
                    I1I i1i = (I1I) this.f2295IiL.get(i2);
                    if (i1i instanceof lLi1LL) {
                        ((lLi1LL) i1i).mo2719iILLL1(il2, iIlil, list, il3);
                    }
                }
            }
        }
    }

    public IL(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, String str, boolean z, List list, p152lIiI.llL1ii lll1ii) {
        this.f23377IL1Iii = new p032IiL.IL1Iii();
        this.f23379ILil = new RectF();
        this.f23376I1I = new Matrix();
        this.f2294IL = new Path();
        this.f23380Ilil = new RectF();
        this.f2298lLi1LL = str;
        this.f2296L11I = c1750LLlI1;
        this.f2297iILLL1 = z;
        this.f2295IiL = list;
        if (lll1ii != null) {
            llL1ii lll1iiILil = lll1ii.ILil();
            this.f23378ILL = lll1iiILil;
            lll1iiILil.IL1Iii(iL1Iii);
            this.f23378ILL.ILil(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            I1I i1i = (I1I) list.get(size);
            if (i1i instanceof ILL) {
                arrayList.add((ILL) i1i);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((ILL) arrayList.get(size2)).ILil(list.listIterator(list.size()));
        }
    }
}
