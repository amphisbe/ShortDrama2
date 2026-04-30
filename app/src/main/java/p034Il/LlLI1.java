package p034Il;

import io.adjoe.sdk.internal.AdjoeActivity;
import p139il1Li.L111;
import p139il1Li.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LlLI1 implements Runnable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ String f843ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ AdjoeActivity f844;

    public LlLI1(AdjoeActivity adjoeActivity, String str) {
        this.f844 = adjoeActivity;
        this.f843ill = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f844.m10788L1l(lLi1LL.IL1Iii(L111.IL1Iii("document.onTrackingLinkLoaded && document.onTrackingLinkLoaded('"), this.f843ill, "');"));
    }
}
