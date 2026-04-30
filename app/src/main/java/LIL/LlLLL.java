package Lil;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.C0135;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import com.airbnb.lottie.model.layer.IL1Iii;
import com.airbnb.lottie.model.layer.Layer;
import iIi1.ILL;
import iIlLiL.I1I;
import p247il.lIlii;

/* JADX INFO: renamed from: Lil.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLLL extends IL1Iii {

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final Paint f1890L111;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public p247il.IL1Iii f1891L1l;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public p247il.IL1Iii f1892l1IIi1;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public final C0135 f23038llI;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final Rect f1893;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final Rect f1894LLlI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Bitmap m2381() {
        Bitmap bitmap;
        p247il.IL1Iii iL1Iii = this.f1891L1l;
        if (iL1Iii != null && (bitmap = (Bitmap) iL1Iii.mo16391IiL()) != null) {
            return bitmap;
        }
        Bitmap bitmapLL1IL = this.f24649LlLI1.LL1IL(this.f3666llL1ii.m3734lIiI());
        if (bitmapLL1IL != null) {
            return bitmapLL1IL;
        }
        C0135 c0135 = this.f23038llI;
        if (c0135 != null) {
            return c0135.IL1Iii();
        }
        return null;
    }

    public LlLLL(C1750LLlI1 c1750LLlI1, Layer layer) {
        super(c1750LLlI1, layer);
        this.f1890L111 = new p032IiL.IL1Iii(3);
        this.f1894LLlI1 = new Rect();
        this.f1893 = new Rect();
        this.f23038llI = c1750LLlI1.m3778IIi(layer.m3734lIiI());
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        super.IL1Iii(rectF, matrix, z);
        if (this.f23038llI != null) {
            float fIlil = ILL.Ilil();
            rectF.set(0.0f, 0.0f, this.f23038llI.Ilil() * fIlil, this.f23038llI.I1I() * fIlil);
            this.f24648Lil.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    public void iIlLiL(Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmapM2381 = m2381();
        if (bitmapM2381 != null && !bitmapM2381.isRecycled() && this.f23038llI != null) {
            float fIlil = ILL.Ilil();
            this.f1890L111.setAlpha(i);
            p247il.IL1Iii iL1Iii = this.f1892l1IIi1;
            if (iL1Iii != null) {
                this.f1890L111.setColorFilter((ColorFilter) iL1Iii.mo16391IiL());
            }
            canvas.save();
            canvas.concat(matrix);
            this.f1894LLlI1.set(0, 0, bitmapM2381.getWidth(), bitmapM2381.getHeight());
            if (this.f24649LlLI1.m3782LIll()) {
                this.f1893.set(0, 0, (int) (this.f23038llI.Ilil() * fIlil), (int) (this.f23038llI.I1I() * fIlil));
            } else {
                this.f1893.set(0, 0, (int) (bitmapM2381.getWidth() * fIlil), (int) (bitmapM2381.getHeight() * fIlil));
            }
            canvas.drawBitmap(bitmapM2381, this.f1894LLlI1, this.f1893, this.f1890L111);
            canvas.restore();
        }
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, I1I i1i) {
        super.mo2379lLi1LL(obj, i1i);
        if (obj == L1l.f3586IIi) {
            if (i1i == null) {
                this.f1892l1IIi1 = null;
                return;
            } else {
                this.f1892l1IIi1 = new lIlii(i1i);
                return;
            }
        }
        if (obj == L1l.f3611) {
            if (i1i == null) {
                this.f1891L1l = null;
            } else {
                this.f1891L1l = new lIlii(i1i);
            }
        }
    }
}
