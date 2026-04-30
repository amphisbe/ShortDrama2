package com.bytedance.sdk.openadsdk.gq;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class id {
    private int Czi;
    private long LQ;
    private final WebView Ofk;
    private int cHk;
    private final bwT gb;
    private final boolean jK;
    private String id = "landingpage";
    private final Map<Integer, Long> pFY = new HashMap();
    private final List<Integer> ax = new ArrayList();
    private final Map<Integer, String> gq = new HashMap();

    public void gb(String str, int i) {
        if (this.jK) {
            i++;
        }
        if (gb(true)) {
            ax.gb(this.gb, this.id, this.cHk, str, i);
            this.gq.put(Integer.valueOf(this.cHk), str);
            this.LQ = SystemClock.elapsedRealtime();
        }
    }

    public void pFY(String str) {
        String str2 = this.gq.get(Integer.valueOf(this.cHk));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        String str3 = str2;
        int i = this.cHk;
        if (i > 0) {
            ax.gb(this.gb, this.id, i, str3, str, 1);
        }
    }

    public void ax(String str) {
        this.id = str;
    }

    public id(bwT bwt, WebView webView, boolean z) {
        this.gb = bwt;
        this.Ofk = webView;
        this.jK = z;
    }

    private void pFY(boolean z) {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = this.Ofk.copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                if (z) {
                    int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
                    this.cHk = currentIndex + 1;
                    if (this.jK) {
                        this.cHk = currentIndex + 2;
                        return;
                    }
                    return;
                }
                int currentIndex2 = webBackForwardListCopyBackForwardList.getCurrentIndex();
                this.Czi = currentIndex2 + 1;
                if (this.jK) {
                    this.Czi = currentIndex2 + 2;
                }
            }
        } catch (Throwable th) {
            CJb.ax("ArbitrageLandingLog", th.toString());
        }
    }

    public void gb(String str) {
        if (gb(false)) {
            ax.gb(this.gb, this.id, this.cHk, str, SystemClock.elapsedRealtime() - this.LQ);
        }
    }

    public void gb(WebView webView, String str) {
        bwT bwt = this.gb;
        if (bwt == null || !com.bytedance.sdk.component.id.pFY.gb(bwt.CJb().pFY(), str)) {
            return;
        }
        String str2 = this.gq.get(Integer.valueOf(this.cHk));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        ax.gb(this.gb, this.id, this.cHk, str2, str, 2);
    }

    private boolean gb(boolean z) {
        int i = z ? this.cHk : this.Czi;
        pFY(z);
        int i2 = z ? this.cHk : this.Czi;
        return i2 > 0 && i2 != i;
    }
}
