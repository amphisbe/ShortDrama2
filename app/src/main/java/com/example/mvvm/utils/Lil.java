package com.example.mvvm.utils;

import android.content.Context;
import android.text.TextUtils;
import com.example.mvvm.mmkv.MMKVUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class Lil {
    public static String I1I() {
        return MMKVUtils.INSTANCE.getString(MainConstant.GGC, "");
    }

    public static void IL1Iii() {
        MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
        mMKVUtils.putInt("UserID", 0);
        mMKVUtils.putString("useropenid", "");
    }

    public static String ILil() {
        return MMKVUtils.INSTANCE.getString("userAppToken", "");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m4426IL() {
        String string = MMKVUtils.INSTANCE.getString("useropenid", "");
        try {
            if (TextUtils.isEmpty(string)) {
                return "";
            }
            String strIL1Iii = IlLlL.ILil.IL1Iii(string, "qwerasdf");
            if (!strIL1Iii.equals("0")) {
                if (!strIL1Iii.equals(AbstractJsonLexerKt.NULL)) {
                    return strIL1Iii;
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m4427IiL(String str) {
        if (str == null) {
            return;
        }
        MMKVUtils.INSTANCE.putString(MainConstant.GGC, str);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m4428L11I(String str) {
        if (str == null) {
            return;
        }
        try {
            MMKVUtils.INSTANCE.putString("useropenid", IlLlL.ILil.ILil("" + str, "qwerasdf"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        MMKVUtils.INSTANCE.putString("UserID", str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m4429iILLL1(String str) {
        if (str == null) {
            return;
        }
        MMKVUtils.INSTANCE.putString("userAppToken", str);
    }

    public static boolean Ilil() {
        if (m4426IL().isEmpty()) {
            return false;
        }
        if (System.currentTimeMillis() > Long.valueOf(MMKVUtils.INSTANCE.getString(MainConstant.KEY_VIPTIME, "0")).longValue()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m4430lLi1LL(Context context) {
        IL1Iii();
        MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
        mMKVUtils.putInt("Toggle", 1);
        mMKVUtils.putString("userphone", "");
        mMKVUtils.putBoolean("isOpen", true);
        mMKVUtils.putString("close", "");
        mMKVUtils.putString("mingshi", "");
        mMKVUtils.putString("qq", "");
        mMKVUtils.putString("wechat", "");
        mMKVUtils.putString("lv", "");
        mMKVUtils.putString("lvname", "");
        mMKVUtils.putString("lvicon", "");
        mMKVUtils.putString("NickName", "");
        mMKVUtils.putString("GGC", "");
        mMKVUtils.putString(MainConstant.PHONE_NUMBER, "");
        mMKVUtils.putInt(MainConstant.MyApprenticeNum, 0);
        mMKVUtils.putBoolean(MainConstant.OPENWALLET, false);
        mMKVUtils.putInt(MainConstant.WALLETCOUNT, 0);
        mMKVUtils.putString("country", "");
        mMKVUtils.putString("userAppToken", "");
    }
}
