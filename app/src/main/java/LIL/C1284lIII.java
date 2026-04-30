package Lil;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.model.layer.IL1Iii;
import com.airbnb.lottie.model.layer.Layer;

/* JADX INFO: renamed from: Lil.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C1284lIII extends IL1Iii {
    @Override // com.airbnb.lottie.model.layer.IL1Iii
    public void iIlLiL(Canvas canvas, Matrix matrix, int i) {
    }

    public C1284lIII(C1750LLlI1 c1750LLlI1, Layer layer) {
        super(c1750LLlI1, layer);
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        super.IL1Iii(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
