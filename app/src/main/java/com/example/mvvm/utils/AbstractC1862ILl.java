package com.example.mvvm.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: renamed from: com.example.mvvm.utils.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC1862ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String f25045IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static String f25046ILil = Environment.getExternalStorageDirectory().getAbsolutePath() + "/.android/system/";

    public static String IL1Iii(Context context) {
        AppUtils appUtils = AppUtils.INSTANCE;
        return L11I.IL1Iii(UUID.randomUUID().toString() + appUtils.appPackageName(context) + appUtils.getLocalIpAddress());
    }

    public static String ILil(Context context) {
        return "";
    }

    public static String Ilil(Context context) {
        String strILil = Ll1.ILil(context, "uuid_key", "");
        if (!TextUtils.isEmpty(strILil) && "JDPushnull".equals(strILil)) {
            Ll1.m4431IL(context, "uuid_key", "");
            Ilil(context);
        }
        return strILil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m4425lLi1LL() {
        try {
            File file = new File(f25046ILil + "uuid");
            if (!file.exists()) {
                return "";
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    f25045IL1Iii = stringBuffer.toString();
                    fileInputStream.close();
                    return stringBuffer.toString();
                }
                stringBuffer.append(new String(bArr, 0, i));
            }
        } catch (FileNotFoundException | IOException unused) {
            return "";
        }
    }

    public static String I1I(Context context) {
        String strILil = ILil(context);
        if (TextUtils.isEmpty(strILil) || TextUtils.isEmpty(strILil.replaceAll("0", ""))) {
            strILil = Ilil(context);
        }
        if (TextUtils.isEmpty(strILil) || TextUtils.isEmpty(strILil.replaceAll("0", ""))) {
            strILil = m4422IL();
        }
        if (TextUtils.isEmpty(strILil) || TextUtils.isEmpty(strILil.replaceAll("0", ""))) {
            strILil = IL1Iii(context);
        }
        if (strILil != null && !strILil.equals(Ilil(context))) {
            m4424iILLL1(strILil);
            m4423IiL(context, strILil, new Date().getTime());
        }
        return strILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m4422IL() {
        m4425lLi1LL();
        return f25045IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m4423IiL(Context context, String str, long j) {
        if (!TextUtils.isEmpty(str) && j != 0) {
            Ll1.m4431IL(context, "uuid_key", str);
            Ll1.I1I(context, "uuid_version", j);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m4424iILLL1(String str) {
        if (Environment.getExternalStorageState() != null) {
            try {
                byte[] bytes = str.getBytes();
                File file = new File(f25046ILil);
                if (!file.exists()) {
                    file.mkdirs();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(f25046ILil + "uuid"));
                fileOutputStream.write(bytes);
                fileOutputStream.close();
            } catch (FileNotFoundException | IOException unused) {
            }
        }
    }
}
