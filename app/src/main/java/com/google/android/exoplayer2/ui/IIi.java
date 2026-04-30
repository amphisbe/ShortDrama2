package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IIi {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public int f26246I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f26247I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final float f26248I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final float f26249IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public Bitmap f26250ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final float f26251ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f6032ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final float f26252Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final float f6033IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Paint f6034IiL;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public int f6035L111;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public int f26253LL1IL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public float f26254Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f26255LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public float f6036Ll1;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public int f6037L1l;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public CharSequence f6038L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int f6039LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public int f26256iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public int f26257iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Paint f6040iILLL1;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public int f6041l1IIi1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f6042lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public int f6043lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public float f6044lIlii;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public int f26258llI;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public float f26259llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public float f6045llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final TextPaint f6046lLi1LL;

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public Rect f6047iILLl;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Layout.Alignment f6048il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f6049lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public float f6050l;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public StaticLayout f6051;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public StaticLayout f6052LLlI1;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public float f60531;

    public static boolean IL1Iii(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    public final void I1I(Canvas canvas) {
        canvas.drawBitmap(this.f26250ILL, (Rect) null, this.f6047iILLl, this.f6034IiL);
    }

    public void ILil(Cue cue, CaptionStyleCompat captionStyleCompat, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        int i5;
        boolean z = cue.bitmap == null;
        if (!z) {
            i5 = ViewCompat.MEASURED_STATE_MASK;
        } else if (TextUtils.isEmpty(cue.text)) {
            return;
        } else {
            i5 = cue.windowColorSet ? cue.windowColor : captionStyleCompat.windowColor;
        }
        if (IL1Iii(this.f6038L11I, cue.text) && Util.areEqual(this.f6048il, cue.textAlignment) && this.f26250ILL == cue.bitmap && this.f6036Ll1 == cue.line && this.f6042lIiI == cue.lineType && Util.areEqual(Integer.valueOf(this.f6032ILl), Integer.valueOf(cue.lineAnchor)) && this.f26254Lil == cue.position && Util.areEqual(Integer.valueOf(this.f26255LlLI1), Integer.valueOf(cue.positionAnchor)) && this.f6045llL1ii == cue.size && this.f6044lIlii == cue.bitmapHeight && this.f26256iIi1 == captionStyleCompat.foregroundColor && this.f26257iIlLiL == captionStyleCompat.backgroundColor && this.f26247I11li1 == i5 && this.f26246I11L == captionStyleCompat.edgeType && this.f6049lL == captionStyleCompat.edgeColor && Util.areEqual(this.f6046lLi1LL.getTypeface(), captionStyleCompat.typeface) && this.f26259llliI == f && this.f6050l == f2 && this.f60531 == f3 && this.f6039LlLLL == i && this.f6043lIII == i2 && this.f26253LL1IL == i3 && this.f6035L111 == i4) {
            m5391IL(canvas, z);
            return;
        }
        this.f6038L11I = cue.text;
        this.f6048il = cue.textAlignment;
        this.f26250ILL = cue.bitmap;
        this.f6036Ll1 = cue.line;
        this.f6042lIiI = cue.lineType;
        this.f6032ILl = cue.lineAnchor;
        this.f26254Lil = cue.position;
        this.f26255LlLI1 = cue.positionAnchor;
        this.f6045llL1ii = cue.size;
        this.f6044lIlii = cue.bitmapHeight;
        this.f26256iIi1 = captionStyleCompat.foregroundColor;
        this.f26257iIlLiL = captionStyleCompat.backgroundColor;
        this.f26247I11li1 = i5;
        this.f26246I11L = captionStyleCompat.edgeType;
        this.f6049lL = captionStyleCompat.edgeColor;
        this.f6046lLi1LL.setTypeface(captionStyleCompat.typeface);
        this.f26259llliI = f;
        this.f6050l = f2;
        this.f60531 = f3;
        this.f6039LlLLL = i;
        this.f6043lIII = i2;
        this.f26253LL1IL = i3;
        this.f6035L111 = i4;
        if (z) {
            Assertions.checkNotNull(this.f6038L11I);
            m5392iILLL1();
        } else {
            Assertions.checkNotNull(this.f26250ILL);
            m5393lLi1LL();
        }
        m5391IL(canvas, z);
    }

    public final void Ilil(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.f6052LLlI1;
        StaticLayout staticLayout2 = this.f6051;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f26258llI, this.f6041l1IIi1);
        if (Color.alpha(this.f26247I11li1) > 0) {
            this.f6040iILLL1.setColor(this.f26247I11li1);
            canvas2 = canvas;
            canvas2.drawRect(-this.f6037L1l, 0.0f, staticLayout.getWidth() + this.f6037L1l, staticLayout.getHeight(), this.f6040iILLL1);
        } else {
            canvas2 = canvas;
        }
        int i = this.f26246I11L;
        if (i == 1) {
            this.f6046lLi1LL.setStrokeJoin(Paint.Join.ROUND);
            this.f6046lLi1LL.setStrokeWidth(this.f26249IL1Iii);
            this.f6046lLi1LL.setColor(this.f6049lL);
            this.f6046lLi1LL.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i == 2) {
            TextPaint textPaint = this.f6046lLi1LL;
            float f = this.f26251ILil;
            float f2 = this.f26248I1I;
            textPaint.setShadowLayer(f, f2, f2, this.f6049lL);
        } else if (i == 3 || i == 4) {
            boolean z = i == 3;
            int i2 = z ? -1 : this.f6049lL;
            int i3 = z ? this.f6049lL : -1;
            float f3 = this.f26251ILil / 2.0f;
            this.f6046lLi1LL.setColor(this.f26256iIi1);
            this.f6046lLi1LL.setStyle(Paint.Style.FILL);
            float f4 = -f3;
            this.f6046lLi1LL.setShadowLayer(this.f26251ILil, f4, f4, i2);
            staticLayout2.draw(canvas2);
            this.f6046lLi1LL.setShadowLayer(this.f26251ILil, f3, f3, i3);
        }
        this.f6046lLi1LL.setColor(this.f26256iIi1);
        this.f6046lLi1LL.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.f6046lLi1LL.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m5391IL(Canvas canvas, boolean z) {
        if (z) {
            Ilil(canvas);
            return;
        }
        Assertions.checkNotNull(this.f6047iILLl);
        Assertions.checkNotNull(this.f26250ILL);
        I1I(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019d  */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5392iILLL1() {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.IIi.m5392iILLL1():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5393lLi1LL() {
        /*
            r7 = this;
            android.graphics.Bitmap r0 = r7.f26250ILL
            int r1 = r7.f26253LL1IL
            int r2 = r7.f6039LlLLL
            int r1 = r1 - r2
            int r3 = r7.f6035L111
            int r4 = r7.f6043lIII
            int r3 = r3 - r4
            float r2 = (float) r2
            float r1 = (float) r1
            float r5 = r7.f26254Lil
            float r5 = r5 * r1
            float r2 = r2 + r5
            float r4 = (float) r4
            float r3 = (float) r3
            float r5 = r7.f6036Ll1
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r5 = r7.f6045llL1ii
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
            float r5 = r7.f6044lIlii
            r6 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 == 0) goto L2e
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
            goto L3f
        L2e:
            float r3 = (float) r1
            int r5 = r0.getHeight()
            float r5 = (float) r5
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
        L3f:
            int r3 = r7.f26255LlLI1
            r5 = 1
            r6 = 2
            if (r3 != r6) goto L48
            float r3 = (float) r1
        L46:
            float r2 = r2 - r3
            goto L4e
        L48:
            if (r3 != r5) goto L4e
            int r3 = r1 / 2
            float r3 = (float) r3
            goto L46
        L4e:
            int r2 = java.lang.Math.round(r2)
            int r3 = r7.f6032ILl
            if (r3 != r6) goto L59
            float r3 = (float) r0
        L57:
            float r4 = r4 - r3
            goto L5f
        L59:
            if (r3 != r5) goto L5f
            int r3 = r0 / 2
            float r3 = (float) r3
            goto L57
        L5f:
            int r3 = java.lang.Math.round(r4)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r1 = r1 + r2
            int r0 = r0 + r3
            r4.<init>(r2, r3, r1, r0)
            r7.f6047iILLl = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.IIi.m5393lLi1LL():void");
    }

    public IIi(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{android.R.attr.lineSpacingExtra, android.R.attr.lineSpacingMultiplier}, 0, 0);
        this.f26252Ilil = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f6033IL = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f26249IL1Iii = fRound;
        this.f26251ILil = fRound;
        this.f26248I1I = fRound;
        TextPaint textPaint = new TextPaint();
        this.f6046lLi1LL = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f6040iILLL1 = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f6034IiL = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }
}
