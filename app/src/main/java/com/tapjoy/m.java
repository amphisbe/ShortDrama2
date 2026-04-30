package com.tapjoy;

import android.content.DialogInterface;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class m implements DialogInterface.OnClickListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ TJAdUnitJSBridge b;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        try {
            this.b.invokeJSCallback(this.a, Integer.valueOf(i != -3 ? (i == -2 || i != -1) ? 0 : 2 : 1));
        } catch (Exception e) {
            TapjoyLog.w(e.getMessage());
        }
    }

    public m(TJAdUnitJSBridge tJAdUnitJSBridge, String str) {
        this.b = tJAdUnitJSBridge;
        this.a = str;
    }
}
