package com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax {
    private static final ax gq = new ax();
    private final Map<String, PAGMAdapter> gb = new ConcurrentHashMap();
    private final Map<String, PAGMAdapter> pFY = new ConcurrentHashMap();
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk> ax = new ConcurrentHashMap();

    public static ax gb() {
        return gq;
    }

    public JSONObject ax() {
        JSONObject jSONObject = new JSONObject();
        for (String str : com.bytedance.sdk.openadsdk.mediation.gb.pFY.gb()) {
            try {
                jSONObject.put(str, gq(str));
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public synchronized PAGMAdapter pFY(String str) {
        PAGMAdapter pAGMAdapter;
        Throwable th;
        PAGMAdapter pAGMAdapterCHk = null;
        try {
            pAGMAdapter = this.pFY.get(str);
            if (pAGMAdapter == null) {
                try {
                    synchronized (this) {
                        try {
                            pAGMAdapterCHk = this.pFY.get(str);
                            if (pAGMAdapterCHk == null) {
                                try {
                                    pAGMAdapterCHk = cHk(str);
                                    if (pAGMAdapterCHk != null) {
                                        this.pFY.put(str, pAGMAdapterCHk);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            pAGMAdapter = pAGMAdapterCHk;
                        } catch (Throwable th3) {
                            PAGMAdapter pAGMAdapter2 = pAGMAdapter;
                            th = th3;
                            pAGMAdapterCHk = pAGMAdapter2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    pAGMAdapterCHk = pAGMAdapter;
                    com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "get adapter by: ", str, " errorMsg: ", th);
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(str, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(1, th.getMessage()));
                    pAGMAdapter = pAGMAdapterCHk;
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
        return pAGMAdapter;
    }

    public synchronized PAGMAdapter gb(String str) {
        PAGMAdapter pAGMAdapter;
        Throwable th;
        PAGMAdapter pAGMAdapterCHk = null;
        try {
            pAGMAdapter = this.gb.get(str);
            if (pAGMAdapter == null) {
                try {
                    synchronized (this) {
                        try {
                            pAGMAdapterCHk = this.gb.get(str);
                            if (pAGMAdapterCHk == null) {
                                try {
                                    pAGMAdapterCHk = cHk(str);
                                    if (pAGMAdapterCHk != null) {
                                        this.gb.put(str, pAGMAdapterCHk);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            pAGMAdapter = pAGMAdapterCHk;
                        } catch (Throwable th3) {
                            PAGMAdapter pAGMAdapter2 = pAGMAdapter;
                            th = th3;
                            pAGMAdapterCHk = pAGMAdapter2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    pAGMAdapterCHk = pAGMAdapter;
                    com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "get adapter by: ", str, " errorMsg: ", th);
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(str, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(1, th.getMessage()));
                    pAGMAdapter = pAGMAdapterCHk;
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
        return pAGMAdapter;
    }

    private PAGMAdapter cHk(String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarPFY = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().pFY(str);
        String strGb = "";
        boolean z = false;
        if (gbVarPFY != null) {
            try {
                String strPFY = gbVarPFY.ax().pFY();
                if (!TextUtils.isEmpty(strPFY)) {
                    Class.forName(strPFY);
                    z = true;
                    strGb = strPFY;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        if (!z) {
            strGb = com.bytedance.sdk.openadsdk.mediation.gb.pFY.gb(str);
        }
        return (PAGMAdapter) Class.forName(strGb).newInstance();
    }

    public String gq(String str) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk chkJK;
        if (TextUtils.isEmpty(str) || (chkJK = jK(str)) == null) {
            return "0.0.0.0";
        }
        return chkJK.pFY();
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk jK(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk chk = this.ax.get(str);
        if (chk != null) {
            return chk;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk chk2 = new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk(str);
        this.ax.put(str, chk2);
        return chk2;
    }

    public String ax(String str) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk chkJK;
        return (TextUtils.isEmpty(str) || (chkJK = jK(str)) == null) ? "0.0.0.0" : chkJK.gb();
    }

    public JSONObject pFY() {
        JSONObject jSONObject = new JSONObject();
        for (String str : com.bytedance.sdk.openadsdk.mediation.gb.pFY.gb()) {
            try {
                jSONObject.put(str, ax(str));
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
            }
        }
        return jSONObject;
    }

    public void gb(String str, JSONObject jSONObject) {
        int i;
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk chkJK = jK(str);
        int i2 = 0;
        String str2 = "";
        if (chkJK != null) {
            int iAx = chkJK.ax();
            com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVarGq = chkJK.gq();
            if (gbVarGq != null) {
                i2 = gbVarGq.gb;
                str2 = gbVarGq.pFY;
            }
            i = i2;
            i2 = iAx;
        } else {
            i = 0;
        }
        try {
            jSONObject.putOpt("init_status", Integer.valueOf(i2));
            jSONObject.putOpt("init_error_code", Integer.valueOf(i));
            jSONObject.putOpt("init_error_msg", str2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq(PAGMUserInfoForSegment.TAG, th.getMessage());
        }
    }
}
