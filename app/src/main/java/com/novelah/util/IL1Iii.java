package com.novelah.util;

import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static String f28859I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String f28860IL1Iii = Environment.getExternalStorageDirectory() + "/FINovel/tem/";

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String f28861ILil = Environment.getExternalStorageDirectory() + "/FINovel/font/";

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final String[] f28862Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final String[] f13077IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final String[] f13078IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final String[] f13079L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final String[] f13080iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final String[] f13081lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean f13082il;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(FileUtils.IL1Iii());
        String str = File.separator;
        sb.append(str);
        sb.append("book_cache");
        sb.append(str);
        f28859I1I = sb.toString();
        f13077IL = new String[]{"#7f7f7f", "#222222"};
        f28862Ilil = new String[]{"#313031", "#E1F1DA"};
        f13081lLi1LL = new String[]{"#222222", "#f6f6f6"};
        f13080iILLL1 = new String[]{"#637079", "#001c29"};
        f13078IiL = new String[]{"#313031", "#CEC29C"};
        f13079L11I = new String[]{"#313031", "#b5bd9a"};
        f13082il = false;
    }
}
