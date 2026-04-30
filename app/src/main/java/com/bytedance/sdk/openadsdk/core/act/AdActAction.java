package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.customtabs.EngagementSignalsCallback;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.model.Rct;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class AdActAction {
    private CustomTabsSession Czi;
    private ActServiceConnection Ofk;
    private BindCustomTabsServiceCallback YM;
    private bwT ax;
    private String gq;
    private String jK;
    private Long kf;
    private Context pFY;
    private CustomTabsClient cHk = null;
    private boolean id = false;
    private boolean LQ = false;
    private boolean Is = false;
    private boolean Rct = false;
    private boolean Db = false;
    private long pn = 0;
    private pFY ZMn = new pFY() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1
        @Override // com.bytedance.sdk.openadsdk.core.act.pFY
        public void gb(final CustomTabsClient customTabsClient) {
            if (UF.cHk()) {
                AdActAction.this.gb(customTabsClient);
            } else {
                UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AdActAction.this.gb(customTabsClient);
                    }
                });
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.act.pFY
        public void gb() {
            AdActAction.this.cHk = null;
            AdActAction.this.Ofk = null;
            AdActAction.this.Czi = null;
        }
    };
    public EngagementSignalsCallback gb = new PAGEngagementSignalsCallback();
    private CustomTabsCallback fw = new PAGCustomTabsCallback();

    public interface BindCustomTabsServiceCallback {
        void onBindFail(int i, String str);

        void onBindSuccess(CustomTabsSession customTabsSession);
    }

    public class PAGCustomTabsCallback extends CustomTabsCallback {
        public PAGCustomTabsCallback() {
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onNavigationEvent(int i, Bundle bundle) {
            if (i == 1) {
                AdActAction.this.kf = Long.valueOf(SystemClock.elapsedRealtime());
                if (AdActAction.this.Rct || AdActAction.this.ax == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    AdActAction.this.gb("load_start", jSONObject, 0L);
                    AdActAction.this.Rct = true;
                    return;
                } catch (Throwable th) {
                    CJb.ax("AdActAction", th.getMessage());
                    return;
                }
            }
            if (i == 2) {
                if (AdActAction.this.LQ || AdActAction.this.kf == null || AdActAction.this.ax == null) {
                    return;
                }
                long jLongValue = AdActAction.this.kf.longValue() - SystemClock.elapsedRealtime();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("first_page", true);
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.put("url", AdActAction.this.jK);
                    jSONObject2.put("preload_h5_type", AdActAction.this.ax.pst());
                    AdActAction.this.gb("load_finish", jSONObject2, jLongValue);
                    AdActAction.this.LQ = true;
                    return;
                } catch (Throwable th2) {
                    CJb.ax("AdActAction", th2.getMessage());
                    return;
                }
            }
            if (i != 3) {
                if (i != 6) {
                    return;
                }
                AdActAction.this.gb();
                if (AdActAction.this.Db || AdActAction.this.ax == null || AdActAction.this.Is || AdActAction.this.LQ || AdActAction.this.kf == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.gq.ax.gb(AdActAction.this.ax, iwK.gb(AdActAction.this.ax), SystemClock.elapsedRealtime() - AdActAction.this.kf.longValue(), 0, 1);
                return;
            }
            if (AdActAction.this.Is || AdActAction.this.ax == null) {
                return;
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.putOpt("render_type", "h5");
                jSONObject3.putOpt("render_type_2", 0);
                jSONObject3.put("url", AdActAction.this.jK);
                jSONObject3.put("preload_h5_type", AdActAction.this.ax.pst());
                AdActAction.this.gb("load_fail", jSONObject3, 0L);
                AdActAction.this.Is = true;
            } catch (Throwable th3) {
                CJb.ax("AdActAction", th3.getMessage());
            }
        }
    }

    public class PAGEngagementSignalsCallback implements EngagementSignalsCallback {
        @Override // androidx.browser.customtabs.EngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(int i, Bundle bundle) {
        }

        @Override // androidx.browser.customtabs.EngagementSignalsCallback
        public void onSessionEnded(boolean z, Bundle bundle) {
        }

        public PAGEngagementSignalsCallback() {
        }

        @Override // androidx.browser.customtabs.EngagementSignalsCallback
        public void onVerticalScrollEvent(boolean z, Bundle bundle) {
            AdActAction.this.pn = System.currentTimeMillis();
            if (AdActAction.this.ax == null || AdActAction.this.id) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", AdActAction.this.jK);
                jSONObject.put("down_time", AdActAction.this.pn);
                long jCurrentTimeMillis = System.currentTimeMillis();
                jSONObject.put("up_time", jCurrentTimeMillis);
                com.bytedance.sdk.openadsdk.gq.ax.pFY(AdActAction.this.ax, "landingpage", "in_web_click", jSONObject, jCurrentTimeMillis - AdActAction.this.pn);
            } catch (Throwable th) {
                CJb.ax("AdActAction", th.getMessage());
            }
            if (!TextUtils.isEmpty(bwT.gb(AdActAction.this.pFY, AdActAction.this.ax))) {
                com.bytedance.sdk.openadsdk.gq.ax.gb("click", AdActAction.this.ax, new Rct.gb().pFY(AdActAction.this.pn).gb(System.currentTimeMillis()).pFY(id.pFY().gb() ? 1 : 2).ax(Lb.LQ(AdActAction.this.pFY)).gb(Lb.Ofk(AdActAction.this.pFY)).pFY(Lb.id(AdActAction.this.pFY)).gb(), "landingpage", true, (Map<String, Object>) new HashMap(), 2);
            }
            AdActAction.this.id = true;
        }
    }

    public AdActAction(Context context, bwT bwt, String str, String str2) {
        this.pFY = context;
        this.ax = bwt;
        this.gq = str;
        this.jK = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(CustomTabsClient customTabsClient) {
        this.cHk = customTabsClient;
        this.Czi = customTabsClient.newSession(this.fw);
        com.bytedance.sdk.openadsdk.kf.gb.pFY pfyGb = gb(9);
        try {
            CustomTabsSession customTabsSession = this.Czi;
            Bundle bundle = Bundle.EMPTY;
            if (customTabsSession.isEngagementSignalsApiAvailable(bundle)) {
                boolean engagementSignalsCallback = this.Czi.setEngagementSignalsCallback(this.gb, bundle);
                pfyGb.ax(1);
                gb.gb(1);
                if (engagementSignalsCallback) {
                    pfyGb.gq(1);
                    gb.pFY(1);
                } else {
                    gb.pFY(0);
                }
            } else {
                pfyGb.ax(0);
                gb.gb(0);
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(pfyGb);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback = this.YM;
            if (bindCustomTabsServiceCallback != null) {
                bindCustomTabsServiceCallback.onBindSuccess(this.Czi);
            }
        } catch (Throwable th) {
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.YM;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(11, th.getMessage());
            }
        }
    }

    public void gb(BindCustomTabsServiceCallback bindCustomTabsServiceCallback) {
        this.YM = bindCustomTabsServiceCallback;
        if (this.pFY == null || this.ax == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.gq.ax.gb(gb(8));
            String strGb = gb.gb(this.pFY);
            if (strGb == null) {
                return;
            }
            ActServiceConnection actServiceConnection = new ActServiceConnection(this.ZMn);
            this.Ofk = actServiceConnection;
            CustomTabsClient.bindCustomTabsService(this.pFY, strGb, actServiceConnection);
        } catch (Throwable th) {
            String message = th.getMessage();
            CJb.ax("AdActAction", message);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.YM;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(10, message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb() {
        try {
            ActServiceConnection actServiceConnection = this.Ofk;
            if (actServiceConnection == null) {
                return;
            }
            this.pFY.unbindService(actServiceConnection);
            this.cHk = null;
            this.Czi = null;
            this.Ofk = null;
        } catch (Throwable th) {
            CJb.ax("AdActAction", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, final JSONObject jSONObject, final long j) {
        if (this.ax == null || TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        bwT bwt = this.ax;
        com.bytedance.sdk.openadsdk.gq.ax.gb(jCurrentTimeMillis, bwt, iwK.gb(bwt), str, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.2
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2;
                Throwable th;
                try {
                    jSONObject.put("is_playable", ixo.pFY(AdActAction.this.ax) ? 1 : 0);
                    jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(AdActAction.this.ax) ? 1 : 0);
                    jSONObject2 = new JSONObject();
                } catch (Throwable th2) {
                    jSONObject2 = null;
                    th = th2;
                }
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    long j2 = j;
                    if (j2 <= 0) {
                        return jSONObject2;
                    }
                    jSONObject2.put("duration", j2);
                    return jSONObject2;
                } catch (Throwable th3) {
                    th = th3;
                    CJb.ax("AdActAction", th.getMessage());
                    return jSONObject2;
                }
            }
        });
    }

    private com.bytedance.sdk.openadsdk.kf.gb.pFY gb(int i) {
        com.bytedance.sdk.openadsdk.kf.gb.pFY pfy = new com.bytedance.sdk.openadsdk.kf.gb.pFY();
        pfy.gb(this.gq);
        pfy.gb(this.ax);
        pfy.pFY(iwK.gb(this.ax));
        pfy.gb(i);
        pfy.gb(false);
        pfy.pFY(8);
        return pfy;
    }
}
