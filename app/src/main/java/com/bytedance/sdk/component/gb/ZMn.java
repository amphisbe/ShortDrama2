package com.bytedance.sdk.component.gb;

import android.webkit.WebView;
import com.bytedance.sdk.component.gb.gq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ZMn {
    static ED gb;
    private final WebView ax;
    private volatile boolean cHk;
    private final LQ gq;
    private final List<pn> jK;
    private final gb pFY;

    public static LQ gb(WebView webView) {
        return new LQ(webView);
    }

    private void pFY() {
        if (this.cHk) {
            id.gb(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }

    public ZMn gb(String str, jK<?, ?> jKVar) {
        return gb(str, (String) null, jKVar);
    }

    public ZMn(LQ lq) {
        ArrayList arrayList = new ArrayList();
        this.jK = arrayList;
        this.cHk = false;
        this.gq = lq;
        if (lq.Ofk && gb != null) {
            throw null;
        }
        if (lq.gb != null) {
            gb gbVar = lq.pFY;
            if (gbVar == null) {
                this.pFY = new lw();
            } else {
                this.pFY = gbVar;
            }
        } else {
            this.pFY = lq.pFY;
        }
        this.pFY.gb(lq, (eo) null);
        this.ax = lq.gb;
        arrayList.add(lq.LQ);
        Wm.gb(lq.Czi);
    }

    public ZMn gb(String str, String str2, jK<?, ?> jKVar) {
        pFY();
        this.pFY.Czi.gb(str, jKVar);
        return this;
    }

    public ZMn gb(String str, gq.pFY pfy) {
        return gb(str, (String) null, pfy);
    }

    public ZMn gb(String str, String str2, gq.pFY pfy) {
        pFY();
        this.pFY.Czi.gb(str, pfy);
        return this;
    }

    public void gb() {
        if (this.cHk) {
            return;
        }
        this.pFY.pFY();
        this.cHk = true;
        Iterator<pn> it = this.jK.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
