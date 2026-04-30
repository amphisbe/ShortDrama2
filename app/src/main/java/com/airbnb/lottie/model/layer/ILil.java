package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.I1I;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.L1l;
import com.airbnb.lottie.model.layer.Layer;
import iIi1.ILL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p070Ll1.IL;
import p152lIiI.iILLL1;
import p247il.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ILil extends com.airbnb.lottie.model.layer.IL1Iii {

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public p247il.IL1Iii f3672L111;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public boolean f3673L1l;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final Paint f3674l1IIi1;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public final RectF f24655llI;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final RectF f3675;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final List f3676LLlI1;

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    public void llI(IL il2, int i, List list, IL il3) {
        for (int i2 = 0; i2 < this.f3676LLlI1.size(); i2++) {
            ((com.airbnb.lottie.model.layer.IL1Iii) this.f3676LLlI1.get(i2)).mo2719iILLL1(il2, i, list, il3);
        }
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f24656IL1Iii;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f24656IL1Iii = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24656IL1Iii[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    public void iIlLiL(Canvas canvas, Matrix matrix, int i) {
        I1I.IL1Iii("CompositionLayer#draw");
        this.f24655llI.set(0.0f, 0.0f, this.f3666llL1ii.m3731Ll1(), this.f3666llL1ii.ILL());
        matrix.mapRect(this.f24655llI);
        boolean z = this.f24649LlLI1.m3793ili11() && this.f3676LLlI1.size() > 1 && i != 255;
        if (z) {
            this.f3674l1IIi1.setAlpha(i);
            ILL.m10118lIiI(canvas, this.f24655llI, this.f3674l1IIi1);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.f3676LLlI1.size() - 1; size >= 0; size--) {
            if (((this.f3673L1l || !"__container".equals(this.f3666llL1ii.m3732L11I())) && !this.f24655llI.isEmpty()) ? canvas.clipRect(this.f24655llI) : true) {
                ((com.airbnb.lottie.model.layer.IL1Iii) this.f3676LLlI1.get(size)).I1I(canvas, matrix, i);
            }
        }
        canvas.restore();
        I1I.ILil("CompositionLayer#draw");
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m3727(boolean z) {
        this.f3673L1l = z;
    }

    public ILil(C1750LLlI1 c1750LLlI1, Layer layer, List list, L11I l11i) {
        int i;
        com.airbnb.lottie.model.layer.IL1Iii iL1Iii;
        super(c1750LLlI1, layer);
        this.f3676LLlI1 = new ArrayList();
        this.f3675 = new RectF();
        this.f24655llI = new RectF();
        this.f3674l1IIi1 = new Paint();
        this.f3673L1l = true;
        iILLL1 iilll1I11li1 = layer.I11li1();
        if (iilll1I11li1 != null) {
            p247il.IL1Iii IL1Iii2 = iilll1I11li1.IL1Iii();
            this.f3672L111 = IL1Iii2;
            m3713L11I(IL1Iii2);
            this.f3672L111.IL1Iii(this);
        } else {
            this.f3672L111 = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(l11i.ILL().size());
        int size = list.size() - 1;
        com.airbnb.lottie.model.layer.IL1Iii iL1Iii2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = (Layer) list.get(size);
            com.airbnb.lottie.model.layer.IL1Iii iL1IiiI11li1 = com.airbnb.lottie.model.layer.IL1Iii.I11li1(this, layer2, c1750LLlI1, l11i);
            if (iL1IiiI11li1 != null) {
                longSparseArray.put(iL1IiiI11li1.m3723l().m3729IL(), iL1IiiI11li1);
                if (iL1Iii2 != null) {
                    iL1Iii2.m3716l1IIi1(iL1IiiI11li1);
                    iL1Iii2 = null;
                } else {
                    this.f3676LLlI1.add(0, iL1IiiI11li1);
                    int i2 = IL1Iii.f24656IL1Iii[layer2.m3730IiL().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        iL1Iii2 = iL1IiiI11li1;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            com.airbnb.lottie.model.layer.IL1Iii iL1Iii3 = (com.airbnb.lottie.model.layer.IL1Iii) longSparseArray.get(longSparseArray.keyAt(i));
            if (iL1Iii3 != null && (iL1Iii = (com.airbnb.lottie.model.layer.IL1Iii) longSparseArray.get(iL1Iii3.m3723l().m3738il())) != null) {
                iL1Iii3.m3721iILLl(iL1Iii);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        super.IL1Iii(rectF, matrix, z);
        for (int size = this.f3676LLlI1.size() - 1; size >= 0; size--) {
            this.f3675.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((com.airbnb.lottie.model.layer.IL1Iii) this.f3676LLlI1.get(size)).IL1Iii(this.f3675, this.f24648Lil, true);
            rectF.union(this.f3675);
        }
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    /* JADX INFO: renamed from: I丨Ii */
    public void mo3708IIi(float f) {
        super.mo3708IIi(f);
        if (this.f3672L111 != null) {
            f = ((((Float) this.f3672L111.mo16391IiL()).floatValue() * this.f3666llL1ii.ILil().m3655L11I()) - this.f3666llL1ii.ILil().LlLI1()) / (this.f24649LlLI1.m3814LLlI1().Ilil() + 0.01f);
        }
        if (this.f3672L111 == null) {
            f -= this.f3666llL1ii.m3735lIlii();
        }
        if (this.f3666llL1ii.m3739lL() != 0.0f && !"__container".equals(this.f3666llL1ii.m3732L11I())) {
            f /= this.f3666llL1ii.m3739lL();
        }
        for (int size = this.f3676LLlI1.size() - 1; size >= 0; size--) {
            ((com.airbnb.lottie.model.layer.IL1Iii) this.f3676LLlI1.get(size)).mo3708IIi(f);
        }
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    /* JADX INFO: renamed from: L丨1l */
    public void mo3712L1l(boolean z) {
        super.mo3712L1l(z);
        Iterator it = this.f3676LLlI1.iterator();
        while (it.hasNext()) {
            ((com.airbnb.lottie.model.layer.IL1Iii) it.next()).mo3712L1l(z);
        }
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, iIlLiL.I1I i1i) {
        super.mo2379lLi1LL(obj, i1i);
        if (obj == L1l.f3609LLlI1) {
            if (i1i == null) {
                p247il.IL1Iii iL1Iii = this.f3672L111;
                if (iL1Iii != null) {
                    iL1Iii.m16389ILl(null);
                    return;
                }
                return;
            }
            lIlii lilii = new lIlii(i1i);
            this.f3672L111 = lilii;
            lilii.IL1Iii(this);
            m3713L11I(this.f3672L111);
        }
    }
}
