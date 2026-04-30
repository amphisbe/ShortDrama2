package com.bytedance.sdk.openadsdk.Czi;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.Rct;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.gq.ax;
import com.bytedance.sdk.openadsdk.kf.ax;
import com.bytedance.sdk.openadsdk.utils.UF;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY {
    private static final String[] gb = {"gecko16-normal-useast5.tiktokv.us"};

    public interface gb {
        void gb();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.Czi.pFY$pFY, reason: collision with other inner class name */
    public static class C0236pFY {
        private static final pFY gb = new pFY();
    }

    public ILoader pFY() {
        try {
            return GeckoHubImp.inst(ZMn.gb()).getGeckoResLoader();
        } catch (Throwable th) {
            CJb.gb("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    private pFY() {
        try {
            GeckoHubImp.inst(ZMn.gb());
        } catch (Throwable th) {
            CJb.gb("GeckoHub", "GeckoHubImp init error", th);
        }
    }

    public static void ax() {
        try {
            GeckoHubImp.setThreadPoolExecutorCallback(new IThreadPoolCallback() { // from class: com.bytedance.sdk.openadsdk.Czi.pFY.2
                @Override // com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback
                public ExecutorService getThreadPool() {
                    return UF.jK();
                }
            });
        } catch (Throwable th) {
            CJb.gb("GeckoHub", "setThreadPoolExecutor error", th);
        }
    }

    public static pFY gb() {
        return C0236pFY.gb;
    }

    private static String gq() {
        String[] strArrXQf = ZMn.gq().xQf();
        if (strArrXQf == null) {
            strArrXQf = gb;
        }
        String str = strArrXQf[new SecureRandom().nextInt(strArrXQf.length)];
        if (TextUtils.isEmpty(str)) {
            SecureRandom secureRandom = new SecureRandom();
            String[] strArr = gb;
            return strArr[secureRandom.nextInt(strArr.length)];
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(Map<String, bwT> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put("success", false);
                jSONObject2.put("msg", str);
                jSONObject2.put("code", 1);
                jSONObject = jSONObject2;
            }
            Iterator<bwT> it = map.values().iterator();
            while (it.hasNext()) {
                ax.gb(it.next(), jSONObject);
            }
        } catch (Throwable th) {
            CJb.gb("GeckoHub", "upLoadStateEvent error", th);
        }
    }

    public void gb(Map<String, bwT> map) {
        gb(map, (gb) null, false);
    }

    public void gb(final Map<String, bwT> map, final gb gbVar, boolean z) {
        try {
            String strGb = Rct.gb(ZMn.gb());
            if (TextUtils.isEmpty(strGb)) {
                return;
            }
            for (bwT bwt : map.values()) {
                if (bwt != null) {
                    if (!z && bwt.DND()) {
                        map.remove(bwt.GUg());
                    } else {
                        ax.pFY(bwt);
                    }
                }
            }
            if (map.isEmpty()) {
                return;
            }
            GeckoHubImp.setRandomHost(gq());
            GeckoHubImp.inst(ZMn.gb()).preload(strGb, new IStatisticMonitor() { // from class: com.bytedance.sdk.openadsdk.Czi.pFY.1
                @Override // com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor
                public void upload(String str, JSONObject jSONObject) {
                    if ("geckosdk_update_stats".equals(str)) {
                        bwT bwt2 = (bwT) map.get(jSONObject.optString("channel"));
                        if (bwt2 != null) {
                            ax.gb.gb(str, jSONObject, bwt2);
                            return;
                        }
                        return;
                    }
                    if ("download_gecko_end".equals(str)) {
                        gb gbVar2 = gbVar;
                        if (gbVar2 != null) {
                            gbVar2.gb();
                        }
                        pFY.pFY(map, jSONObject, "");
                    }
                }
            }, map.keySet(), new com.bytedance.sdk.openadsdk.Czi.gb());
        } catch (Throwable th) {
            pFY(map, null, th.toString());
            CJb.gb("GeckoHub", "releaseGeckoResLoader error", th);
        }
    }

    public void gb(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(ZMn.gb()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th) {
                CJb.gb("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    public WebResourceResponseModel gb(ILoader iLoader, String str, String str2) {
        if (iLoader == null) {
            return null;
        }
        try {
            return GeckoHubImp.inst(ZMn.gb()).findResAndMsg(iLoader, str, str2);
        } catch (Throwable th) {
            CJb.gb("GeckoHub", "findRes error", th);
            return null;
        }
    }

    public int gb(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(ZMn.gb()).getResCount(iLoader, str);
        } catch (Throwable th) {
            CJb.gb("GeckoHub", "getResCount error", th);
            return 0;
        }
    }
}
