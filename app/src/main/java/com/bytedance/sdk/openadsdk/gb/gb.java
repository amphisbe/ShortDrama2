package com.bytedance.sdk.openadsdk.gb;

import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.ZMn.ax;
import com.bytedance.sdk.openadsdk.ZMn.gq;
import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.settings.id;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.vungle.ads.internal.Constants;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    public static boolean gb(PAGLoadListener pAGLoadListener) {
        if (id.gb()) {
            return false;
        }
        if (pAGLoadListener == null) {
            return true;
        }
        pAGLoadListener.onError(1000, "Ad request is temporarily paused, Please contact your AM");
        return true;
    }

    public static void gb(final Ofk ofk, final PAGLoadListener pAGLoadListener, final AdSlot adSlot) {
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.gb.1
            @Override // java.lang.Runnable
            public void run() {
                if (!pn.jK()) {
                    PAGLoadListener pAGLoadListener2 = pAGLoadListener;
                    if (pAGLoadListener2 != null) {
                        pAGLoadListener2.onError(10000, "Please exec TTAdSdk.init before load ad");
                        return;
                    }
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.id.pFY().Db()) {
                    PAGLoadListener pAGLoadListener3 = pAGLoadListener;
                    if (pAGLoadListener3 != null) {
                        pAGLoadListener3.onError(10004, com.bytedance.sdk.openadsdk.core.Ofk.gb(10004));
                        return;
                    }
                    return;
                }
                ax.gb(new gq() { // from class: com.bytedance.sdk.openadsdk.gb.gb.1.1
                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                        gbVar.pFY(Constants.LOAD_AD);
                        gbVar.ax(adSlot.getCodeId());
                        gbVar.gq(iwK.ax(adSlot.getDurationSlotType()));
                        gbVar.gb(BuildConfig.VERSION_NAME);
                        gbVar.Czi(iwK.gb(adSlot).toString());
                        return gbVar;
                    }
                });
                UF.gq(ofk);
            }
        };
        if (pn.jK()) {
            runnable.run();
        } else {
            pn.pFY().post(runnable);
        }
    }

    public static void gb(AdSlot.Builder builder, PAGRequest pAGRequest) {
        Map<String, Object> extraInfo;
        if (!pn.jK() || pAGRequest == null || builder == null || (extraInfo = pAGRequest.getExtraInfo()) == null) {
            return;
        }
        if (extraInfo.containsKey(CreativeInfo.c) && extraInfo.get(CreativeInfo.c) != null) {
            builder.setAdId(extraInfo.get(CreativeInfo.c).toString());
        }
        if (extraInfo.containsKey("creative_id") && extraInfo.get("creative_id") != null) {
            builder.setCreativeId(extraInfo.get("creative_id").toString());
        }
        if (extraInfo.containsKey("ext") && extraInfo.get("ext") != null) {
            builder.setExt(extraInfo.get("ext").toString());
        }
        if (!extraInfo.containsKey("media_extra") || extraInfo.get("media_extra") == null) {
            return;
        }
        builder.setMediaExtra(extraInfo.get("media_extra").toString());
    }

    public static boolean gb(String str, PAGRequest pAGRequest, PAGLoadListener pAGLoadListener) {
        if (TextUtils.isEmpty(str) && pAGLoadListener != null) {
            pAGLoadListener.onError(1, PAGErrorCode.PAGAdErrorCodeSlotIdNULLMsg);
            return true;
        }
        if (pAGRequest != null || pAGLoadListener == null) {
            return false;
        }
        pAGLoadListener.onError(2, PAGErrorCode.PAGAdErrorCodeRequestNULLMsg);
        return true;
    }
}
