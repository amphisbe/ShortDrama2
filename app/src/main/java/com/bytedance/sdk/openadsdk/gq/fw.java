package com.bytedance.sdk.openadsdk.gq;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.smartdigimkt.b0.a;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class fw implements com.bytedance.sdk.openadsdk.gq.gq.jK {
    private JSONArray Czi;
    private JSONArray Ofk;
    private Boolean ax;
    private JSONObject cHk;
    private String gb;
    private Boolean gq;
    private Boolean jK;
    private bwT pFY;

    public fw(int i, String str, bwT bwt) {
        Boolean bool = Boolean.FALSE;
        this.ax = bool;
        this.gq = bool;
        this.jK = bool;
        this.gb = str;
        this.pFY = bwt;
        this.cHk = new JSONObject();
        this.Czi = new JSONArray();
        this.Ofk = new JSONArray();
        gb(this.cHk, "webview_source", Integer.valueOf(i));
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.ax
    public void Czi() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.30
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "native_endcard_show", jSONObject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZMn() {
        if (this.jK.booleanValue()) {
            return true;
        }
        return this.gq.booleanValue() && this.ax.booleanValue();
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gb
    public void Czi(final String str) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.22
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.jK
    public void Is() {
        this.ax = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.pFY
    public void ax() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.25
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.cHk
    public void cHk() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.28
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.ax
    public void gq() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.26
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.cHk
    public void jK() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.27
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gq
    public void pFY() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.12
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.pFY
    public void Db() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.14
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "native_render_end", jSONObject);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                fw.this.gb(jSONObject2, "ts", Long.valueOf(jCurrentTimeMillis2));
                fw fwVar2 = fw.this;
                fwVar2.gb(fwVar2.cHk, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.ax
    public void LQ() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.4
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw.this.gb(jSONObject, "type", "native_enterForeground");
                fw fwVar = fw.this;
                fwVar.gb(fwVar.Czi, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.ax
    public void Ofk() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.jK
    public void Rct() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.10
            @Override // java.lang.Runnable
            public void run() {
                if (fw.this.ZMn()) {
                    if (fw.this.Czi != null && fw.this.Czi.length() != 0) {
                        try {
                            fw.this.cHk.put("native_switchBackgroundAndForeground", fw.this.Czi);
                        } catch (Exception unused) {
                        }
                    }
                    if (fw.this.Ofk != null && fw.this.Ofk.length() != 0) {
                        try {
                            fw.this.cHk.put("intercept_source", fw.this.Ofk);
                        } catch (Exception unused2) {
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("webview_time_track", fw.this.cHk);
                    } catch (JSONException e) {
                        CJb.gb("WebviewTimeTrack", "trySendTrackInfo json error", e);
                    }
                    if (com.bytedance.sdk.openadsdk.core.id.pFY().fw() && fw.this.cHk != null) {
                        JSONObject unused3 = fw.this.cHk;
                    }
                    ax.pFY(fw.this.pFY, fw.this.gb, "webview_time_track", jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gq
    public void YM() {
        try {
            com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.17
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    fw fwVar = fw.this;
                    fwVar.gb(fwVar.cHk, "render_did_finish", jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gb
    public void ax(final String str) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.11
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gb
    public void cHk(final String str) {
        try {
            com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.20
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    fw fwVar = fw.this;
                    fwVar.gb(fwVar.cHk, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gb
    public void gq(final String str) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.18
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.ax
    public void id() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.3
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw.this.gb(jSONObject, "type", "native_enterBackground");
                fw fwVar = fw.this;
                fwVar.gb(fwVar.Czi, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gb
    public void jK(final String str) {
        try {
            com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.19
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    fw fwVar = fw.this;
                    fwVar.gb(fwVar.cHk, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gq
    public void kf() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.16
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.cHk
    public void pFY(final String str, final long j, final long j2, final int i) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.6
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j2 < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "start_ts", Long.valueOf(j));
                fw.this.gb(jSONObject, "end_ts", Long.valueOf(j2));
                fw.this.gb(jSONObject, "intercept_type", Integer.valueOf(i));
                fw.this.gb(jSONObject, "type", "intercept_js");
                fw.this.gb(jSONObject, "url", str);
                fw.this.gb(jSONObject, "duration", Long.valueOf(j2 - j));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.Ofk, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.pFY
    public void pn() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.15
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gb
    public void ax(final int i, final String str) {
        try {
            com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.21
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    fw.this.gb(jSONObject, "code", Integer.valueOf(i));
                    fw fwVar = fw.this;
                    fwVar.gb(fwVar.cHk, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.cHk
    public void pFY(final String str) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw.this.gb(jSONObject, "jsb", str);
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.cHk
    public void pFY(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                if (fw.this.cHk == null || (jSONObject2 = jSONObject) == null) {
                    return;
                }
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    fw fwVar = fw.this;
                    fwVar.gb(fwVar.cHk, next, jSONObject.opt(next));
                }
                fw.this.gq = Boolean.TRUE;
                fw.this.Rct();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gq
    public void gb() {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw fwVar = fw.this;
                fwVar.gb(jSONObject, "render_sequence", Integer.valueOf(fwVar.pFY.KiD()));
                if (fw.this.pFY != null) {
                    if (fw.this.pFY.PeT() != null) {
                        if (fw.this.pFY.PeT().Rct()) {
                            fw.this.gb(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.jK.jK.gb().gq()));
                            fw.this.gb(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.jK.jK.gb().gq()));
                        } else {
                            fw.this.gb(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.jK.jK.gb().ax()));
                            fw.this.gb(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.jK.jK.gb().ax()));
                        }
                    } else if (fw.this.pFY.xw() != null) {
                        fw.this.gb(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.jK.jK.gb().gq()));
                        fw.this.gb(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.jK.jK.gb().gq()));
                    }
                }
                fw fwVar2 = fw.this;
                fwVar2.gb(fwVar2.cHk, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gb
    public void pFY(final int i, final String str) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.13
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw.this.gb(jSONObject, "code", Integer.valueOf(i));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.gq
    public void gb(final int i, final String str) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.23
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw.this.gb(jSONObject, "code", Integer.valueOf(i));
                String str2 = str;
                if (str2 != null) {
                    fw.this.gb(jSONObject, "reason", str2);
                }
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.cHk
    public void gb(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.29
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                fw.this.gb(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.cHk
    public void gb(final String str, final long j, final long j2, final int i) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.5
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j2 < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "start_ts", Long.valueOf(j));
                fw.this.gb(jSONObject, "end_ts", Long.valueOf(j2));
                fw.this.gb(jSONObject, "intercept_type", Integer.valueOf(i));
                fw.this.gb(jSONObject, "type", "intercept_html");
                fw.this.gb(jSONObject, "url", str);
                fw.this.gb(jSONObject, "duration", Long.valueOf(j2 - j));
                fw fwVar = fw.this;
                fwVar.gb(fwVar.Ofk, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.cHk
    public void gb(final String str) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.7
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw.this.gb(jSONObject, "jsb", str);
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "webview_jsb_start", jSONObject);
            }
        });
    }

    public fw() {
        this.gb = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.ax = bool;
        this.gq = bool;
        this.jK = bool;
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.jK
    public void gb(boolean z) {
        this.jK = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(JSONObject jSONObject, String str, Object obj, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(JSONObject jSONObject, String str, Object obj) {
        gb(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gq.gq.cHk
    public void gb(final int i) {
        com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.fw.24
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                fw.this.gb(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                fw.this.gb(jSONObject, "isWebViewCache", Integer.valueOf(i));
                if (fw.this.pFY != null) {
                    if (fw.this.pFY.yw()) {
                        fw.this.gb(jSONObject, "engine_version", a.k);
                    } else {
                        fw.this.gb(jSONObject, "engine_version", "v1");
                    }
                }
                fw fwVar = fw.this;
                fwVar.gb(fwVar.cHk, "before_webview_request", jSONObject);
            }
        });
    }
}
