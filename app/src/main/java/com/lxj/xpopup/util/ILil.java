package com.lxj.xpopup.util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String[] f27729IL1Iii = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    public static String[] IL1Iii(String str) {
        return str == null ? new String[0] : !str.equals("STORAGE") ? new String[]{str} : f27729IL1Iii;
    }
}
