package p126i1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import com.thinkup.core.common.n.mo;

/* JADX INFO: renamed from: i丨1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lLi1LL implements LeadingMarginSpan {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f30704IL1Iii;

    public lLi1LL() {
        this.f30704IL1Iii = -1;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        if (((Spanned) charSequence).getSpanStart(this) == i6) {
            Paint.Style style = paint.getStyle();
            paint.setStyle(Paint.Style.FILL);
            if (this.f30704IL1Iii != -1) {
                canvas.drawText(this.f30704IL1Iii + mo.ono, i + i2, i4, paint);
            } else {
                canvas.drawText("•", i + i2, i4, paint);
            }
            paint.setStyle(style);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return this.f30704IL1Iii != -1 ? 20 : 16;
    }

    public lLi1LL(int i) {
        this.f30704IL1Iii = i;
    }
}
