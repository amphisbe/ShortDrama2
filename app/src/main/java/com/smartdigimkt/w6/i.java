package com.smartdigimkt.w6;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class i {
    private final List<a> a = new ArrayList();

    public static class a {
        private final String a;
        private final long b;
        private Map<String, Long> c;

        public String a() {
            return this.a;
        }

        public void a(Map<String, Long> map) {
            this.c = map;
        }

        public long b() {
            return this.b;
        }

        public Map<String, Long> c() {
            return this.c;
        }

        public String toString() {
            return "{errorCode='" + this.a + "', errorCodeInterval=" + this.b + ", msgMap=" + this.c + AbstractJsonLexerKt.END_OBJ;
        }

        public a(String str, long j) {
            this.a = str;
            this.b = j;
        }
    }

    public List<a> a() {
        return this.a;
    }

    public i(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(next)) != null) {
                            a aVar = new a(next, jSONObjectOptJSONObject.optLong("c_t", 0L));
                            try {
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("msg");
                                if (jSONObjectOptJSONObject2 != null) {
                                    HashMap map = new HashMap();
                                    Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                    while (itKeys2.hasNext()) {
                                        try {
                                            String next2 = itKeys2.next();
                                            if (!TextUtils.isEmpty(next2)) {
                                                long jOptLong = jSONObjectOptJSONObject2.optLong(next2, 0L);
                                                if (jOptLong > 0) {
                                                    map.put(next2, Long.valueOf(jOptLong));
                                                }
                                            }
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    if (!map.isEmpty()) {
                                        aVar.a(map);
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            this.a.add(aVar);
                        }
                    } catch (Throwable unused2) {
                    }
                }
            } catch (Throwable unused3) {
            }
        }
    }
}
