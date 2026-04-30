package com.smartdigimkt.v6;

import android.text.TextUtils;
import com.smartdigimkt.l8.e;
import com.smartdigimkt.l8.f;
import com.smartdigimkt.w6.g;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a implements Serializable {
    public String a;
    public int b;
    public int c;
    public int d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public int j;
    public String k;
    public String l;
    public int m = com.smartdigimkt.m6.b.p().j();
    public int n = -1;
    public String o;
    public long p;
    public String q;
    public int r;
    public int s;
    public g t;
    public HashMap<String, Object> u;
    public boolean v;
    public boolean w;
    public double x;
    public int y;

    public static a a(String str, e eVar, f fVar) {
        a aVar = new a();
        aVar.i = fVar.z0();
        aVar.j = fVar.t0();
        aVar.e = fVar.h();
        aVar.f = str;
        aVar.a = eVar.I();
        aVar.b = eVar.v();
        aVar.k = fVar.v0();
        aVar.o = fVar.L();
        com.smartdigimkt.y6.b bVarD = fVar.D();
        if (bVarD != null) {
            bVarD.d(str);
            long jCurrentTimeMillis = bVarD.t + System.currentTimeMillis();
            bVarD.u = jCurrentTimeMillis;
            if (TextUtils.isEmpty(aVar.i)) {
                aVar.i = bVarD.e;
            }
            aVar.n = bVarD.a(eVar.v());
            aVar.h = bVarD.u();
            aVar.g = bVarD.e();
            aVar.l = bVarD.v;
            aVar.q = bVarD.w;
            aVar.p = jCurrentTimeMillis;
        } else {
            aVar.n = -1;
        }
        aVar.r = eVar.B();
        aVar.s = eVar.A();
        aVar.x = fVar.q();
        aVar.y = fVar.r();
        return aVar;
    }
}
