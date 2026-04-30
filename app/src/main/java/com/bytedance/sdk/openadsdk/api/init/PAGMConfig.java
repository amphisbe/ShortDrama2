package com.bytedance.sdk.openadsdk.api.init;

import com.bytedance.sdk.openadsdk.adapter.PangleMediationAdapter;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class PAGMConfig extends PAGConfig {
    private List<String> ax;
    private JSONObject gb;
    private List<String> gq;
    private PAGMUserInfoForSegment pFY;
    private int jK = -1;
    private int cHk = -1;

    public static class Builder extends PAGConfig.Builder {
        private List<String> Czi;
        private List<String> cHk;
        private JSONObject gq;
        private PAGMUserInfoForSegment jK;
        private int pFY = -1;
        private int ax = -1;

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder appIcon(int i) {
            super.appIcon(i);
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder appId(String str) {
            super.appId(str);
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public PAGMConfig build() {
            super.build();
            PAGMConfig pAGMConfig = (PAGMConfig) this.gb;
            pAGMConfig.gb(PangleMediationAdapter.USER_DATA);
            pAGMConfig.gb(this.gq);
            pAGMConfig.gb(this.jK);
            pAGMConfig.gb(this.cHk);
            pAGMConfig.pFY(this.Czi);
            pAGMConfig.gb(this.pFY);
            pAGMConfig.setCcpa(this.ax);
            return pAGMConfig;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder debugLog(boolean z) {
            super.debugLog(z);
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder needClearTaskReset(String... strArr) {
            super.needClearTaskReset(strArr);
            return this;
        }

        public Builder setChildDirected(int i) {
            this.pFY = i;
            return this;
        }

        public Builder setConfigUserInfoForSegment(PAGMUserInfoForSegment pAGMUserInfoForSegment) {
            this.jK = pAGMUserInfoForSegment;
            return this;
        }

        public Builder setCustomLocalConfig(JSONObject jSONObject) {
            this.gq = jSONObject;
            return this;
        }

        public Builder setDisableInitAdn(List<String> list) {
            this.Czi = list;
            return this;
        }

        public Builder setDoNotSell(int i) {
            this.ax = i;
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder setGDPRConsent(int i) {
            super.setGDPRConsent(i);
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder setPAConsent(int i) {
            super.setPAConsent(i);
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder setPackageName(String str) {
            super.setPackageName(str);
            return this;
        }

        public Builder setSelectiveInitAdn(List<String> list) {
            this.cHk = list;
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder setUserData(String str) {
            super.setUserData(str);
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder supportMultiProcess(boolean z) {
            super.supportMultiProcess(z);
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig.Builder
        public Builder titleBarTheme(int i) {
            super.titleBarTheme(i);
            return this;
        }

        public Builder() {
            this.gb = new PAGMConfig();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGConfig, com.bytedance.sdk.openadsdk.InitConfig
    public int isFromPanglem() {
        return 2;
    }

    public void setCcpa(int i) {
        if (i < -1 || i > 1) {
            i = -1;
        }
        this.cHk = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(List<String> list) {
        this.gq = list;
    }

    public int getCcpa() {
        return this.cHk;
    }

    public PAGMUserInfoForSegment getConfigUserInfoForSegment() {
        return this.pFY;
    }

    public int getCoppa() {
        return this.jK;
    }

    public JSONObject getCustomLocalConfig() {
        return this.gb;
    }

    public List<String> getDisableInitAdn() {
        return this.gq;
    }

    public List<String> getSelectiveInitAdn() {
        return this.ax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(JSONObject jSONObject) {
        this.gb = jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(PAGMUserInfoForSegment pAGMUserInfoForSegment) {
        this.pFY = pAGMUserInfoForSegment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(List<String> list) {
        this.ax = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i) {
        if (i < -1 || i > 1) {
            i = -1;
        }
        this.jK = i;
    }
}
