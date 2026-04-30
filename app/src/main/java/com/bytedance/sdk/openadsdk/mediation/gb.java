package com.bytedance.sdk.openadsdk.mediation;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMInitSuccessModel;
import com.bytedance.sdk.openadsdk.api.PAGMPreloadRequestInfo;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.init.PAGMConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGMSdk;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.ax;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.cHk;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Ofk;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.id;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb {
    private static final List<PAGMSdk.PAGMInitCallback> ax = new ArrayList();
    private static boolean gb;
    private static PAGMInitSuccessModel gq;
    private static int pFY;

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(Context context, Context context2, PAGMConfig pAGMConfig) {
        ZMn.pFY(context2);
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGMConfig.getAppId());
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGMConfig.getDebugLog());
        if (pAGMConfig.getDebugLog()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb();
            jK.gb();
            com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().gb().gb();
            com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().pFY().gb();
            com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().ax().gb();
        }
        com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(context2);
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(context);
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGMConfig.getCoppa());
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().pFY(pAGMConfig.getGdpr());
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ax(pAGMConfig.getCcpa());
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gq(pAGMConfig.getPA());
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(gb(pAGMConfig.getConfigUserInfoForSegment()), true);
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGMConfig.getCustomLocalConfig());
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGMConfig.getSelectiveInitAdn());
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().pFY(pAGMConfig.getDisableInitAdn());
    }

    public static void gb(final Context context, final PAGMConfig pAGMConfig, final PAGMSdk.PAGMInitCallback pAGMInitCallback) {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gb.1
            @Override // java.lang.Runnable
            public void run() {
                Context applicationContext;
                synchronized (gb.class) {
                    try {
                        if (pAGMInitCallback != null) {
                            if (gb.pFY == 1) {
                                gb.ax.add(pAGMInitCallback);
                                return;
                            } else if (gb.pFY == 2) {
                                pAGMInitCallback.success(gb.gq);
                                return;
                            }
                        }
                        int unused = gb.pFY = 1;
                        Context context2 = context;
                        try {
                            if (context2 == null) {
                                gb.pFY(pAGMInitCallback, new PAGErrorModel(4000, "Context is null, please check."));
                                return;
                            }
                            if (!com.bytedance.sdk.openadsdk.core.Ofk.gb.gb(context2)) {
                                gb.pFY(pAGMInitCallback, new PAGErrorModel(4000, "Pangle mediation switch false"));
                                return;
                            }
                            PAGMConfig pAGMConfig2 = pAGMConfig;
                            if (pAGMConfig2 == null) {
                                gb.pFY(pAGMInitCallback, new PAGErrorModel(4000, "PAGConfig is null, please check."));
                                return;
                            }
                            if (TextUtils.isEmpty(pAGMConfig2.getAppId())) {
                                gb.pFY(pAGMInitCallback, new PAGErrorModel(4000, "AppId is Empty, please check."));
                                return;
                            }
                            if (!(context2 instanceof Application) && (applicationContext = context2.getApplicationContext()) != null) {
                                context2 = applicationContext;
                            }
                            com.bytedance.sdk.openadsdk.core.Ofk.gb.gb();
                            gb.pFY(context2, context2, pAGMConfig);
                            gq.gb(context);
                            id.pFY().ax(1);
                            boolean unused2 = gb.gb = true;
                            PAGSdk.init(context2, pAGMConfig, new PAGSdk.PAGInitCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.gb.1.1
                                @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
                                public void fail(int i, String str) {
                                    gb.pFY(pAGMInitCallback, new PAGErrorModel(i, str));
                                }

                                @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
                                public void success() {
                                    gb.pFY(pAGMInitCallback);
                                }
                            });
                            gq.gb();
                        } catch (Throwable unused3) {
                            boolean unused4 = gb.gb = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    private static ax gb(PAGMUserInfoForSegment pAGMUserInfoForSegment) {
        if (pAGMUserInfoForSegment == null) {
            return null;
        }
        ax axVar = new ax();
        axVar.gb(pAGMUserInfoForSegment.getUserId());
        axVar.gb(pAGMUserInfoForSegment.getAge());
        axVar.gq(pAGMUserInfoForSegment.getGender());
        axVar.pFY(pAGMUserInfoForSegment.getChannel());
        axVar.ax(pAGMUserInfoForSegment.getSubChannel());
        axVar.gb(pAGMUserInfoForSegment.getCustomInfos());
        axVar.jK(pAGMUserInfoForSegment.getUserValueGroup());
        return axVar;
    }

    public static boolean gb(String str) {
        if (!gb) {
            return false;
        }
        if (!TextUtils.isEmpty(str) && str.contains("pagm_test_slot_")) {
            return true;
        }
        try {
            JSONArray jSONArrayAx = gq.ax();
            if (jSONArrayAx != null && jSONArrayAx.length() != 0) {
                for (int i = 0; i < jSONArrayAx.length(); i++) {
                    if (str.equals(jSONArrayAx.getString(i))) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void pFY(PAGMSdk.PAGMInitCallback pAGMInitCallback) {
        try {
            com.bytedance.sdk.openadsdk.mediation.id.pFY.jK();
            pFY = 2;
            PAGMInitSuccessModel pAGMInitSuccessModel = new PAGMInitSuccessModel(2000);
            gq = pAGMInitSuccessModel;
            if (pAGMInitCallback != null) {
                pAGMInitCallback.success(pAGMInitSuccessModel);
            }
            Iterator<PAGMSdk.PAGMInitCallback> it = ax.iterator();
            while (it.hasNext()) {
                it.next().success(gq);
            }
            ax.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void gb(Context context, List<PAGMPreloadRequestInfo> list, int i, int i2) {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfyGb;
        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().ax()) {
            gq.pFY(context, list, i, i2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (PAGMPreloadRequestInfo pAGMPreloadRequestInfo : list) {
            PAGRequest pagRequest = pAGMPreloadRequestInfo.getPagRequest();
            HashMap map = new HashMap();
            Map<String, Object> extraInfo = pagRequest.getExtraInfo();
            if (extraInfo != null) {
                for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                    map.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            if (pagRequest instanceof PAGRewardedRequest) {
                pfyGb = new Ofk.gb().gb(map).ax(pagRequest.getMuteStatus()).gb();
            } else if (pagRequest instanceof PAGInterstitialRequest) {
                pfyGb = new gq.gb().gb(map).ax(pagRequest.getMuteStatus()).gb();
            } else if (pagRequest instanceof PAGBannerRequest) {
                PAGBannerSize adSize = ((PAGBannerRequest) pagRequest).getAdSize();
                pfyGb = new gb.C0348gb().gb(6).gb(adSize.getWidth(), adSize.getHeight()).gb(map).pFY(pagRequest.getMuteStatus()).gb();
            } else if (pagRequest instanceof PAGNativeRequest) {
                pfyGb = new Czi.gb().gb(map).ax(pagRequest.getMuteStatus()).gb();
            } else if (pagRequest instanceof PAGAppOpenRequest) {
                pfyGb = new id.gb().gb(map).gq(pagRequest.getMuteStatus()).gb();
            }
            arrayList.add(new cHk(pfyGb, pAGMPreloadRequestInfo.getSlotIds()));
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.gb(context, arrayList, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void pFY(PAGMSdk.PAGMInitCallback pAGMInitCallback, PAGErrorModel pAGErrorModel) {
        try {
            pFY = 3;
            if (pAGMInitCallback != null) {
                pAGMInitCallback.fail(pAGErrorModel);
            }
            Iterator<PAGMSdk.PAGMInitCallback> it = ax.iterator();
            while (it.hasNext()) {
                it.next().fail(pAGErrorModel);
            }
            ax.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean gb(Context context) {
        return ED.gb("pagm_ad_disable", context).pFY("ad_disable", 0) == 1;
    }
}
