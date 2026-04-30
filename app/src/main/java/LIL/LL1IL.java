package Lil;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.model.layer.IL1Iii;
import com.airbnb.lottie.model.layer.ILil;
import com.airbnb.lottie.model.layer.Layer;
import java.util.Collections;
import java.util.List;
import p014ILl.Ll1;
import p075L11I.IL;
import p173llL1ii.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LL1IL extends IL1Iii {

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final IL f1888L111;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final ILil f1889LLlI1;

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    public void iIlLiL(Canvas canvas, Matrix matrix, int i) {
        this.f1888L111.I1I(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    public void llI(p070Ll1.IL il2, int i, List list, p070Ll1.IL il3) {
        this.f1888L111.mo2719iILLL1(il2, i, list, il3);
    }

    public LL1IL(C1750LLlI1 c1750LLlI1, Layer layer, ILil iLil) {
        super(c1750LLlI1, layer);
        this.f1889LLlI1 = iLil;
        IL il2 = new IL(c1750LLlI1, this, new Ll1("__container", layer.m3728ILl(), false));
        this.f1888L111 = il2;
        List list = Collections.EMPTY_LIST;
        il2.Ilil(list, list);
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        super.IL1Iii(rectF, matrix, z);
        this.f1888L111.IL1Iii(rectF, this.f24648Lil, z);
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    public ILL llliI() {
        ILL illLlliI = super.llliI();
        if (illLlliI != null) {
            return illLlliI;
        }
        return this.f1889LLlI1.llliI();
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public p014ILl.IL1Iii mo2380lL() {
        p014ILl.IL1Iii iL1IiiMo2380lL = super.mo2380lL();
        if (iL1IiiMo2380lL != null) {
            return iL1IiiMo2380lL;
        }
        return this.f1889LLlI1.mo2380lL();
    }
}
