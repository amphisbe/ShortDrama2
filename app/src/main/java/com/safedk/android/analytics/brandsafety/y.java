package com.safedk.android.analytics.brandsafety;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class y {
    public String a;
    public String b;
    public int c;
    public int d;

    public y(String str, String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public String toString() {
        return "viewAddress:" + this.a + ", sdkPackage: " + this.b + ",width: " + this.c + ", height: " + this.d;
    }
}
