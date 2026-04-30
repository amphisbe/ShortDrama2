package io.adjoe.sdk.internal;

import p139il1Li.L111;
import p139il1Li.lLi1LL;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IiL implements Runnable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ String f15915ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ AdjoeActivity f15916;

    public IiL(String str, AdjoeActivity adjoeActivity) {
        this.f15915ill = str;
        this.f15916 = adjoeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15916.m10788L1l(lLi1LL.IL1Iii(L111.IL1Iii("document.onTrackingLinkLoaded && document.onTrackingLinkLoaded('"), this.f15915ill, "');"));
    }
}
