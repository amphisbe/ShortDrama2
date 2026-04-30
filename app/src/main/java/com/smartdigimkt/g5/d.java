package com.smartdigimkt.g5;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class d implements com.smartdigimkt.s4.b {
    private e X;
    g Y;
    WeakReference<Activity> Z;

    public void a(Activity activity) {
        this.Z = new WeakReference<>(activity);
    }

    public void a(e eVar) {
        if (eVar != null) {
            this.X = eVar;
        }
    }

    @Override // com.smartdigimkt.s4.b
    public void close() {
        e eVar = this.X;
        if (eVar != null) {
            eVar.close();
        }
    }

    @Override // com.smartdigimkt.s4.b
    public void open(String str) {
        e eVar = this.X;
        if (eVar != null) {
            eVar.open(str);
        }
    }

    @Override // com.smartdigimkt.s4.b
    public void useCustomClose(boolean z) {
        try {
            e eVar = this.X;
            if (eVar != null) {
                eVar.useCustomClose(z);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.s4.b
    public void expand(String str, boolean z) {
        Activity activity;
        try {
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                bundle.putString("url", str);
                bundle.putBoolean("shouldUseCustomClose", z);
                WeakReference<Activity> weakReference = this.Z;
                if (weakReference != null && (activity = weakReference.get()) != null) {
                    g gVar = this.Y;
                    if (gVar == null || !gVar.isShowing()) {
                        g gVar2 = new g(activity, bundle, this.X);
                        this.Y = gVar2;
                        gVar2.show();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.s4.b
    public void unload() {
        close();
    }
}
