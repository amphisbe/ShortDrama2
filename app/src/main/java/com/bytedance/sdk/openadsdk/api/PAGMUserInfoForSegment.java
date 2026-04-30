package com.bytedance.sdk.openadsdk.api;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class PAGMUserInfoForSegment {
    public static final String GENDER_FEMALE = "female";
    public static final String GENDER_MALE = "male";
    public static final String GENDER_UNKNOWN = "unknown";
    public static final String TAG = "PAGMediationSDK";
    private Map<String, String> Czi;
    private String ax;
    private String cHk;
    private String gb;
    private int gq;
    private String jK;
    private String pFY;

    public static class Builder {
        private Map<String, String> Czi;
        private String gb = "";
        private String pFY = "";
        private String ax = "";
        private int gq = 0;
        private String jK = "";
        private String cHk = "";

        public PAGMUserInfoForSegment build() {
            return new PAGMUserInfoForSegment(this);
        }

        public Builder setAge(int i) {
            this.gq = i;
            return this;
        }

        public Builder setCustomInfos(Map<String, String> map) {
            this.Czi = map;
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null) {
                        if (!checkValid(entry.getKey())) {
                            entry.getKey();
                        } else if (checkValid(entry.getValue())) {
                            this.Czi.put(entry.getKey(), entry.getValue());
                        } else {
                            entry.getKey();
                            entry.getValue();
                        }
                    }
                }
            }
            return this;
        }

        public Builder setGender(String str) {
            this.jK = str;
            return this;
        }

        public Builder setUserValueGroup(String str) {
            this.cHk = str;
            if (checkValid(str)) {
                this.cHk = str;
            }
            return this;
        }

        public static boolean checkValid(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.matches("[A-Za-z0-9-_]{1,100}");
        }

        public Builder setChannel(String str) {
            if (checkValid(str)) {
                this.pFY = str;
            }
            return this;
        }

        public Builder setSubChannel(String str) {
            if (checkValid(str)) {
                this.ax = str;
            }
            return this;
        }

        public Builder setUserId(String str) {
            if (checkValid(str)) {
                this.gb = str;
            }
            return this;
        }
    }

    private PAGMUserInfoForSegment(Builder builder) {
        this.gb = "";
        this.pFY = "";
        this.ax = "";
        this.gq = 0;
        this.jK = "";
        this.cHk = "";
        this.gb = builder.gb;
        this.pFY = builder.pFY;
        this.ax = builder.ax;
        this.gq = builder.gq;
        this.jK = builder.jK;
        this.cHk = builder.cHk;
        this.Czi = builder.Czi;
    }

    public int getAge() {
        return this.gq;
    }

    public String getChannel() {
        return this.pFY;
    }

    public Map<String, String> getCustomInfos() {
        return this.Czi;
    }

    public String getGender() {
        return this.jK;
    }

    public String getSubChannel() {
        return this.ax;
    }

    public String getUserId() {
        return this.gb;
    }

    public String getUserValueGroup() {
        return this.cHk;
    }
}
