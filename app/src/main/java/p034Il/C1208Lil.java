package p034Il;

import io.adjoe.sdk.PlaytimeInitialisationListener;
import p139il1Li.IL1Iii;

/* JADX INFO: renamed from: I丨l.Lil, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class C1208Lil implements PlaytimeInitialisationListener {
    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationError(Exception exc) {
        iIlL1.m1226IiL("StartupInitializer", "Playtime auto init is failed", exc);
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationFinished() {
        iIlL1.m1228L11I("StartupInitializer", "Playtime auto init is done");
        IL1Iii.m11078L11I();
    }
}
