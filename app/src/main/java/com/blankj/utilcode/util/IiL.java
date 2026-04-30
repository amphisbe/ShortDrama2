package com.blankj.utilcode.util;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.blankj.utilcode.util.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String f24813IL1Iii = System.getProperty("line.separator");

    public static boolean ILil(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!IL1Iii(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean IL1Iii(File file) {
        if (file != null) {
            return file.exists() ? file.isDirectory() : file.mkdirs();
        }
        return false;
    }

    public static File I1I(String str) {
        if (I11L.iIi1(str)) {
            return null;
        }
        return new File(str);
    }
}
