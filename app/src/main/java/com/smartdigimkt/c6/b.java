package com.smartdigimkt.c6;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b extends Exception {
    protected static final int b = -1;
    protected static final int c = -2;
    public static final int d = -3;
    private String a;

    public b(String str) {
        b("-1: " + str);
    }

    public void b(String str) {
        this.a = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.a;
    }

    public b(String str, String str2) {
        b(str + ": " + str2);
    }
}
