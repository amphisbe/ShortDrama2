package com.safedk.android.analytics.events;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectData;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SimpleConcurrentHashSet;
import com.safedk.android.utils.d;
import com.safedk.android.utils.h;
import com.safedk.android.utils.k;
import com.safedk.android.utils.n;
import com.vungle.ads.internal.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class BrandSafetyEvent extends StatsEvent {
    public static final String a = "click_url";
    public static final String aI = "revenue_event";
    public static final String aP = "webview_resource_urls";
    public static final String aQ = "webview_resource_urls_expanded";
    public static final String aR = "ci_matching_method";
    public static final String aS = "vast_versions";
    private static final String a_ = "BrandSafetyEvent";
    public static final String ac = "max_network_name";
    public static final String ad = "network_name";
    public static final String ae = "dsp_name";
    public static final String af = "custom_js_network_name";
    public static final String ag = "is_first_session";
    public static final String ah = "event_id";
    public static final String ao = "max_creative_id";
    public static final String ap = "creative_id";
    public static final String aq = "did_fail_display_received";
    public static final String ar = "will_display_received";
    public static final String as = "is_banner_view_detected";
    public static final String at = "image_slot";
    public static final String au = "interval_between_display_messages";
    public static final String av = "detected_view_proportions";
    public static final String aw = "device_orientation";
    public static final String ay = "multi_ad_uuid";
    public static final String b = "foreground_activity";
    private static final String bf = "REWARD";
    public static final String c = "impression_id";
    public static final String d = "viewing_time";
    public static final String f = "zone_id";
    public static final String g = "app_package_name";
    public static final String h = "dsp_domains";
    public static final String i = "ad_format";
    public static final String j = "ad_format_type";
    public static final String k = "third_party_ad_placement_id";
    public static final String m = "sdk_version";
    public static final String n = "impression";
    public static final String o = "image_file_size";
    public static final String p = "image_uniformity";
    public static final String q = "image_id";
    public static final String r = "image_orientation";
    public static final String s = "is_animated";
    private static final long serialVersionUID = 2;
    public static final String t = "is_clicked";
    public static final String u = "ad_recommendations";
    public static final String v = "is_next_session";
    private int L;
    private String M;
    private String N;
    private transient Bundle O;
    private String P;
    private String Q;
    private long R;
    private String S;
    private String T;
    private String U;
    private boolean V;
    private String W;
    private boolean X;
    private long Y;
    private float Z;
    private String aA;
    private String aB;
    private String aC;
    private String aD;
    private String aE;
    private boolean aF;
    private boolean aG;
    private boolean aH;
    String aU;
    HashSet<String> aV;
    Boolean aW;
    HashSet<String> aX;
    HashSet<String> aY;
    HashSet<String> aZ;
    private BrandSafetyUtils.ScreenShotOrientation aa;
    private boolean ai;
    private boolean aj;
    private int ak;
    private long al;
    private float am;
    private String an;
    HashSet<String> ba;
    Boolean bb;
    HashSet<String> bc;
    List<String> bd;
    List<String> be;
    private String bh;
    private String bi;
    private String bj;
    private String bk;
    private boolean bl;
    private RedirectData bm;
    private int bn;
    public static final String e = "slot_number";
    public static final String l = "max_ad_unit_id";
    private static final Set<String> ab = new HashSet(Arrays.asList("impression_id", "event_type", "sdk_uuid", e, "ad_format_type", "zone_id", l));
    public static final String aJ = "is_cross_origin_iframe_in_webview";
    public static final String aK = "webpage_resource_url_list";
    public static final String aL = "network_resource_url_list";
    public static final String aM = "expanded_webpage_resource_url_list";
    public static final String aN = "expanded_network_resource_url_list";
    public static final String aT = "is_hidden_iframe_in_webview";
    public static final String aO = "webpage_hidden_resource_urls";
    private static final Set<String> bg = new HashSet(Arrays.asList(aJ, aK, aL, aM, aN, aT, aO));

    public enum AdFormatType {
        INTER,
        REWARD,
        BANNER,
        LEADER,
        MREC,
        APPOPEN,
        NATIVE
    }

    public BrandSafetyEvent() {
        this.P = null;
        this.Q = null;
        this.V = false;
        this.W = null;
        this.X = false;
        this.aE = null;
        this.aU = null;
        this.aF = false;
        this.bk = null;
        this.aW = null;
        this.bb = null;
        this.aG = false;
        this.bl = false;
        this.ai = false;
        this.aj = false;
        this.ak = 0;
        this.al = 0L;
        this.am = 0.0f;
        this.an = null;
        this.aH = false;
        this.bm = null;
        this.bn = 0;
        this.bd = Arrays.asList(BrandSafetyUtils.j, bf, BrandSafetyUtils.l);
        this.be = null;
        this.E = StatsCollector.EventType.BrandSafety;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x035e A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0368 A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0371 A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x037b A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0388 A[Catch: all -> 0x03bc, TryCatch #6 {all -> 0x03bc, blocks: (B:110:0x0384, B:112:0x0388, B:114:0x0397, B:115:0x0399, B:113:0x0392, B:129:0x03ba), top: B:144:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0392 A[Catch: all -> 0x03bc, TryCatch #6 {all -> 0x03bc, blocks: (B:110:0x0384, B:112:0x0388, B:114:0x0397, B:115:0x0399, B:113:0x0392, B:129:0x03ba), top: B:144:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a8 A[Catch: all -> 0x0070, TRY_ENTER, TryCatch #0 {all -> 0x0070, blocks: (B:8:0x0069, B:14:0x00a8, B:15:0x00b0, B:17:0x00b6, B:18:0x00c0, B:19:0x00c8, B:21:0x00ce, B:23:0x00da, B:24:0x00e2, B:26:0x00fc, B:28:0x0127, B:33:0x016c, B:46:0x01d3), top: B:133:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b1 A[Catch: all -> 0x03af, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x03af, blocks: (B:5:0x0061, B:12:0x007d, B:43:0x01b1, B:47:0x01d8), top: B:144:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0207 A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0282 A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02e3 A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02ea A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0338 A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0342 A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x034b A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0355 A[Catch: all -> 0x039b, TryCatch #5 {all -> 0x039b, blocks: (B:55:0x0201, B:57:0x0207, B:59:0x023e, B:60:0x0246, B:68:0x0260, B:75:0x027c, B:77:0x0282, B:78:0x0295, B:80:0x02d3, B:82:0x02d9, B:84:0x02dd, B:86:0x02e3, B:87:0x02ea, B:88:0x0308, B:91:0x031d, B:92:0x0332, B:94:0x0338, B:96:0x0347, B:98:0x034b, B:100:0x035a, B:102:0x035e, B:104:0x036d, B:106:0x0371, B:108:0x0380, B:107:0x037b, B:103:0x0368, B:99:0x0355, B:95:0x0342), top: B:142:0x0201 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BrandSafetyEvent(java.lang.String r22, int r23, java.lang.String r24, boolean r25, java.lang.String r26, com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo r27, long r28, java.lang.String r30, java.lang.String r31, java.lang.String r32, long r33, boolean r35, android.os.Bundle r36, com.safedk.android.analytics.brandsafety.BrandSafetyUtils.ScreenShotOrientation r37, boolean r38, long r39, float r41, int r42, boolean r43, boolean r44, java.lang.String r45, java.lang.String r46, boolean r47, java.lang.String r48, java.lang.String r49, java.lang.String r50, com.safedk.android.analytics.brandsafety.RedirectData r51, int r52, java.util.HashSet<java.lang.String> r53, java.lang.Boolean r54, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r55, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r56, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r57, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r58, java.lang.Boolean r59, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r60) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 958
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.events.BrandSafetyEvent.<init>(java.lang.String, int, java.lang.String, boolean, java.lang.String, com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, long, java.lang.String, java.lang.String, java.lang.String, long, boolean, android.os.Bundle, com.safedk.android.analytics.brandsafety.BrandSafetyUtils$ScreenShotOrientation, boolean, long, float, int, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, com.safedk.android.analytics.brandsafety.RedirectData, int, java.util.HashSet, java.lang.Boolean, com.safedk.android.utils.SimpleConcurrentHashSet, com.safedk.android.utils.SimpleConcurrentHashSet, com.safedk.android.utils.SimpleConcurrentHashSet, com.safedk.android.utils.SimpleConcurrentHashSet, java.lang.Boolean, com.safedk.android.utils.SimpleConcurrentHashSet):void");
    }

    public BrandSafetyEvent(String sdk, int slotNumber, String hashValue, boolean clicked, String clickUrl, CreativeInfo creativeInfo, long timestamp, String foregroundActivityName, String impressionMd5, String multiAdUuid, boolean isMature, Bundle applovinData, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, long imageFileSize, float imageUniformity, int imageSlot, boolean willDisplayReceived, boolean isBannerViewDetected, long intervalBetweenDisplayMessages, float detectedViewProportions, String deviceOrientation, boolean isScarAdMobAd, boolean isFirstSession, String eventId, String maxCreativeId, boolean didFailDisplayReceived, String revenueEventValue, String debugInfo, String impressionLog, RedirectData redirectData, int redirectCount, HashSet<String> dspUrlList, Boolean isCrossOriginIframeInWebpage, SimpleConcurrentHashSet<String> webPageResourceUrlList, SimpleConcurrentHashSet<String> networkResourceUrlList, SimpleConcurrentHashSet<String> expandedWebPageResourceUrlList, SimpleConcurrentHashSet<String> expandedNetworkResourceUrlList, Boolean isHiddenIframeInWebpage, SimpleConcurrentHashSet<String> hiddenWebPageResourceUrlList) {
        this(sdk, slotNumber, hashValue, clicked, clickUrl, creativeInfo, timestamp, foregroundActivityName, impressionMd5, multiAdUuid, 0L, isMature, applovinData, screenShotOrientation, false, imageFileSize, imageUniformity, imageSlot, isScarAdMobAd, isFirstSession, eventId, maxCreativeId, didFailDisplayReceived, revenueEventValue, debugInfo, impressionLog, redirectData, redirectCount, dspUrlList, isCrossOriginIframeInWebpage, webPageResourceUrlList, networkResourceUrlList, expandedWebPageResourceUrlList, expandedNetworkResourceUrlList, isHiddenIframeInWebpage, hiddenWebPageResourceUrlList);
        this.aG = true;
        this.ai = willDisplayReceived;
        this.aj = isBannerViewDetected;
        this.al = intervalBetweenDisplayMessages;
        this.am = detectedViewProportions;
        this.an = deviceOrientation;
    }

    public BrandSafetyEvent(String sdk, int slotNumber, String hashValue, boolean clicked, String clickUrl, CreativeInfo creativeInfo, long timestamp, String foregroundActivityName, String impressionMd5, String multiAdUuid, boolean isMature, Bundle applovinData, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, long imageFileSize, float imageUniformity, int imageSlot, boolean willDisplayReceived, boolean isAdViewDetected, long intervalBetweenDisplayMessages, float detectedViewProportions, String deviceOrientation, boolean isFirstSession, String eventId, String maxCreativeId, boolean didFailDisplayReceived, String revenueEventValue, String debugInfo, String impressionLog) {
        this(sdk, slotNumber, hashValue, clicked, clickUrl, creativeInfo, timestamp, foregroundActivityName, impressionMd5, multiAdUuid, 0L, isMature, applovinData, screenShotOrientation, false, imageFileSize, imageUniformity, imageSlot, false, isFirstSession, eventId, maxCreativeId, didFailDisplayReceived, revenueEventValue, debugInfo, impressionLog, null, 0, null, false, null, null, null, null, false, null);
        this.bl = true;
        this.ai = willDisplayReceived;
        this.aj = isAdViewDetected;
        this.al = intervalBetweenDisplayMessages;
        this.am = detectedViewProportions;
        this.an = deviceOrientation;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.BrandSafety;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return this.Q;
    }

    public void c() {
        this.W = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x023e A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0242 A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0251 A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0255 A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0268 A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0291 A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b7 A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02c3 A[Catch: all -> 0x02c9, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x021c A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022b A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022f A[Catch: all -> 0x02c9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0031, B:9:0x005b, B:11:0x0063, B:12:0x0065, B:14:0x006f, B:16:0x0075, B:17:0x0077, B:19:0x007d, B:21:0x0083, B:22:0x0085, B:24:0x0089, B:26:0x00c6, B:28:0x00ca, B:31:0x00f5, B:33:0x00f9, B:35:0x00fd, B:37:0x0107, B:42:0x0116, B:47:0x011f, B:51:0x0133, B:53:0x0143, B:55:0x0147, B:56:0x0158, B:58:0x015c, B:60:0x0166, B:62:0x016a, B:63:0x01b3, B:65:0x01b7, B:67:0x01bb, B:68:0x01cc, B:70:0x01d0, B:71:0x01e1, B:73:0x0209, B:74:0x020b, B:80:0x0217, B:81:0x0218, B:83:0x021c, B:84:0x021e, B:90:0x022a, B:91:0x022b, B:93:0x022f, B:94:0x0231, B:100:0x023d, B:101:0x023e, B:103:0x0242, B:104:0x0244, B:110:0x0250, B:111:0x0251, B:113:0x0255, B:114:0x0257, B:120:0x0263, B:121:0x0264, B:123:0x0268, B:125:0x026c, B:133:0x0287, B:126:0x0273, B:128:0x027b, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:144:0x02ad, B:139:0x029c, B:141:0x02a4, B:145:0x02b3, B:147:0x02b7, B:148:0x02bb, B:150:0x02c3, B:48:0x0122, B:50:0x0126, B:30:0x00de, B:6:0x0045, B:8:0x0054, B:115:0x0258, B:116:0x025f, B:75:0x020c, B:76:0x0213, B:85:0x021f, B:86:0x0226, B:95:0x0232, B:96:0x0239, B:105:0x0245, B:106:0x024c), top: B:162:0x0001, inners: #0, #1, #2, #4, #5 }] */
    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(com.safedk.android.analytics.events.base.StatsEvent r14) {
        /*
            Method dump skipped, instruction units count: 716
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.events.BrandSafetyEvent.a(com.safedk.android.analytics.events.base.StatsEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x038b A[Catch: all -> 0x03f9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0009, B:6:0x0011, B:8:0x0019, B:9:0x0020, B:11:0x0024, B:13:0x002c, B:22:0x0056, B:24:0x005e, B:25:0x0065, B:27:0x0074, B:28:0x007b, B:30:0x0083, B:31:0x008b, B:33:0x0093, B:34:0x009a, B:36:0x00a2, B:37:0x00a9, B:39:0x00b1, B:40:0x00b8, B:42:0x00c0, B:43:0x00c7, B:45:0x00cf, B:47:0x00d7, B:48:0x00de, B:50:0x00e8, B:52:0x00f0, B:54:0x00fa, B:57:0x010b, B:59:0x0114, B:61:0x011e, B:65:0x013c, B:67:0x0144, B:69:0x0148, B:71:0x014e, B:72:0x015b, B:74:0x016a, B:76:0x0175, B:78:0x0179, B:79:0x0180, B:81:0x0184, B:82:0x0193, B:83:0x01a8, B:85:0x01be, B:87:0x01c6, B:88:0x01e3, B:89:0x01ea, B:91:0x01f2, B:92:0x01f9, B:94:0x020d, B:105:0x024b, B:107:0x024f, B:109:0x0253, B:111:0x027e, B:113:0x0286, B:114:0x02a5, B:115:0x02ae, B:117:0x02bd, B:118:0x02c4, B:120:0x02d3, B:121:0x02da, B:123:0x02de, B:124:0x02e9, B:126:0x02ed, B:127:0x02f8, B:129:0x02fc, B:131:0x0304, B:133:0x0308, B:135:0x030e, B:137:0x0314, B:138:0x0316, B:141:0x031f, B:142:0x0321, B:148:0x032b, B:151:0x032e, B:152:0x032f, B:153:0x033b, B:155:0x033f, B:157:0x0347, B:158:0x0354, B:160:0x0358, B:162:0x0360, B:164:0x0364, B:166:0x036a, B:168:0x0370, B:169:0x0372, B:172:0x037b, B:173:0x037d, B:179:0x0387, B:182:0x038a, B:183:0x038b, B:184:0x0397, B:186:0x039b, B:188:0x03a3, B:189:0x03af, B:191:0x03b3, B:193:0x03bb, B:194:0x03c8, B:196:0x03d0, B:197:0x03d7, B:199:0x03ea, B:96:0x0211, B:98:0x0224, B:100:0x022f, B:101:0x0236, B:103:0x023d, B:104:0x0244, B:63:0x0128, B:56:0x0104, B:64:0x0131, B:14:0x0032, B:16:0x0036, B:17:0x003e, B:19:0x0042, B:21:0x004a, B:174:0x037e, B:175:0x0383, B:170:0x0373, B:171:0x037a, B:143:0x0322, B:144:0x0327, B:139:0x0317, B:140:0x031e), top: B:211:0x0001, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03d0 A[Catch: all -> 0x03f9, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0009, B:6:0x0011, B:8:0x0019, B:9:0x0020, B:11:0x0024, B:13:0x002c, B:22:0x0056, B:24:0x005e, B:25:0x0065, B:27:0x0074, B:28:0x007b, B:30:0x0083, B:31:0x008b, B:33:0x0093, B:34:0x009a, B:36:0x00a2, B:37:0x00a9, B:39:0x00b1, B:40:0x00b8, B:42:0x00c0, B:43:0x00c7, B:45:0x00cf, B:47:0x00d7, B:48:0x00de, B:50:0x00e8, B:52:0x00f0, B:54:0x00fa, B:57:0x010b, B:59:0x0114, B:61:0x011e, B:65:0x013c, B:67:0x0144, B:69:0x0148, B:71:0x014e, B:72:0x015b, B:74:0x016a, B:76:0x0175, B:78:0x0179, B:79:0x0180, B:81:0x0184, B:82:0x0193, B:83:0x01a8, B:85:0x01be, B:87:0x01c6, B:88:0x01e3, B:89:0x01ea, B:91:0x01f2, B:92:0x01f9, B:94:0x020d, B:105:0x024b, B:107:0x024f, B:109:0x0253, B:111:0x027e, B:113:0x0286, B:114:0x02a5, B:115:0x02ae, B:117:0x02bd, B:118:0x02c4, B:120:0x02d3, B:121:0x02da, B:123:0x02de, B:124:0x02e9, B:126:0x02ed, B:127:0x02f8, B:129:0x02fc, B:131:0x0304, B:133:0x0308, B:135:0x030e, B:137:0x0314, B:138:0x0316, B:141:0x031f, B:142:0x0321, B:148:0x032b, B:151:0x032e, B:152:0x032f, B:153:0x033b, B:155:0x033f, B:157:0x0347, B:158:0x0354, B:160:0x0358, B:162:0x0360, B:164:0x0364, B:166:0x036a, B:168:0x0370, B:169:0x0372, B:172:0x037b, B:173:0x037d, B:179:0x0387, B:182:0x038a, B:183:0x038b, B:184:0x0397, B:186:0x039b, B:188:0x03a3, B:189:0x03af, B:191:0x03b3, B:193:0x03bb, B:194:0x03c8, B:196:0x03d0, B:197:0x03d7, B:199:0x03ea, B:96:0x0211, B:98:0x0224, B:100:0x022f, B:101:0x0236, B:103:0x023d, B:104:0x0244, B:63:0x0128, B:56:0x0104, B:64:0x0131, B:14:0x0032, B:16:0x0036, B:17:0x003e, B:19:0x0042, B:21:0x004a, B:174:0x037e, B:175:0x0383, B:170:0x0373, B:171:0x037a, B:143:0x0322, B:144:0x0327, B:139:0x0317, B:140:0x031e), top: B:211:0x0001, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03ea A[Catch: all -> 0x03f9, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0009, B:6:0x0011, B:8:0x0019, B:9:0x0020, B:11:0x0024, B:13:0x002c, B:22:0x0056, B:24:0x005e, B:25:0x0065, B:27:0x0074, B:28:0x007b, B:30:0x0083, B:31:0x008b, B:33:0x0093, B:34:0x009a, B:36:0x00a2, B:37:0x00a9, B:39:0x00b1, B:40:0x00b8, B:42:0x00c0, B:43:0x00c7, B:45:0x00cf, B:47:0x00d7, B:48:0x00de, B:50:0x00e8, B:52:0x00f0, B:54:0x00fa, B:57:0x010b, B:59:0x0114, B:61:0x011e, B:65:0x013c, B:67:0x0144, B:69:0x0148, B:71:0x014e, B:72:0x015b, B:74:0x016a, B:76:0x0175, B:78:0x0179, B:79:0x0180, B:81:0x0184, B:82:0x0193, B:83:0x01a8, B:85:0x01be, B:87:0x01c6, B:88:0x01e3, B:89:0x01ea, B:91:0x01f2, B:92:0x01f9, B:94:0x020d, B:105:0x024b, B:107:0x024f, B:109:0x0253, B:111:0x027e, B:113:0x0286, B:114:0x02a5, B:115:0x02ae, B:117:0x02bd, B:118:0x02c4, B:120:0x02d3, B:121:0x02da, B:123:0x02de, B:124:0x02e9, B:126:0x02ed, B:127:0x02f8, B:129:0x02fc, B:131:0x0304, B:133:0x0308, B:135:0x030e, B:137:0x0314, B:138:0x0316, B:141:0x031f, B:142:0x0321, B:148:0x032b, B:151:0x032e, B:152:0x032f, B:153:0x033b, B:155:0x033f, B:157:0x0347, B:158:0x0354, B:160:0x0358, B:162:0x0360, B:164:0x0364, B:166:0x036a, B:168:0x0370, B:169:0x0372, B:172:0x037b, B:173:0x037d, B:179:0x0387, B:182:0x038a, B:183:0x038b, B:184:0x0397, B:186:0x039b, B:188:0x03a3, B:189:0x03af, B:191:0x03b3, B:193:0x03bb, B:194:0x03c8, B:196:0x03d0, B:197:0x03d7, B:199:0x03ea, B:96:0x0211, B:98:0x0224, B:100:0x022f, B:101:0x0236, B:103:0x023d, B:104:0x0244, B:63:0x0128, B:56:0x0104, B:64:0x0131, B:14:0x0032, B:16:0x0036, B:17:0x003e, B:19:0x0042, B:21:0x004a, B:174:0x037e, B:175:0x0383, B:170:0x0373, B:171:0x037a, B:143:0x0322, B:144:0x0327, B:139:0x0317, B:140:0x031e), top: B:211:0x0001, inners: #0, #1, #2, #4 }] */
    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized android.os.Bundle d() {
        /*
            Method dump skipped, instruction units count: 1020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.events.BrandSafetyEvent.d():android.os.Bundle");
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public Set<String> e() {
        HashSet hashSet = new HashSet(ab);
        if (this.C != null && this.C.equals(h.h)) {
            hashSet.add("click_url");
        }
        return hashSet;
    }

    public static Set<String> f() {
        return bg;
    }

    private static Map<String, Object> b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (bundle.size() == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(bundle.size());
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null) {
                if (obj instanceof Bundle) {
                    map.put(str, b((Bundle) obj));
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (!arrayList.isEmpty() && (arrayList.get(0) instanceof Bundle)) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            if (obj2 instanceof Bundle) {
                                arrayList2.add(b((Bundle) obj2));
                            }
                        }
                        map.put(str, arrayList2);
                    } else {
                        map.put(str, arrayList);
                    }
                } else {
                    map.put(str, obj);
                }
            }
        }
        return map;
    }

    private static Bundle a(Map<String, Object> map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                bundle.putString(str, (String) obj);
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof ArrayList) {
                bundle.putStringArrayList(str, (ArrayList) obj);
            }
        }
        return bundle;
    }

    private String b(String str) {
        String string;
        Logger.d(a_, "getAdFormatTypeFromMaxAdFormType called, input=", str);
        if (BrandSafetyUtils.j.equals(str)) {
            string = AdFormatType.INTER.toString();
        } else if (BrandSafetyUtils.k.equals(str)) {
            string = AdFormatType.REWARD.toString();
        } else if (BrandSafetyUtils.m.equals(str) || BrandSafetyUtils.n.equals(str)) {
            string = AdFormatType.BANNER.toString();
        } else if (BrandSafetyUtils.l.equals(str)) {
            string = AdFormatType.APPOPEN.toString();
        } else if (BrandSafetyUtils.o.equals(str)) {
            string = AdFormatType.MREC.toString();
        } else if (!"NATIVE".equals(str)) {
            string = null;
        } else {
            string = AdFormatType.NATIVE.toString();
        }
        Logger.d(a_, "getAdFormatTypeFromMaxAdFormType returned  ", string);
        return string;
    }

    public String g() {
        return this.aU;
    }

    public void a(String str) {
        this.aU = str;
    }

    public String h() {
        return this.W;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public Bundle a(Bundle bundle) {
        boolean z;
        boolean zRemoveAll;
        String string;
        try {
            String string2 = bundle.getString("ad_format_type");
            String string3 = bundle.getString("impression_id");
            String strC = null;
            String strB = n.b(bundle, ac);
            if (strB != null && !strB.isEmpty()) {
                strC = CreativeInfoManager.c(strB);
            }
            Logger.d(a_, Logger.FeatureTag.RESOURCES, "network name = ", strB, ", sdk package = ", strC, ", ad type = ", string2);
            if (strC != null && string2 != null) {
                HashSet hashSet = new HashSet();
                HashSet<String> hashSet2 = new HashSet<>();
                HashSet hashSet3 = new HashSet();
                HashSet<String> hashSetC = n.c(bundle, aK);
                if (hashSetC != null && !hashSetC.isEmpty()) {
                    hashSet2.addAll(hashSetC);
                }
                HashSet<String> hashSetC2 = n.c(bundle, aM);
                if (hashSetC2 != null && !hashSetC2.isEmpty()) {
                    hashSet3.addAll(hashSetC2);
                }
                HashSet<String> hashSetC3 = n.c(bundle, aO);
                if (hashSetC3 == null) {
                    z = false;
                } else {
                    hashSetC3.remove("");
                    z = !hashSetC3.isEmpty();
                }
                HashSet<String> hashSetC4 = n.c(bundle, aL);
                if (hashSetC4 != null && z) {
                    zRemoveAll = hashSetC4.removeAll(hashSetC3);
                } else {
                    zRemoveAll = false;
                }
                HashSet<String> hashSetC5 = n.c(bundle, aN);
                boolean zP = SafeDK.getInstance().P();
                boolean zA = CreativeInfoManager.a(strC, AdNetworkConfiguration.SUPPORTS_DIFFERENT_ADS_IN_CROSS_ORIGIN_IFRAMES, false);
                Logger.FeatureTag featureTag = Logger.FeatureTag.JS_RESOURCES;
                boolean z2 = zRemoveAll;
                Object[] objArr = new Object[6];
                objArr[0] = "prepare bundle for reporting, package: ";
                objArr[1] = strC;
                objArr[2] = ", supportMergingWebviewNetworkResources: ";
                String str = "YES";
                objArr[3] = zP ? "YES" : "NO";
                objArr[4] = ", supportDifferentAdsInCrossOriginIframes: ";
                if (!zA) {
                    str = "NO";
                }
                objArr[5] = str;
                Logger.d(a_, featureTag, objArr);
                boolean z3 = Objects.equals(string2, BrandSafetyUtils.j) || Objects.equals(string2, bf);
                if (zP && (!z3 || !zA)) {
                    if (hashSetC4 != null && !hashSetC4.isEmpty()) {
                        hashSet2.addAll(hashSetC4);
                    }
                    if (hashSetC5 != null && !hashSetC5.isEmpty()) {
                        hashSet3.addAll(hashSetC5);
                    }
                }
                if (z3) {
                    hashSet2 = k.a(hashSet2, "text:");
                }
                if (!CreativeInfoManager.a(strC, AdNetworkConfiguration.SUPPORT_WEBVIEW_COMMENT_EXTRACTION, false)) {
                    hashSet2 = k.a(hashSet2, CreativeInfo.aS);
                }
                if (hashSet2 != null && !hashSet2.isEmpty()) {
                    hashSet.addAll(hashSet2);
                    bundle.putStringArrayList(aP, new ArrayList<>(hashSet));
                }
                if (!hashSet3.isEmpty()) {
                    bundle.putStringArrayList(aQ, new ArrayList<>(hashSet3));
                }
                Logger.d(a_, Logger.FeatureTag.RESOURCES, "prepare bundle for reporting, type: ", string2, ", package: ", strC, ", impression id: ", string3);
                Logger.printFullVerboseLog(a_, Logger.FeatureTag.JS_RESOURCES, "prepare bundle for reporting, webpage resources: ", hashSetC);
                Logger.printFullVerboseLog(a_, Logger.FeatureTag.NW_RESOURCES, "prepare bundle for reporting, network resources: ", hashSetC4);
                Logger.printFullVerboseLog(a_, Logger.FeatureTag.RESOURCES, "prepare bundle for reporting, final resources: ", hashSet);
                Logger.printFullVerboseLog(a_, Logger.FeatureTag.JS_RESOURCES, "prepare bundle for reporting, expanded webpage resources: ", hashSetC2);
                Logger.printFullVerboseLog(a_, Logger.FeatureTag.NW_RESOURCES, "prepare bundle for reporting, expanded network resources: ", hashSetC5);
                Logger.printFullVerboseLog(a_, Logger.FeatureTag.RESOURCES, "prepare bundle for reporting, final expanded resources: ", hashSet3);
                if (bundle.getString(CreativeInfo.g) != null) {
                    string = bundle.getString(CreativeInfo.g);
                } else {
                    string = "";
                }
                if (bundle.getBoolean(aJ)) {
                    string = string + "|co1";
                }
                if (bundle.getBoolean(aT)) {
                    string = string + "|hi1";
                }
                if (z) {
                    String str2 = string + "|hr";
                    string = z2 ? str2 + "2" : str2 + "1";
                }
                bundle.putString(CreativeInfo.g, string);
            }
            Set<String> setF = f();
            if (setF != null) {
                for (String str3 : setF) {
                    if (bundle.containsKey(str3)) {
                        bundle.remove(str3);
                    }
                }
            }
        } catch (Exception e2) {
            Logger.d(a_, "caught exception: ", e2.getMessage(), " ", e2);
        }
        return bundle;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent, com.safedk.android.utils.f
    public JSONObject i() throws JSONException {
        JSONObject jSONObjectI = super.i();
        jSONObjectI.put("slotNumber", this.L);
        if (!TextUtils.isEmpty(this.M)) {
            jSONObjectI.put(Constants.CLICK_URL, this.M);
        }
        if (!TextUtils.isEmpty(this.N)) {
            jSONObjectI.put("addedCreativeInfoKey", this.N);
        }
        if (!TextUtils.isEmpty(this.P)) {
            jSONObjectI.put("foregroundActivityName", this.P);
        }
        if (!TextUtils.isEmpty(this.Q)) {
            jSONObjectI.put("impressionId", this.Q);
        }
        if (!TextUtils.isEmpty(this.bh)) {
            jSONObjectI.put("multiAdUuid", this.bh);
        }
        jSONObjectI.put("viewingTime", this.R);
        if (!TextUtils.isEmpty(this.S)) {
            jSONObjectI.put("maxAdUnitId", this.S);
        }
        if (!TextUtils.isEmpty(this.aA)) {
            jSONObjectI.put("maxNetworkName", this.aA);
        }
        if (!TextUtils.isEmpty(this.T)) {
            jSONObjectI.put("applovinDataAdFormatType", this.T);
        }
        if (!TextUtils.isEmpty(this.U)) {
            jSONObjectI.put("applovinData3rdPartyPlacementId", this.U);
        }
        if (!TextUtils.isEmpty(this.aB)) {
            jSONObjectI.put("maxCreativeId", this.aB);
        }
        if (!TextUtils.isEmpty(this.aC)) {
            jSONObjectI.put("dspName", this.aC);
        }
        if (!TextUtils.isEmpty(this.aD)) {
            jSONObjectI.put("customJsNetworkName", this.aD);
        }
        jSONObjectI.put("clicked", this.V);
        if (!TextUtils.isEmpty(this.W)) {
            jSONObjectI.put("screenShotHashValue", this.W);
        }
        jSONObjectI.put("isAnimated", this.X);
        jSONObjectI.put("imageFileSize", this.Y);
        jSONObjectI.put("imageUniformity", this.Z);
        if (!TextUtils.isEmpty(this.aE)) {
            jSONObjectI.put("eventId", this.aE);
        }
        if (!TextUtils.isEmpty(this.aU)) {
            jSONObjectI.put("revenueEventValue", this.aU);
        }
        BrandSafetyUtils.ScreenShotOrientation screenShotOrientation = this.aa;
        if (screenShotOrientation != null) {
            jSONObjectI.put("screenShotOrientation", screenShotOrientation.name());
        }
        jSONObjectI.put("didFailDisplayReceived", this.aF);
        if (!TextUtils.isEmpty(this.bi)) {
            jSONObjectI.put("debugInfo", this.bi);
        }
        if (!TextUtils.isEmpty(this.bj)) {
            jSONObjectI.put("impressionLog", this.bj);
        }
        jSONObjectI.put("isBanner", this.aG);
        jSONObjectI.put("isNative", this.bl);
        jSONObjectI.put("willDisplayReceived", this.ai);
        jSONObjectI.put("isBannerViewDetected", this.aj);
        jSONObjectI.put("imageSlot", this.ak);
        jSONObjectI.put("intervalBetweenDisplayMessages", this.al);
        jSONObjectI.put("detectedViewProportions", this.am);
        if (!TextUtils.isEmpty(this.an)) {
            jSONObjectI.put("deviceOrientation", this.an);
        }
        jSONObjectI.put("isScarAdMobAd", this.aH);
        RedirectData redirectData = this.bm;
        if (redirectData != null) {
            jSONObjectI.put("redirectData", redirectData.i());
        }
        jSONObjectI.put("redirectCount", this.bn);
        HashSet<String> hashSet = this.aV;
        if (hashSet != null) {
            jSONObjectI.put("dspUrlList", d.a(hashSet));
        }
        Boolean bool = this.aW;
        if (bool != null) {
            jSONObjectI.put("isCrossOriginIframeInWebpage", bool);
        }
        Boolean bool2 = this.bb;
        if (bool2 != null) {
            jSONObjectI.put("isHiddenIframeInWebpage", bool2);
        }
        HashSet<String> hashSet2 = this.aX;
        if (hashSet2 != null) {
            jSONObjectI.put("webPageResourceUrlList", d.a(hashSet2));
        }
        HashSet<String> hashSet3 = this.aY;
        if (hashSet3 != null) {
            jSONObjectI.put("networkResourceUrlList", d.a(hashSet3));
        }
        HashSet<String> hashSet4 = this.aZ;
        if (hashSet4 != null) {
            jSONObjectI.put("expandedNetworkResourceUrlList", d.a(hashSet4));
        }
        HashSet<String> hashSet5 = this.ba;
        if (hashSet5 != null) {
            jSONObjectI.put("expandedWebPageResourceUrlList", d.a(hashSet5));
        }
        HashSet<String> hashSet6 = this.bc;
        if (hashSet6 != null) {
            jSONObjectI.put("hiddenWebPageResourceUrlList", d.a(hashSet6));
        }
        if (!TextUtils.isEmpty(this.bk)) {
            jSONObjectI.put("matchingMethod", this.bk);
        }
        Bundle bundle = this.O;
        if (bundle != null) {
            jSONObjectI.put("addedCreativeInfoValues", d.a(bundle));
        }
        List<String> list = this.be;
        if (list != null) {
            jSONObjectI.put("vastDocVersionList", d.a(list));
        }
        return jSONObjectI;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent, com.safedk.android.utils.f
    public void a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.a(jSONObject);
            this.L = jSONObject.optInt("slotNumber", 0);
            this.M = jSONObject.optString(Constants.CLICK_URL, "");
            this.N = jSONObject.optString("addedCreativeInfoKey", "");
            this.P = jSONObject.optString("foregroundActivityName", "");
            this.Q = jSONObject.optString("impressionId", "");
            this.bh = jSONObject.optString("multiAdUuid", "");
            this.R = jSONObject.optLong("viewingTime", 0L);
            this.S = jSONObject.optString("maxAdUnitId", "");
            this.aA = jSONObject.optString("maxNetworkName", "");
            this.T = jSONObject.optString("applovinDataAdFormatType", "");
            this.U = jSONObject.optString("applovinData3rdPartyPlacementId", "");
            this.aB = jSONObject.optString("maxCreativeId", "");
            this.aC = jSONObject.optString("dspName", "");
            this.aD = jSONObject.optString("customJsNetworkName", "");
            this.V = jSONObject.optBoolean("clicked", false);
            this.W = jSONObject.optString("screenShotHashValue", "");
            this.X = jSONObject.optBoolean("isAnimated", false);
            this.Y = jSONObject.optLong("imageFileSize", 0L);
            this.Z = (float) jSONObject.optDouble("imageUniformity", 0.0d);
            this.aE = jSONObject.optString("eventId", "");
            this.aU = jSONObject.optString("revenueEventValue", "");
            this.aa = BrandSafetyUtils.ScreenShotOrientation.valueOf(jSONObject.optString("screenShotOrientation", BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED.name()));
            this.aF = jSONObject.optBoolean("didFailDisplayReceived", false);
            this.bi = jSONObject.optString("debugInfo", "");
            this.bj = jSONObject.optString("impressionLog", "");
            this.bk = jSONObject.optString("matchingMethod", "");
            this.aG = jSONObject.optBoolean("isBanner", false);
            this.bl = jSONObject.optBoolean("isNative", false);
            this.ai = jSONObject.optBoolean("willDisplayReceived", false);
            this.aj = jSONObject.optBoolean("isBannerViewDetected", false);
            this.ak = jSONObject.optInt("imageSlot", 0);
            this.al = jSONObject.optLong("intervalBetweenDisplayMessages", 0L);
            this.am = (float) jSONObject.optDouble("detectedViewProportions", 0.0d);
            this.an = jSONObject.optString("deviceOrientation", "");
            this.aH = jSONObject.optBoolean("isScarAdMobAd", false);
            this.bn = jSONObject.optInt("redirectCount", 0);
            if (jSONObject.has("isCrossOriginIframeInWebpage") && !jSONObject.isNull("isCrossOriginIframeInWebpage")) {
                this.aW = Boolean.valueOf(jSONObject.optBoolean("isCrossOriginIframeInWebpage"));
            }
            if (jSONObject.has("isHiddenIframeInWebpage") && !jSONObject.isNull("isHiddenIframeInWebpage")) {
                this.bb = Boolean.valueOf(jSONObject.optBoolean("isHiddenIframeInWebpage"));
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dspUrlList");
            if (jSONArrayOptJSONArray != null) {
                this.aV = new HashSet<>(d.b(jSONArrayOptJSONArray));
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("webPageResourceUrlList");
            if (jSONArrayOptJSONArray2 != null) {
                this.aX = new HashSet<>(d.b(jSONArrayOptJSONArray2));
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("networkResourceUrlList");
            if (jSONArrayOptJSONArray3 != null) {
                this.aY = new HashSet<>(d.b(jSONArrayOptJSONArray3));
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("expandedNetworkResourceUrlList");
            if (jSONArrayOptJSONArray4 != null) {
                this.aZ = new HashSet<>(d.b(jSONArrayOptJSONArray4));
            }
            JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("expandedWebPageResourceUrlList");
            if (jSONArrayOptJSONArray5 != null) {
                this.ba = new HashSet<>(d.b(jSONArrayOptJSONArray5));
            }
            JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("hiddenWebageResourceUrlList");
            if (jSONArrayOptJSONArray6 != null) {
                this.bc = new HashSet<>(d.b(jSONArrayOptJSONArray6));
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("redirectData");
            if (jSONObjectOptJSONObject != null) {
                RedirectData redirectData = new RedirectData();
                this.bm = redirectData;
                redirectData.a(jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("addedCreativeInfoValues");
            if (jSONObjectOptJSONObject2 != null) {
                this.O = a(d.b(jSONObjectOptJSONObject2));
            }
            JSONArray jSONArrayOptJSONArray7 = jSONObject.optJSONArray("vastDocVersionList");
            if (jSONArrayOptJSONArray7 != null) {
                this.be = d.b(jSONArrayOptJSONArray7);
            }
        }
    }
}
