package p126i1;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: renamed from: i丨1.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iILLL1 implements LineHeightSpan {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Float f30702IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Integer f30703ILil;

    public iILLL1(Float f) {
        this.f30702IL1Iii = f;
        this.f30703ILil = null;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int iAbs = Math.abs(fontMetricsInt.descent - fontMetricsInt.ascent);
        Float f = this.f30702IL1Iii;
        if (f != null) {
            iAbs = (int) (iAbs * f.floatValue());
        } else {
            Integer num = this.f30703ILil;
            if (num != null) {
                iAbs = num.intValue();
            }
        }
        fontMetricsInt.descent = fontMetricsInt.ascent + iAbs;
    }

    public iILLL1(Integer num) {
        this.f30703ILil = num;
        this.f30702IL1Iii = null;
    }
}
