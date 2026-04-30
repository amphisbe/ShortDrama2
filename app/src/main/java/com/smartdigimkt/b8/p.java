package com.smartdigimkt.b8;

import android.content.Context;
import com.smartdigimkt.sdk.api.AdError;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class p extends a {
    public static final int A = 6;
    public static final int B = 7;
    public static final int C = 8;
    public static final int D = 9;
    public static final int E = 10;
    public static final int F = 11;
    public static final int G = 12;
    public static final int H = 13;
    public static final int I = 15;
    public static final int J = 16;
    public static final int K = 18;
    public static final int L = 19;
    public static final int M = 20;
    public static final int N = 21;
    public static final int O = 22;
    public static final int P = 23;
    public static final int Q = 24;
    public static final int R = 25;
    public static final int S = 26;
    public static final int T = 27;
    public static final int U = 28;
    private static final String u = "p";
    public static final int v = 1;
    public static final int w = 2;
    public static final int x = 3;
    public static final int y = 4;
    public static final int z = 5;
    private final List<com.smartdigimkt.a7.b> t;

    @Override // com.smartdigimkt.b8.a
    public void a(String str, AdError adError) {
        List<com.smartdigimkt.a7.b> list = this.t;
        com.smartdigimkt.i7.d.a("tk", adError.getCode(), adError.getMessage(), this.e.m(), (String) null, String.valueOf(list != null ? list.size() : 1), String.valueOf(0));
    }

    @Override // com.smartdigimkt.b8.a
    public boolean g() {
        return true;
    }

    public p(Context context, int i, List<com.smartdigimkt.a7.b> list) {
        super(new com.smartdigimkt.c8.o(i, list));
        this.t = list;
    }

    @Override // com.smartdigimkt.b8.a
    public void a(AdError adError) {
        JSONObject jSONObject = new JSONObject();
        Map<String, String> mapG = this.e.g();
        if (mapG != null) {
            try {
                for (String str : mapG.keySet()) {
                    jSONObject.put(str, mapG.get(str));
                }
            } catch (Exception unused) {
            }
        }
        try {
            String string = jSONObject.toString();
            ((com.smartdigimkt.c8.o) this.e).a(true);
            String strK = this.e.k();
            ((com.smartdigimkt.c8.o) this.e).a(false);
            String strM = this.e.m();
            com.smartdigimkt.i7.h.a().a(this.e.l(), strM, string, strK, com.smartdigimkt.a7.d.a(1000));
        } catch (Throwable unused2) {
        }
    }
}
