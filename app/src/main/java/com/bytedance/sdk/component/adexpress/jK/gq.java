package com.bytedance.sdk.component.adexpress.jK;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.gb.lw;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gq {
    private WeakReference<lw> gb;

    public void gb(lw lwVar) {
        this.gb = new WeakReference<>(lwVar);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<lw> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().invokeMethod(str);
    }

    public gq(lw lwVar) {
        this.gb = new WeakReference<>(lwVar);
    }
}
