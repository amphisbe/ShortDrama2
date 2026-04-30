package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bytedance.sdk.component.Czi.ax.ax;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.kf;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.core.oD;
import com.bytedance.sdk.openadsdk.mediation.gb.ax.gb;
import com.bytedance.sdk.openadsdk.utils.iwK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class PAGConfig implements InitConfig {
    private static String LQ;
    private boolean Czi;
    private String Is;
    private String Ofk;
    private int ax;
    private String gb;
    private String id;
    private boolean pFY;
    private int gq = -1;
    private int jK = -1;
    private int cHk = 0;

    public static class Builder {
        private String Is;
        private String LQ;
        private boolean ax;
        private int gq;
        private String[] id;
        private String pFY;
        private int jK = -1;
        private int cHk = -1;
        private int Czi = 0;
        private boolean Ofk = false;
        private String Rct = "";
        protected PAGConfig gb = new PAGConfig();

        public Builder useTextureView(boolean z) {
            return this;
        }

        public Builder appIcon(int i) {
            this.gq = i;
            return this;
        }

        public Builder appId(String str) {
            this.pFY = str;
            return this;
        }

        public PAGConfig build() {
            this.gb.pFY(this.pFY);
            this.gb.gb(this.gq);
            this.gb.gq(this.Czi);
            this.gb.pFY(this.Ofk);
            this.gb.pFY(this.jK);
            this.gb.ax(this.cHk);
            this.gb.gb(this.ax);
            this.gb.ax(this.LQ);
            this.gb.gb(this.Is);
            this.gb.gq(this.Rct);
            return this.gb;
        }

        public Builder debugLog(boolean z) {
            this.ax = z;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.id = strArr;
            return this;
        }

        public Builder setAdxId(String str) {
            this.Rct = str;
            return this;
        }

        public Builder setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i) {
            this.jK = i;
            return this;
        }

        public Builder setPAConsent(@PAGConstant.PAGPAConsentType int i) {
            if (i == 0 || i == 1) {
                this.cHk = i;
                return this;
            }
            this.cHk = -2;
            return this;
        }

        public Builder setPackageName(String str) {
            this.LQ = str;
            return this;
        }

        public Builder setUserData(String str) {
            this.Is = str;
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.Ofk = z;
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.Czi = i;
            return this;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int isFromPanglem() {
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isUseTextureView() {
        return true;
    }

    public static int getGDPRConsent() {
        if (!iwK.id("getGdpr")) {
            return -1;
        }
        int iPFY = oD.gb().pFY();
        if (iPFY == 1) {
            return 0;
        }
        if (iPFY == 0) {
            return 1;
        }
        return iPFY;
    }

    public static int getPAConsent() {
        if (iwK.id("getPAConsent")) {
            return oD.gb().jK();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq(int i) {
        this.cHk = i;
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i) {
        iwK.id("setGdpr");
        if (i < -1 || i > 1) {
            i = -1;
        }
        oD.gb().pFY(i);
    }

    public static void setPAConsent(@PAGConstant.PAGPAConsentType int i) {
        if (iwK.id("setPAConsent")) {
            if (i == 1 || i == 0) {
                oD.gb().jK(i);
            } else {
                oD.gb().jK(-2);
            }
        }
    }

    public static void setPackageName(String str) {
        LQ = str;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAdxId() {
        return this.Is;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getAppIconId() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAppId() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getData() {
        return this.id;
    }

    public boolean getDebugLog() {
        return this.pFY;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getGdpr() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getPA() {
        return this.jK;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getPackageName() {
        return TextUtils.isEmpty(this.Ofk) ? LQ : this.Ofk;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getTitleBarTheme() {
        return this.cHk;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isSupportMultiProcess() {
        return this.Czi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(int i) {
        this.jK = i;
    }

    public static void debugLog(boolean z) {
        if (oD.gb() != null) {
            if (z) {
                oD.gb().ax(1);
                oD.gb().gb();
                try {
                    gb.gb();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            oD.gb().ax(0);
            ax.gb(ax.gb.OFF);
            kf.ax();
            com.bykv.vk.openvk.gb.gb.gb.Czi.ax.pFY();
            CJb.pFY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq(String str) {
        this.Is = str;
    }

    public static void setAppIconId(int i) {
        if (oD.gb() != null) {
            oD.gb().gq(i);
        }
    }

    public static void setUserData(String str) {
        if (oD.gb() != null) {
            oD.gb().pFY(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(String str) {
        this.Ofk = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(String str) {
        this.gb = str;
    }

    public void gb(String str) {
        this.id = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(boolean z) {
        this.pFY = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(int i) {
        if (i < -1 || i > 1) {
            i = -1;
        }
        this.gq = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i) {
        this.ax = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(boolean z) {
        this.Czi = z;
        com.bykv.vk.openvk.gb.gb.gb.ax.gb(z);
    }
}
