package com.bytedance.sdk.openadsdk.mediation.Rct.cHk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.mediation.Is.fw;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax;
import com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    private Context gb;
    private InterfaceC0305gb pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.cHk.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0305gb {
        void gb(int i, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar);
    }

    public void gb(String str, InterfaceC0305gb interfaceC0305gb) {
        this.pFY = interfaceC0305gb;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarPFY = jK.gb().gq().pFY(str);
        if (gbVarPFY != null) {
            gb(str, gbVarPFY);
        }
    }

    public gb(Context context) {
        this.gb = context;
    }

    private void gb(final String str, @Nullable com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar) {
        PAGMAdapter pAGMAdapterGb;
        if (this.gb == null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb("PAGMInitAdn", "adn init context is null");
            InterfaceC0305gb interfaceC0305gb = this.pFY;
            if (interfaceC0305gb != null) {
                interfaceC0305gb.gb(cHk.gq, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(1, "adn init context is null"));
                return;
            }
            return;
        }
        if (gbVar != null && gbVar.ax().ax()) {
            pAGMAdapterGb = ax.gb().pFY(str);
        } else {
            pAGMAdapterGb = ax.gb().gb(str);
        }
        if (pAGMAdapterGb == null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb("PAGMInitAdn", "get adapter object fail");
            InterfaceC0305gb interfaceC0305gb2 = this.pFY;
            if (interfaceC0305gb2 != null) {
                interfaceC0305gb2.gb(cHk.gq, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(2, "get adapter object fail"));
                return;
            }
            return;
        }
        List<String> listKf = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().kf();
        if (listKf != null && !PAGMConst.ADN_NAME_PANGLE.equals(str) && listKf.contains(str)) {
            InterfaceC0305gb interfaceC0305gb3 = this.pFY;
            if (interfaceC0305gb3 != null) {
                interfaceC0305gb3.gb(cHk.jK, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(1, "disableInitAdn contain"));
                return;
            }
            return;
        }
        List<String> listPn = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().pn();
        if (listPn != null && !str.equals(PAGMConst.ADN_NAME_PANGLE) && !listPn.contains(str)) {
            InterfaceC0305gb interfaceC0305gb4 = this.pFY;
            if (interfaceC0305gb4 != null) {
                interfaceC0305gb4.gb(cHk.jK, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(1, "selectiveInitAdn not contain"));
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        if (gbVar != null) {
            bundle = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb(gbVar.Czi());
            if (gbVar.jK()) {
                InterfaceC0305gb interfaceC0305gb5 = this.pFY;
                if (interfaceC0305gb5 != null) {
                    interfaceC0305gb5.gb(cHk.cHk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(1, "no initialize is 1"));
                    return;
                }
                return;
            }
            bundle.putString("app_id", gbVar.gb());
            bundle.putString("app_key", gbVar.pFY());
        }
        Bundle bundle2 = bundle;
        Bundle bundle3 = new Bundle();
        if (str.equals(AppLovinMediationProvider.MAX) || str.equals("pangle_m") || str.equals(PAGMConst.ADN_NAME_APPLOVIN)) {
            bundle3.putStringArrayList("panglem_ad_placement", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().Db());
        }
        try {
            pAGMAdapterGb.initialize(new PAGMInitConfiguration(this.gb.getApplicationContext(), bundle2, bundle3, com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().fw(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().BPf(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ZMn(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb(), com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY()), new PAGMInitializationCompleteCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.cHk.gb.1
                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback
                public void onInitializationFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                    if (gb.this.pFY != null) {
                        gb.this.pFY.gb(cHk.gq, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback
                public void onInitializationSucceeded() {
                    if (gb.this.pFY != null) {
                        gb.this.pFY.gb(cHk.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(0, "init success"));
                    }
                    if (TextUtils.equals(str, PAGMConst.ADN_NAME_PANGLE)) {
                        fw.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
                    }
                }
            });
        } catch (Throwable unused) {
            this.pFY.gb(cHk.gq, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(1, "adn init crash"));
        }
    }
}
