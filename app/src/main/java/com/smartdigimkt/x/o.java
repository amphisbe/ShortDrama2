package com.smartdigimkt.x;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class o implements Serializable {
    private String a;
    private String b;
    private int c;

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.a = str;
    }

    public o(String str, String str2, int i) {
        this.b = str;
        this.a = str2;
        this.c = i;
    }
}
