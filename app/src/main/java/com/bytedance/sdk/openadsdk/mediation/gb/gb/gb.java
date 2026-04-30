package com.bytedance.sdk.openadsdk.mediation.gb.gb;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb extends com.bytedance.sdk.openadsdk.mediation.gb.jK {
    private PAGMBannerAd LQ;
    public com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb id;

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public String Ofk() {
        PAGMAdapter pAGMAdapter = this.Ofk;
        if (pAGMAdapter == null) {
            return null;
        }
        try {
            return pAGMAdapter.getSDKVersionInfo();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public void gb(Context context, Map<String, Object> map) throws JSONException {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy = this.cHk;
        if (!(pfy instanceof com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb)) {
            gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb("ClassCastException：load ad fail mGMAdSlotBanner is not GMAdSlotBanner"));
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb gbVar = (com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb) pfy;
        this.id = gbVar;
        int[] iArrGb = gb(gbVar.ax(), this.id);
        Bundle bundleGb = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb(this.Czi, jK(), this.pFY.nU(), map);
        if (!bundleGb.containsKey("adn_slot_id")) {
            bundleGb.putString("adn_slot_id", gq());
        }
        Activity activityYM = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().YM();
        Is is = this.ax;
        this.Ofk.loadBannerAd(new PAGMBannerAdConfiguration(context, activityYM, is != null ? is.Rct() : "", bundleGb, com.bytedance.sdk.openadsdk.mediation.gb.gb.gb(this.Ofk, map), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().fw(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().BPf(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ZMn(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb(), new PAGMBannerSize(iArrGb[0], iArrGb[1]), com.bytedance.sdk.openadsdk.mediation.gb.gb.gb(map)), new PAGMAdLoadCallback<PAGMBannerAd>() { // from class: com.bytedance.sdk.openadsdk.mediation.gb.gb.gb.1
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public void onSuccess(PAGMBannerAd pAGMBannerAd) {
                gb.this.LQ = pAGMBannerAd;
                gb.this.gb(new com.bytedance.sdk.openadsdk.mediation.ax.ax(pAGMBannerAd));
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
            public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                gb.this.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public void id() {
        PAGMBannerAd pAGMBannerAd = this.LQ;
        if (pAGMBannerAd != null) {
            pAGMBannerAd.onDestroy();
        }
    }

    public final int[] gb(int i, com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb gbVar) {
        switch (i) {
            case 1:
                return new int[]{Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50};
            case 2:
                return new int[]{Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 100};
            case 3:
                return new int[]{300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION};
            case 4:
                return new int[]{468, 60};
            case 5:
                return new int[]{728, 90};
            case 6:
                if (gbVar.gb() > 0 && gbVar.pFY() > 0) {
                    return new int[]{gbVar.gb(), gbVar.pFY()};
                }
                break;
        }
        return new int[]{Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50};
    }
}
