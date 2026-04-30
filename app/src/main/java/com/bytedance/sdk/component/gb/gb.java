package com.bytedance.sdk.component.gb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.gb.Czi;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class gb {
    Czi Czi;
    protected Ofk ax;
    protected Context gb;
    protected String jK;
    protected Db pFY;
    protected Handler gq = new Handler(Looper.getMainLooper());
    protected volatile boolean cHk = false;
    private final Map<String, Czi> Ofk = new HashMap();

    public abstract Context gb(LQ lq);

    public abstract String gb();

    public abstract void gb(String str);

    public void pFY() {
        this.Czi.gb();
        Iterator<Czi> it = this.Ofk.values().iterator();
        while (it.hasNext()) {
            it.next().gb();
        }
        this.gq.removeCallbacksAndMessages(null);
        this.cHk = true;
    }

    public abstract void pFY(LQ lq);

    public void gb(String str, YM ym) {
        gb(str);
    }

    public void invokeMethod(final String str) {
        if (this.cHk) {
            return;
        }
        this.gq.post(new Runnable() { // from class: com.bytedance.sdk.component.gb.gb.1
            @Override // java.lang.Runnable
            public void run() {
                YM ymGb;
                if (gb.this.cHk) {
                    return;
                }
                try {
                    ymGb = gb.this.gb(PangleNetworkBridge.jsonObjectInit(str));
                } catch (Exception unused) {
                    ymGb = null;
                }
                if (!YM.gb(ymGb)) {
                    gb.this.gb(ymGb);
                    return;
                }
                Objects.toString(ymGb);
                if (ymGb != null) {
                    gb.this.pFY(Wm.gb(new fw(ymGb.gb, "Failed to parse invocation.")), ymGb);
                }
            }
        });
    }

    public final void gb(YM ym) {
        String strGb;
        if (this.cHk || (strGb = gb()) == null) {
            return;
        }
        Czi cziPFY = pFY(ym.Czi);
        if (cziPFY == null) {
            ym.toString();
            if (this.pFY != null) {
                gb();
            }
            pFY(Wm.gb(new fw(-4, "Namespace " + ym.Czi + " unknown.")), ym);
            return;
        }
        cHk chk = new cHk();
        chk.pFY = strGb;
        chk.gb = this.gb;
        chk.ax = cziPFY;
        try {
            Czi.gb gbVarGb = cziPFY.gb(ym, chk);
            if (gbVarGb == null) {
                ym.toString();
                if (this.pFY != null) {
                    gb();
                }
                pFY(Wm.gb(new fw(-2, "Function " + ym.gq + " is not registered.")), ym);
                return;
            }
            if (gbVarGb.gb) {
                pFY(gbVarGb.pFY, ym);
            }
            if (this.pFY != null) {
                gb();
            }
        } catch (Exception e) {
            ym.toString();
            pFY(Wm.gb(e), ym);
        }
    }

    public final void pFY(String str, YM ym) {
        JSONObject jSONObject;
        if (this.cHk || TextUtils.isEmpty(ym.cHk)) {
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            id.gb(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        try {
            jSONObject = PangleNetworkBridge.jsonObjectInit(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        gb(kf.gb().gb("__msg_type", "callback").gb("__callback_id", ym.cHk).gb("__params", jSONObject).pFY(), ym);
    }

    private Czi pFY(String str) {
        if (!TextUtils.equals(str, this.jK) && !TextUtils.isEmpty(str)) {
            return this.Ofk.get(str);
        }
        return this.Czi;
    }

    public final void gb(LQ lq, eo eoVar) {
        this.gb = gb(lq);
        this.ax = lq.gq;
        this.pFY = lq.id;
        this.Czi = new Czi(lq, this, eoVar);
        this.jK = lq.Is;
        pFY(lq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public YM gb(JSONObject jSONObject) {
        String strOptString;
        if (this.cHk) {
            return null;
        }
        String strOptString2 = jSONObject.optString("__callback_id");
        String strOptString3 = jSONObject.optString("func");
        if (gb() == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String strValueOf = "";
            try {
                Object objOpt = jSONObject.opt("params");
                if (objOpt == null) {
                    strOptString = strValueOf;
                } else if (objOpt instanceof JSONObject) {
                    strOptString = String.valueOf((JSONObject) objOpt);
                } else {
                    if (objOpt instanceof String) {
                        strValueOf = (String) objOpt;
                    } else {
                        strValueOf = String.valueOf(objOpt);
                    }
                    strOptString = strValueOf;
                }
            } catch (Throwable unused) {
                strOptString = jSONObject.optString("params");
            }
            String string2 = jSONObject.getString("JSSDK");
            String strOptString4 = jSONObject.optString("namespace");
            return YM.gb().gb(string2).pFY(string).ax(strOptString3).gq(strOptString).jK(strOptString2).cHk(strOptString4).Czi(jSONObject.optString("__iframe_url")).gb();
        } catch (JSONException unused2) {
            return YM.gb(strOptString2, -1);
        }
    }
}
