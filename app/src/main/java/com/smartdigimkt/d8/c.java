package com.smartdigimkt.d8;

import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class c {
    public static final int c = 8;
    public static final int d = 2;
    public static final int e = 6;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 4;
    protected int a;
    protected String b;

    public interface a {
        void a(Object obj);

        void a(Throwable th);
    }

    public abstract int a();

    public void a(String str, String str2, String str3, int i) {
    }

    public abstract byte[] c();

    public abstract int d();

    public int f() {
        return 0;
    }

    public abstract boolean h();

    public void a(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public JSONObject b() {
        return com.smartdigimkt.w7.a.a(f());
    }

    public JSONObject e() {
        return com.smartdigimkt.w7.a.b(f());
    }

    public com.smartdigimkt.f8.b g() {
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null) {
            return new com.smartdigimkt.f8.b(aVarB.v0(), aVarB.x0());
        }
        return null;
    }

    public byte[] a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(com.smartdigimkt.b0.a.R1));
            gZIPOutputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public void a(a aVar) {
        d.a().a(this, aVar);
    }
}
