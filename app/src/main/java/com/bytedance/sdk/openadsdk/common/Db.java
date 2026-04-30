package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.gb.cHk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Db {
    private fw Czi;
    private YM Ofk;
    private final Context ax;
    private final String cHk;
    private final bwT gb;
    private com.bytedance.sdk.component.id.cHk gq;
    private ImageView jK;
    private RelativeLayout pFY;

    private static RelativeLayout gb(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new id(context));
        com.bytedance.sdk.component.id.cHk chk = new com.bytedance.sdk.component.id.cHk(context);
        chk.setId(com.bytedance.sdk.openadsdk.utils.YM.we);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, com.bytedance.sdk.openadsdk.utils.YM.TXb);
        relativeLayout.addView(chk, layoutParams);
        Ofk ofk = new Ofk(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ofk.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView(ofk, layoutParams2);
        return relativeLayout;
    }

    private void cHk() {
        RelativeLayout relativeLayoutGb = gb(this.ax);
        this.pFY = relativeLayoutGb;
        this.gq = (com.bytedance.sdk.component.id.cHk) relativeLayoutGb.findViewById(com.bytedance.sdk.openadsdk.utils.YM.we);
        fw fwVar = new fw(this.ax, (RelativeLayout) this.pFY.findViewById(com.bytedance.sdk.openadsdk.utils.YM.TXb), this.gb);
        this.Czi = fwVar;
        this.jK = fwVar.ax();
        this.Ofk = new YM(this.ax, (LinearLayout) this.pFY.findViewById(com.bytedance.sdk.openadsdk.utils.YM.WM), this.gq, this.gb, this.cHk);
    }

    public ImageView ax() {
        return this.jK;
    }

    public com.bytedance.sdk.component.id.cHk gq() {
        return this.gq;
    }

    public View jK() {
        return this.pFY;
    }

    public void pFY() {
        fw fwVar = this.Czi;
        if (fwVar != null) {
            fwVar.pFY();
        }
        YM ym = this.Ofk;
        if (ym != null) {
            ym.pFY();
        }
    }

    public Db(Context context, bwT bwt, String str) {
        this.ax = context;
        this.gb = bwt;
        this.cHk = str;
        cHk();
    }

    public void gb() {
        fw fwVar = this.Czi;
        if (fwVar != null) {
            fwVar.gb();
        }
        YM ym = this.Ofk;
        if (ym != null) {
            ym.gb();
        }
    }

    public void gb(WebView webView, int i, cHk.gb gbVar) {
        fw fwVar = this.Czi;
        if (fwVar != null) {
            fwVar.gb(i);
        }
        YM ym = this.Ofk;
        if (ym != null) {
            ym.gb(webView, gbVar);
        }
    }
}
