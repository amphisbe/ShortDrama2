package com.novelah.page.read;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.lLi1LL;
import com.novelah.App;
import com.novelah.net.response.NovelBean;
import com.ruite.ad.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class BackGroundView extends View {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f27917I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f9158I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f9159IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public TextPaint f9160ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public Paint f9161I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f9162L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public TxtChapter f27918L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f9163LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f27919LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f9164LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public TextPaint f9165LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f27920i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f27921iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f9166iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f27922iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public List f9167iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public String f9168iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public TextPaint f9169ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextPaint f9170ill;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public li1Ii1i f27923lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f9171lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f9172li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public NovelBean f9173i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f9174;

    public BackGroundView(Context context) {
        super(context);
        this.f9167iILilI = new ArrayList();
        ILil();
    }

    public void I1I(NovelBean novelBean, TxtChapter txtChapter, li1Ii1i li1ii1i) {
        this.f9173i11i = novelBean;
        this.f27918L1iI1 = txtChapter;
        this.f27923lL = li1ii1i;
        if (txtChapter != null) {
            this.f9168iiIIi11 = txtChapter.f28035I1I;
        }
        this.f27921iI = LL1IL.ILil().f9300lL;
        this.f9163LIl = LL1IL.ILil().f28009llliI;
        invalidate();
    }

    public final void IL1Iii(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        if (this.f9173i11i.getChapterTotalNum() > 0) {
            float f = 0;
            float fIL1Iii = (f - this.f9165LlLiLL.getFontMetrics().top) + (lLi1LL.IL1Iii() * 0.8f);
            String str = this.f27923lL.f9652;
            if (!TextUtils.isEmpty(str)) {
                TextPaint textPaint = this.f9165LlLiLL;
                canvas.drawText(TextUtils.ellipsize(str, textPaint, ((this.f27921iI - this.f9164LlIl) - this.f9159IIiI) - textPaint.measureText("0"), TextUtils.TruncateAt.END).toString(), this.f9164LlIl, fIL1Iii, this.f9165LlLiLL);
            }
            canvas.drawText((this.f27923lL.f9648ill + 1) + "/" + this.f27918L1iI1.m7958iILLL1(), this.f9164LlIl, (this.f9163LIl - this.f9165LlLiLL.getFontMetrics().bottom) - f, this.f9165LlLiLL);
        }
        int i = this.f27921iI - this.f9159IIiI;
        int i2 = this.f9163LIl;
        int iMeasureText = (int) this.f9165LlLiLL.measureText("xxx");
        int textSize = (int) this.f9165LlLiLL.getTextSize();
        int iDip2px = ScreenUtils.dip2px(App.instance, 6.0f);
        int iDip2px2 = i - ScreenUtils.dip2px(App.instance, 2.0f);
        int i3 = i2 - ((textSize + iDip2px) / 2);
        Rect rect = new Rect(iDip2px2, i3, i, (iDip2px + i3) - ScreenUtils.dip2px(App.instance, 2.0f));
        Paint paint = this.f9161I;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        canvas.drawRect(rect, this.f9161I);
        int i4 = iDip2px2 - iMeasureText;
        Rect rect2 = new Rect(i4, i2 - textSize, iDip2px2, i2 - ScreenUtils.dip2px(App.instance, 2.0f));
        this.f9161I.setStyle(Paint.Style.STROKE);
        this.f9161I.setStrokeWidth(1);
        canvas.drawRect(rect2, this.f9161I);
        this.f9161I.setStyle(style);
        Paint.FontMetrics fontMetrics = this.f9161I.getFontMetrics();
        String strValueOf = String.valueOf(LL1IL.ILil().f9284L111);
        canvas.drawText(strValueOf, (i4 + ((iMeasureText - this.f9161I.measureText(strValueOf)) / 2.0f)) - (ScreenUtils.dip2px(App.instance, 1.0f) / 2.0f), (((i2 - (textSize / 2.0f)) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f)) - ScreenUtils.dip2px(App.instance, 1.0f), this.f9161I);
        float f2 = (this.f9163LIl - this.f9165LlLiLL.getFontMetrics().bottom) - 0;
        String strIL1Iii = I11IIi.IL1Iii(System.currentTimeMillis(), "HH:mm");
        canvas.drawText(strIL1Iii, (this.f27921iI - this.f9165LlLiLL.measureText(strIL1Iii)) / 2.0f, f2, this.f9165LlLiLL);
    }

    public final void ILil() {
        if (getContext() instanceof Activity) {
            LL1IL.ILil().I1I((Activity) getContext());
        }
        this.f9170ill = LL1IL.ILil().f9282IL;
        this.f9174 = LL1IL.ILil().f9301l;
        this.f9162L11 = LL1IL.ILil().f93041;
        this.f9164LlIl = LL1IL.ILil().f9289LlLLL;
        this.f9159IIiI = LL1IL.ILil().f9294lIII;
        this.f9171lliiI1 = LL1IL.ILil().f9283IiL;
        this.f27919LLL = LL1IL.ILil().f9288L11I;
        this.f9166iI1iI = LL1IL.ILil().f9299il;
        this.f9158I1L11L = LL1IL.ILil().f28000ILL;
        this.f9160ILLIi = LL1IL.ILil().f27998I1I;
        LL1IL.ILil();
        this.f9172li11 = 30;
        this.f27921iI = LL1IL.ILil().f27997I11li1;
        this.f27922iIilII1 = LL1IL.ILil().f9286Ll1;
        this.f27920i1 = LL1IL.ILil().f28003LL1IL;
        this.f9169ili11 = LL1IL.ILil().f9293lIiI;
        this.f9163LIl = LL1IL.ILil().f27996I11L;
        this.f9165LlLiLL = LL1IL.ILil().f28001ILil;
        this.f9161I = LL1IL.ILil().f27999IL1Iii;
        this.f27917I1 = LL1IL.ILil().f28006iIi1;
    }

    @Override // android.view.View
    public void invalidate() {
        this.f9165LlLiLL = LL1IL.ILil().f28001ILil;
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f27923lL != null && this.f9173i11i != null && this.f27918L1iI1 != null && LL1IL.ILil().f9305) {
            IL1Iii(canvas);
        }
    }

    public BackGroundView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9167iILilI = new ArrayList();
        ILil();
    }

    public BackGroundView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9167iILilI = new ArrayList();
        ILil();
    }
}
