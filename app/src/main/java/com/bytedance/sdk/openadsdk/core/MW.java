package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.smartdigimkt.b0.a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class MW implements pst {
    private static final Map<Integer, String> ax = new HashMap<Integer, String>(12) { // from class: com.bytedance.sdk.openadsdk.core.MW.1
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, "gaid");
            put(4, "apk-sign");
            put(5, "screen_scale");
            put(6, "app_set_id_scope");
            put(7, "app_set_id");
            put(8, "installed_source");
            put(9, "app_running_time");
            put(10, "vendor");
            put(11, "model");
            put(12, "user_agent_device");
            put(13, "user_agent_webview");
            put(14, "sys_compiling_time");
            put(15, "sec_did");
            put(16, "url");
            put(17, "X-Argus");
            put(18, "X-Ladon");
            put(19, "X-Khronos");
            put(20, "X-Gorgon");
            put(21, "pangle_m");
            put(22, "screen_height");
            put(23, "screen_width");
            put(24, "rom_version");
            put(25, "carrier_name");
            put(26, a.h1);
            put(27, "conn_type");
            put(28, "boot");
            put(29, "feature_data");
            put(30, "t_ver");
            put(31, "aab");
            put(32, "w_ver");
            put(33, "is_fold");
            put(34, "abi");
            put(35, "is_multi");
        }
    };
    String gb = "com.union_test.internationad";
    String pFY = "8025677";
    private int gq = 0;

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public String ax() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public MW gb(String str) {
        id.pFY().gb(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    /* JADX INFO: renamed from: jK, reason: merged with bridge method [inline-methods] */
    public MW pFY(String str) {
        id.pFY().ax(str);
        return this;
    }

    public static void Czi() {
        try {
            com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.MW.3
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar.pFY("bidding_token");
                    return gbVar;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAdManagerImpl", th.getMessage());
        }
    }

    public static void Ofk() {
        try {
            com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.MW.4
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar.pFY("bidding_token");
                    return gbVar;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAdManagerImpl", th.getMessage());
        }
    }

    public static void cHk() {
        try {
            com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.MW.2
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar.pFY("bidding_token");
                    return gbVar;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAdManagerImpl", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public pst ax(int i) {
        this.gq = i;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public pst gb(int i) {
        id.pFY().Czi(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public int gq() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public pst jK(int i) {
        id.pFY().cHk(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public pst pFY(int i) {
        id.pFY().jK(i);
        return this;
    }

    private boolean id() {
        if (!"TX".equals(com.bytedance.sdk.openadsdk.core.settings.Db.Bt().vA()) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.Db.Bt().vA())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public pst ax(String str) {
        id.pFY().Ofk(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public pst gb() {
        com.bytedance.sdk.component.utils.kf.gb("PangleSDK-7562");
        com.bykv.vk.openvk.gb.gb.gb.Czi.ax.gb("PangleSDK-7562");
        com.bytedance.sdk.component.utils.CJb.gb("PangleSDK-7562");
        com.bytedance.sdk.component.utils.kf.pFY();
        com.bytedance.sdk.component.Czi.gb.gb();
        com.bykv.vk.openvk.gb.gb.gb.Czi.ax.gb();
        com.bytedance.sdk.component.utils.CJb.gb();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public pst gq(int i) {
        id.pFY().gq(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public int jK() {
        return id.pFY().Rct();
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public int pFY() {
        return id.pFY().Is();
    }

    private JSONObject pFY(PAGBiddingRequest pAGBiddingRequest) {
        try {
            PAGBannerSize bannerSize = pAGBiddingRequest.getBannerSize();
            if (bannerSize != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("width", bannerSize.getWidth());
                if (bannerSize.getType() == 3) {
                    jSONObject.put("height", bannerSize.getMaxHeight());
                } else {
                    jSONObject.put("height", bannerSize.getHeight());
                }
                jSONObject.put("type", bannerSize.getType());
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (com.bytedance.sdk.openadsdk.core.ZMn.gq().ixo(r5) == false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a A[Catch: all -> 0x02bc, TryCatch #0 {all -> 0x02bc, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x001d, B:9:0x0023, B:11:0x0031, B:18:0x004c, B:20:0x0050, B:22:0x005a, B:24:0x005e, B:27:0x0082, B:28:0x0096, B:30:0x00b1, B:34:0x00d0, B:33:0x00bf, B:35:0x00d7, B:37:0x00ef, B:41:0x0106, B:43:0x0123, B:45:0x0130, B:46:0x0139, B:48:0x020a, B:49:0x021a, B:52:0x0236, B:54:0x0241, B:55:0x0253, B:57:0x0260, B:60:0x026d, B:62:0x0273, B:64:0x0280, B:65:0x0296, B:67:0x029c, B:68:0x029f, B:70:0x02a5, B:71:0x02b1, B:38:0x00f5, B:40:0x0101, B:14:0x003c, B:16:0x0042), top: B:75:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: all -> 0x02bc, TryCatch #0 {all -> 0x02bc, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x001d, B:9:0x0023, B:11:0x0031, B:18:0x004c, B:20:0x0050, B:22:0x005a, B:24:0x005e, B:27:0x0082, B:28:0x0096, B:30:0x00b1, B:34:0x00d0, B:33:0x00bf, B:35:0x00d7, B:37:0x00ef, B:41:0x0106, B:43:0x0123, B:45:0x0130, B:46:0x0139, B:48:0x020a, B:49:0x021a, B:52:0x0236, B:54:0x0241, B:55:0x0253, B:57:0x0260, B:60:0x026d, B:62:0x0273, B:64:0x0280, B:65:0x0296, B:67:0x029c, B:68:0x029f, B:70:0x02a5, B:71:0x02b1, B:38:0x00f5, B:40:0x0101, B:14:0x003c, B:16:0x0042), top: B:75:0x000a }] */
    @Override // com.bytedance.sdk.openadsdk.core.pst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String gb(com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest r19) {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.MW.gb(com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest):java.lang.String");
    }

    private JSONObject gb(JSONObject jSONObject, boolean z) {
        JSONObject jSONObjectGb;
        if (z) {
            jSONObjectGb = PangleEncryptManager.encryptType4(jSONObject, new Wm(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
            lw.gb(jSONObjectGb);
        } else {
            jSONObjectGb = com.bytedance.sdk.component.utils.gb.gb(jSONObject);
        }
        return jSONObjectGb != null ? jSONObjectGb : new JSONObject();
    }

    @Override // com.bytedance.sdk.openadsdk.core.pst
    public boolean gb(String str, int i, String str2, String str3, String str4) {
        if (!this.gb.equals(ZMn.gb().getPackageName()) || !this.pFY.equals(id.pFY().gq()) || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            com.bytedance.sdk.openadsdk.component.reward.LQ.gb(str, i, str2, str3, str4);
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }
}
