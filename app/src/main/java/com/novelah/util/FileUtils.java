package com.novelah.util;

import android.content.Context;
import com.novelah.App;
import iLl.AbstractC3373il;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class FileUtils {

    public enum PathStatus {
        SUCCESS,
        EXITS,
        ERROR
    }

    public static boolean ILil() {
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m8518IL(FileInputStream fileInputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        byte[] bArr;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (IOException e) {
            e = e;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            byteArrayOutputStream = null;
            th = th2;
        }
        try {
            try {
                bArr = new byte[512];
            } catch (Throwable th3) {
                th = th3;
            }
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    fileInputStream.close();
                    String string = byteArrayOutputStream.toString();
                    AbstractC3373il.IL1Iii(fileInputStream, byteArrayOutputStream);
                    return string;
                }
                byteArrayOutputStream.write(bArr, 0, i);
                th = th3;
                AbstractC3373il.IL1Iii(fileInputStream, byteArrayOutputStream);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            e.getMessage();
            AbstractC3373il.IL1Iii(fileInputStream, byteArrayOutputStream);
            return null;
        }
    }

    public static void Ilil(Context context, String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
            fileOutputStreamOpenFileOutput.write(str2.getBytes());
            fileOutputStreamOpenFileOutput.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String I1I(Context context, String str) {
        try {
            return m8518IL(context.openFileInput(str));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String IL1Iii() {
        if (ILil()) {
            return App.instance.getExternalCacheDir().getAbsolutePath();
        }
        return App.instance.getCacheDir().getAbsolutePath();
    }
}
