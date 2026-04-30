package com.smartdigimkt.v3;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class a {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public long k;
    public long l;
    public float[] m;
    public a p;
    public int j = -1;
    public int n = 0;
    public int o = 13;

    /* JADX INFO: renamed from: com.smartdigimkt.v3.a$a, reason: collision with other inner class name */
    public static class C0899a {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
    }

    public static class b {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
    }

    public boolean a() {
        return this.a > 0 || this.b > 0 || this.c > 0 || this.d > 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdClickRecord{clickDownX=");
        sb.append(this.a);
        sb.append(", clickDownY=");
        sb.append(this.b);
        sb.append(", clickUpX=");
        sb.append(this.c);
        sb.append(", clickUpY=");
        sb.append(this.d);
        sb.append(", clickRelateDownX=");
        sb.append(this.e);
        sb.append(", clickRelateDownY=");
        sb.append(this.f);
        sb.append(", clickRelateUpX=");
        sb.append(this.g);
        sb.append(", clickRelateUpY=");
        sb.append(this.h);
        sb.append(", isDeeplinkClick=");
        sb.append(this.i);
        sb.append(", downloadType=");
        sb.append(this.j);
        sb.append(", clickDownTimeMs=");
        sb.append(this.k);
        sb.append(", clickUpTimeMs=");
        sb.append(this.l);
        sb.append(", trackingClickType=");
        sb.append(this.n);
        sb.append(", shakeMaxAccValues=");
        sb.append(this.m);
        sb.append(", innerAdClickRecord=[");
        a aVar = this.p;
        sb.append(aVar == null ? AbstractJsonLexerKt.NULL : aVar.toString());
        sb.append("]");
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
