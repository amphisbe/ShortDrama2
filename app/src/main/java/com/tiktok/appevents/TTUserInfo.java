package com.tiktok.appevents;

import android.content.Context;
import com.example.mvvm.utils.MainConstant;
import com.facebook.appevents.UserDataStore;
import com.tiktok.util.TTUtil;
import java.io.Serializable;
import java.security.MessageDigest;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class TTUserInfo implements Cloneable, Serializable {
    static final String TAG = "com.tiktok.appevents.TTUserInfo";
    public static volatile TTUserInfo sharedInstance = new TTUserInfo();
    String anonymousId;
    String email;
    String externalId;
    String externalUserName;
    transient boolean isIdentified = false;
    String phoneNumber;

    public static String toSha256(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            return sb.toString();
        } catch (Exception e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
            return null;
        }
    }

    public void setIdentified() {
        this.isIdentified = true;
    }

    public static void reset(Context context, boolean z) {
        sharedInstance.anonymousId = TTUtil.getOrGenAnoId(context, z);
        sharedInstance.externalId = null;
        sharedInstance.externalUserName = null;
        sharedInstance.phoneNumber = null;
        sharedInstance.email = null;
        sharedInstance.isIdentified = false;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TTUserInfo m9058clone() {
        try {
            return (TTUserInfo) super.clone();
        } catch (Exception unused) {
            return new TTUserInfo();
        }
    }

    public boolean isIdentified() {
        return this.isIdentified;
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.externalId;
            if (str != null) {
                jSONObject.put(UserDataStore.EXTERNAL_ID, str);
            }
            String str2 = this.externalUserName;
            if (str2 != null) {
                jSONObject.put("external_username", str2);
            }
            String str3 = this.phoneNumber;
            if (str3 != null) {
                jSONObject.put(MainConstant.PHONE_NUMBER, str3);
            }
            String str4 = this.email;
            if (str4 != null) {
                jSONObject.put("email", str4);
                return jSONObject;
            }
        } catch (Exception e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
        }
        return jSONObject;
    }

    public void setEmail(String str) {
        this.email = toSha256(str);
    }

    public void setExternalId(String str) {
        this.externalId = toSha256(str);
    }

    public void setExternalUserName(String str) {
        this.externalUserName = toSha256(str);
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = toSha256(str);
    }
}
