package github.xuqk.kdtablayout.widget.tab;

import android.content.Context;
import github.xuqk.kdtablayout.HsvEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lgithub/xuqk/kdtablayout/widget/tab/KDColorMorphingTextTab;", "Lgithub/xuqk/kdtablayout/widget/tab/KDSizeMorphingTextTab;", AdminPermission.CONTEXT, "Landroid/content/Context;", "text", "", "(Landroid/content/Context;Ljava/lang/String;)V", "hsvEvaluator", "Lgithub/xuqk/kdtablayout/HsvEvaluator;", "onScrolling", "", "selectedFraction", "", "selectedInLeft", "", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class KDColorMorphingTextTab extends KDSizeMorphingTextTab {

    @NotNull
    private final HsvEvaluator hsvEvaluator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KDColorMorphingTextTab(@NotNull Context context, @NotNull String text) {
        super(context, text);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        this.hsvEvaluator = new HsvEvaluator();
    }

    @Override // github.xuqk.kdtablayout.widget.tab.KDSizeMorphingTextTab, github.xuqk.kdtablayout.widget.KDTab
    public void onScrolling(float selectedFraction, boolean selectedInLeft) {
        super.onScrolling(selectedFraction, selectedInLeft);
        setTextColor(this.hsvEvaluator.evaluate(selectedFraction, getNormalTextColor(), getSelectedTextColor()).intValue());
    }
}
