package com.google.gson.internal;

/* JADX INFO: renamed from: com.google.gson.internal.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final int f27366IL1Iii = IL1Iii();

    public static int IL1Iii() {
        return I1I(System.getProperty("java.version"));
    }

    public static int ILil(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb.append(cCharAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static int Ilil(String str) {
        try {
            String[] strArrSplit = str.split("[._]");
            int i = Integer.parseInt(strArrSplit[0]);
            return (i != 1 || strArrSplit.length <= 1) ? i : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m6902IL() {
        return f27366IL1Iii >= 9;
    }

    public static int I1I(String str) {
        int iIlil = Ilil(str);
        if (iIlil == -1) {
            iIlil = ILil(str);
        }
        if (iIlil == -1) {
            return 6;
        }
        return iIlil;
    }
}
