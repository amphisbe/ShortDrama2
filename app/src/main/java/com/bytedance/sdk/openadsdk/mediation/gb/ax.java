package com.bytedance.sdk.openadsdk.mediation.gb;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.mediation.Is.fw;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax {
    private boolean ax;
    private Context gb;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.jK gq;
    private gq pFY;

    public void gb(String str, gq gqVar) {
        this.pFY = gqVar;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarAx = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ax(str);
        if (this.ax || gbVarAx != null) {
            gb(str, gbVarAx);
        }
    }

    public ax(Context context) {
        this.gb = context;
    }

    private void gb(final String str, @Nullable com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar) {
        PAGMAdapter pAGMAdapterGb;
        if (this.gb == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMInitAdn", "adn init context is null");
            gq gqVar = this.pFY;
            if (gqVar != null) {
                gqVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(1, "adn init context is null"));
                return;
            }
            return;
        }
        if (gbVar != null && gbVar.ax().ax()) {
            pAGMAdapterGb = gb.gb().pFY(str);
        } else {
            pAGMAdapterGb = gb.gb().gb(str);
        }
        if (pAGMAdapterGb == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMInitAdn", "get adapter object fail");
            gq gqVar2 = this.pFY;
            if (gqVar2 != null) {
                gqVar2.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(2, "get adapter object fail"));
                return;
            }
            return;
        }
        List<String> listKf = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().kf();
        if (listKf != null && !PAGMConst.ADN_NAME_PANGLE.equals(str) && listKf.contains(str)) {
            gq gqVar3 = this.pFY;
            if (gqVar3 != null) {
                gqVar3.gb();
            }
            com.bytedance.sdk.openadsdk.mediation.id.gb.gb(str, (Pair<Boolean, String>) new Pair(Boolean.TRUE, "disableInitAdn contain"));
            return;
        }
        List<String> listPn = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().pn();
        if (listPn != null && !str.equals(PAGMConst.ADN_NAME_PANGLE) && !listPn.contains(str)) {
            gq gqVar4 = this.pFY;
            if (gqVar4 != null) {
                gqVar4.gb();
            }
            com.bytedance.sdk.openadsdk.mediation.id.gb.gb(str, (Pair<Boolean, String>) new Pair(Boolean.TRUE, "selectiveInitAdn not contain"));
            return;
        }
        Bundle bundle = new Bundle();
        if (gbVar != null) {
            bundle = gb.gb(gbVar.Czi());
            if (gbVar.jK()) {
                gq gqVar5 = this.pFY;
                if (gqVar5 != null) {
                    gqVar5.gb();
                }
                com.bytedance.sdk.openadsdk.mediation.id.gb.gb(str, (Pair<Boolean, String>) new Pair(Boolean.TRUE, "no initialize is 1"));
                return;
            }
            bundle.putString("app_id", gbVar.gb());
            bundle.putString("app_key", gbVar.pFY());
        }
        Bundle bundle2 = bundle;
        if (this.ax && this.gq != null) {
            throw null;
        }
        Bundle bundle3 = new Bundle();
        if (str.equals(AppLovinMediationProvider.MAX) || str.equals("pangle_m") || str.equals(PAGMConst.ADN_NAME_APPLOVIN)) {
            bundle3.putStringArrayList("panglem_ad_placement", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().Db());
        }
        try {
            pAGMAdapterGb.initialize(new PAGMInitConfiguration(this.gb.getApplicationContext(), bundle2, bundle3, com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().fw(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().BPf(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ZMn(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb(), com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()), new PAGMInitializationCompleteCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.gb.ax.1
                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback
                public void onInitializationFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                    if (ax.this.pFY != null) {
                        ax.this.pFY.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                    }
                    if (pAGMErrorModel != null) {
                        com.bytedance.sdk.openadsdk.mediation.id.gb.gb(str, (Pair<Boolean, String>) new Pair(Boolean.FALSE, "errorCode = " + pAGMErrorModel.getErrorCode() + " errorMessage = " + pAGMErrorModel.getErrorMessage()));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback
                public void onInitializationSucceeded() {
                    if (ax.this.pFY != null) {
                        ax.this.pFY.gb();
                    }
                    if (TextUtils.equals(str, PAGMConst.ADN_NAME_PANGLE)) {
                        fw.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
                    }
                    com.bytedance.sdk.openadsdk.mediation.id.gb.gb(str, (Pair<Boolean, String>) new Pair(Boolean.TRUE, ""));
                }
            });
        } catch (Throwable unused) {
            com.bytedance.sdk.openadsdk.mediation.id.gb.gb(str, (Pair<Boolean, String>) new Pair(Boolean.FALSE, "errorCode = 1 errorMessage = " + str + " adn sdk not found"));
        }
    }
}
