package github.xuqk.kdtablayout;

import android.animation.TypeEvaluator;
import android.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J%\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0016"}, d2 = {"Lgithub/xuqk/kdtablayout/HsvEvaluator;", "Landroid/animation/TypeEvaluator;", "", "()V", "endHsv", "", "getEndHsv", "()[F", "setEndHsv", "([F)V", "outHsv", "getOutHsv", "setOutHsv", "startHsv", "getStartHsv", "setStartHsv", "evaluate", "fraction", "", "startValue", "endValue", "(FII)Ljava/lang/Integer;", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HsvEvaluator implements TypeEvaluator<Integer> {

    @NotNull
    private float[] startHsv = new float[3];

    @NotNull
    private float[] endHsv = new float[3];

    @NotNull
    private float[] outHsv = new float[3];

    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ Integer evaluate(float f, Integer num, Integer num2) {
        return evaluate(f, num.intValue(), num2.intValue());
    }

    @NotNull
    public Integer evaluate(float fraction, int startValue, int endValue) {
        Color.colorToHSV(startValue, this.startHsv);
        Color.colorToHSV(endValue, this.endHsv);
        float[] fArr = this.endHsv;
        float f = fArr[0];
        float[] fArr2 = this.startHsv;
        float f2 = fArr2[0];
        if (f - f2 > 180.0f) {
            fArr[0] = f - 360;
        } else if (f - f2 < -180.0f) {
            fArr[0] = f + 360;
        }
        float[] fArr3 = this.outHsv;
        float f3 = fArr2[0];
        float f4 = f3 + ((fArr[0] - f3) * fraction);
        fArr3[0] = f4;
        if (f4 > 360.0f) {
            fArr3[0] = f4 - 360;
        } else if (f4 < 0.0f) {
            fArr3[0] = f4 + 360;
        }
        float f5 = fArr2[1];
        fArr3[1] = f5 + ((fArr[1] - f5) * fraction);
        float f6 = fArr2[2];
        fArr3[2] = f6 + ((fArr[2] - f6) * fraction);
        return Integer.valueOf(Color.HSVToColor((int) ((startValue >>> 24) + (((endValue >>> 24) - r9) * fraction)), fArr3));
    }

    @NotNull
    public final float[] getEndHsv() {
        return this.endHsv;
    }

    @NotNull
    public final float[] getOutHsv() {
        return this.outHsv;
    }

    @NotNull
    public final float[] getStartHsv() {
        return this.startHsv;
    }

    public final void setEndHsv(@NotNull float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.endHsv = fArr;
    }

    public final void setOutHsv(@NotNull float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.outHsv = fArr;
    }

    public final void setStartHsv(@NotNull float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.startHsv = fArr;
    }
}
