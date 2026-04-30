package github.xuqk.kdtablayout.widget.indicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import github.xuqk.kdtablayout.ExtKt;
import github.xuqk.kdtablayout.HsvEvaluator;
import github.xuqk.kdtablayout.KDTabAdapter;
import github.xuqk.kdtablayout.KDTabLayout;
import github.xuqk.kdtablayout.widget.KDTabIndicator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0006H\u0016J\b\u0010-\u001a\u00020\u0006H\u0016J\b\u0010.\u001a\u00020)H\u0016J \u0010/\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u00100\u001a\u00020\tH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014R$\u0010 \u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR$\u0010#\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0018\"\u0004\b%\u0010\u001aR\u000e\u0010&\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lgithub/xuqk/kdtablayout/widget/indicator/DotMorphingIndicator;", "Lgithub/xuqk/kdtablayout/widget/KDTabIndicator;", "tabLayout", "Lgithub/xuqk/kdtablayout/KDTabLayout;", "(Lgithub/xuqk/kdtablayout/KDTabLayout;)V", "dotCount", "", "dotXArray", "", "", "dotY", "endDotSize", "endItem", "fraction", "hsvEvaluator", "Lgithub/xuqk/kdtablayout/HsvEvaluator;", "normalColor", "getNormalColor", "()I", "setNormalColor", "(I)V", "value", "normalSize", "getNormalSize", "()F", "setNormalSize", "(F)V", "paint", "Landroid/graphics/Paint;", "selectedColor", "getSelectedColor", "setSelectedColor", "selectedSize", "getSelectedSize", "setSelectedSize", "space", "getSpace", "setSpace", "startDotSize", "startItem", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getHeight", "getWidth", "init", "onTabScrolled", "scrolledFraction", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DotMorphingIndicator extends KDTabIndicator {
    private int dotCount;

    @NotNull
    private final List<Float> dotXArray;
    private float dotY;
    private float endDotSize;
    private int endItem;
    private float fraction;

    @NotNull
    private final HsvEvaluator hsvEvaluator;
    private int normalColor;
    private float normalSize;

    @NotNull
    private final Paint paint;
    private int selectedColor;
    private float selectedSize;
    private float space;
    private float startDotSize;
    private int startItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotMorphingIndicator(@NotNull KDTabLayout tabLayout) {
        super(tabLayout);
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullExpressionValue(tabLayout.getContext(), "tabLayout.context");
        this.normalSize = ExtKt.dpToPx(r0, 8.0f);
        Intrinsics.checkNotNullExpressionValue(tabLayout.getContext(), "tabLayout.context");
        this.selectedSize = ExtKt.dpToPx(r0, 12.0f);
        Intrinsics.checkNotNullExpressionValue(tabLayout.getContext(), "tabLayout.context");
        this.space = ExtKt.dpToPx(r5, 8.0f);
        this.selectedColor = -7829368;
        this.normalColor = -3355444;
        this.paint = new Paint(1);
        this.dotXArray = new ArrayList();
        this.hsvEvaluator = new HsvEvaluator();
    }

    @Override // github.xuqk.kdtablayout.widget.KDTabIndicator
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = 0;
        for (Object obj : this.dotXArray) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue = ((Number) obj).floatValue();
            if (i == this.startItem) {
                this.paint.setColor(this.hsvEvaluator.evaluate(this.fraction, getSelectedColor(), getNormalColor()).intValue());
                canvas.drawCircle(fFloatValue, this.dotY, this.startDotSize / 2, this.paint);
            } else if (i == this.endItem) {
                this.paint.setColor(this.hsvEvaluator.evaluate(this.fraction, getNormalColor(), getSelectedColor()).intValue());
                canvas.drawCircle(fFloatValue, this.dotY, this.endDotSize / 2, this.paint);
            } else {
                this.paint.setColor(getNormalColor());
                canvas.drawCircle(fFloatValue, this.dotY, getNormalSize() / 2, this.paint);
            }
            i = i2;
        }
    }

    @Override // github.xuqk.kdtablayout.widget.KDTabIndicator
    public int getHeight() {
        return (int) this.selectedSize;
    }

    public final int getNormalColor() {
        return this.normalColor;
    }

    public final float getNormalSize() {
        return this.normalSize;
    }

    public final int getSelectedColor() {
        return this.selectedColor;
    }

    public final float getSelectedSize() {
        return this.selectedSize;
    }

    public final float getSpace() {
        return this.space;
    }

    @Override // github.xuqk.kdtablayout.widget.KDTabIndicator
    public int getWidth() {
        float f = this.normalSize;
        int i = this.dotCount;
        return (int) ((f * i) + (this.space * i));
    }

    @Override // github.xuqk.kdtablayout.widget.KDTabIndicator
    public void init() {
        this.dotXArray.clear();
        KDTabAdapter contentAdapter = getTabLayout().getContentAdapter();
        Intrinsics.checkNotNull(contentAdapter);
        this.dotCount = contentAdapter.getTabCount();
        float f = 2;
        this.dotXArray.add(Float.valueOf((this.space + this.normalSize) / f));
        float fFloatValue = this.dotXArray.get(0).floatValue();
        int i = this.dotCount - 1;
        if (1 < i) {
            int i2 = 1;
            do {
                i2++;
                fFloatValue += this.space + this.normalSize;
                this.dotXArray.add(Float.valueOf(fFloatValue));
            } while (i2 < i);
        }
        this.dotXArray.add(Float.valueOf(getWidth() - ((this.space + this.normalSize) / f)));
        this.dotY = getTabLayout().getHeight() / 2.0f;
        onTabScrolled(getTabLayout().getCurrentItem(), getTabLayout().getCurrentItem(), 0.0f);
        postInvalidate();
    }

    @Override // github.xuqk.kdtablayout.widget.KDTabIndicator
    public void onTabScrolled(int startItem, int endItem, float scrolledFraction) {
        this.fraction = scrolledFraction;
        this.startItem = startItem;
        this.endItem = endItem;
        float f = this.selectedSize;
        float f2 = this.normalSize;
        this.startDotSize = f - ((f - f2) * scrolledFraction);
        this.endDotSize = f2 + ((f - f2) * scrolledFraction);
    }

    public final void setNormalColor(int i) {
        this.normalColor = i;
    }

    public final void setSelectedColor(int i) {
        this.selectedColor = i;
    }

    public final void setNormalSize(float f) {
        Intrinsics.checkNotNullExpressionValue(getTabLayout().getContext(), "tabLayout.context");
        this.normalSize = ExtKt.dpToPx(r0, f);
    }

    public final void setSelectedSize(float f) {
        Intrinsics.checkNotNullExpressionValue(getTabLayout().getContext(), "tabLayout.context");
        this.selectedSize = ExtKt.dpToPx(r0, f);
    }

    public final void setSpace(float f) {
        Intrinsics.checkNotNullExpressionValue(getTabLayout().getContext(), "tabLayout.context");
        this.space = ExtKt.dpToPx(r0, f);
    }
}
