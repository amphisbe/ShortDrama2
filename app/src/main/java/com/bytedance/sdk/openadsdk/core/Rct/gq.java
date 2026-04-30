package com.bytedance.sdk.openadsdk.core.Rct;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.ax;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.gb;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.pFY;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.smartdigimkt.w5.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq {
    private boolean BPf;
    private boolean CJb;
    private String ED;
    private long YM;
    private bwT ZMn;
    private String eo;
    private boolean fw;
    private boolean kf;
    private final AtomicBoolean Db = new AtomicBoolean(false);
    private final AtomicBoolean pn = new AtomicBoolean(false);
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> gb = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> pFY = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> ax = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> gq = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> jK = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> cHk = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> Czi = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> Ofk = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> id = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> LQ = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.pFY> Is = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.gb> Rct = new ArrayList();

    public void Czi(long j) {
        if (!gb(j, this.Ofk, null, new ax.pFY(this.kf ? "click" : "clickTracking", this.ZMn)) || this.kf) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_video_click", (JSONObject) null);
    }

    public void Ofk(long j) {
        if (!gb(j, this.id, null, this.kf ? null : new ax.pFY("mute", this.ZMn, j)) || this.kf) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_mute", (JSONObject) null);
    }

    public void ax(long j) {
        if (!gb(j, this.gq, null, this.kf ? null : new ax.pFY("resume", this.ZMn, j)) || this.kf) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_resume", (JSONObject) null);
    }

    public void cHk(long j) {
        if (!gb(j, this.Czi, null, this.kf ? null : new ax.pFY("skip", this.ZMn)) || this.kf) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_skip", (JSONObject) null);
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Rct.gb.gb gbVar) {
        if (!gb(-1L, this.gb, gbVar, this.kf ? null : new ax.pFY("error", this.ZMn, 0.0f)) || this.kf) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_error", (JSONObject) null);
    }

    public void gq(long j) {
        if (!gb(j, this.jK, null, new ax.pFY(this.kf ? g.a.k : "complete", this.ZMn, 1.0f)) || this.kf) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_complete", (JSONObject) null);
    }

    public void id(long j) {
        if (!gb(j, this.LQ, null, this.kf ? null : new ax.pFY("unmute", this.ZMn, j)) || this.kf) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_unmute", (JSONObject) null);
    }

    public void jK(long j) {
        if (this.pn.compareAndSet(false, true)) {
            gb(j, this.cHk, (com.bytedance.sdk.openadsdk.core.Rct.gb.gb) null);
        }
    }

    public void pFY(long j) {
        if (!gb(j, this.ax, null, this.kf ? null : new ax.pFY("pause", this.ZMn, j)) || this.kf) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_pause", (JSONObject) null);
    }

    public void Is(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.id.addAll(list);
    }

    public void LQ(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.gb.addAll(list);
    }

    public void Rct(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.LQ.addAll(list);
    }

    public void jK(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.cHk.addAll(list);
    }

    private String pFY() {
        if (this.ED == null) {
            this.ED = UUID.randomUUID().toString();
        }
        return this.ED;
    }

    public void Czi(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.Ofk.addAll(list);
    }

    public void Ofk(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.pFY> list) {
        this.Is.addAll(list);
        Collections.sort(this.Is);
    }

    public void ax(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.gq.addAll(list);
    }

    public void cHk(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.Czi.addAll(list);
    }

    public void gb(long j) {
        if (this.Db.compareAndSet(false, true)) {
            if (!gb(j, this.pFY, null, new ax.pFY(this.kf ? "show_impression" : "impression", this.ZMn)) || this.kf) {
                return;
            }
            com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_impression", (JSONObject) null);
        }
    }

    public void gq(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.jK.addAll(list);
    }

    public void id(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.gb> list) {
        this.Rct.addAll(list);
        Collections.sort(this.Rct);
    }

    private JSONArray ax() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.Rct.pFY.pFY> it = this.Is.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().pFY());
        }
        return jSONArray;
    }

    private JSONArray gq() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.Rct.pFY.gb> it = this.Rct.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().pFY());
        }
        return jSONArray;
    }

    public void pFY(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.ax.addAll(list);
    }

    public void gb(long j, long j2, cHk chk) {
        ax.pFY pfy;
        if (System.currentTimeMillis() - this.YM >= 1000 && j >= 0 && j2 > 0) {
            this.YM = System.currentTimeMillis();
            float f = j / j2;
            List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> listGb = gb(j, f);
            float f2 = 0.25f;
            if (f >= 0.25f && !this.fw) {
                gb("firstQuartile");
                this.fw = true;
                if (chk != null) {
                    gb(chk, 6);
                }
                if (!this.kf) {
                    pfy = new ax.pFY("firstQuartile", this.ZMn, 0.25f);
                    f = f2;
                }
                f = f2;
                pfy = null;
            } else {
                f2 = 0.5f;
                if (f >= 0.5f && !this.BPf) {
                    gb("midpoint");
                    this.BPf = true;
                    if (chk != null) {
                        gb(chk, 7);
                    }
                    if (!this.kf) {
                        pfy = new ax.pFY("midpoint", this.ZMn, 0.5f);
                        f = f2;
                    }
                    f = f2;
                    pfy = null;
                } else {
                    f2 = 0.75f;
                    if (f >= 0.75f && !this.CJb) {
                        gb("thirdQuartile");
                        this.CJb = true;
                        if (chk != null) {
                            gb(chk, 8);
                        }
                        if (!this.kf) {
                            pfy = new ax.pFY("thirdQuartile", this.ZMn, 0.75f);
                            f = f2;
                        }
                        f = f2;
                    }
                    pfy = null;
                }
            }
            if (f < 0.03f) {
                f = 0.0f;
            }
            if (!this.kf && !listGb.isEmpty()) {
                com.bytedance.sdk.openadsdk.core.Rct.pFY.ax axVar = listGb.get(0);
                if ((axVar instanceof com.bytedance.sdk.openadsdk.core.Rct.pFY.gb) && ((com.bytedance.sdk.openadsdk.core.Rct.pFY.gb) axVar).gb() == 0) {
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_start", (JSONObject) null);
                    pfy = new ax.pFY("start", this.ZMn, f);
                }
            }
            if (listGb.isEmpty()) {
                return;
            }
            if (pfy == null) {
                pfy = new ax.pFY(g.a.k, this.ZMn, f);
            }
            gb(j, listGb, null, pfy);
        }
    }

    private void gb(final cHk chk, final int i) {
        com.bytedance.sdk.component.utils.id.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.gq.1
            @Override // java.lang.Runnable
            public void run() {
                cHk chk2 = chk;
                if (chk2 != null) {
                    chk2.gb(i);
                }
            }
        });
    }

    private void gb(String str) {
        try {
            if (this.kf) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event", str);
                com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "vast_play_track", jSONObject);
            } else if ("firstQuartile".equals(str)) {
                com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_first_quartile", (JSONObject) null);
            } else if ("midpoint".equals(str)) {
                com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_midpoint", (JSONObject) null);
            } else if ("thirdQuartile".equals(str)) {
                com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ZMn, this.eo, "track_third_quartile", (JSONObject) null);
            }
        } catch (Throwable unused) {
        }
    }

    private boolean gb(long j, List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list, com.bytedance.sdk.openadsdk.core.Rct.gb.gb gbVar, ax.pFY pfy) {
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ;
        bwT bwt = this.ZMn;
        String strIs = null;
        if (bwt != null && (pfyHZZ = bwt.hZZ()) != null) {
            strIs = pfyHZZ.Is();
        }
        return com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.ZMn, list, gbVar, j, strIs, pfy, pFY());
    }

    private boolean gb(long j, List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list, com.bytedance.sdk.openadsdk.core.Rct.gb.gb gbVar) {
        return gb(j, list, gbVar, null);
    }

    public List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> gb(long j, float f) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.Is.size(); i++) {
            com.bytedance.sdk.openadsdk.core.Rct.pFY.pFY pfy = this.Is.get(i);
            if (pfy.gb(f)) {
                arrayList.add(pfy);
            }
        }
        for (int i2 = 0; i2 < this.Rct.size(); i2++) {
            com.bytedance.sdk.openadsdk.core.Rct.pFY.gb gbVar = this.Rct.get(i2);
            if (gbVar.gb(j)) {
                arrayList.add(gbVar);
            }
        }
        return arrayList;
    }

    public void gb(List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) {
        this.pFY.addAll(list);
    }

    public JSONObject gb() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.gb));
        jSONObject.put("impressionTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.pFY));
        jSONObject.put("pauseTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.ax));
        jSONObject.put("resumeTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.gq));
        jSONObject.put("completeTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.jK));
        jSONObject.put("closeTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.cHk));
        jSONObject.put("skipTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.Czi));
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.Ofk));
        jSONObject.put("muteTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.id));
        jSONObject.put("unMuteTrackers", com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(this.LQ));
        jSONObject.put("fractionalTrackers", ax());
        jSONObject.put("absoluteTrackers", gq());
        return jSONObject;
    }

    public void gb(JSONObject jSONObject) {
        LQ(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("errorTrackers")));
        gb(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("impressionTrackers")));
        pFY(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("pauseTrackers"), true));
        ax(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("resumeTrackers"), true));
        gq(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("completeTrackers")));
        jK(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("closeTrackers")));
        cHk(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("skipTrackers")));
        Czi(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("clickTrackers")));
        Is(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("muteTrackers"), true));
        Rct(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(jSONObject.optJSONArray("unMuteTrackers"), true));
        Ofk(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.pFY(jSONObject.optJSONArray("fractionalTrackers")));
        id(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.ax(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void gb(bwT bwt) {
        this.ZMn = bwt;
        this.eo = bwt.gq();
        this.kf = bwt.QU();
    }

    public void gb(String str, long j) {
        if (TextUtils.isEmpty(str) || j < 0) {
            return;
        }
        id(Collections.singletonList(new gb.C0265gb(str, j).gb()));
    }

    public void gb(String str, float f) {
        if (TextUtils.isEmpty(str) || f < 0.0f) {
            return;
        }
        Ofk(Collections.singletonList(new pFY.gb(str, f).gb()));
    }

    public void gb(gq gqVar) {
        LQ(gqVar.gb);
        gb(gqVar.pFY);
        pFY(gqVar.ax);
        ax(gqVar.gq);
        gq(gqVar.jK);
        jK(gqVar.cHk);
        cHk(gqVar.Czi);
        Czi(gqVar.Ofk);
        Is(gqVar.id);
        Rct(gqVar.LQ);
        Ofk(gqVar.Is);
        id(gqVar.Rct);
    }
}
