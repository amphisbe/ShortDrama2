package com.smartdigimkt.k0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b implements Serializable {
    private byte[] a;
    private InputStream b;
    private File c;
    private long d;
    private String e;
    private String f;
    private String g;

    public b(String str, byte[] bArr, long j, String str2, String str3) {
        this.g = "application/octet-stream";
        this.e = str;
        this.f = str2;
        this.a = bArr;
        this.d = j;
        if (str3 != null) {
            this.g = str3;
        }
    }

    public String b() {
        return this.g;
    }

    public byte[] c() {
        return this.a;
    }

    public File d() {
        return this.c;
    }

    public void b(String str) {
        this.g = str;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(String str) {
        this.f = str;
    }

    public String e() {
        return this.e;
    }

    public long f() {
        return this.d;
    }

    public InputStream g() {
        return this.b;
    }

    public String h() {
        return this.f;
    }

    public b(String str, File file, String str2, String str3) {
        this.g = "application/octet-stream";
        this.e = str;
        this.f = str2;
        try {
            this.b = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        this.d = file.length();
        if (str3 != null) {
            this.g = str3;
        }
        this.c = file;
    }

    public b(InputStream inputStream, int i, String str, String str2, String str3) {
        this.e = str;
        this.f = str2;
        this.b = inputStream;
        this.d = i;
        this.g = str3;
    }
}
