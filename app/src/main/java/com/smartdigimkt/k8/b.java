package com.smartdigimkt.k8;

import android.text.TextUtils;
import android.util.Pair;
import com.smartdigimkt.sdk.api.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class b {
    private static final String b = "b";
    private static volatile b c;
    private final Object a = new Object();

    public interface a {
        void a();

        void a(com.smartdigimkt.v7.a aVar);

        void a(List<com.smartdigimkt.y6.b> list);

        void b();
    }

    /* JADX INFO: renamed from: com.smartdigimkt.k8.b$b, reason: collision with other inner class name */
    public static class C0791b implements com.smartdigimkt.w7.c {
        private final String a;
        private final a b;
        private Map<String, com.smartdigimkt.b8.e> c;

        public C0791b(String str, a aVar) {
            this.a = str;
            this.b = aVar;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            try {
                Pair<com.smartdigimkt.v7.a, List<com.smartdigimkt.y6.b>> pairA = a(obj);
                com.smartdigimkt.v7.a aVar = (com.smartdigimkt.v7.a) pairA.first;
                if (aVar != null) {
                    this.b.a(aVar);
                } else {
                    this.b.a((List<com.smartdigimkt.y6.b>) pairA.second);
                }
            } catch (Throwable th) {
                this.b.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "onLoadFinish in error." + th));
            }
            Map<String, com.smartdigimkt.b8.e> map = this.c;
            if (map != null) {
                map.remove(this.a);
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
            this.b.b();
        }

        public C0791b(String str, a aVar, Map<String, com.smartdigimkt.b8.e> map) {
            this.a = str;
            this.b = aVar;
            this.c = map;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            if (adError != null) {
                this.b.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, adError.getErrorInfo()));
            } else {
                this.b.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, str));
            }
            Map<String, com.smartdigimkt.b8.e> map = this.c;
            if (map != null) {
                map.remove(this.a);
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            this.b.a();
            Map<String, com.smartdigimkt.b8.e> map = this.c;
            if (map != null) {
                map.remove(this.a);
            }
        }

        private Pair<com.smartdigimkt.v7.a, List<com.smartdigimkt.y6.b>> a(Object obj) {
            String string;
            ArrayList arrayList = new ArrayList();
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                int iOptInt = jSONObject.optInt("code", 0);
                String strOptString = jSONObject.optString("msg", "");
                if (iOptInt == 0 && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        com.smartdigimkt.y6.b bVarA = com.smartdigimkt.y6.b.a(jSONArrayOptJSONArray.optJSONObject(i));
                        if (bVarA != null) {
                            if (!TextUtils.isEmpty(bVarA.f)) {
                                if (!TextUtils.isEmpty(bVarA.r)) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    try {
                                        jSONObject2.put("unit_id", bVarA.r);
                                        jSONObject2.put("error_msg", bVarA.f);
                                        jSONArray.put(jSONObject2);
                                    } catch (Throwable unused) {
                                    }
                                }
                            } else {
                                arrayList.add(bVarA);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        return new Pair<>(null, arrayList);
                    }
                    if (jSONArray.length() > 0) {
                        string = jSONArray.toString();
                    } else {
                        string = "parse bidding result failed.";
                    }
                    return new Pair<>(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, string), arrayList);
                }
                Pair<com.smartdigimkt.v7.a, List<com.smartdigimkt.y6.b>> pair = new Pair<>(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, iOptInt + " " + strOptString), arrayList);
                String unused2 = b.b;
                return pair;
            }
            return new Pair<>(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "The result is not a JSONObject."), arrayList);
        }
    }

    public static b b() {
        if (c == null) {
            synchronized (b.class) {
                try {
                    if (c == null) {
                        c = new b();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void a(com.smartdigimkt.c8.e eVar, a aVar) {
        if (eVar == null) {
            if (aVar != null) {
                aVar.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "The loaderEntity or bidReqListener is null."));
            }
        } else {
            if (aVar == null) {
                return;
            }
            com.smartdigimkt.l8.e eVarO = eVar.o();
            if (eVarO == null) {
                aVar.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "The placeStrategy is null."));
                return;
            }
            try {
                new com.smartdigimkt.b8.e(eVar).a(0, (com.smartdigimkt.w7.c) new C0791b(eVarO.I(), aVar));
            } catch (Throwable th) {
                aVar.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "start bid request with an exception." + th));
            }
        }
    }

    private b() {
    }
}
