package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class r1 extends TJConnectListener {
    public final /* synthetic */ x1 a;

    public r1(x1 x1Var) {
        this.a = x1Var;
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectFailure(int i, String str) {
        x1 x1Var = this.a;
        if (x1Var != null) {
            x1Var.a.c(i, str);
        }
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectSuccess() {
        x1 x1Var = this.a;
        if (x1Var != null) {
            x1Var.onConnectSuccess();
        }
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectWarning(int i, String str) {
        x1 x1Var = this.a;
        if (x1Var != null) {
            x1Var.onConnectWarning(i, str);
        }
    }
}
