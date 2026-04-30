package com.thinkup.core.common.n0;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.smartdigimkt.o0.b;
import com.smartdigimkt.w7.a;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class n extends o {
    private long m;
    private long n;
    private final com.thinkup.core.common.on.o0m o;

    @Override // com.thinkup.core.common.n0.o
    public final void n0() {
    }

    @Override // com.thinkup.core.common.n0.o
    public final int nm() {
        return 187;
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean no() {
        return true;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> m0() {
        return Collections.EMPTY_MAP;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mn() {
        try {
            HashMap map = new HashMap();
            String strO = com.thinkup.core.common.ooo.mm.o(mo().toString());
            String strO2 = com.thinkup.core.common.ooo.mm.o(mm().toString());
            map.put("api_ver", o00());
            map.put("p", strO);
            map.put("p2", strO2);
            com.thinkup.core.common.on.o0m o0mVar = this.o;
            byte[] bArrO = o0mVar != null ? o0mVar.o() : null;
            if (bArrO != null && bArrO.length > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enc_d", new String(bArrO));
                map.put("p3", com.thinkup.core.common.ooo.mm.o(jSONObject.toString()));
            }
            ArrayList<String> arrayList = new ArrayList(map.size());
            arrayList.addAll(map.keySet());
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            for (String str : arrayList) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(str);
                sb.append(com.safedk.android.analytics.brandsafety.m.ae);
                sb.append(map.get(str));
            }
            map.put("sign", com.thinkup.core.common.ooo.nm.n(on() + sb.toString()));
            return new JSONObject(map).toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", b.d);
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
        String platformCode = adError.getPlatformCode();
        String platformMSG = adError.getPlatformMSG();
        com.thinkup.core.common.mo.o();
        com.thinkup.core.common.oo0.oo.o("dna", platformCode, platformMSG, com.thinkup.core.common.mo.nm(), "", "", "", (TUAdRequest) null);
    }

    @Override // com.thinkup.core.common.n0.o
    public final List<String> o0m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("anti");
        return arrayList;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() {
        com.thinkup.core.common.on.o0m o0mVar = this.o;
        return o0mVar != null ? o0mVar.n() : "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final String oo() {
        com.thinkup.core.common.on.o0m o0mVar = this.o;
        return o0mVar != null ? o0mVar.m() : "";
    }

    public n(com.thinkup.core.common.on.o0m o0mVar) {
        this.o = o0mVar;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.mo.nm();
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject mo() {
        String strM;
        Object obj;
        JSONObject jSONObjectMo = super.mo();
        try {
            com.thinkup.core.common.on.o0m o0mVar = this.o;
            if (o0mVar != null) {
                strM = o0mVar.m();
            } else {
                strM = "";
            }
            jSONObjectMo.put("app_id", strM);
            jSONObjectMo.put("nw_ver", com.thinkup.core.common.ooo.n0.on());
            String strOnm = com.thinkup.core.common.n.o0n.m().onm();
            if (!TextUtils.isEmpty(strOnm)) {
                jSONObjectMo.put(a.h0, strOnm);
            }
            String strOnn = com.thinkup.core.common.n.o0n.m().onn();
            if (!TextUtils.isEmpty(strOnn)) {
                jSONObjectMo.put(a.i0, strOnn);
            } else {
                com.thinkup.core.common.n.o0n.m().mn(com.thinkup.core.common.n.o0n.m().ono());
                jSONObjectMo.put(a.i0, com.thinkup.core.common.n.o0n.m().ono());
            }
            JSONObject jSONObjectO = oo.o();
            if (jSONObjectO != null) {
                jSONObjectMo.put("custom", jSONObjectO);
            }
            jSONObjectMo.put(a.m0, com.thinkup.core.common.ooo.n0.nm(com.thinkup.core.common.n.o0n.m().on()));
            if (com.thinkup.core.common.n.o0n.m().omn()) {
                jSONObjectMo.put("is_test", 1);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                com.thinkup.core.common.mo.n.o().o(jSONObject);
                if (jSONObject.length() > 0) {
                    jSONObjectMo.put("sdk_ext", jSONObject.toString());
                }
            } catch (Throwable unused) {
            }
            jSONObjectMo.putOpt("pil_s_fu", 1);
            jSONObjectMo.put("channel_from", com.thinkup.core.common.n.o0n.m().m00());
            Pair<Integer, List<String>> pairMo0 = com.thinkup.core.common.n.o0n.m().mo0();
            if (pairMo0 != null && (obj = pairMo0.first) != null) {
                jSONObjectMo.put("is_fdevice", ((Integer) obj).intValue());
            }
        } catch (Throwable unused2) {
        }
        return jSONObjectMo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        try {
            return mn().getBytes(com.smartdigimkt.b0.a.R1);
        } catch (Exception unused) {
            return mn().getBytes();
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context om() {
        return com.thinkup.core.common.n.o0n.m().on();
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        com.thinkup.core.common.oo0.oo.o("dna", (String) null, this.m, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.n, (TUAdRequest) null);
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, o0o o0oVar) {
        this.m = System.currentTimeMillis();
        this.n = SystemClock.elapsedRealtime();
        super.o(i, o0oVar);
    }
}
