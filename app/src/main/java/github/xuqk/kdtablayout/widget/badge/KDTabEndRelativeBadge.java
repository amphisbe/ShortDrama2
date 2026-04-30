package github.xuqk.kdtablayout.widget.badge;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.Px;
import github.xuqk.kdtablayout.ExtKt;
import github.xuqk.kdtablayout.widget.KDTab;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R&\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0013"}, d2 = {"Lgithub/xuqk/kdtablayout/widget/badge/KDTabEndRelativeBadge;", "Lgithub/xuqk/kdtablayout/widget/badge/KDNumberBadge;", "tab", "Lgithub/xuqk/kdtablayout/widget/KDTab;", "(Lgithub/xuqk/kdtablayout/widget/KDTab;)V", "value", "", "marginEnd", "getMarginEnd", "()F", "setMarginEnd", "(F)V", "marginTop", "getMarginTop", "setMarginTop", "draw", "", "canvas", "Landroid/graphics/Canvas;", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class KDTabEndRelativeBadge extends KDNumberBadge {
    private float marginEnd;
    private float marginTop;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KDTabEndRelativeBadge(@NotNull KDTab tab) {
        super(tab);
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // github.xuqk.kdtablayout.widget.KDBadge
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getShow()) {
            getPaint().setColor(getBgColor());
            canvas.drawCircle(getTab().getWidth() - this.marginEnd, this.marginTop, (getSize() / 2) * getFraction(), getPaint());
            if (getShowCount()) {
                getPaint().setColor(getCountTextColor());
                getPaint().setTextSize(getCountTextSize() * getFraction());
                getPaint().setTextAlign(Paint.Align.CENTER);
                getPaint().getFontMetrics(getFontMetrics());
                canvas.drawText(String.valueOf(getCount()), getTab().getWidth() - this.marginEnd, ExtKt.getBaselineToCenter(getFontMetrics()) + this.marginTop, getPaint());
            }
        }
    }

    @Px
    public final float getMarginEnd() {
        return this.marginEnd;
    }

    @Px
    public final float getMarginTop() {
        return this.marginTop;
    }

    public final void setMarginEnd(float f) {
        Intrinsics.checkNotNullExpressionValue(getTab().getContext(), "tab.context");
        this.marginEnd = ExtKt.dpToPx(r0, f);
    }

    public final void setMarginTop(float f) {
        Intrinsics.checkNotNullExpressionValue(getTab().getContext(), "tab.context");
        this.marginTop = ExtKt.dpToPx(r0, f);
    }
}
