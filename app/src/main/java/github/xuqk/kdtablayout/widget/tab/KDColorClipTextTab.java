package github.xuqk.kdtablayout.widget.tab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import github.xuqk.kdtablayout.ExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006JH\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lgithub/xuqk/kdtablayout/widget/tab/KDColorClipTextTab;", "Lgithub/xuqk/kdtablayout/widget/tab/KDSizeMorphingTextTab;", AdminPermission.CONTEXT, "Landroid/content/Context;", "text", "", "(Landroid/content/Context;Ljava/lang/String;)V", "selectedFraction", "", "selectedInLeft", "", "drawClipText", "", "canvas", "Landroid/graphics/Canvas;", "color", "", "baseLine", "left", ViewHierarchyConstants.DIMENSION_TOP_KEY, "right", "bottom", "drawContent", "onScrolling", "reset", "selectTab", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class KDColorClipTextTab extends KDSizeMorphingTextTab {
    private float selectedFraction;
    private boolean selectedInLeft;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KDColorClipTextTab(@NotNull Context context, @NotNull String text) {
        super(context, text);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // github.xuqk.kdtablayout.widget.tab.KDSizeMorphingTextTab, github.xuqk.kdtablayout.widget.KDTab
    public void drawContent(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getPaint().setFakeBoldText(true);
        Paint paint = getPaint();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        paint.setTextSize(ExtKt.dpToPx(context, getTextSize()));
        getPaint().setTypeface(getBold() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        getPaint().setTextAlign(Paint.Align.CENTER);
        getPaint().getFontMetrics(getFontMetrics());
        float height = (((getFontMetrics().descent - getFontMetrics().ascent) / 2) + (getHeight() / 2)) - getFontMetrics().descent;
        float f = this.selectedFraction;
        if (f == 0.0f) {
            getPaint().setColor(getNormalTextColor());
            canvas.drawText(getText(), getWidth() / 2, height, getPaint());
        } else if (f == 1.0f) {
            getPaint().setColor(getSelectedTextColor());
            canvas.drawText(getText(), getWidth() / 2, height, getPaint());
        } else if (this.selectedInLeft) {
            int width = (int) (getWidth() * this.selectedFraction);
            drawClipText(canvas, getText(), getSelectedTextColor(), height, 0, 0, width, getHeight());
            drawClipText(canvas, getText(), getNormalTextColor(), height, width, 0, getWidth(), getHeight());
        } else {
            int width2 = (int) (getWidth() * (1 - this.selectedFraction));
            drawClipText(canvas, getText(), getNormalTextColor(), height, 0, 0, width2, getHeight());
            drawClipText(canvas, getText(), getSelectedTextColor(), height, width2, 0, getWidth(), getHeight());
        }
        computeContentBounds();
    }

    private final void drawClipText(Canvas canvas, String text, int color, float baseLine, int left, int top2, int right, int bottom) {
        getPaint().setColor(color);
        canvas.save();
        canvas.clipRect(left, top2, right, bottom);
        canvas.drawText(text, getWidth() / 2, baseLine, getPaint());
        canvas.restore();
    }

    @Override // github.xuqk.kdtablayout.widget.tab.KDSizeMorphingTextTab, github.xuqk.kdtablayout.widget.KDTab
    public void onScrolling(float selectedFraction, boolean selectedInLeft) {
        super.onScrolling(selectedFraction, selectedInLeft);
        this.selectedFraction = selectedFraction;
        this.selectedInLeft = selectedInLeft;
    }

    @Override // github.xuqk.kdtablayout.widget.tab.KDSizeMorphingTextTab, github.xuqk.kdtablayout.widget.KDTab
    public void reset() {
        super.reset();
        this.selectedFraction = 0.0f;
    }

    @Override // github.xuqk.kdtablayout.widget.tab.KDSizeMorphingTextTab, github.xuqk.kdtablayout.widget.KDTab
    public void selectTab() {
        super.selectTab();
        this.selectedFraction = 1.0f;
    }
}
