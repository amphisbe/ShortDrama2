package com.novelah.page.read;

import Ll11.IiL;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.core.view.ViewCompat;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.example.mvvm.mmkv.MMKVUtils;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$dimen;
import com.novelah.storyon.R$drawable;
import com.novelah.util.lIlii;
import com.ruite.ad.ADUtil;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.utils.ScreenUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LL1IL {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static LL1IL f9279L11;

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public int f27996I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f27997I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public TextPaint f27998I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Paint f27999IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public float f28000ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public TextPaint f28001ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f9280ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public TextPaint f28002Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public TextPaint f9282IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public float f9283IiL;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public int f9284L111;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public Typeface f28005LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f9286Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float f9288L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int f9289LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public int f28006iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public int f28007iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f9290iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public TextPaint f9293lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public int f9294lIII;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public int f28009llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f9296llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f9297lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public float f9299il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f9300lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int f9301l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int f93041;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f28004Lil = Color.parseColor("#ffA5A5A5");

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f9295lIlii = R$drawable.icon_tag_number_day;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public String f28003LL1IL = ReadSettingUtil.INSTANCE.indent();

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public Paint f9303LLlI1 = null;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public int f9302 = Color.parseColor("#77c0ead1");

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public Paint f28008llI = null;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public int f9292l1IIi1 = Color.parseColor("#ff00c47d");

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public int f9287L1l = Color.parseColor("#ff0a721b");

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int f9298iILLl = Color.parseColor("#7729422c");

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public int f9281IIi = this.f9292l1IIi1;

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public int f9285LIll = R$drawable.icon_check_start;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f9291ill = R$drawable.icon_check_end;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f9305 = false;

    public static LL1IL ILil() {
        if (f9279L11 == null) {
            synchronized (LL1IL.class) {
                try {
                    if (f9279L11 == null) {
                        f9279L11 = new LL1IL();
                    }
                } finally {
                }
            }
        }
        return f9279L11;
    }

    public void IL1Iii() {
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        if (readSettingUtil.isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i == 1) {
                this.f9295lIlii = R$drawable.icon_tag_number_yellow;
            } else if (i != 2) {
                this.f9295lIlii = R$drawable.icon_tag_number_day;
            } else {
                this.f9295lIlii = R$drawable.icon_tag_number_green;
            }
        } else {
            this.f9295lIlii = R$drawable.icon_tag_number_night;
        }
        this.f9296llL1ii = readSettingUtil.isDay() ? -12303292 : -6710887;
    }

    public void Ilil(Activity activity) {
        int dimensionPixelOffset = (ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_CHAPTER_PAGE_BOTTOM) && ReadActivity.INSTANCE.getLoadBannerStatus()) ? activity.getResources().getDimensionPixelOffset(R$dimen.banner_height) : 0;
        try {
            this.f27997I11li1 = lIlii.m8548IiL(App.instance);
            this.f9300lL = lIlii.m8548IiL(App.instance);
            this.f27996I11L = lIlii.m8549iILLL1(App.instance) - dimensionPixelOffset;
            this.f28009llliI = lIlii.m8549iILLL1(App.instance) - dimensionPixelOffset;
        } catch (Exception unused) {
            this.f27997I11li1 = lIlii.I1I(App.instance);
            this.f9300lL = lIlii.I1I(App.instance);
            this.f27996I11L = lIlii.ILil(App.instance) - dimensionPixelOffset;
            this.f28009llliI = lIlii.ILil(App.instance) - dimensionPixelOffset;
        }
        this.f9301l = ScreenUtils.dip2px(App.instance, 38.0f);
        this.f93041 = ScreenUtils.dip2px(App.instance, 38.0f);
        this.f9289LlLLL = ScreenUtils.dip2px(App.instance, 25.0f);
        int iDip2px = ScreenUtils.dip2px(App.instance, 25.0f);
        this.f9294lIII = iDip2px;
        this.f28006iIi1 = this.f27997I11li1 - (this.f9289LlLLL + iDip2px);
        this.f28007iIlLiL = (this.f27996I11L - (this.f9301l + this.f93041)) - IiL.m2422l(activity);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m7907IL() {
        TextPaint textPaint = new TextPaint();
        this.f28001ILil = textPaint;
        textPaint.setColor(this.f9286Ll1);
        this.f28001ILil.setTextAlign(Paint.Align.LEFT);
        this.f28001ILil.setTextSize(ScreenUtils.dip2px(App.instance, 12.0f));
        this.f28001ILil.setTypeface(this.f28005LlLI1);
        this.f28001ILil.setAntiAlias(true);
        this.f28001ILil.setSubpixelText(true);
        TextPaint textPaint2 = new TextPaint();
        this.f9293lIiI = textPaint2;
        textPaint2.setColor(this.f28004Lil);
        this.f9293lIiI.setAntiAlias(true);
        this.f9293lIiI.setTextSize(ScreenUtils.dip2px(App.instance, 10.0f));
        this.f9293lIiI.setLetterSpacing(0.0f);
        this.f9293lIiI.setTypeface(this.f28005LlLI1);
        this.f9293lIiI.setAntiAlias(true);
        TextPaint textPaint3 = new TextPaint();
        this.f9282IL = textPaint3;
        textPaint3.setColor(this.f9286Ll1);
        this.f9282IL.setTextSize(this.f9290iILLL1);
        this.f9282IL.setLetterSpacing(0.0f);
        this.f9282IL.setTypeface(this.f28005LlLI1);
        this.f9282IL.setAntiAlias(true);
        TextPaint textPaint4 = new TextPaint();
        this.f28002Ilil = textPaint4;
        textPaint4.setTextSize(this.f9290iILLL1);
        this.f28002Ilil.setColor(this.f9296llL1ii);
        this.f28002Ilil.setLetterSpacing(0.0f);
        this.f28002Ilil.setTypeface(this.f28005LlLI1);
        this.f28002Ilil.setAntiAlias(true);
        TextPaint textPaint5 = new TextPaint();
        this.f27998I1I = textPaint5;
        textPaint5.setColor(this.f9286Ll1);
        this.f27998I1I.setTextSize(this.f9297lLi1LL);
        this.f27998I1I.setLetterSpacing(0.0f);
        this.f27998I1I.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f27998I1I.setTypeface(Typeface.create(this.f28005LlLI1, 1));
        this.f27998I1I.setAntiAlias(true);
        TextPaint textPaint6 = new TextPaint();
        this.f27999IL1Iii = textPaint6;
        textPaint6.setAntiAlias(true);
        this.f27999IL1Iii.setDither(true);
        this.f27999IL1Iii.setTextSize(ScreenUtils.dip2px(App.instance, 9.0f));
        this.f27999IL1Iii.setTypeface(Typeface.createFromAsset(App.instance.getAssets(), "fonts/number.ttf"));
        Paint paint = new Paint();
        this.f9303LLlI1 = paint;
        paint.setAntiAlias(true);
        this.f9303LLlI1.setTextSize(20.0f);
        Paint paint2 = this.f9303LLlI1;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f9303LLlI1.setColor(this.f9302);
        Paint paint3 = new Paint();
        this.f28008llI = paint3;
        paint3.setAntiAlias(true);
        this.f28008llI.setTextSize(20.0f);
        this.f28008llI.setStyle(style);
        this.f28008llI.setColor(this.f9281IIi);
        m7909lLi1LL();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m7908iILLL1() {
        float fDip2px = ScreenUtils.dip2px(App.instance, MMKVUtils.INSTANCE.getInt("font_size", 20));
        this.f9290iILLL1 = fDip2px;
        this.f9297lLi1LL = fDip2px + ScreenUtils.dip2px(App.instance, 4.0f);
        int lineSpace = ReadSettingUtil.INSTANCE.getLineSpace();
        float f = this.f9290iILLL1;
        float f2 = lineSpace;
        this.f9283IiL = (int) ((f * f2) / 14.0f);
        float f3 = this.f9297lLi1LL;
        this.f9288L11I = (int) ((f3 * f2) / 14.0f);
        this.f9299il = (int) (((f * 1.7f) * f2) / 14.0f);
        this.f28000ILL = (int) (((f3 * 1.7f) * f2) / 14.0f);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m7909lLi1LL() {
        int color;
        int color2;
        int color3;
        if (ReadSettingUtil.INSTANCE.isDay()) {
            int i = MMKVUtils.INSTANCE.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
            if (i == 1) {
                color = Color.parseColor("#322B1B");
                color2 = Color.parseColor("#FFF8E6");
                color3 = Color.parseColor("#9f8f72");
            } else if (i != 2) {
                color = Color.parseColor("#313031");
                color2 = Color.parseColor("#f6f6f6");
                color3 = Color.parseColor("#ffA5A5A5");
            } else {
                color = Color.parseColor("#223212");
                color2 = Color.parseColor("#E5F2E1");
                color3 = Color.parseColor("#8b9582");
            }
        } else {
            color = Color.parseColor("#7f7f7f");
            color2 = Color.parseColor("#222222");
            color3 = Color.parseColor("#737373");
        }
        this.f9286Ll1 = color;
        this.f9280ILl = color2;
        this.f27999IL1Iii.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f28001ILil.setColor(this.f9286Ll1);
        this.f27998I1I.setColor(this.f9286Ll1);
        this.f9282IL.setColor(this.f9286Ll1);
        this.f27999IL1Iii.setColor(this.f9286Ll1);
        this.f9293lIiI.setColor(color3);
        this.f27999IL1Iii.setAlpha(SubsamplingScaleImageView.ORIENTATION_180);
    }

    public void I1I(Activity activity) {
        Ilil(activity);
        m7908iILLL1();
        m7907IL();
        m7909lLi1LL();
        IL1Iii();
        this.f9305 = true;
    }
}
