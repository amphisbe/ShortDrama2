package com.yalantis.ucrop.view.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;
import com.yalantis.ucrop.R$styleable;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class AspectRatioTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float f14425IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Paint f14426L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f29429LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f14427LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f14428iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final float f14429ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f14430lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Rect f14431;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    public final void Ilil(int i) {
        Paint paint = this.f14426L11;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[]{0}}, new int[]{i, ContextCompat.getColor(getContext(), R$color.ucrop_color_widget)}));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m9281iILLL1(TypedArray typedArray) {
        setGravity(1);
        this.f14430lliiI1 = typedArray.getString(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.f29429LLL = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, 0.0f);
        float f = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, 0.0f);
        this.f14428iI1iI = f;
        float f2 = this.f29429LLL;
        if (f2 == 0.0f || f == 0.0f) {
            this.f14425IIiI = 0.0f;
        } else {
            this.f14425IIiI = f2 / f;
        }
        this.f14427LlIl = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_size_dot_scale_text_view);
        Paint paint = new Paint(1);
        this.f14426L11 = paint;
        paint.setStyle(Paint.Style.FILL);
        m9279IiL();
        Ilil(getResources().getColor(R$color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m9279IiL() {
        if (TextUtils.isEmpty(this.f14430lliiI1)) {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f29429LLL), Integer.valueOf((int) this.f14428iI1iI)));
        } else {
            setText(this.f14430lliiI1);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m9280L11I() {
        if (this.f14425IIiI != 0.0f) {
            float f = this.f29429LLL;
            float f2 = this.f14428iI1iI;
            this.f29429LLL = f2;
            this.f14428iI1iI = f;
            this.f14425IIiI = f2 / f;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float m9282lLi1LL(boolean z) {
        if (z) {
            m9280L11I();
            m9279IiL();
        }
        return this.f14425IIiI;
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14429ill = 1.5f;
        this.f14431 = new Rect();
        m9281iILLL1(context.obtainStyledAttributes(attributeSet, R$styleable.ucrop_AspectRatioTextView));
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f14431);
            Rect rect = this.f14431;
            float f = (rect.right - rect.left) / 2.0f;
            float f2 = rect.bottom - (rect.top / 2.0f);
            int i = this.f14427LlIl;
            canvas.drawCircle(f, f2 - (i * 1.5f), i / 2.0f, this.f14426L11);
        }
    }

    public void setActiveColor(@ColorInt int i) {
        Ilil(i);
        invalidate();
    }

    public void setAspectRatio(@NonNull AspectRatio aspectRatio) {
        this.f14430lliiI1 = aspectRatio.IL1Iii();
        this.f29429LLL = aspectRatio.I1I();
        float fIlil = aspectRatio.Ilil();
        this.f14428iI1iI = fIlil;
        float f = this.f29429LLL;
        if (f != 0.0f && fIlil != 0.0f) {
            this.f14425IIiI = f / fIlil;
        } else {
            this.f14425IIiI = 0.0f;
        }
        m9279IiL();
    }
}
