package com.bytedance.sdk.openadsdk.mediation.Ofk.ax;

import android.content.Context;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.Is.LQ;
import com.bytedance.sdk.openadsdk.mediation.Ofk.jK;
import com.bytedance.sdk.openadsdk.mediation.gq.ax;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.x.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY implements gb<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> {
    private Context gb;
    private int pFY = 0;
    private int ax = 0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.bytedance.sdk.openadsdk.mediation.Ofk.jK gb(java.lang.String r3, byte[] r4, java.util.Map<java.lang.String, java.lang.String> r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            r2 = this;
            com.bytedance.sdk.openadsdk.mediation.cHk.gb r5 = com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb()
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq r5 = r5.ax()
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK r5 = r5.pFY()
            r5.gb(r3)
            com.bytedance.sdk.openadsdk.mediation.gq.pFY r3 = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq()
            java.lang.String r3 = r3.pFY()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L29
            java.lang.String r0 = "X-Tt-Env"
            r5.gb(r0, r3)
            java.lang.String r3 = "x-use-ppe"
            java.lang.String r0 = "1"
            r5.gb(r3, r0)
        L29:
            java.lang.String r3 = "User-Agent"
            java.lang.String r0 = com.bytedance.sdk.openadsdk.mediation.ax.pFY.gb
            r5.gb(r3, r0)
            r5.gb(r6, r4)
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax r3 = r5.gb()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L84
            java.lang.String r0 = r3.gb()     // Catch: org.json.JSONException -> L4b
            org.json.JSONObject r6 = com.safedk.android.internal.partials.PangleNetworkBridge.jsonObjectInit(r0)     // Catch: org.json.JSONException -> L4b
            boolean r6 = r2.gb(r6)     // Catch: org.json.JSONException -> L4b
            if (r6 == 0) goto L84
            r6 = r4
            goto L85
        L4b:
            r6 = move-exception
            int r0 = r2.ax
            int r1 = r0 + 1
            r2.ax = r1
            r1 = 20
            if (r0 >= r1) goto L6d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "exception: "
            r0.<init>(r1)
            java.lang.String r1 = r6.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "doUploadAdEvent"
            gb(r1, r0)
        L6d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ignore:"
            r0.<init>(r1)
            java.lang.String r6 = r6.toString()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "uploadEvent"
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(r0, r6)
        L84:
            r6 = r5
        L85:
            if (r3 == 0) goto L8c
            int r0 = r3.pFY()
            goto L8d
        L8c:
            r0 = r5
        L8d:
            if (r6 != 0) goto L96
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L96
            java.lang.String r3 = "server say not success"
            goto La1
        L96:
            if (r3 == 0) goto L9e
            java.lang.String r3 = r3.ax()
        L9c:
            r4 = r5
            goto La1
        L9e:
            java.lang.String r3 = "error unknown"
            goto L9c
        La1:
            com.bytedance.sdk.openadsdk.mediation.Ofk.jK r5 = new com.bytedance.sdk.openadsdk.mediation.Ofk.jK
            r5.<init>(r6, r0, r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY.gb(java.lang.String, byte[], java.util.Map, java.lang.String):com.bytedance.sdk.openadsdk.mediation.Ofk.jK");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.bytedance.sdk.openadsdk.mediation.Ofk.jK pFY(java.lang.String r3, byte[] r4, java.util.Map<java.lang.String, java.lang.String> r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            r2 = this;
            com.bytedance.sdk.openadsdk.mediation.cHk.gb r5 = com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb()
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq r5 = r5.ax()
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK r5 = r5.pFY()
            r5.gb(r3)
            com.bytedance.sdk.openadsdk.mediation.gq.pFY r3 = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq()
            java.lang.String r3 = r3.pFY()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L29
            java.lang.String r0 = "X-Tt-Env"
            r5.gb(r0, r3)
            java.lang.String r3 = "x-use-ppe"
            java.lang.String r0 = "1"
            r5.gb(r3, r0)
        L29:
            java.lang.String r3 = "User-Agent"
            java.lang.String r0 = com.bytedance.sdk.openadsdk.mediation.ax.pFY.gb
            r5.gb(r3, r0)
            java.lang.String r3 = "Content-Encoding"
            java.lang.String r0 = "union_sdk_encode"
            r5.gb(r3, r0)
            r5.gb(r6, r4)
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax r3 = r5.gb()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L8b
            java.lang.String r0 = r3.gb()     // Catch: org.json.JSONException -> L52
            org.json.JSONObject r6 = com.safedk.android.internal.partials.PangleNetworkBridge.jsonObjectInit(r0)     // Catch: org.json.JSONException -> L52
            boolean r6 = r2.gb(r6)     // Catch: org.json.JSONException -> L52
            if (r6 == 0) goto L8b
            r6 = r4
            goto L8c
        L52:
            r6 = move-exception
            int r0 = r2.ax
            int r1 = r0 + 1
            r2.ax = r1
            r1 = 20
            if (r0 >= r1) goto L74
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "exception: "
            r0.<init>(r1)
            java.lang.String r1 = r6.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "doUploadAdEvent"
            gb(r1, r0)
        L74:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ignore:"
            r0.<init>(r1)
            java.lang.String r6 = r6.toString()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "uploadEvent"
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(r0, r6)
        L8b:
            r6 = r5
        L8c:
            if (r3 == 0) goto L93
            int r0 = r3.pFY()
            goto L94
        L93:
            r0 = r5
        L94:
            if (r6 != 0) goto L9d
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L9d
            java.lang.String r3 = "server say not success"
            goto La8
        L9d:
            if (r3 == 0) goto La5
            java.lang.String r3 = r3.ax()
        La3:
            r4 = r5
            goto La8
        La5:
            java.lang.String r3 = "error unknown"
            goto La3
        La8:
            com.bytedance.sdk.openadsdk.mediation.Ofk.jK r5 = new com.bytedance.sdk.openadsdk.mediation.Ofk.jK
            r5.<init>(r6, r0, r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY.pFY(java.lang.String, byte[], java.util.Map, java.lang.String):com.bytedance.sdk.openadsdk.mediation.Ofk.jK");
    }

    private JSONObject ax(List<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("http_user_agent", LQ.gb());
            jSONObject.put(g.B, LQ.jK());
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().pFY);
            }
            jSONObject.put("event_v3", jSONArray);
            jSONObject.put("magic_tag", "ss_app_log");
            jSONObject.put("_gen_time", System.currentTimeMillis());
            return jSONObject;
        } catch (JSONException e) {
            gb("getAdEventV3Json", "exception: " + e.toString());
            return jSONObject;
        }
    }

    public pFY(Context context) {
        this.gb = context;
    }

    private byte[] gq(List<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> list) throws Throwable {
        byte[] bArrPFY = pFY(list);
        if (bArrPFY == null) {
            gb("buildAdEventV3Body", "zipData is null");
        } else if (bArrPFY.length <= 0) {
            gb("buildAdEventV3Body", "zipData len 0");
        }
        byte[] bArrGb = gb(bArrPFY, bArrPFY.length);
        if (bArrGb == null) {
            gb("buildAdEventV3Body", "data is null");
            return bArrGb;
        }
        if (bArrGb.length <= 0) {
            gb("buildAdEventV3Body", "data len 0");
        }
        return bArrGb;
    }

    private byte[] jK(List<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> list) {
        try {
            return gb(com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(ax(list)).toString());
        } catch (Throwable th) {
            gb("buildAdEventV3Body2", "exception: " + th.toString());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.ax.gb
    public jK gb(List<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> arrayList = new ArrayList<>();
                    Iterator<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- v3: " + arrayList.size());
                    gb(arrayList);
                    byte[] bArrGq = gq(arrayList);
                    if (bArrGq != null && bArrGq.length > 0) {
                        return gb(ax.pFY(), bArrGq, gb(), "application/octet-stream;tt-data=a");
                    }
                    return pFY(ax.pFY(), jK(arrayList), gb(), "application/json; charset=utf-8");
                }
            } catch (Throwable th) {
                int i = this.pFY;
                this.pFY = i + 1;
                if (i < 20) {
                    gb("uploadEvent", "exception: " + th.toString());
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK("ReportNetApiImpl", "uploadEvent error", th);
                return new jK(false, 509, "service_busy", false);
            }
        }
        return null;
    }

    private byte[] pFY(List<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> list) throws Throwable {
        GZIPOutputStream gZIPOutputStream = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject jSONObjectAx = ax(list);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        try {
            try {
                try {
                    GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream2.write(jSONObjectAx.toString().getBytes());
                        gZIPOutputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        gZIPOutputStream = gZIPOutputStream2;
                        gb("buildAdEventV3BodyRaw", "exception: " + e.toString());
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                        return byteArrayOutputStream.toByteArray();
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream = gZIPOutputStream2;
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (IOException unused2) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    private void gb(ArrayList<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> arrayList) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().Ofk() || com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().id()) {
            JSONObject jSONObjectAx = ax(arrayList);
            try {
                jSONObjectAx.getJSONObject(g.B).put("aid", "428708");
            } catch (Exception unused) {
            }
            JSONObject jSONObjectGb = com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(jSONObjectAx);
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK jKVarPFY = com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().ax().pFY();
            jKVarPFY.gb("https://log.byteoversea.com/service/2/app_log_test/");
            jKVarPFY.gb("Content-Type", "application/json; charset=utf-8");
            jKVarPFY.gb(RtspHeaders.CONTENT_ENCODING, "union_sdk_encode");
            jKVarPFY.pFY(jSONObjectGb.toString());
            jKVarPFY.gb();
        }
    }

    private Map<String, String> gb() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/octet-stream;tt-data=a");
        return map;
    }

    public byte[] gb(String str) {
        try {
            return str == null ? new byte[0] : str.getBytes(a.R1);
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    public static byte[] gb(byte[] bArr, int i) {
        if (bArr != null && i > 0) {
            try {
                if (bArr.length == i) {
                    return PangleEncryptManager.encryptV3(bArr);
                }
            } catch (Throwable th) {
                gb("encrypt", "exception: " + th.toString());
                return null;
            }
        }
        StringBuilder sb = new StringBuilder("inputData is ");
        sb.append(bArr == null ? AbstractJsonLexerKt.NULL : "0");
        gb("encrypt", sb.toString());
        return null;
    }

    public static void gb(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("ts", Long.valueOf(System.currentTimeMillis()));
            jSONObject.putOpt("v3_Id", str);
            jSONObject.putOpt("v3_err_msg", str2);
            ED.gb(jSONObject);
        } catch (Throwable unused) {
        }
    }

    private boolean gb(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.optInt("code") != 20000) {
                    return "success".equals(jSONObject.optString("message"));
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
