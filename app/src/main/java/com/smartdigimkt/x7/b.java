package com.smartdigimkt.x7;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class b {
    private int a;
    private a b;

    public static class a {
        private final int[] a;
        private final long b;
        private final C0908b[] c;

        public C0908b[] a() {
            return this.c;
        }

        public int[] b() {
            return this.a;
        }

        public long c() {
            return this.b;
        }

        public a(int[] iArr, long j, C0908b[] c0908bArr) {
            this.a = iArr;
            this.b = j;
            this.c = c0908bArr;
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.x7.b$b, reason: collision with other inner class name */
    public static class C0908b {
        private final String a;
        private final int b;
        private final long c;

        public String a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }

        public long c() {
            return this.c;
        }

        public C0908b(String str, int i, long j) {
            this.a = str;
            this.b = i;
            this.c = j;
        }
    }

    public static b a(JSONObject jSONObject) {
        int[] iArr = null;
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        bVar.a(jSONObject.optInt("net_type", 1));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("net_d");
        if (jSONObjectOptJSONObject != null) {
            long jOptLong = jSONObjectOptJSONObject.optLong("s_timeout", 500L);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("s_i");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("srv");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    iArr[i] = jSONArrayOptJSONArray.optInt(i);
                }
            }
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString = jSONObjectOptJSONObject2.optString("ip");
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList.add(new C0908b(strOptString, jSONObjectOptJSONObject2.optInt("port", 57), jSONObjectOptJSONObject2.optLong("timeout", 500L)));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                bVar.a(new a(iArr, jOptLong, (C0908b[]) arrayList.toArray(new C0908b[0])));
            }
        }
        return bVar;
    }

    private b() {
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        a aVar = this.b;
        boolean z = (aVar == null || aVar.a() == null || this.b.a().length <= 0 || this.b.b() == null || this.b.b().length <= 0 || com.smartdigimkt.m6.b.p().y()) ? false : true;
        if (!z) {
            return z;
        }
        int[] iArrB = this.b.b();
        try {
            int iA = f.a(str);
            for (int i : iArrB) {
                if (iA == i) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public int a() {
        return this.a;
    }

    public void a(int i) {
        this.a = i;
    }

    public void a(a aVar) {
        this.b = aVar;
    }
}
