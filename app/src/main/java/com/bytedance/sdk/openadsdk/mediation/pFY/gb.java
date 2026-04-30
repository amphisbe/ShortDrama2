package com.bytedance.sdk.openadsdk.mediation.pFY;

import com.thinkup.core.common.oo0.on;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb {
    public int ax;
    public int gb;
    public String gq;
    public String pFY;

    public gb() {
        this(-99999, "no error message");
    }

    public static String gb(int i) {
        switch (i) {
            case -2:
                return "network request failed";
            case -1:
                return "Analysis failure";
            case 1:
                return "MSDK has not initialized";
            case on.n /* 10003 */:
                return "load ad timeout !!!";
            case 10004:
                return "Not allowed PAConsent value, please set 0 or 1";
            case 10012:
                return "Adn to call back";
            case 10013:
                return "ADM data abnormal";
            case 10014:
                return "advertising position is not a mixed advertising position, please check the configuration";
            case 10015:
                return " please get the token related information ";
            case 20005:
            case 20006:
                return "All code positions fail";
            case 40026:
                return "adslot cannot be null";
            case 40027:
                return "opening the screen advertisement custom pocket parameters are incorrect, please check";
            case 40028:
                return "open -screen advertising developer customized Pangle Appid in the bottom of the pocket, which is not consistent with the original appid of Pangle SDK. Please check and pass the same appid";
            case 40031:
                return "The type of advertising corresponding to aggregate advertising position is inconsistent with the current advertising type";
            case 40032:
                return "banner ads have no advertisement to return, please try it later";
            case 40033:
                return "inserting the screen ads has no advertisement to return, please try it later";
            case 40034:
                return "opening the screen advertisement has no advertisement to return, please try it later";
            case 40035:
                return "information flow template advertisement has no advertisement to return, please try it later";
            case 40036:
                return "Incentive video advertisement has no advertisement to return, please try it later";
            case 40037:
                return "full -screen video advertisement has no advertisement to return, please try it later";
            case 40038:
                return "information stream from rendering advertisements has no advertisement to return, please try it later";
            case 40040:
            case 40045:
                return "No configuration information, please try it later, or register the config recovery, refer to demo";
            case 40041:
                return "Waterfall hierarchical display reaches the upper limit, this advertisement is prevented";
            case 40042:
                return "Waterfall hierarchical display interval not exceeding the shortest time of the specified, this advertisement is prevented";
            case 40043:
                return "Advertising request is too frequent, please try it later";
            case 40044:
                return "The current ADN restricted time does not allow requests";
            case 40047:
                return "advertising object has not been used, and cannot be loaded again";
            case 40048:
                return "advertising objects cannot be reused";
            case 40052:
                return "advertising failed, there is no advertising available, please reload";
            case 40053:
                return "adn alternately load error";
            case 40061:
                return "The price tag is an empty character, and there is no multi-level floor price permission or permission exception";
            case 40062:
                return "Unable to parse the price tag, please confirm and update the platform configuration";
            case 40063:
                return "displayed advertisements given by non -pangolin";
            case 41005:
                return "context is null, please check the context";
            case 41011:
                return "adn show crash";
            case 41013:
                return "server bidding is expiration";
            case 41041:
                return "exceeds the user display limit specified by the code level level, and the actual request is not initiated, the request fails";
            case 41042:
                return "does not exceed the display interval specified in the code level level, the request is frequent, and the actual request is not initiated";
            case 41043:
                return "MSDK Thread Handler is null";
            case 41044:
                return "has been called the designRoy () method";
            case 41045:
                return "the adn does not support non-personalized ads, request blocked";
            case 44404:
                return "No network";
            case 44405:
                return "network timeout";
            case 49000:
                return "Custom Adn Banner Load failed";
            case 49001:
                return "Custom Adn Banner Show fails";
            case 49002:
                return "custom ADN plug screen load fail";
            case 49003:
                return "custom ADN plug screen show fails";
            case 49004:
                return "Custom ADN Incentive Video Load fails";
            case 49005:
                return "custom ADN incentive video show fails";
            case 49006:
                return "Custom ADN full -screen video load fails";
            case 49007:
                return "Custom ADN full -screen video show fails";
            case 49008:
                return "Custom ADN opening video load failed";
            case 49009:
                return "custom ADN opening video show fails";
            case 49010:
                return "Custom ADN information flow load fails";
            case 49012:
                return "Custom ADN Information Stream Video Failure";
            case 49015:
                return "Custom ADN DRAW LOAD failed";
            case 50100:
                return "this bid is lower than the bidding base price";
            case 81001:
                return "configuration is being requested, retrieve later";
            case 81002:
                return "White -free model permissions";
            case 81003:
                return "The parameters of the transmission of are wrong or empty, please check the parameters ";
            case 95101:
                return "this bid is lower than the bidding rit bid floor price";
            case 95102:
                return "adn request timeout";
            default:
                return "unknown error!";
        }
    }

    public gb(String str) {
        this(-99999, str);
    }

    public String pFY() {
        return this.pFY;
    }

    public String toString() {
        return "AdError{code=" + this.gb + ", message='" + this.pFY + "', thirdSdkErrorCode=" + this.ax + ", thirdSdkErrorMessage='" + this.gq + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public gb(int i, String str) {
        this(i, str, i, str);
    }

    public gb(int i, String str, int i2, String str2) {
        this.gb = i;
        this.pFY = str;
        this.ax = i2;
        this.gq = str2;
    }

    public int gb() {
        return this.gb;
    }
}
