package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax {
    private static HashMap<String, ArrayList<String>> gb = new HashMap<>();

    public static ArrayList<String> gb(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (gb.get(str) != null) {
                return gb.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : pFY(context, packageName)) {
                    String strGb = "error!";
                    if ("MD5".equals(str)) {
                        strGb = gb(signature, "MD5");
                    } else if ("SHA1".equals(str)) {
                        strGb = gb(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        strGb = gb(signature, "SHA256");
                    }
                    arrayList.add(strGb);
                }
            } catch (Exception unused) {
            }
            gb.put(str, arrayList);
        }
        return arrayList;
    }

    private static Signature[] pFY(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String gb(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayListGb = gb(context, "SHA1");
        if (arrayListGb != null && arrayListGb.size() != 0) {
            for (int i = 0; i < arrayListGb.size(); i++) {
                sb.append(arrayListGb.get(i));
                if (i < arrayListGb.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    private static String gb(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest != null) {
                byte[] bArrDigest = messageDigest.digest(byteArray);
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                    sb.append(":");
                }
                return sb.substring(0, sb.length() - 1).toString();
            }
            return "error!";
        } catch (Exception unused) {
            return "error!";
        }
    }
}
