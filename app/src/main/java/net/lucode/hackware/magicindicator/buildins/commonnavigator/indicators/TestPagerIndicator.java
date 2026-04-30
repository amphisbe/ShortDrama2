package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import java.util.List;
import p1901II1L.IL1Iii;
import p253lIL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class TestPagerIndicator extends View implements I1I {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public RectF f18063IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f18064L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public RectF f18065LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Paint f18066ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public List f18067lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f18068;

    @Override // p253lIL.I1I
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p253lIL.I1I
    public void onPageSelected(int i) {
    }

    private void ILil(Context context) {
        Paint paint = new Paint(1);
        this.f18066ill = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f18068 = SupportMenu.CATEGORY_MASK;
        this.f18064L11 = -16711936;
    }

    @Override // p253lIL.I1I
    public void IL1Iii(List list) {
        this.f18067lliiI1 = list;
    }

    public int getInnerRectColor() {
        return this.f18064L11;
    }

    public int getOutRectColor() {
        return this.f18068;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f18066ill.setColor(this.f18068);
        canvas.drawRect(this.f18065LlIl, this.f18066ill);
        this.f18066ill.setColor(this.f18064L11);
        canvas.drawRect(this.f18063IIiI, this.f18066ill);
    }

    @Override // p253lIL.I1I
    public void onPageScrolled(int i, float f, int i2) {
        List list = this.f18067lliiI1;
        if (list == null || list.isEmpty()) {
            return;
        }
        IL1Iii IL1Iii2 = i11lLl.IL1Iii.IL1Iii(this.f18067lliiI1, i);
        IL1Iii IL1Iii3 = i11lLl.IL1Iii.IL1Iii(this.f18067lliiI1, i + 1);
        RectF rectF = this.f18065LlIl;
        rectF.left = IL1Iii2.f33013IL1Iii + ((IL1Iii3.f33013IL1Iii - r1) * f);
        rectF.top = IL1Iii2.f33014ILil + ((IL1Iii3.f33014ILil - r1) * f);
        rectF.right = IL1Iii2.f33012I1I + ((IL1Iii3.f33012I1I - r1) * f);
        rectF.bottom = IL1Iii2.f19175IL + ((IL1Iii3.f19175IL - r1) * f);
        RectF rectF2 = this.f18063IIiI;
        rectF2.left = IL1Iii2.f33015Ilil + ((IL1Iii3.f33015Ilil - r1) * f);
        rectF2.top = IL1Iii2.f19178lLi1LL + ((IL1Iii3.f19178lLi1LL - r1) * f);
        rectF2.right = IL1Iii2.f19177iILLL1 + ((IL1Iii3.f19177iILLL1 - r1) * f);
        rectF2.bottom = IL1Iii2.f19176IiL + ((IL1Iii3.f19176IiL - r7) * f);
        invalidate();
    }

    public void setInnerRectColor(int i) {
        this.f18064L11 = i;
    }

    public void setOutRectColor(int i) {
        this.f18068 = i;
    }

    public TestPagerIndicator(Context context) {
        super(context);
        this.f18065LlIl = new RectF();
        this.f18063IIiI = new RectF();
        ILil(context);
    }
}
