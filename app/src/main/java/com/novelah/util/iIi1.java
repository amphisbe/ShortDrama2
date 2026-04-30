package com.novelah.util;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Build;
import com.smartdigimkt.b0.a;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class iIi1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String[] f28891IL1Iii = {"/dev/socket/qemud", "/dev/qemu_pipe"};

    public static boolean ILil() {
        int i = 0;
        while (true) {
            String[] strArr = f28891IL1Iii;
            if (i >= strArr.length) {
                return false;
            }
            if (new File(strArr[i]).exists()) {
                return true;
            }
            i++;
        }
    }

    public static boolean I1I() {
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.toLowerCase().contains("vbox") || str.toLowerCase().contains("test-keys")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT);
    }

    public static String Ilil() {
        try {
            Process processStart = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), a.R1));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return stringBuffer.toString().toLowerCase();
                }
                stringBuffer.append(line);
            }
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Boolean m8536IL(Context context) {
        return ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(5) == null ? Boolean.TRUE : Boolean.FALSE;
    }

    public static boolean IL1Iii() {
        String strIlil = Ilil();
        if (!strIlil.contains("intel") && !strIlil.contains("amd")) {
            return false;
        }
        return true;
    }
}
