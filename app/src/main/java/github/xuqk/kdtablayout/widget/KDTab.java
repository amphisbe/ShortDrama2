package github.xuqk.kdtablayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001f\u001a\u00020 H&J\u0010\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0004J\u0010\u0010$\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0014J\u0010\u0010%\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0014J\u0018\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001aH\u0014J\u0018\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020,H&J\b\u0010-\u001a\u00020 H&J\b\u0010.\u001a\u00020 H&R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lgithub/xuqk/kdtablayout/widget/KDTab;", "Landroid/widget/FrameLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "(Landroid/content/Context;)V", "badge", "Lgithub/xuqk/kdtablayout/widget/KDBadge;", "getBadge", "()Lgithub/xuqk/kdtablayout/widget/KDBadge;", "setBadge", "(Lgithub/xuqk/kdtablayout/widget/KDBadge;)V", "contentRect", "Landroid/graphics/Rect;", "getContentRect", "()Landroid/graphics/Rect;", "horizontalPadding", "", "getHorizontalPadding", "()F", "setHorizontalPadding", "(F)V", "paint", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", TJAdUnitConstants.String.WEIGHT, "", "getWeight", "()I", "setWeight", "(I)V", "computeContentBounds", "", "drawBadge", "canvas", "Landroid/graphics/Canvas;", "drawContent", "onDraw", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onScrolling", "selectedFraction", "selectedInLeft", "", "reset", "selectTab", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class KDTab extends FrameLayout {

    @Nullable
    private KDBadge badge;

    @NotNull
    private final Rect contentRect;
    private float horizontalPadding;

    @NotNull
    private final Paint paint;
    private int weight;

    public abstract void computeContentBounds();

    public void drawContent(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    public abstract void onScrolling(float selectedFraction, boolean selectedInLeft);

    public abstract void reset();

    public abstract void selectTab();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KDTab(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint(1);
        this.contentRect = new Rect();
        this.weight = 1;
        setWillNotDraw(false);
    }

    public final void drawBadge(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        KDBadge kDBadge = this.badge;
        if (kDBadge == null) {
            return;
        }
        kDBadge.draw(canvas);
    }

    @Nullable
    public final KDBadge getBadge() {
        return this.badge;
    }

    @NotNull
    public final Rect getContentRect() {
        return this.contentRect;
    }

    public final float getHorizontalPadding() {
        return this.horizontalPadding;
    }

    @NotNull
    public final Paint getPaint() {
        return this.paint;
    }

    public final int getWeight() {
        return this.weight;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        drawContent(canvas);
        drawBadge(canvas);
    }

    public final void setBadge(@Nullable KDBadge kDBadge) {
        this.badge = kDBadge;
    }

    public final void setHorizontalPadding(float f) {
        this.horizontalPadding = f;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(heightMeasureSpec), Integer.MIN_VALUE));
    }
}
