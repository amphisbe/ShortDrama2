package com.novelah.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.novelah.storyon.R$styleable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001fH\u0014J\b\u0010!\u001a\u00020\u001fH\u0014J\u0018\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u000fH\u0016J\u0012\u0010%\u001a\u00020\u001f2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u0007H\u0016J\u0010\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020,H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/novelah/widget/CapsuleTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", AdminPermission.CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "strokePaint", "Landroid/graphics/Paint;", "fillPaint", "strokeShadowPaint", "strokeWidthPx", "", "strokeColor", "strokeShadowEnabled", "", "fillShadowColor", "shadowRadiusValue", "shadowDxValue", "shadowDyValue", "strokeShadowRadius", "layers", "baseDy", "dyStep", "shadowColors", "", "isInitialized", "safeSyncPaint", "", "onFinishInflate", "onAttachedToWindow", "setTextSize", "unit", "size", "setTypeface", "tf", "Landroid/graphics/Typeface;", "setTextColor", "color", "onDraw", "canvas", "Landroid/graphics/Canvas;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleTextView extends AppCompatTextView {
    private final float baseDy;
    private final float dyStep;

    @NotNull
    private final Paint fillPaint;
    private int fillShadowColor;
    private boolean isInitialized;
    private final int layers;

    @NotNull
    private final List<Integer> shadowColors;
    private float shadowDxValue;
    private float shadowDyValue;
    private float shadowRadiusValue;
    private int strokeColor;

    @NotNull
    private final Paint strokePaint;
    private boolean strokeShadowEnabled;

    @NotNull
    private final Paint strokeShadowPaint;
    private float strokeShadowRadius;
    private float strokeWidthPx;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void safeSyncPaint() {
        if (this.isInitialized) {
            float textSize = getTextSize();
            this.strokePaint.setTextSize(textSize);
            this.strokePaint.setStrokeWidth(this.strokeWidthPx);
            this.strokePaint.setColor(this.strokeColor);
            this.strokePaint.setTypeface(getTypeface());
            this.strokeShadowPaint.setTextSize(textSize);
            this.strokeShadowPaint.setStrokeWidth(this.strokeWidthPx);
            this.strokeShadowPaint.setColor(this.strokeColor);
            this.strokeShadowPaint.setTypeface(getTypeface());
            this.fillPaint.setTextSize(textSize);
            this.fillPaint.setTypeface(getTypeface());
            this.fillPaint.setColor(getCurrentTextColor());
            if (this.strokeShadowEnabled) {
                this.fillPaint.setShadowLayer(this.shadowRadiusValue, this.shadowDxValue, this.shadowDyValue, this.fillShadowColor);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        safeSyncPaint();
        Layout layout = getLayout();
        if (layout == null) {
            return;
        }
        int color = getPaint().getColor();
        getPaint().setColor(0);
        super.onDraw(canvas);
        getPaint().setColor(color);
        int lineCount = layout.getLineCount();
        for (int i = 0; i < lineCount; i++) {
            int lineStart = layout.getLineStart(i);
            int lineEnd = layout.getLineEnd(i);
            CharSequence text = getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String string = text.subSequence(lineStart, lineEnd).toString();
            float lineLeft = layout.getLineLeft(i) + getTotalPaddingLeft();
            int lineBaseline = layout.getLineBaseline(i) + getTotalPaddingTop();
            if (this.strokeShadowEnabled) {
                int i2 = this.layers;
                for (int i3 = 0; i3 < i2; i3++) {
                    float f = this.baseDy + (i3 * this.dyStep);
                    int iIntValue = this.shadowColors.get(i3).intValue();
                    this.strokeShadowPaint.setColor(this.strokeColor);
                    this.strokeShadowPaint.setShadowLayer(this.strokeShadowRadius, 0.0f, f, iIntValue);
                    canvas.drawText(string, lineLeft, lineBaseline, this.strokeShadowPaint);
                }
            }
            float f2 = lineBaseline;
            canvas.drawText(string, lineLeft, f2, this.strokePaint);
            canvas.drawText(string, lineLeft, f2, this.fillPaint);
        }
    }

    public /* synthetic */ CapsuleTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isInitialized = true;
        safeSyncPaint();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.isInitialized = true;
        safeSyncPaint();
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(color);
        safeSyncPaint();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int unit, float size) {
        super.setTextSize(unit, size);
        safeSyncPaint();
    }

    @Override // android.widget.TextView
    public void setTypeface(@Nullable Typeface tf) {
        super.setTypeface(tf);
        safeSyncPaint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(129);
        this.strokePaint = paint;
        Paint paint2 = new Paint(129);
        this.fillPaint = paint2;
        Paint paint3 = new Paint(129);
        this.strokeShadowPaint = paint3;
        this.strokeWidthPx = 18.0f;
        this.strokeColor = Color.parseColor("#FCA038");
        this.strokeShadowEnabled = true;
        this.fillShadowColor = Color.parseColor("#3A2A1E");
        this.shadowRadiusValue = 4.0f;
        this.shadowDxValue = 2.0f;
        this.shadowDyValue = 2.0f;
        this.strokeShadowRadius = 4.0f;
        this.layers = 5;
        this.baseDy = 1.0f;
        this.dyStep = 1.0f;
        this.shadowColors = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Color.parseColor("#E6C6270C")), Integer.valueOf(Color.parseColor("#D9C42B14")), Integer.valueOf(Color.parseColor("#CCC22D19")), Integer.valueOf(Color.parseColor("#BFC2321F")), Integer.valueOf(Color.parseColor("#B3C23627"))});
        setLayerType(1, null);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setStyle(Paint.Style.FILL);
        paint3.setStyle(style);
        paint3.setStrokeJoin(join);
        paint3.setStrokeCap(cap);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CapsuleTextView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.strokeWidthPx = typedArrayObtainStyledAttributes.getDimension(2, this.strokeWidthPx);
            this.strokeColor = typedArrayObtainStyledAttributes.getColor(0, this.strokeColor);
            this.strokeShadowEnabled = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
