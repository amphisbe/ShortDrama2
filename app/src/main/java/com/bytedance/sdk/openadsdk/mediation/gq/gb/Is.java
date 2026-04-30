package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.pn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Is {
    private static volatile Is gb;
    private final Map<String, ArrayList<pn>> ax = new ConcurrentHashMap();
    private final com.bytedance.sdk.openadsdk.mediation.jK.gq.gb pFY = com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().gq();

    public static Is gb() {
        if (gb == null) {
            synchronized (Is.class) {
                try {
                    if (gb == null) {
                        gb = new Is();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public static JSONArray pFY() {
        try {
            JSONArray jSONArray = new JSONArray();
            Map<String, ?> mapPFY = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.kf().pFY();
            if (mapPFY != null) {
                for (Map.Entry<String, ?> entry : mapPFY.entrySet()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ad_unit_id", entry.getKey());
                    jSONObject.put("avg_ecpm", entry.getValue());
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray;
        } catch (Throwable unused) {
            return null;
        }
    }

    private Is() {
    }

    public double gb(String str, int i, int i2) {
        int size;
        double d;
        if (TextUtils.isEmpty(str)) {
            return -1.0d;
        }
        ArrayList<pn> arrayListGb = gb(str, i);
        if (arrayListGb.size() < i2) {
            return -1.0d;
        }
        synchronized (arrayListGb) {
            size = arrayListGb.size();
            Iterator<pn> it = arrayListGb.iterator();
            d = 0.0d;
            while (it.hasNext()) {
                try {
                    d += Double.parseDouble(it.next().pFY());
                } catch (Throwable unused) {
                    size--;
                }
            }
        }
        if (size > 0) {
            return d / ((double) size);
        }
        return -1.0d;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, String str, int i) {
        pn pnVar = new pn(str, String.valueOf(axVar.ixo()), axVar.BPf(), axVar.lw(), System.currentTimeMillis());
        ArrayList<pn> arrayListGb = gb(str, i);
        synchronized (arrayListGb) {
            arrayListGb.add(pnVar);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - (((long) i) * 86400000);
                Iterator<pn> it = arrayListGb.iterator();
                while (it.hasNext()) {
                    pn next = it.next();
                    if (next.jK() < jCurrentTimeMillis2 || next.jK() > jCurrentTimeMillis) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
            }
        }
        this.pFY.gb(pnVar);
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, String str, int i) {
        pn pnVar = new pn(str, String.valueOf(axVar.Ofk()), axVar.jK().gb(), axVar.jK().pFY(), System.currentTimeMillis());
        ArrayList<pn> arrayListGb = gb(str, i);
        synchronized (arrayListGb) {
            arrayListGb.add(pnVar);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - (((long) i) * 86400000);
                Iterator<pn> it = arrayListGb.iterator();
                while (it.hasNext()) {
                    pn next = it.next();
                    if (next.jK() < jCurrentTimeMillis2 || next.jK() > jCurrentTimeMillis) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
            }
        }
        this.pFY.gb(pnVar);
    }

    private ArrayList<pn> gb(String str, int i) {
        ArrayList<pn> arrayList = this.ax.get(str);
        if (arrayList != null) {
            return arrayList;
        }
        synchronized (this.ax) {
            if (arrayList == null) {
                try {
                    List<pn> listGb = this.pFY.gb(str, i);
                    if (listGb != null) {
                        arrayList = new ArrayList<>(listGb);
                    } else {
                        arrayList = new ArrayList<>();
                    }
                    this.ax.put(str, arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }
}
