package com.smartdigimkt.sdk.core.bridge.entity;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class AppInfoEntity extends BaseInfoEntity {

    @DataField("med_app_id")
    private String mediationAppId;

    @DataField("med_app_key")
    private String mediationAppKey;

    @DataField("med_plat")
    private int mediationPlatform;

    @DataField("med_version")
    private String mediationVersion;

    public String getMediationAppId() {
        return this.mediationAppId;
    }

    public String getMediationAppKey() {
        return this.mediationAppKey;
    }

    public int getMediationPlatform() {
        return this.mediationPlatform;
    }

    public String getMediationVersion() {
        return this.mediationVersion;
    }

    public void setMediationAppId(String str) {
        this.mediationAppId = str;
    }

    public void setMediationAppKey(String str) {
        this.mediationAppKey = str;
    }

    public void setMediationPlatform(int i) {
        this.mediationPlatform = i;
    }

    public void setMediationVersion(String str) {
        this.mediationVersion = str;
    }

    public String toString() {
        return "AppInfoEntity{mediationPlatform=" + this.mediationPlatform + ", mediationVersion='" + this.mediationVersion + "', mediationAppId='" + this.mediationAppId + "', mediationAppKey='" + this.mediationAppKey + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
