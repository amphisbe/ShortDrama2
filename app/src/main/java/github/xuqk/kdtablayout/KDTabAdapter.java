package github.xuqk.kdtablayout;

import com.smartdigimkt.q0.b;
import github.xuqk.kdtablayout.widget.KDTab;
import github.xuqk.kdtablayout.widget.KDTabIndicator;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lgithub/xuqk/kdtablayout/KDTabAdapter;", "", "()V", "createIndicator", "Lgithub/xuqk/kdtablayout/widget/KDTabIndicator;", "createTab", "Lgithub/xuqk/kdtablayout/widget/KDTab;", b.b0, "", "getTabCount", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class KDTabAdapter {
    @Nullable
    public KDTabIndicator createIndicator() {
        return null;
    }

    @Nullable
    public KDTab createTab(int position) {
        return null;
    }

    public int getTabCount() {
        return 0;
    }
}
