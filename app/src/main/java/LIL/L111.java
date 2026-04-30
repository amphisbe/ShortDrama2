package Lil;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import com.airbnb.lottie.model.layer.IL1Iii;
import com.airbnb.lottie.model.layer.Layer;
import iIlLiL.I1I;
import p247il.lIlii;

/* JADX INFO: renamed from: Lil.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class L111 extends IL1Iii {

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final RectF f1883L111;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public p247il.IL1Iii f1884L1l;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final Layer f1885l1IIi1;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public final Path f23037llI;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final float[] f1886;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final Paint f1887LLlI1;

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    public void iIlLiL(Canvas canvas, Matrix matrix, int i) {
        int iAlpha = Color.alpha(this.f1885l1IIi1.Lil());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (this.f24652llliI.m16413IiL() == null ? 100 : ((Integer) this.f24652llliI.m16413IiL().mo16391IiL()).intValue())) / 100.0f) * 255.0f);
        this.f1887LLlI1.setAlpha(iIntValue);
        p247il.IL1Iii iL1Iii = this.f1884L1l;
        if (iL1Iii != null) {
            this.f1887LLlI1.setColorFilter((ColorFilter) iL1Iii.mo16391IiL());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f1886;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f1885l1IIi1.m3736llL1ii();
            float[] fArr2 = this.f1886;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f1885l1IIi1.m3736llL1ii();
            this.f1886[5] = this.f1885l1IIi1.LlLI1();
            float[] fArr3 = this.f1886;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f1885l1IIi1.LlLI1();
            matrix.mapPoints(this.f1886);
            this.f23037llI.reset();
            Path path = this.f23037llI;
            float[] fArr4 = this.f1886;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f23037llI;
            float[] fArr5 = this.f1886;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f23037llI;
            float[] fArr6 = this.f1886;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f23037llI;
            float[] fArr7 = this.f1886;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f23037llI;
            float[] fArr8 = this.f1886;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f23037llI.close();
            canvas.drawPath(this.f23037llI, this.f1887LLlI1);
        }
    }

    public L111(C1750LLlI1 c1750LLlI1, Layer layer) {
        super(c1750LLlI1, layer);
        this.f1883L111 = new RectF();
        p032IiL.IL1Iii iL1Iii = new p032IiL.IL1Iii();
        this.f1887LLlI1 = iL1Iii;
        this.f1886 = new float[8];
        this.f23037llI = new Path();
        this.f1885l1IIi1 = layer;
        iL1Iii.setAlpha(0);
        iL1Iii.setStyle(Paint.Style.FILL);
        iL1Iii.setColor(layer.Lil());
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        super.IL1Iii(rectF, matrix, z);
        this.f1883L111.set(0.0f, 0.0f, this.f1885l1IIi1.m3736llL1ii(), this.f1885l1IIi1.LlLI1());
        this.f24648Lil.mapRect(this.f1883L111);
        rectF.set(this.f1883L111);
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo2379lLi1LL(Object obj, I1I i1i) {
        super.mo2379lLi1LL(obj, i1i);
        if (obj == L1l.f3586IIi) {
            if (i1i == null) {
                this.f1884L1l = null;
            } else {
                this.f1884L1l = new lIlii(i1i);
            }
        }
    }
}
