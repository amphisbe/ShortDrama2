package com.bytedance.sdk.openadsdk.YM;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb implements Comparable<gb> {
    private int Czi;
    private int ax;
    private int jK;
    private final String pFY;
    private long pn;
    private final ArrayList<Long> gb = new ArrayList<>();
    private final ArrayList<Long> gq = new ArrayList<>();
    private final ArrayList<Long> cHk = new ArrayList<>();
    private final ArrayList<Long> Ofk = new ArrayList<>();
    private final HashMap<String, pFY> id = new HashMap<>();
    private int LQ = 0;
    private int Is = 0;
    private final HashMap<String, pFY> Rct = new HashMap<>();
    private int Db = 0;
    private final ArrayList<String> kf = new ArrayList<>();

    private void pFY(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        int[] iArr;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        int[] iArrRct = com.bytedance.sdk.openadsdk.cHk.gb.gb().Rct();
        if (iArrRct != null) {
            int i4 = 0;
            while (i4 < iArrRct.length) {
                int i5 = iArrRct[i4];
                long j = 60000;
                long j2 = jElapsedRealtime - (((long) i5) * 60000);
                Iterator<String> it = this.Rct.keySet().iterator();
                long j3 = 0;
                while (it.hasNext()) {
                    long j4 = j;
                    String next = it.next();
                    Iterator<String> it2 = it;
                    pFY pfy = this.Rct.get(next);
                    if (pfy != null) {
                        long jGb = pfy.gb(j2, jElapsedRealtime);
                        j3 += jGb;
                        if (jGb <= 0 && i4 == iArrRct.length - 1) {
                            hashSet.add(next);
                        }
                    }
                    it = it2;
                    j = j4;
                }
                if (j3 != 0) {
                    jSONObject.put("lp_stay_t_".concat(String.valueOf(i5)), j3);
                    iArr = iArrRct;
                    long jOptInt = ((long) jSONObject2.optInt("lp_stay_t_".concat(String.valueOf(i5)))) + j3;
                    if (jOptInt != 0) {
                        jSONObject2.put("lp_stay_t_".concat(String.valueOf(i5)), jOptInt);
                    }
                } else {
                    iArr = iArrRct;
                }
                i4++;
                iArrRct = iArr;
            }
        }
        int[] iArrDb = com.bytedance.sdk.openadsdk.cHk.gb.gb().Db();
        if (iArrDb != null) {
            int i6 = 0;
            while (i6 < iArrDb.length) {
                int i7 = iArrDb[i6];
                long j5 = jElapsedRealtime - (((long) i7) * 60000);
                long j6 = 0;
                int i8 = 0;
                for (String str : this.id.keySet()) {
                    HashSet hashSet3 = hashSet;
                    int i9 = i7;
                    pFY pfy2 = this.id.get(str);
                    if (pfy2 != null) {
                        long jGb2 = pfy2.gb(j5, jElapsedRealtime);
                        j6 += jGb2;
                        if (jGb2 > 20000) {
                            i8++;
                        }
                        if (jGb2 <= 0 && i6 == iArrDb.length - 1) {
                            hashSet2.add(str);
                        }
                    }
                    i7 = i9;
                    hashSet = hashSet3;
                }
                HashSet hashSet4 = hashSet;
                int i10 = i7;
                if (j6 != 0) {
                    jSONObject.put("v_stay_t_".concat(String.valueOf(i10)), j6);
                    long jOptInt2 = ((long) jSONObject2.optInt("v_stay_t_".concat(String.valueOf(i10)))) + j6;
                    if (jOptInt2 != 0) {
                        jSONObject2.put("v_stay_t_".concat(String.valueOf(i10)), jOptInt2);
                    }
                }
                if (i8 != 0) {
                    jSONObject.put("v_20s_play_c_".concat(String.valueOf(i10)), i8);
                    int iOptInt = jSONObject2.optInt("v_20s_play_c_".concat(String.valueOf(i10))) + i8;
                    if (iOptInt != 0) {
                        jSONObject2.put("v_20s_play_c_".concat(String.valueOf(i10)), iOptInt);
                    }
                }
                i6++;
                hashSet = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet;
        if (!hashSet5.isEmpty()) {
            Iterator it3 = hashSet5.iterator();
            while (it3.hasNext()) {
                this.Rct.remove((String) it3.next());
            }
        }
        if (!hashSet2.isEmpty()) {
            Iterator it4 = hashSet2.iterator();
            while (it4.hasNext()) {
                this.id.remove((String) it4.next());
            }
        }
        if (com.bytedance.sdk.openadsdk.cHk.gb.gb().kf() && (i3 = this.LQ) != 0) {
            jSONObject.put("v_stay_t_s", i3);
            int iOptInt2 = jSONObject2.optInt("v_stay_t_s") + this.LQ;
            if (iOptInt2 != 0) {
                jSONObject2.put("v_stay_t_s", iOptInt2);
            }
        }
        if (com.bytedance.sdk.openadsdk.cHk.gb.gb().pn() && (i2 = this.Db) != 0) {
            jSONObject.put("lp_stay_t_s", i2);
            int iOptInt3 = jSONObject2.optInt("lp_stay_t_s") + this.Db;
            if (iOptInt3 != 0) {
                jSONObject2.put("lp_stay_t_s", iOptInt3);
            }
        }
        if (!com.bytedance.sdk.openadsdk.cHk.gb.gb().ZMn() || (i = this.Is) == 0) {
            return;
        }
        jSONObject.put("v_30p_play_c_s", i);
        int iOptInt4 = jSONObject2.optInt("v_30p_play_c_s") + this.Is;
        if (iOptInt4 != 0) {
            jSONObject2.put("v_30p_play_c_s", iOptInt4);
        }
    }

    public void gb(@NonNull String str, @Nullable String str2) {
        pFY pfy;
        pFY pfy2;
        pFY pfy3;
        pFY pfy4;
        pFY pfy5;
        pFY pfy6;
        str.getClass();
        switch (str) {
            case "landingContinue":
                if (!TextUtils.isEmpty(str2) && (pfy = this.Rct.get(str2)) != null) {
                    pfy.gq(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingPause":
                if (!TextUtils.isEmpty(str2) && (pfy2 = this.Rct.get(str2)) != null) {
                    pfy2.ax(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingStart":
                if (!TextUtils.isEmpty(str2) && this.Rct.get(str2) == null) {
                    pFY pfy7 = new pFY();
                    this.Rct.put(str2, pfy7);
                    pfy7.gb(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_over":
            case "feed_break":
            case "videoForceBreak":
            case "play_error":
                if (!TextUtils.isEmpty(str2) && (pfy3 = this.id.get(str2)) != null && pfy3.gb() != pFY.jK) {
                    pfy3.pFY(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.cHk.gb.gb().kf()) {
                        this.LQ = (int) (((long) this.LQ) + pfy3.gb(this.pn, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "feed_play":
                this.cHk.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.cHk.gb.gb().Ofk()) {
                    this.Czi++;
                }
                if (!TextUtils.isEmpty(str2) && this.id.get(str2) == null) {
                    pFY pfy8 = new pFY();
                    this.id.put(str2, pfy8);
                    pfy8.gb(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "show":
                this.gb.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.cHk.gb.gb().cHk()) {
                    this.ax++;
                    break;
                }
                break;
            case "click":
                if (!this.kf.contains(str2)) {
                    if (this.kf.size() > 50) {
                        this.kf.subList(0, 25).clear();
                    }
                    this.kf.add(str2);
                    this.gq.add(Long.valueOf(SystemClock.elapsedRealtime()));
                    if (com.bytedance.sdk.openadsdk.cHk.gb.gb().Czi()) {
                        this.jK++;
                    }
                    break;
                }
                break;
            case "feed_continue":
                if (!TextUtils.isEmpty(str2) && (pfy4 = this.id.get(str2)) != null) {
                    pfy4.gq(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_pause":
                if (!TextUtils.isEmpty(str2) && (pfy5 = this.id.get(str2)) != null) {
                    pfy5.ax(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingFinish":
                if (!TextUtils.isEmpty(str2) && (pfy6 = this.Rct.get(str2)) != null && pfy6.gb() != pFY.jK) {
                    pfy6.pFY(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.cHk.gb.gb().pn()) {
                        this.Db = (int) (((long) this.Db) + pfy6.gb(this.pn, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "videoPercent30":
                if (com.bytedance.sdk.openadsdk.cHk.gb.gb().ZMn()) {
                    this.Is++;
                    break;
                }
                break;
            case "dislike":
                this.Ofk.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
        }
    }

    public gb(String str) {
        this.pFY = str;
    }

    public JSONObject gb(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            gb(jSONObject2, jSONObject);
            pFY(jSONObject2, jSONObject);
            return jSONObject2;
        } catch (Throwable th) {
            CJb.ax(th.getMessage(), new Object[0]);
            return jSONObject2;
        }
    }

    public String pFY() {
        return this.pFY;
    }

    private void gb(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j, JSONObject jSONObject2) throws JSONException {
        int size = arrayList.size() - 1;
        int i = 0;
        for (int i2 : iArr) {
            long j2 = j - (((long) i2) * 60000);
            while (size >= 0 && arrayList.get(size).longValue() >= j2) {
                i++;
                size--;
            }
            if (i != 0) {
                jSONObject.put(str + i2, i);
                int iOptInt = jSONObject2.optInt(str + i2) + i;
                if (iOptInt != 0) {
                    jSONObject2.put(str + i2, iOptInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void gb(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        gb("show_c_", jSONObject, this.gb, com.bytedance.sdk.openadsdk.cHk.gb.gb().id(), jElapsedRealtime, jSONObject2);
        gb("click_c_", jSONObject, this.gq, com.bytedance.sdk.openadsdk.cHk.gb.gb().LQ(), jElapsedRealtime, jSONObject2);
        gb("v_play_c_", jSONObject, this.cHk, com.bytedance.sdk.openadsdk.cHk.gb.gb().Is(), jElapsedRealtime, jSONObject2);
        gb("dislike_c_", jSONObject, this.Ofk, com.bytedance.sdk.openadsdk.cHk.gb.gb().YM(), jElapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.cHk.gb.gb().cHk() && (i3 = this.ax) != 0) {
            jSONObject.put("show_c_s", i3);
            int iOptInt = jSONObject2.optInt("show_c_s") + this.ax;
            if (iOptInt != 0) {
                jSONObject2.put("show_c_s", iOptInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.cHk.gb.gb().Czi() && (i2 = this.jK) != 0) {
            jSONObject.put("click_c_s", i2);
            int iOptInt2 = jSONObject2.optInt("click_c_s") + this.jK;
            if (iOptInt2 != 0) {
                jSONObject2.put("click_c_s", iOptInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.cHk.gb.gb().Ofk() || (i = this.Czi) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i);
        int iOptInt3 = jSONObject2.optInt("v_play_c_s") + this.Czi;
        if (iOptInt3 != 0) {
            jSONObject2.put("v_play_c_s", iOptInt3);
        }
    }

    public void gb() {
        this.pn = SystemClock.elapsedRealtime();
        this.Is = 0;
        this.jK = 0;
        this.ax = 0;
        this.Db = 0;
        this.LQ = 0;
        this.Czi = 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(gb gbVar) {
        return gbVar.ax - this.ax;
    }
}
