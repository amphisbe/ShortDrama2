package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Is {
    private String BPf;
    private String Czi;
    private int Db;
    private int Is;
    private int LQ;
    private String Ofk;
    private int Rct;
    private int YM;
    private int ZMn;
    private long ax;
    private PAGRequest cHk;
    private int fw;
    private String gb;
    private String gq;
    private String id;
    private Context jK;
    private boolean kf;
    private String pFY;
    private gq pn;

    public Is(@NonNull PAGRequest pAGRequest, @NonNull String str, @NonNull int i) {
        this.gb = "";
        this.pFY = com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.ax();
        this.ax = SystemClock.elapsedRealtime();
        this.Is = 640;
        this.Rct = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        this.Db = 0;
        this.kf = true;
        this.YM = 1;
        this.ZMn = 1;
        this.BPf = "-1";
        this.Ofk = "";
        if (!TextUtils.isEmpty(str) && str.contains("pagm_test_slot_")) {
            String[] strArrSplit = str.split("&");
            if (strArrSplit.length == 2) {
                str = strArrSplit[0];
                this.Ofk = com.bytedance.sdk.openadsdk.mediation.Rct.LQ.Czi.gb(strArrSplit[1]);
                this.Db = 2;
            }
        }
        this.cHk = pAGRequest;
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(this.cHk);
        this.Czi = str;
        this.LQ = i;
        this.jK = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
        this.BPf = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.kf().pFY(this.Czi, "-1");
        Map<String, Object> extraInfo = pAGRequest.getExtraInfo();
        if (extraInfo != null) {
            String str2 = (String) extraInfo.get(PAGMConst.KEY_SCENARIO);
            if (!TextUtils.isEmpty(str2)) {
                this.id = str2;
            }
        }
        if (this.LQ == 1 && (pAGRequest instanceof PAGBannerRequest)) {
            PAGBannerSize adSize = ((PAGBannerRequest) pAGRequest).getAdSize();
            this.Is = adSize.getWidth();
            this.Rct = adSize.getHeight();
        }
        if (this.LQ == 3 && (pAGRequest instanceof PAGAppOpenRequest)) {
            this.fw = ((PAGAppOpenRequest) pAGRequest).getTimeout();
        }
        ED();
    }

    public void gb(Is is) {
        this.pFY = is.cHk();
        this.YM = is.Rct();
        this.kf = true;
    }

    public Map<String, Object> pFY() {
        return this.cHk.getExtraInfo();
    }

    public gq BPf() {
        return this.pn;
    }

    public int CJb() {
        return this.ZMn;
    }

    public Context Czi() {
        return this.jK;
    }

    public boolean Db() {
        return this.kf;
    }

    public int Is() {
        return this.LQ;
    }

    public int LQ() {
        return this.Rct;
    }

    public String Ofk() {
        return this.id;
    }

    public int Rct() {
        return this.YM;
    }

    public String YM() {
        return this.gq;
    }

    public long ZMn() {
        return this.ax;
    }

    public Bundle ax() {
        return this.cHk.getNetworkExtrasBundle();
    }

    public String cHk() {
        return this.pFY;
    }

    public String eo() {
        return this.BPf;
    }

    public int fw() {
        return this.fw;
    }

    public int gq() {
        return this.cHk.getMuteStatus();
    }

    public int id() {
        return this.Is;
    }

    public String jK() {
        return this.Czi;
    }

    public String kf() {
        return this.Ofk;
    }

    public void pFY(int i) {
        this.Db = i;
    }

    public int pn() {
        return this.Db;
    }

    private void ED() {
        this.pn = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().ax(this.Czi);
        if (this.Db == 2) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.Czi, "load by test id");
            this.pn = com.bytedance.sdk.openadsdk.mediation.Rct.LQ.Czi.gb(this.pn, this);
        } else if (com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY()) {
            this.pn = com.bytedance.sdk.openadsdk.mediation.Rct.LQ.Czi.pFY(this.pn, this);
        }
        if (this.pn == null) {
            this.pn = gq.gb(this);
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gq(this);
        }
    }

    public Is gb(int i) {
        return new Is(this, i, true);
    }

    public Is gb() {
        return new Is(this, 4, false);
    }

    public void gb(String str) {
        this.gq = str;
    }

    public Is(Is is, int i, boolean z) {
        this.gb = "";
        this.pFY = com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.ax();
        this.ax = SystemClock.elapsedRealtime();
        this.Is = 640;
        this.Rct = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        this.Db = 0;
        this.kf = true;
        this.YM = 1;
        this.ZMn = 1;
        this.BPf = "-1";
        this.pFY = com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.ax();
        this.ax = SystemClock.elapsedRealtime();
        this.gq = null;
        this.BPf = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.kf().pFY(this.Czi, "-1");
        this.kf = false;
        if (z) {
            this.YM = i;
        } else {
            this.ZMn = i;
        }
        this.gb = is.cHk();
        this.cHk = is.cHk;
        this.Czi = is.Czi;
        this.Ofk = is.Ofk;
        this.id = is.id;
        this.LQ = is.LQ;
        this.Is = is.Is;
        this.Rct = is.Rct;
        this.Db = is.Db;
        this.pn = is.pn;
        this.jK = is.jK;
    }
}
