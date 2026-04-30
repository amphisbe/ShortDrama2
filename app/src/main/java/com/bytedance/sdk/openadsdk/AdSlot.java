package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.gb.gb.gb.Czi.pFY;
import com.bytedance.sdk.component.utils.kf;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class AdSlot {
    public static final int ANCHORED_BANNER = 2;
    public static final int FIX_BANNER = 1;
    public static final int INLINE_BANNER = 3;
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;
    private String BPf;
    private int CJb;
    private boolean Czi;
    private boolean Db;
    private int ED;
    private String Is;
    private String LQ;
    private String Ofk;
    private int Rct;
    private int Wm;
    private String YM;
    private String ZMn;
    private int ax;
    private int bwT;
    private int cHk;
    private int eo;
    private String fw;
    private String gb;
    private float gq;
    private int id;
    private float jK;
    private String kf;
    private Map<String, Object> lK;
    private boolean lw;
    private int pFY;
    private boolean pn;

    public static class Builder {
        private boolean Db;
        private float Is;
        private int LQ;
        private String Ofk;
        private float Rct;
        private String YM;
        private String ZMn;
        private int eo;
        private String fw;
        private String gb;
        private String kf;
        private String pn;
        private int pFY = 640;
        private int ax = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        private final boolean gq = true;
        private int jK = 1;
        private final String cHk = "";
        private final int Czi = 0;
        private String id = "defaultUser";
        private boolean BPf = true;
        private Map<String, Object> CJb = null;
        private int ED = 1;

        public Builder setRewardAmount(int i) {
            return this;
        }

        public Builder setRewardName(String str) {
            return this;
        }

        public Builder setSupportDeepLink(boolean z) {
            return this;
        }

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.gb = this.gb;
            adSlot.cHk = this.jK;
            adSlot.Czi = true;
            adSlot.pFY = this.pFY;
            adSlot.ax = this.ax;
            float f = this.Is;
            if (f <= 0.0f) {
                adSlot.gq = this.pFY;
                adSlot.jK = this.ax;
            } else {
                adSlot.gq = f;
                adSlot.jK = this.Rct;
            }
            adSlot.Ofk = "";
            adSlot.id = 0;
            adSlot.LQ = this.Ofk;
            adSlot.Is = this.id;
            adSlot.Rct = this.LQ;
            adSlot.Db = this.BPf;
            adSlot.pn = this.Db;
            adSlot.kf = this.pn;
            adSlot.YM = this.kf;
            adSlot.ZMn = this.YM;
            adSlot.fw = this.ZMn;
            adSlot.BPf = this.fw;
            adSlot.lK = this.CJb;
            adSlot.bwT = this.eo;
            adSlot.Wm = this.ED;
            return adSlot;
        }

        public Builder isExpressAd(boolean z) {
            this.Db = z;
            return this;
        }

        public Builder setAdCount(int i) {
            if (i <= 0) {
                i = 1;
            }
            if (i > 20) {
                i = 20;
            }
            this.jK = i;
            return this;
        }

        public Builder setAdId(String str) {
            this.kf = str;
            return this;
        }

        public Builder setBannerType(int i) {
            this.ED = i;
            return this;
        }

        public Builder setCodeId(String str) {
            this.gb = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.YM = str;
            return this;
        }

        public Builder setDurationSlotType(int i) {
            this.eo = i;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f, float f2) {
            this.Is = f;
            this.Rct = f2;
            return this;
        }

        public Builder setExt(String str) {
            this.ZMn = str;
            return this;
        }

        public Builder setImageAcceptedSize(int i, int i2) {
            this.pFY = i;
            this.ax = i2;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.BPf = z;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.Ofk = str;
            return this;
        }

        public Builder setNativeAdType(int i) {
            this.LQ = i;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> map) {
            if (map != null && map.containsKey("user_data")) {
                Object obj = map.get("user_data");
                if (obj instanceof String) {
                    this.fw = (String) obj;
                }
            }
            this.CJb = map;
            return this;
        }

        public Builder setUserData(String str) {
            this.fw = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.id = str;
            return this;
        }

        public Builder withBid(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (kf.gq()) {
                pFY.gb(str);
            }
            this.pn = str;
            return this;
        }
    }

    public static int getPosition(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return (i == 3 || i == 4 || i == 7 || i == 8) ? 5 : 3;
        }
        return 4;
    }

    private AdSlot() {
        this.Db = true;
        this.pn = false;
        this.CJb = 0;
        this.eo = 0;
        this.ED = 0;
        this.Wm = 1;
    }

    public static AdSlot getSlot(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE);
            double dOptDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            builder.setCodeId(jSONObject.optString("mCodeId", null));
            builder.setAdCount(jSONObject.optInt("mAdCount", 1));
            builder.setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay"));
            builder.setImageAcceptedSize(iOptInt, iOptInt2);
            builder.setExpressViewAcceptedSize(Double.valueOf(dOptDouble).floatValue(), Double.valueOf(dOptDouble2).floatValue());
            builder.setSupportDeepLink(jSONObject.optBoolean("mSupportDeepLink", false));
            builder.setRewardName(jSONObject.optString("mRewardName", null));
            builder.setRewardAmount(jSONObject.optInt("mRewardAmount"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra", null));
            builder.setUserID(jSONObject.optString("mUserID", null));
            builder.setNativeAdType(jSONObject.optInt("mNativeAdType"));
            builder.isExpressAd(jSONObject.optBoolean("mIsExpressAd"));
            builder.withBid(jSONObject.optString("mBidAdm"));
            builder.setAdId(jSONObject.optString("mAdId"));
            builder.setCreativeId(jSONObject.optString("mCreativeId"));
            builder.setExt(jSONObject.optString("mExt"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra"));
            builder.setBannerType(jSONObject.optInt("mBannerType"));
        } catch (Exception unused) {
        }
        AdSlot adSlotBuild = builder.build();
        adSlotBuild.setDurationSlotType(jSONObject.optInt("mDurationSlotType"));
        return adSlotBuild;
    }

    public int getAdCount() {
        return this.cHk;
    }

    public String getAdId() {
        return this.YM;
    }

    public int getBannerType() {
        return this.Wm;
    }

    public String getBidAdm() {
        return this.kf;
    }

    public String getCodeId() {
        return this.gb;
    }

    public String getCreativeId() {
        return this.ZMn;
    }

    public int getDurationSlotType() {
        return this.bwT;
    }

    public float getExpressViewAcceptedHeight() {
        return this.jK;
    }

    public float getExpressViewAcceptedWidth() {
        return this.gq;
    }

    public String getExt() {
        return this.fw;
    }

    public int getImgAcceptedHeight() {
        return this.ax;
    }

    public int getImgAcceptedWidth() {
        return this.pFY;
    }

    public int getIsRotateBanner() {
        return this.CJb;
    }

    public String getMediaExtra() {
        return this.LQ;
    }

    @Nullable
    public Map<String, Object> getRequestExtraMap() {
        return this.lK;
    }

    public int getRewardAmount() {
        return this.id;
    }

    public String getRewardName() {
        return this.Ofk;
    }

    public int getRotateOrder() {
        return this.ED;
    }

    public int getRotateTime() {
        return this.eo;
    }

    public String getUserData() {
        return this.BPf;
    }

    public String getUserID() {
        return this.Is;
    }

    public boolean isAutoPlay() {
        return this.Db;
    }

    public boolean isExpressAd() {
        return this.pn;
    }

    public boolean isPreload() {
        return this.lw;
    }

    public boolean isSupportDeepLink() {
        return this.Czi;
    }

    public void setAdCount(int i) {
        this.cHk = i;
    }

    public void setDurationSlotType(int i) {
        this.bwT = i;
    }

    public void setExpressViewAccepted(float f, float f2) {
        this.gq = f;
        this.jK = f2;
    }

    public void setIsRotateBanner(int i) {
        this.CJb = i;
    }

    public void setPreload(boolean z) {
        this.lw = z;
    }

    public void setRotateOrder(int i) {
        this.ED = i;
    }

    public void setRotateTime(int i) {
        this.eo = i;
    }

    public void setUserData(String str) {
        this.BPf = str;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.gb);
            jSONObject.put("mAdCount", this.cHk);
            jSONObject.put("mIsAutoPlay", this.Db);
            jSONObject.put("mImgAcceptedWidth", this.pFY);
            jSONObject.put("mImgAcceptedHeight", this.ax);
            jSONObject.put("mExpressViewAcceptedWidth", this.gq);
            jSONObject.put("mExpressViewAcceptedHeight", this.jK);
            jSONObject.put("mSupportDeepLink", this.Czi);
            jSONObject.put("mRewardName", this.Ofk);
            jSONObject.put("mRewardAmount", this.id);
            jSONObject.put("mMediaExtra", this.LQ);
            jSONObject.put("mUserID", this.Is);
            jSONObject.put("mNativeAdType", this.Rct);
            jSONObject.put("mIsExpressAd", this.pn);
            jSONObject.put("mAdId", this.YM);
            jSONObject.put("mCreativeId", this.ZMn);
            jSONObject.put("mExt", this.fw);
            jSONObject.put("mBidAdm", this.kf);
            jSONObject.put("mUserData", this.BPf);
            jSONObject.put("mDurationSlotType", this.bwT);
            jSONObject.put("mBannerType", this.Wm);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }
}
