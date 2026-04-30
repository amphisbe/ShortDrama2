package com.smartdigimkt.sdk.core.bridge.entity;

import com.mbridge.msdk.MBridgeConstans;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class DeviceInfoEntity extends BaseInfoEntity {

    @DataField("a_id")
    private String androidId;

    @DataField(MBridgeConstans.SP_GA_ID)
    private String gaid;

    @DataField("i_mei")
    private String imei;

    @DataField("im_si")
    private String imsi;

    @DataField("ip_v4")
    private String ipV4;

    @DataField("ip_v6")
    private String ipV6;

    @DataField("m_ac")
    private String mac;

    @DataField("oa_id")
    private String oaid;

    @DataField("ss_id")
    private String ssid;

    @DataField("up_id")
    private String upId;

    @DataField("ua")
    private String userAgent;

    public String getAndroidId() {
        return this.androidId;
    }

    public String getGaid() {
        return this.gaid;
    }

    public String getImei() {
        return this.imei;
    }

    public String getImsi() {
        return this.imsi;
    }

    public String getIpV4() {
        return this.ipV4;
    }

    public String getIpV6() {
        return this.ipV6;
    }

    public String getMac() {
        return this.mac;
    }

    public String getOaid() {
        return this.oaid;
    }

    public String getSsid() {
        return this.ssid;
    }

    public String getUpId() {
        return this.upId;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public void setImsi(String str) {
        this.imsi = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setOaid(String str) {
        this.oaid = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }

    public String toString() {
        return "DeviceInfoEntity{upId='" + this.upId + "', oaid='" + this.oaid + "', androidId='" + this.androidId + "', imei='" + this.imei + "', imsi='" + this.imsi + "', mac='" + this.mac + "', ssid='" + this.ssid + "', gaid='" + this.gaid + "', userAgent='" + this.userAgent + "', ipV4='" + this.ipV4 + "', ipV6='" + this.ipV6 + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
