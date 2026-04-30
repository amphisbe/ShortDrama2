package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import android.text.TextUtils;
import com.thinkup.core.common.oo.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Czi extends gq {
    private String Czi;
    private gb LQ;
    private final String Ofk;
    private List<jK> cHk;
    private final String id;

    public synchronized List<jK> Db() {
        Czi cziLQ;
        List<jK> list = this.cHk;
        if (list != null && list.size() != 0) {
            return this.cHk;
        }
        this.cHk = new ArrayList();
        if (this.Czi == null && (cziLQ = Db.gb().LQ(this.gb)) != null) {
            this.Czi = cziLQ.Czi;
        }
        if (TextUtils.isEmpty(this.Czi)) {
            return this.cHk;
        }
        try {
            JSONArray jSONArray = new JSONArray(this.Czi);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                jK jKVar = new jK();
                String string = jSONObject.getString(this.LQ.ax);
                if (!TextUtils.isEmpty(string)) {
                    jKVar.gb(jSONObject.optInt(this.LQ.gb));
                    jKVar.gb(jSONObject.optLong(this.LQ.pFY));
                    jKVar.gb(string);
                    if (jSONObject.has("count")) {
                        jKVar.pFY(jSONObject.optInt("count"));
                    }
                    if (jSONObject.has("effective_time")) {
                        jKVar.pFY(jSONObject.optLong("effective_time"));
                    }
                    this.cHk.add(jKVar);
                }
            }
        } catch (JSONException unused) {
        }
        if (this.cHk.size() > 0) {
            Collections.sort(this.cHk, new Comparator<jK>() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                public int compare(jK jKVar2, jK jKVar3) {
                    long jPFY = jKVar2.pFY() - jKVar3.pFY();
                    if (jPFY == 0) {
                        return 0;
                    }
                    if (jPFY > 0) {
                        return 1;
                    }
                    return -1;
                }
            });
        }
        return this.cHk;
    }

    public void gb(String str, int i) {
        for (jK jKVar : Db()) {
            if (TextUtils.equals(jKVar.ax(), str)) {
                jKVar.pFY(i);
                return;
            }
        }
    }

    public static class gb {
        public String ax;
        public String gb;
        public String pFY;

        public gb(String str, String str2, String str3) {
            this.gb = str;
            this.pFY = str2;
            this.ax = str3;
        }
    }

    public String Is() {
        try {
            JSONArray jSONArray = new JSONArray(this.Czi);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                jSONObject.put("count", 0);
                jSONObject.put("effective_time", cHk.gb(jSONObject.getLong(this.LQ.pFY)));
            }
            this.Czi = jSONArray.toString();
        } catch (JSONException unused) {
        }
        return this.Czi;
    }

    public String Rct() {
        try {
            JSONArray jSONArray = new JSONArray();
            for (jK jKVar : Db()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(this.LQ.gb, jKVar.gb());
                jSONObject.put(this.LQ.pFY, jKVar.pFY());
                jSONObject.put(this.LQ.ax, jKVar.ax());
                jSONObject.put("count", jKVar.jK());
                jSONObject.put("effective_time", jKVar.gq());
                jSONArray.put(jSONObject);
            }
            this.Czi = jSONArray.toString();
        } catch (JSONException unused) {
        }
        return this.Czi;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.Czi.gq
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.gb + "', showRulesVersion='" + this.ax + "', timingMode=" + this.jK + AbstractJsonLexerKt.END_OBJ + "IntervalFreqctlBean{freqctlRules=" + this.cHk + ", freqctlRulesJson='" + this.Czi + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public Czi(String str, String str2, String str3, String str4, int i, String str5) {
        super(str, str2, str3, str4, i);
        this.Ofk = "count";
        this.id = "effective_time";
        this.Czi = str5;
        if (!TextUtils.isEmpty(str2)) {
            this.LQ = new gb("freq", "span", o.C0953o.nn);
        } else {
            this.LQ = new gb("waterfall_show_freq", "waterfall_show_span", "waterfall_show_rule_id");
        }
    }

    public void gb(String str, long j) {
        for (jK jKVar : Db()) {
            if (TextUtils.equals(jKVar.ax(), str)) {
                jKVar.pFY(j);
                return;
            }
        }
    }
}
