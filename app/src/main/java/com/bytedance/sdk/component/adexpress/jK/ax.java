package com.bytedance.sdk.component.adexpress.jK;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax {
    private WeakReference<pFY> gb;

    @JavascriptInterface
    public void adAnalysisData(String str) {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get();
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<pFY> weakReference = this.gb;
        return (weakReference == null || weakReference.get() == null) ? "" : this.gb.get().adInfo();
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<pFY> weakReference = this.gb;
        return (weakReference == null || weakReference.get() == null) ? "" : this.gb.get().appInfo();
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().changeVideoState(str);
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().clickEvent(str);
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().dynamicTrack(str);
    }

    public void gb(pFY pfy) {
        this.gb = new WeakReference<>(pfy);
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<pFY> weakReference = this.gb;
        return (weakReference == null || weakReference.get() == null) ? "" : this.gb.get().getCurrentVideoState();
    }

    @JavascriptInterface
    public String getData(String str) {
        WeakReference<pFY> weakReference = this.gb;
        return (weakReference == null || weakReference.get() == null) ? "" : this.gb.get().getData(str);
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<pFY> weakReference = this.gb;
        return (weakReference == null || weakReference.get() == null) ? "" : this.gb.get().getTemplateInfo();
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().initRenderFinish();
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().muteVideo(str);
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().renderDidFinish(str);
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().gb(str);
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().skipVideo();
    }

    @JavascriptInterface
    public void videoFrameChanged(String str) {
        WeakReference<pFY> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().videoFrameChanged(str);
    }

    public ax(pFY pfy) {
        this.gb = new WeakReference<>(pfy);
    }
}
