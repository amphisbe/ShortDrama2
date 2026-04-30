package p017IiLi;

import com.google.android.gms.common.api.internal.BackgroundDetector;

/* JADX INFO: renamed from: Ii丨丨Li.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IIiI implements BackgroundDetector.BackgroundStateChangeListener {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ C0015 f21458IL1Iii;

    public IIiI(C0015 c0015) {
        this.f21458IL1Iii = c0015;
    }

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void onBackgroundStateChanged(boolean z) {
        if (z) {
            this.f21458IL1Iii.f21538I1I = true;
            this.f21458IL1Iii.ILil();
        } else {
            this.f21458IL1Iii.f21538I1I = false;
            if (this.f21458IL1Iii.m472lLi1LL()) {
                this.f21458IL1Iii.f21540ILil.I1I();
            }
        }
    }
}
