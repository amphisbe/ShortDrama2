package com.bytedance.sdk.openadsdk.core.id;

import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq {
    private static volatile gq ax;
    private static int pFY;
    private final List<jK> gb = new ArrayList();

    public static gq gb() {
        if (ax == null) {
            synchronized (gq.class) {
                try {
                    if (ax == null) {
                        ax = new gq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ax;
    }

    public int ax() {
        return this.gb.size();
    }

    @Nullable
    public jK pFY() {
        jK jKVarRemove;
        if (ax() > 0 && (jKVarRemove = this.gb.remove(0)) != null) {
            return jKVarRemove;
        }
        return null;
    }

    public void ax(jK jKVar) {
        if (jKVar == null || jKVar.getWebView() == null) {
            return;
        }
        if (jKVar.getParent() != null) {
            ((ViewGroup) jKVar.getParent()).removeView(jKVar);
        }
        try {
            jKVar.removeAllViews();
            jKVar.Czi();
            jKVar.setWebChromeClient(null);
            jKVar.setWebViewClient(null);
            jKVar.setDownloadListener(null);
            jKVar.setDefaultTextEncodingName("UTF-8");
            jKVar.setAllowFileAccess(false);
            jKVar.setJavaScriptEnabled(true);
            jKVar.setCacheMode(-1);
            jKVar.setDatabaseEnabled(true);
            jKVar.setSupportZoom(false);
            jKVar.getWebView().setLayerType(0, null);
            jKVar.setBackgroundColor(0);
            jKVar.getWebView().setHorizontalScrollBarEnabled(false);
            jKVar.getWebView().setHorizontalScrollbarOverlay(false);
            jKVar.getWebView().setVerticalScrollBarEnabled(false);
            jKVar.getWebView().setVerticalScrollbarOverlay(false);
            com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(jKVar);
            jKVar.pn();
            jKVar.setMixedContentMode(0);
        } catch (Exception unused) {
        }
    }

    public void pFY(jK jKVar) {
        if (jKVar != null) {
            if (this.gb.size() >= pFY) {
                jKVar.YM();
            } else {
                if (this.gb.contains(jKVar)) {
                    return;
                }
                ax(jKVar);
                this.gb.add(jKVar);
            }
        }
    }

    @UiThread
    public void gb(jK jKVar) {
        if (jKVar != null) {
            pFY(jKVar);
        }
    }
}
