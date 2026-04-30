package com.mbridge.msdk.foundation.cache;

import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.j0;
import com.mbridge.msdk.foundation.tools.p0;
import com.smartdigimkt.y4.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a {
    private static String e = "BaseCandidateCache";
    public static int f = 4;
    protected com.mbridge.msdk.foundation.db.c a;
    private JSONArray b;
    private JSONObject c;
    private String d;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.cache.a$a, reason: collision with other inner class name */
    public class C0522a implements Comparator<b> {
        public C0522a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return Double.compare(bVar.b, bVar2.b);
        }
    }

    public static class b {
        private com.mbridge.msdk.foundation.cache.b a;
        private double b;

        public com.mbridge.msdk.foundation.cache.b a() {
            return this.a;
        }

        public b(double d, com.mbridge.msdk.foundation.cache.b bVar) {
            this.b = d;
            this.a = bVar;
        }
    }

    public void a(int i) {
        com.mbridge.msdk.foundation.db.c cVar = this.a;
        if (cVar != null) {
            cVar.a(this.d, i);
            a(f, 1, null, true, "", "", i, this.d);
        }
    }

    public double b(String str) {
        c cVarA = a(str);
        if (cVarA != null && cVarA.g() != c.k && cVarA.g() != c.i) {
            try {
                String[] strArrSplit = j0.a(str.split("_")[3]).split("\\|");
                if (strArrSplit.length > 0) {
                    return Double.parseDouble(strArrSplit[0]);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return -1.0d;
    }

    public JSONObject c(String str) {
        JSONArray jSONArray = this.b;
        if (jSONArray == null) {
            return null;
        }
        if (jSONArray.length() <= 1) {
            return this.b.optJSONObject(0);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i = 0; i < this.b.length(); i++) {
            try {
                JSONObject jSONObjectOptJSONObject = this.b.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.getString(g.p))) {
                    this.c = jSONObjectOptJSONObject;
                    return jSONObjectOptJSONObject;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public void e(String str) {
        this.d = str;
    }

    public String d(String str) {
        c cVarA = a(str);
        if (cVarA != null && cVarA.g() != c.k && cVarA.g() != c.i) {
            String[] strArrSplit = j0.a(str.split("_")[3]).split("\\|");
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    public c a(String str) {
        c cVar = new c();
        if (!TextUtils.isEmpty(str) && str.split("_").length > 3 && !TextUtils.isEmpty(str.split("_")[3])) {
            JSONArray jSONArray = this.b;
            if (jSONArray != null && jSONArray.length() != 0) {
                String strA = j0.a(str.split("_")[3]);
                if (TextUtils.isEmpty(strA)) {
                    cVar.d("bid token exception:decode error");
                    cVar.a(c.i);
                    return cVar;
                }
                String[] strArrSplit = strA.split("\\|");
                if (strArrSplit.length == 0) {
                    cVar.d("bid token can not get bid price");
                    cVar.a(c.i);
                    return cVar;
                }
                if (strArrSplit.length > 0) {
                    try {
                        Double.parseDouble(strArrSplit[0]);
                    } catch (Exception unused) {
                        cVar.d("bid token can not cast bid price");
                        cVar.a(c.i);
                        return cVar;
                    }
                }
                if (TextUtils.isEmpty(this.d)) {
                    cVar.d("unitId is empty");
                    cVar.a(c.k);
                }
                return cVar;
            }
            cVar.d("config is empty");
            cVar.a(c.i);
            return cVar;
        }
        cVar.d("bid token exception");
        cVar.a(c.i);
        return cVar;
    }

    private List<Map<Integer, String>> b(List<Map<Integer, String>> list, int i, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Map<Integer, String> map = list.get(i2);
            if (map != null && map.size() > 0) {
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    map.put(entry.getKey(), a(entry.getValue(), i, str, str2));
                }
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public void a(JSONArray jSONArray) {
        this.b = jSONArray;
    }

    public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str, int i, String str2, int i2, double d) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        CampaignEx campaignEx = list.get(i3);
                        campaignEx.setReadyState(0);
                        if (cVar != null) {
                            campaignEx.setNLRid(cVar.o());
                        }
                        campaignEx.setNRid(str);
                        campaignEx.setReasond(str2);
                        campaignEx.setTyped(i);
                        String strB = j0.b(d + "");
                        campaignEx.setNoticeUrl(a(campaignEx.getNoticeUrl(), i2, str, strB));
                        campaignEx.setClickURL(a(campaignEx.getClickURL(), i2, str, strB));
                        campaignEx.setImpressionURL(a(campaignEx.getImpressionURL(), i2, str, strB));
                        campaignEx.setOnlyImpressionURL(a(campaignEx.getOnlyImpressionURL(), i2, str, strB));
                        campaignEx.setAdvImp(a(campaignEx.getAdvImpList(), i2, str, strB));
                        j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                        if (nativeVideoTracking != null) {
                            nativeVideoTracking.d(a(nativeVideoTracking.d(), i2, str, strB));
                            nativeVideoTracking.c(a(nativeVideoTracking.c(), i2, str, strB));
                            nativeVideoTracking.k(a(nativeVideoTracking.k(), i2, str, strB));
                            nativeVideoTracking.s(a(nativeVideoTracking.t(), i2, str, strB));
                            nativeVideoTracking.a(a(nativeVideoTracking.a(), i2, str, strB));
                            nativeVideoTracking.b(a(nativeVideoTracking.b(), i2, str, strB));
                            nativeVideoTracking.e(a(nativeVideoTracking.e(), i2, str, strB));
                            nativeVideoTracking.t(a(nativeVideoTracking.u(), i2, str, strB));
                            nativeVideoTracking.u(a(nativeVideoTracking.u(), i2, str, strB));
                            nativeVideoTracking.v(a(nativeVideoTracking.w(), i2, str, strB));
                            nativeVideoTracking.f(a(nativeVideoTracking.f(), i2, str, strB));
                            nativeVideoTracking.g(a(nativeVideoTracking.g(), i2, str, strB));
                            nativeVideoTracking.h(a(nativeVideoTracking.h(), i2, str, strB));
                            nativeVideoTracking.i(a(nativeVideoTracking.i(), i2, str, strB));
                            nativeVideoTracking.j(a(nativeVideoTracking.j(), i2, str, strB));
                            nativeVideoTracking.l(a(nativeVideoTracking.l(), i2, str, strB));
                            nativeVideoTracking.q(a(nativeVideoTracking.r(), i2, str, strB));
                            nativeVideoTracking.m(a(nativeVideoTracking.m(), i2, str, strB));
                            nativeVideoTracking.r(a(nativeVideoTracking.s(), i2, str, strB));
                            nativeVideoTracking.n(a(nativeVideoTracking.n(), i2, str, strB));
                            nativeVideoTracking.a(b(nativeVideoTracking.o(), i2, str, strB));
                            nativeVideoTracking.p(a(nativeVideoTracking.q(), i2, str, strB));
                            nativeVideoTracking.o(a(nativeVideoTracking.p(), i2, str, strB));
                            campaignEx.setNativeVideoTracking(nativeVideoTracking);
                            campaignEx.setNativeVideoTrackingString(CampaignEx.object2TrackingStr(nativeVideoTracking));
                        }
                        campaignEx.setPv_urls(a(campaignEx.getPv_urls(), i2, str, strB));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public c a() {
        JSONArray jSONArray;
        c cVar = new c();
        try {
            jSONArray = this.b;
        } catch (Exception unused) {
            cVar.d("checkConfigAndDB exception");
            cVar.a(c.k);
        }
        if (jSONArray != null && jSONArray.length() != 0) {
            if (this.a == null) {
                cVar.d("db error");
                cVar.a(c.k);
                return cVar;
            }
            return cVar;
        }
        cVar.d("setting config is null");
        cVar.a(c.i);
        return cVar;
    }

    public List<com.mbridge.msdk.foundation.cache.b> a(int i, long j) {
        if (i >= 0) {
            a(i);
        }
        com.mbridge.msdk.foundation.db.c cVar = this.a;
        if (cVar != null) {
            return cVar.a(this.d, j);
        }
        return null;
    }

    public void a(List<b> list, int i) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Collections.sort(list, new C0522a());
                    int size = list.size() - i;
                    if (size > 0) {
                        List<b> listSubList = list.subList(0, size);
                        if (this.a == null || listSubList.size() <= 0) {
                            return;
                        }
                        for (int i2 = 0; i2 < listSubList.size(); i2++) {
                            com.mbridge.msdk.foundation.cache.b bVar = listSubList.get(i2).a;
                            this.a.a(this.d, bVar.e(), bVar.d());
                            a(f, 1, null, true, bVar.e(), bVar.d(), -1, this.d);
                        }
                    }
                }
            } catch (Exception e2) {
                p0.a(e, e2);
            }
        }
    }

    private String a(String str, int i, String str2, String str3) {
        if (TextUtils.isEmpty(str) || str.contains("ca_sce") || str.contains("real_rid") || str.contains("real_bp")) {
            return str;
        }
        if (b1.c(str) > 0) {
            return str + "&ca_sce=" + i + "&real_rid=" + str2 + "&real_bp=" + str3;
        }
        return str + "?ca_sce=" + i + "&real_rid=" + str2 + "&real_bp=" + str3;
    }

    private String a(Map<Integer, String> map, int i, String str, String str2) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String value = entry.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sec", entry.getKey());
                jSONObject.put("url", a(value, i, str, str2));
                jSONArray.put(jSONObject);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray.toString();
    }

    private String[] a(String[] strArr, int i, String str, String str2) {
        if (strArr == null || strArr.length == 0) {
            return strArr;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            strArr2[i2] = a(strArr[i2], i, str, str2);
        }
        return strArr2;
    }

    private List<String> a(List<String> list, int i, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(a(list.get(i2), i, str, str2));
        }
        return arrayList;
    }

    public long a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return 0L;
        }
        String ecppv = list.get(0).getEcppv();
        if (TextUtils.isEmpty(ecppv)) {
            return 0L;
        }
        String strA = j0.a(ecppv);
        if (TextUtils.isEmpty(strA)) {
            return 0L;
        }
        try {
            if (Double.parseDouble(strA) <= 0.0d) {
                return 0L;
            }
            JSONObject jSONObjectC = c(d(str));
            int iOptInt = jSONObjectC != null ? jSONObjectC.optInt("max_cache_num", 20) : 20;
            com.mbridge.msdk.foundation.db.c cVar = this.a;
            if (cVar == null || iOptInt <= 0) {
                return -1L;
            }
            return cVar.a(list, this.d);
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1L;
        }
    }

    public void a(String str, String str2, int i, String str3) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str3)) {
                if (i == 1) {
                    this.a.a(str2, str, this.d, i);
                    a(f, 3, null, true, str2, str, -1, this.d);
                } else if (i == 2) {
                    this.a.a(this.d, str2, str);
                    a(f, 1, null, true, str2, str, -1, this.d);
                } else {
                    if (i != 3) {
                        return;
                    }
                    this.a.b(str2, str, this.d);
                    a(f, 4, null, true, str2, str, -1, this.d);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(int i, int i2, List<CampaignEx> list, boolean z, String str, String str2, int i3, String str3) {
        String str4;
        String currentLocalRid;
        com.mbridge.msdk.foundation.db.c cVar;
        JSONArray jSONArray;
        e eVar = new e();
        try {
            eVar.a("type", i2 + "");
            eVar.a("result", z ? "1" : "2");
            eVar.a("max_usage_limit", i3 + "");
            eVar.a("unit_id", str3 + "");
            eVar.a("scene", UserDataStore.DATE_OF_BIRTH);
            JSONObject jSONObject = this.c;
            if (jSONObject != null) {
                eVar.a(com.smartdigimkt.q0.b.i0, jSONObject.toString());
            }
            if (i2 == 1 && TextUtils.isEmpty(str2) && (cVar = this.a) != null) {
                try {
                    List<com.mbridge.msdk.foundation.cache.b> listA = cVar.a(str3, -1, -1L);
                    JSONArray jSONArray2 = new JSONArray();
                    if (listA != null && listA.size() > 0) {
                        int i4 = 0;
                        while (i4 < listA.size()) {
                            com.mbridge.msdk.foundation.cache.b bVar = listA.get(i4);
                            if (bVar != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("rid", bVar.e());
                                jSONObject2.put("ts", bVar.h());
                                jSONObject2.put(com.smartdigimkt.q0.b.h, bVar.d());
                                jSONObject2.put("ecppv", j0.b(bVar.b() + ""));
                                jSONObject2.put("state", bVar.g());
                                jSONObject2.put("showCount", bVar.f());
                                jSONObject2.put("interval_ts", bVar.c());
                                jSONArray = jSONArray2;
                                jSONArray.put(jSONObject2);
                            } else {
                                jSONArray = jSONArray2;
                            }
                            i4++;
                            jSONArray2 = jSONArray;
                        }
                    }
                    eVar.a(com.smartdigimkt.q0.b.O, jSONArray2.toString());
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = null;
            if (list == null || list.size() <= 0) {
                str4 = str;
                currentLocalRid = str2;
            } else {
                try {
                    JSONArray jSONArray3 = new JSONArray();
                    CampaignEx campaignEx = list.get(0);
                    if (campaignEx != null) {
                        currentLocalRid = campaignEx.getCurrentLocalRid();
                        try {
                            cVar2 = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(currentLocalRid);
                        } catch (JSONException e3) {
                            e = e3;
                            e.printStackTrace();
                        }
                    } else {
                        currentLocalRid = str2;
                    }
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        CampaignEx campaignEx2 = list.get(i5);
                        if (campaignEx2 != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("rid", campaignEx2.getRequestId());
                            jSONObject3.put("rid_n", campaignEx2.getRequestIdNotice());
                            jSONArray3.put(jSONObject3);
                        }
                    }
                    eVar.a("c_info", jSONArray3.toString());
                } catch (JSONException e4) {
                    e = e4;
                    currentLocalRid = str2;
                }
                str4 = str;
            }
            eVar.a("rid", str4);
            eVar.a(com.smartdigimkt.q0.b.h, currentLocalRid);
            if (cVar2 == null) {
                cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            cVar2.n(str3);
            cVar2.a(com.smartdigimkt.q0.c.U, eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(com.smartdigimkt.q0.c.U, cVar2);
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }
}
