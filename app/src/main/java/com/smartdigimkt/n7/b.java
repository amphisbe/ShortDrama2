package com.smartdigimkt.n7;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.k3.c;
import com.smartdigimkt.r6.h;
import com.smartdigimkt.sdk.api.ISDMAdManager;
import com.smartdigimkt.w6.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class b implements ISDMAdManager {
    private static volatile b b;
    private final String a = "SDMAdManager";

    public class a implements c.e {
        final /* synthetic */ ISDMAdManager.BidTokenCallBack a;
        final /* synthetic */ Map b;
        final /* synthetic */ com.smartdigimkt.v6.a c;

        public a(ISDMAdManager.BidTokenCallBack bidTokenCallBack, Map map, com.smartdigimkt.v6.a aVar) {
            this.a = bidTokenCallBack;
            this.b = map;
            this.c = aVar;
        }

        @Override // com.smartdigimkt.k3.c.e
        public void fail(String str) {
            ISDMAdManager.BidTokenCallBack bidTokenCallBack = this.a;
            if (bidTokenCallBack != null) {
                bidTokenCallBack.onComplete(null);
            }
        }

        @Override // com.smartdigimkt.k3.c.e
        public void success() {
            if (this.a != null) {
                JSONObject jSONObjectA = b.this.a((Map<String, Object>) this.b, this.c);
                if (jSONObjectA != null && com.smartdigimkt.n8.c.R()) {
                    try {
                        jSONObjectA.put("bit_token_al_it", h.e().h());
                        jSONObjectA.put("bit_token_mk_it", h.e().f());
                    } catch (Throwable unused) {
                    }
                }
                this.a.onComplete(jSONObjectA);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049 A[Catch: all -> 0x001e, TryCatch #1 {all -> 0x001e, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0013, B:13:0x0023, B:15:0x0029, B:19:0x003e, B:20:0x0049, B:22:0x0052), top: B:37:0x0003 }] */
    @Override // com.smartdigimkt.sdk.api.ISDMAdManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getBidTokenJSONObject(java.util.Map<java.lang.String, java.lang.Object> r4, com.smartdigimkt.sdk.api.ISDMAdManager.BidTokenCallBack r5) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L49
            boolean r1 = r4.isEmpty()     // Catch: java.lang.Throwable -> L1e
            if (r1 != 0) goto L49
            java.lang.String r1 = "sdm_load_data"
            java.lang.Object r1 = r4.get(r1)     // Catch: java.lang.Throwable -> L1e
            boolean r2 = r1 instanceof android.os.Bundle     // Catch: java.lang.Throwable -> L1e
            if (r2 == 0) goto L20
            android.os.Bundle r1 = (android.os.Bundle) r1     // Catch: java.lang.Throwable -> L1e
            java.lang.Class<com.smartdigimkt.sdk.core.bridge.entity.LoadInfoEntity> r2 = com.smartdigimkt.sdk.core.bridge.entity.LoadInfoEntity.class
            com.smartdigimkt.sdk.core.bridge.entity.BaseInfoEntity r1 = com.smartdigimkt.n6.b.a(r1, r2)     // Catch: java.lang.Throwable -> L1e
            com.smartdigimkt.sdk.core.bridge.entity.LoadInfoEntity r1 = (com.smartdigimkt.sdk.core.bridge.entity.LoadInfoEntity) r1     // Catch: java.lang.Throwable -> L1e
            goto L21
        L1e:
            r4 = move-exception
            goto L56
        L20:
            r1 = r0
        L21:
            if (r1 == 0) goto L3c
            com.smartdigimkt.sdk.core.bridge.entity.RequestInfoEntity r2 = r1.getRequestInfoEntity()     // Catch: java.lang.Throwable -> L1e
            if (r2 == 0) goto L3c
            com.smartdigimkt.sdk.core.bridge.entity.RequestInfoEntity r1 = r1.getRequestInfoEntity()     // Catch: java.lang.Throwable -> L1e
            com.smartdigimkt.v6.a r1 = r1.convertToBaseAdRequestInfo()     // Catch: java.lang.Throwable -> L1e
            r3.a(r4, r1, r5)     // Catch: java.lang.Throwable -> L1e
            com.smartdigimkt.k8.a r4 = com.smartdigimkt.k8.a.e()
            r4.i()
            return
        L3c:
            if (r5 == 0) goto L6b
            com.smartdigimkt.m6.b r4 = com.smartdigimkt.m6.b.p()     // Catch: java.lang.Throwable -> L1e
            r4.D()     // Catch: java.lang.Throwable -> L1e
            r5.onComplete(r0)     // Catch: java.lang.Throwable -> L1e
            goto L6b
        L49:
            com.smartdigimkt.m6.b r4 = com.smartdigimkt.m6.b.p()     // Catch: java.lang.Throwable -> L1e
            r4.D()     // Catch: java.lang.Throwable -> L1e
            if (r5 == 0) goto L6b
            r5.onComplete(r0)     // Catch: java.lang.Throwable -> L1e
            goto L6b
        L56:
            com.smartdigimkt.m6.b r1 = com.smartdigimkt.m6.b.p()     // Catch: java.lang.Throwable -> L64
            boolean r1 = r1.D()     // Catch: java.lang.Throwable -> L64
            if (r1 == 0) goto L66
            r4.getMessage()     // Catch: java.lang.Throwable -> L64
            goto L66
        L64:
            r4 = move-exception
            goto L73
        L66:
            if (r5 == 0) goto L6b
            r5.onComplete(r0)     // Catch: java.lang.Throwable -> L64
        L6b:
            com.smartdigimkt.k8.a r4 = com.smartdigimkt.k8.a.e()
            r4.i()
            return
        L73:
            com.smartdigimkt.k8.a r5 = com.smartdigimkt.k8.a.e()
            r5.i()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.n7.b.getBidTokenJSONObject(java.util.Map, com.smartdigimkt.sdk.api.ISDMAdManager$BidTokenCallBack):void");
    }

    @Override // com.smartdigimkt.sdk.api.ISDMAdManager
    public JSONObject getDirectlyBidTokenJSONObject(Context context, Map<String, Object> map, Map<String, String> map2) {
        if (map2 != null) {
            try {
                if (!map2.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        arrayList.add(entry.getKey());
                        com.smartdigimkt.q6.c.a(context).a(entry.getKey(), entry.getValue());
                    }
                    JSONObject jSONObject = new JSONObject();
                    List<j> listA = com.smartdigimkt.q6.c.a(context).a(arrayList);
                    if (listA.size() > 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        for (j jVar : listA) {
                            if (jVar.a() > 0) {
                                jSONObject2.put(jVar.e(), jVar.a());
                            }
                            if (jVar.c() > 0) {
                                jSONObject3.put(jVar.e(), jVar.c());
                            }
                        }
                        if (jSONObject2.length() > 0) {
                            jSONObject.put("o_cl", jSONObject2);
                        }
                        if (jSONObject3.length() > 0) {
                            jSONObject.put("o_im", jSONObject3);
                        }
                    }
                    return jSONObject;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private b() {
    }

    public void a(Map<String, Object> map, com.smartdigimkt.v6.a aVar, ISDMAdManager.BidTokenCallBack bidTokenCallBack) {
        c.d().a(new a(bidTokenCallBack, map, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(19:57|7|(2:9|(1:11))|14|(2:16|(1:18))|19|(1:21)|22|(1:24)|25|(2:27|(2:29|(1:31)(1:32))(4:33|(1:35)|36|(1:38)))(10:39|(1:41)|(1:43)|58|45|(1:47)|48|(1:50)|51|60)|44|58|45|(0)|48|(0)|51|60) */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012c A[Catch: all -> 0x014e, TryCatch #1 {all -> 0x014e, blocks: (B:45:0x0104, B:47:0x012c, B:48:0x0131, B:50:0x0149), top: B:58:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0149 A[Catch: all -> 0x014e, TRY_LEAVE, TryCatch #1 {all -> 0x014e, blocks: (B:45:0x0104, B:47:0x012c, B:48:0x0131, B:50:0x0149), top: B:58:0x0104 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject a(java.util.Map<java.lang.String, java.lang.Object> r8, com.smartdigimkt.v6.a r9) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.n7.b.a(java.util.Map, com.smartdigimkt.v6.a):org.json.JSONObject");
    }

    private JSONObject a(List<com.smartdigimkt.p6.j> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap map = new HashMap();
            for (com.smartdigimkt.p6.j jVar : list) {
                List arrayList = (List) map.get(jVar.a());
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(jVar.a(), arrayList);
                }
                arrayList.add(jVar.b());
            }
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), new JSONArray((Collection) entry.getValue()));
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private void a(JSONObject jSONObject, Map<String, Object> map, int i) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        String string = map.get("size").toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        String[] strArrSplit = string.split("x");
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        jSONObject.put("ad_width", i2);
                        jSONObject.put("ad_height", i3);
                        return;
                    }
                    if (i != 3 && i != 4) {
                        return;
                    }
                }
                jSONObject.put("ad_width", com.smartdigimkt.n8.c.j(com.smartdigimkt.m6.b.p().k()));
                jSONObject.put("ad_height", com.smartdigimkt.n8.c.i(com.smartdigimkt.m6.b.p().k()));
                return;
            }
            jSONObject.put("ad_width", com.smartdigimkt.n8.c.j(com.smartdigimkt.m6.b.p().k()));
            jSONObject.put("ad_height", com.smartdigimkt.n8.c.i(com.smartdigimkt.m6.b.p().k()));
        } catch (Throwable unused) {
        }
    }

    public void a(JSONObject jSONObject, int i) {
        if (jSONObject != null) {
            try {
                JSONArray jSONArray = new JSONArray("[1,2,3]");
                if ((i == 1 || i == 3 || i == 4) && c.d().i()) {
                    jSONArray.put(4);
                }
                jSONObject.put("adp_accept_type", jSONArray);
                jSONObject.put("vst_m_v", new JSONArray("[1,2,3,4,5,6]"));
            } catch (Throwable unused) {
            }
        }
    }

    public void a(JSONObject jSONObject, JSONArray jSONArray) {
        if (jSONObject == null || jSONArray == null) {
            return;
        }
        try {
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                jSONArray2.put(jSONArray.getInt(i));
            }
            jSONObject.put("nv_unit_type", jSONArray2);
        } catch (Throwable unused) {
        }
    }
}
