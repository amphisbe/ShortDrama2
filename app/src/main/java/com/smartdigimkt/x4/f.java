package com.smartdigimkt.x4;

import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class f {
    private int a;
    private int b;
    List<Double> c;
    long d;
    private long e;

    public long a() {
        return this.d;
    }

    public int b() {
        return this.b;
    }

    public List<Double> c() {
        return this.c;
    }

    public long d() {
        return this.e;
    }

    public int e() {
        return this.a;
    }

    public String toString() {
        return "ShakeSensorSetting{shakeWay=" + this.a + ", shakeStrength=" + this.b + ", shakeStrengthList=" + this.c + ", shakeDetectDurationTime=" + this.d + ", shakeTimeMs=" + this.e + AbstractJsonLexerKt.END_OBJ;
    }

    public f(com.smartdigimkt.w6.g gVar) {
        this.b = 0;
        this.e = 0L;
        this.a = gVar.m1();
        this.b = gVar.i1();
        this.c = gVar.b1();
        this.d = gVar.c1();
        this.e = gVar.e1();
    }
}
