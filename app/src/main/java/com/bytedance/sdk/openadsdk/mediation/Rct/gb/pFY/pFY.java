package com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq;
import com.facebook.login.widget.ToolTipPopup;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY {
    private ax Db;
    private Is Rct;
    private InterfaceC0313pFY YM;
    private com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb cHk;
    private int gb;
    private String kf;
    private int pFY;
    private long pn;
    private boolean ax = false;
    private boolean gq = false;
    private long jK = -1;
    private boolean Czi = false;
    private boolean Ofk = false;
    private boolean id = true;
    private int LQ = -1;
    private String Is = "";

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pFY.this.ax) {
                jK.gb("SS_REWARD_VERIFY", "-==-Verify back in, has been destroy, directly return");
                return;
            }
            pFY.this.Czi = true;
            if (pFY.this.cHk != null) {
                if (pFY.this.YM == null || pFY.this.Ofk) {
                    return;
                }
                jK.gb("SS_REWARD_VERIFY", "-==-Verify back-in, there are already results, and directly call back to developers");
                pFY.this.Ofk = true;
                pFY.this.YM.gb(pFY.this.cHk);
                return;
            }
            if (pFY.this.jK == -1) {
                jK.gb("SS_REWARD_VERIFY", "-==-Verify back in, come in to initiate a request");
                pFY.this.jK = SystemClock.elapsedRealtime();
                if (pFY.this.id) {
                    pFY.this.jK();
                } else {
                    jK.gb("SS_REWARD_VERIFY", "-==-Verify recovery in and prepare for the request, but you can't try");
                }
            } else if (SystemClock.elapsedRealtime() - pFY.this.jK > 2000) {
                jK.gb("SS_REWARD_VERIFY", "-==-Verify back in, and then come in but greater than 2s, initiate a request");
                if (pFY.this.id) {
                    pFY.this.jK();
                } else {
                    jK.gb("SS_REWARD_VERIFY", "-==-Verify recovery in and prepare for the request, but you can't try");
                }
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (pFY.this.ax) {
                        jK.gb("SS_REWARD_VERIFY", "-==-Verify's backwide pockets, have been destroy, directly return");
                        return;
                    }
                    if (pFY.this.YM == null || pFY.this.Ofk) {
                        return;
                    }
                    jK.gb("SS_REWARD_VERIFY", "-==-Verify call back to the bottom, giving the developer Verify call back");
                    pFY.this.Ofk = true;
                    com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY.1.1.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                        public boolean gb() {
                            return false;
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                        public float pFY() {
                            return 0.0f;
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                        public String ax() {
                            return "";
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                        public Map<String, Object> gq() {
                            HashMap map = new HashMap();
                            map.put("isGroMoreServerSideVerify", Boolean.TRUE);
                            map.put("transId", pFY.this.kf);
                            map.put("reason", 0);
                            Object obj = "";
                            if (pFY.this.Rct != null && pFY.this.Rct.pFY() != null) {
                                obj = pFY.this.Rct.pFY().get("media_extra");
                            }
                            map.put("media_extra", obj);
                            map.put("errorCode", Integer.valueOf(pFY.this.LQ));
                            map.put("errorMsg", pFY.this.Is);
                            return map;
                        }
                    };
                    InterfaceC0313pFY interfaceC0313pFY = pFY.this.YM;
                    if (pFY.this.cHk != null) {
                        gbVar = pFY.this.cHk;
                    }
                    interfaceC0313pFY.gb(gbVar);
                }
            }, 3000L);
        }
    }

    public class gb implements Runnable {
        private final int pFY;

        public gb(int i) {
            this.pFY = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pFY.this.cHk != null || pFY.this.Ofk || !pFY.this.id || pFY.this.ax || pFY.this.gq) {
                return;
            }
            jK.gb("SS_REWARD_VERIFY", "--==-- ServerSide reward verify for the " + this.pFY + "th retry request");
            pFY.this.jK();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY$pFY, reason: collision with other inner class name */
    public interface InterfaceC0313pFY {
        void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb gbVar);
    }

    private String cHk() {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", "android");
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_id", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK());
            jSONObject.put("play_start_ts", this.pn);
            jSONObject.put("play_end_ts", System.currentTimeMillis());
            if (TextUtils.isEmpty(this.kf)) {
                string = UUID.randomUUID().toString();
                this.kf = string;
            } else {
                string = this.kf;
            }
            jSONObject.put("trans_id", string);
            Is is = this.Rct;
            Object obj = "";
            jSONObject.put("prime_rit", is != null ? is.jK() : "");
            ax axVar = this.Db;
            jSONObject.put("adn_rit", axVar != null ? axVar.jK().pFY() : "");
            ax axVar2 = this.Db;
            jSONObject.put("adn_name", axVar2 != null ? axVar2.jK().gb() : "");
            jSONObject.put("reward_name", "");
            jSONObject.put("reward_amount", 0);
            Is is2 = this.Rct;
            if (is2 != null && is2.pFY() != null) {
                obj = this.Rct.pFY().get("media_extra");
            }
            jSONObject.put("media_extra", obj);
        } catch (JSONException unused) {
        }
        return com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(jSONObject).toString();
    }

    private void gq() {
        jK.gb("SS_REWARD_VERIFY", "-==-Showlisten to come in, start timing");
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY.3
            @Override // java.lang.Runnable
            public void run() {
                if (pFY.this.jK != -1 || pFY.this.ax || pFY.this.gq) {
                    jK.gb("SS_REWARD_VERIFY", "--==-- showListen has timed out, has been destroyed, or skipped, or is later than complete/verify callback, return directly");
                    return;
                }
                jK.gb("SS_REWARD_VERIFY", "-==-Showlisten timing to time, initiate a request");
                pFY.this.jK();
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(pFY.this.new gb(1), 3000L);
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(pFY.this.new gb(2), ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(pFY.this.new gb(3), 9000L);
            }
        }, this.gb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jK() {
        com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK jKVarPFY = com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().pFY().pFY();
        jKVarPFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.ax.gq());
        String strPFY = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().pFY();
        if (!TextUtils.isEmpty(strPFY)) {
            jKVarPFY.gb("X-Tt-Env", strPFY);
            jKVarPFY.gb("x-use-ppe", "1");
        }
        jKVarPFY.gb("User-Agent", com.bytedance.sdk.openadsdk.mediation.ax.pFY.gb);
        jKVarPFY.pFY(cHk());
        jKVarPFY.gb(new com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY.4
            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
            public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy, final com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax axVar) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        pFY.this.gb(axVar);
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
            public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy, final IOException iOException) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY.4.2
                    @Override // java.lang.Runnable
                    public void run() {
                        jK.gb("SS_REWARD_VERIFY", "--==-- ServerSide verify http error: " + iOException.toString());
                    }
                });
            }
        });
    }

    public pFY(gq gqVar) {
        this.gb = gqVar.Rct();
        this.pFY = gqVar.Db();
        if (this.gb < 0) {
            this.gb = 15000;
        }
    }

    public void ax() {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY.5
            @Override // java.lang.Runnable
            public void run() {
                pFY.this.ax = true;
            }
        });
    }

    public void pFY() {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().post(new AnonymousClass1());
    }

    public boolean gb() {
        boolean z = this.pFY == 1;
        jK.gb("SS_REWARD_VERIFY", "-==-Judging whether the M server-side incentive verification is opened:".concat(String.valueOf(z)));
        return z;
    }

    public void gb(Is is, ax axVar) {
        this.pn = System.currentTimeMillis();
        this.Rct = is;
        this.Db = axVar;
        gq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax axVar) {
        if (!this.ax) {
            if (axVar == null) {
                jK.gb("SS_REWARD_VERIFY", "--==-- ServerSide verify netResponse is null");
                return;
            }
            try {
                JSONObject jSONObjectPFY = com.bytedance.sdk.openadsdk.mediation.Is.pFY.pFY(PangleNetworkBridge.jsonObjectInit(axVar.gb()));
                try {
                    if (jSONObjectPFY != null) {
                        jK.gb("SS_REWARD_VERIFY", "--==-- responseBodyData: ".concat(String.valueOf(jSONObjectPFY)));
                        final boolean zOptBoolean = jSONObjectPFY.optBoolean("verify");
                        this.LQ = jSONObjectPFY.optInt("code");
                        this.Is = jSONObjectPFY.optString("err_msg", "");
                        JSONObject jSONObject = jSONObjectPFY.getJSONObject("data");
                        final int i = jSONObject.getInt("reason");
                        final String strOptString = jSONObject.optString("reward_name");
                        final int iOptInt = jSONObject.optInt("reward_amount");
                        jK.gb("SS_REWARD_VERIFY", "isVerify=" + zOptBoolean + ", errorCode=" + this.LQ + ", reason=" + i + ", rewardName=" + strOptString + ", rewardAmount=" + iOptInt);
                        this.cHk = new com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY.2
                            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                            public String ax() {
                                return strOptString;
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                            public boolean gb() {
                                return zOptBoolean;
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                            public Map<String, Object> gq() {
                                HashMap map = new HashMap();
                                map.put("isGroMoreServerSideVerify", Boolean.TRUE);
                                map.put("transId", pFY.this.kf);
                                map.put("reason", Integer.valueOf(i));
                                Object obj = "";
                                if (pFY.this.Rct != null && pFY.this.Rct.pFY() != null) {
                                    obj = pFY.this.Rct.pFY().get("media_extra");
                                }
                                map.put("media_extra", obj);
                                map.put("errorCode", Integer.valueOf(pFY.this.LQ));
                                map.put("errorMsg", pFY.this.Is);
                                return map;
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                            public float pFY() {
                                return iOptInt;
                            }
                        };
                        this.id = false;
                        int i2 = this.LQ;
                        if ((i2 == 0 || i2 == 20000) && this.Czi && this.YM != null && !this.Ofk) {
                            jK.gb("SS_REWARD_VERIFY", "-==-Verify interface requests back, call back to developer verFy");
                            this.Ofk = true;
                            this.YM.gb(this.cHk);
                            return;
                        }
                        return;
                    }
                    jK.gb("SS_REWARD_VERIFY", "--==-- ServerSide verify responseBodyData is null");
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
            }
        }
    }

    public void gb(InterfaceC0313pFY interfaceC0313pFY) {
        this.YM = interfaceC0313pFY;
    }
}
