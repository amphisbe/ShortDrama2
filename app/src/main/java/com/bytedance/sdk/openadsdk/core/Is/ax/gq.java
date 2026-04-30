package com.bytedance.sdk.openadsdk.core.Is.ax;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import com.bytedance.sdk.component.adexpress.pFY.Is;
import com.bytedance.sdk.component.adexpress.pFY.pn;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.id.kf;
import com.bytedance.sdk.openadsdk.core.model.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.core.widget.gb.jK;
import com.bytedance.sdk.openadsdk.utils.BPf;
import com.bytedance.sdk.openadsdk.utils.Dy;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq implements Is, ax<cHk> {
    private int Czi;
    private cHk ax;
    private gb cHk;
    private Context gb;
    private nU gq;
    private String jK;
    private bwT pFY;

    @Override // com.bytedance.sdk.component.adexpress.pFY.Is
    public void gb(View view, int i, com.bytedance.sdk.component.adexpress.ax axVar) {
    }

    private void Czi() {
        this.ax.setBackgroundColor(0);
        this.ax.setBackgroundResource(R.color.transparent);
        this.ax.setVisibility(8);
        gb(this.ax);
        if (this.pFY != null) {
            this.ax.setWebViewClient(new jK(this.gb, this.gq, this.pFY.yP(), null, false));
        }
        com.bytedance.sdk.component.adexpress.jK.jK.gb().gb(this.ax, this.gq);
        this.ax.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.gq));
    }

    private void Ofk() {
        nU nUVar = new nU(this.gb);
        this.gq = nUVar;
        nUVar.pFY(this.ax).gb(this.pFY).ax(this.pFY.yP()).gq(this.pFY.Ii()).jK(this.pFY.YsS()).gb(com.bytedance.sdk.openadsdk.core.id.gb.pFY.gb(0.0f, 0.0f, false, this.pFY, null, null)).gb(this).gb(this.ax);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.ax.ax
    public void ax() {
        nU nUVar = this.gq;
        if (nUVar != null) {
            nUVar.ax();
        }
        this.gq = null;
        try {
            cHk chk = this.ax;
            if (chk != null) {
                ViewGroup viewGroup = (ViewGroup) chk.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.ax);
                }
                this.ax.YM();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.ax.ax
    /* JADX INFO: renamed from: cHk, reason: merged with bridge method [inline-methods] */
    public cHk gq() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.Is
    public void gb(pn pnVar) {
    }

    public nU jK() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.ax.ax
    public void pFY() {
        if (TextUtils.isEmpty(this.jK)) {
            this.ax.setVisibility(8);
        } else {
            this.ax.a_(this.jK);
        }
    }

    public gq(Context context, bwT bwt) {
        this.Czi = 1;
        this.gb = context;
        this.pFY = bwt;
        this.Czi = bwt.Rnz();
        this.jK = ZMn.pFY(this.pFY).gb(this.Czi == 1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.ax.ax
    public void gb() {
        this.ax = new cHk(this.gb);
        Czi();
        Ofk();
        Dy.gb(this.ax, false, this.pFY.qX(), false, new Dy.pFY() { // from class: com.bytedance.sdk.openadsdk.core.Is.ax.gq.1
            @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
            public void gb(View view, boolean z) {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
            public void gb(boolean z) {
                gq.this.gb(z);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
            public void pFY() {
                gq.this.gb(false);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
            public void gb() {
                gq.this.gb(true);
            }
        }, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.ax.ax
    public void gb(gb gbVar) {
        this.cHk = gbVar;
    }

    private void gb(cHk chk) {
        if (chk == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(this.gb).gb(false).gb(chk.getWebView());
            chk.setVerticalScrollBarEnabled(false);
            chk.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(chk);
            chk.pn();
            chk.setUserAgentString(BPf.gb(chk.getWebView(), BuildConfig.VERSION_CODE));
            chk.setMixedContentMode(0);
            chk.setJavaScriptEnabled(true);
            chk.setJavaScriptCanOpenWindowsAutomatically(true);
            chk.setDomStorageEnabled(true);
            chk.setDatabaseEnabled(true);
            chk.setAllowFileAccess(false);
            chk.setSupportZoom(true);
            chk.setBuiltInZoomControls(true);
            chk.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            chk.setUseWideViewPort(true);
            chk.setCacheMode(-1);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.ax.ax
    public void gb(kf kfVar) {
        nU nUVar = this.gq;
        if (nUVar != null) {
            nUVar.gb(kfVar);
        }
    }

    public void gb(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", !z ? 1 : 0);
        } catch (Exception e) {
            e.getMessage();
        }
        this.gq.gb("visibleStateChange", jSONObject);
    }
}
