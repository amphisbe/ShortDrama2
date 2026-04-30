package com.bytedance.sdk.openadsdk.core.LQ;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.Rct;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.multipro.gq.gq;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.pgl.ssdk.ces.out.PglSSCallBack;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
class gb {
    private PglSSManager gb;
    private volatile boolean pFY;
    private volatile boolean ax = true;
    private volatile boolean gq = false;

    public void ax() {
        if (Ofk()) {
            id();
            if (this.gb != null) {
                pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.LQ.gb.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            HashMap map = new HashMap();
                            map.put(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ, ZMn.gq().Xr());
                            gb.this.gb.setCustomInfo(map);
                        } catch (Throwable th) {
                            CJb.ax("MSSdkImpl", "setCustomInfo", th.getMessage());
                        }
                    }
                });
            }
        }
    }

    public boolean pFY() {
        return this.pFY;
    }

    private Class LQ() {
        Class<PglSSManager> cls;
        try {
            cls = PglSSManager.class;
            String str = PglSSManager.REPORT_SCENE_ADSHOW;
            try {
                this.ax = true;
                return cls;
            } catch (Throwable unused) {
                this.ax = false;
                return cls;
            }
        } catch (Throwable unused2) {
            cls = null;
        }
    }

    private boolean Ofk() {
        if (!this.pFY && this.ax) {
            gb();
        }
        return this.pFY;
    }

    private void id() {
        if (this.gb == null) {
            this.gb = PglSSManager.getInstance();
        }
    }

    public int Czi() {
        if (this.ax) {
            return PglSSManager.getInitStatus();
        }
        return 5;
    }

    public synchronized void gb() {
        if (!this.pFY) {
            try {
                Context contextGb = ZMn.gb();
                String strGq = id.pFY().gq();
                if (TextUtils.isEmpty(strGq)) {
                    strGq = id.gb("app_id", Long.MAX_VALUE);
                }
                if (TextUtils.isEmpty(strGq)) {
                    return;
                }
                String strGb = Rct.gb(contextGb);
                String strPFY = com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY();
                PglSSConfig pglSSConfigBuild = PglSSConfig.builder().setAppId(strGq).setOVRegionType(2).setAdsdkVersion(BuildConfig.VERSION_NAME).build();
                String strPFY2 = gq.pFY("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(strPFY2)) {
                    map.put(PglSSConfig.CUSTOMINFO_KEY_IPV6, strPFY2);
                }
                Set<String> setYw = Db.Bt().yw();
                if (setYw != null && !setYw.isEmpty()) {
                    map.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, setYw);
                }
                String strFw = iwK.fw();
                if (!TextUtils.isEmpty(strFw)) {
                    map.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, strFw);
                }
                map.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, Db.Bt().eE());
                String strGb2 = com.bytedance.sdk.openadsdk.eo.gb.gb(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, "");
                if (!TextUtils.isEmpty(strGb2)) {
                    map.put(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, strGb2);
                }
                pglSSConfigBuild.setCustomInfo(map);
                pglSSConfigBuild.setCallBack(new PglSSCallBack() { // from class: com.bytedance.sdk.openadsdk.core.LQ.gb.1
                    @Override // com.pgl.ssdk.ces.out.PglSSCallBack
                    public void reportSoftDecData(final String str, final String str2) {
                        com.bytedance.sdk.openadsdk.kf.ax.gb(str, false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.core.LQ.gb.1.1
                            @Override // com.bytedance.sdk.openadsdk.kf.pFY
                            @Nullable
                            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                                return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb(str).pFY(str2);
                            }
                        });
                    }
                });
                PglSSManager.init(contextGb, pglSSConfigBuild, null, null, strGb, strPFY);
                id();
                this.pFY = true;
            } catch (Throwable unused) {
                LQ();
                this.pFY = false;
            }
            try {
                if (this.ax) {
                    ax(PglSSManager.getLoadError());
                }
            } catch (Throwable th) {
                CJb.ax("mssdk", th.getMessage());
            }
        }
    }

    public void pFY(String str) {
        if (Ofk()) {
            id();
            PglSSManager pglSSManager = this.gb;
            if (pglSSManager != null) {
                pglSSManager.setDeviceId(str);
            }
        }
    }

    public gb() {
        gb();
    }

    public long cHk() {
        if (!Ofk()) {
            return 0L;
        }
        id();
        PglSSManager pglSSManager = this.gb;
        if (pglSSManager == null) {
            return 0L;
        }
        return pglSSManager.getECForBidding();
    }

    public String gq() {
        if (!Ofk()) {
            return "";
        }
        id();
        PglSSManager pglSSManager = this.gb;
        if (pglSSManager == null) {
            return "";
        }
        return pglSSManager.getToken();
    }

    public String jK() {
        if (!Ofk()) {
            return "";
        }
        id();
        PglSSManager pglSSManager = this.gb;
        if (pglSSManager == null) {
            return "";
        }
        return pglSSManager.getSofChara();
    }

    private void ax(final String str) {
        if (this.gq || TextUtils.isEmpty(str)) {
            return;
        }
        ZMn.jK().gb(new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.core.LQ.gb.4
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("secsdk_init_error").pFY(str);
            }
        }, false);
        this.gq = true;
    }

    public void gb(String str) {
        if (Ofk()) {
            id();
            PglSSManager pglSSManager = this.gb;
            if (pglSSManager != null) {
                pglSSManager.setGaid(str);
            }
        }
    }

    public void gb(final Map<String, Object> map) {
        if (Ofk()) {
            id();
            if (this.gb != null) {
                pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.LQ.gb.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            gb.this.gb.setCustomInfo(map);
                        } catch (Throwable th) {
                            CJb.ax("MSSdkImpl", "setCustomInfo", th.getMessage());
                        }
                    }
                });
            }
        }
    }

    public void gb(String str, Map<String, Object> map) {
        if (Ofk()) {
            id();
            PglSSManager pglSSManager = this.gb;
            if (pglSSManager != null) {
                pglSSManager.reportNow(str, map);
            }
        }
    }

    public void gb(MotionEvent motionEvent) {
        if (pFY()) {
            id();
            PglSSManager pglSSManager = this.gb;
            if (pglSSManager != null) {
                pglSSManager.checkEventVirtual(motionEvent);
            }
        }
    }

    public Map<String, String> gb(String str, byte[] bArr) {
        Map<String, String> featureHash;
        return (!Ofk() || (featureHash = this.gb.getFeatureHash(str, bArr)) == null) ? new HashMap() : featureHash;
    }
}
