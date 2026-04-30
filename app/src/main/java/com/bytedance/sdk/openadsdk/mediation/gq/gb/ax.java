package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.facebook.login.widget.ToolTipPopup;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax {
    private com.bytedance.sdk.openadsdk.mediation.ax.ax Db;
    private com.bytedance.sdk.openadsdk.mediation.pFY.ax Rct;
    private pFY YM;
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

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.gq.gb.ax$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ax.this.ax) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Verify back in, has been destroy, directly return");
                return;
            }
            ax.this.Czi = true;
            if (ax.this.cHk != null) {
                if (ax.this.YM == null || ax.this.Ofk) {
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Verify back-in, there are already results, and directly call back to developers");
                ax.this.Ofk = true;
                ax.this.YM.gb(ax.this.cHk);
                return;
            }
            if (ax.this.jK == -1) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Verify back in, come in to initiate a request");
                ax.this.jK = SystemClock.elapsedRealtime();
                if (ax.this.id) {
                    ax.this.jK();
                } else {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Verify recovery in and prepare for the request, but you can't try");
                }
            } else if (SystemClock.elapsedRealtime() - ax.this.jK > 2000) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Verify back in, and then come in but greater than 2s, initiate a request");
                if (ax.this.id) {
                    ax.this.jK();
                } else {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Verify recovery in and prepare for the request, but you can't try");
                }
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.ax.2.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ax.this.ax) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Verify's backwide pockets, have been destroy, directly return");
                        return;
                    }
                    if (ax.this.YM == null || ax.this.Ofk) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Verify call back to the bottom, giving the developer Verify call back");
                    ax.this.Ofk = true;
                    com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.ax.2.1.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                        public boolean gb() {
                            return false;
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                        public String ax() {
                            return ax.this.Rct != null ? ax.this.Rct.ED() : "";
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                        public Map<String, Object> gq() {
                            HashMap map = new HashMap();
                            map.put("isGroMoreServerSideVerify", Boolean.TRUE);
                            map.put("transId", ax.this.kf);
                            map.put("reason", 0);
                            String str = "";
                            if (ax.this.Rct != null && ax.this.Rct.lw() != null) {
                                str = ax.this.Rct.lw().get("media_extra");
                            }
                            map.put("media_extra", str);
                            map.put("errorCode", Integer.valueOf(ax.this.LQ));
                            map.put("errorMsg", ax.this.Is);
                            return map;
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb
                        public float pFY() {
                            if (ax.this.Rct != null) {
                                return ax.this.Rct.bwT();
                            }
                            return 0.0f;
                        }
                    };
                    pFY pfy = ax.this.YM;
                    if (ax.this.cHk != null) {
                        gbVar = ax.this.cHk;
                    }
                    pfy.gb(gbVar);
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
            if (ax.this.cHk != null || ax.this.Ofk || !ax.this.id || ax.this.ax || ax.this.gq) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "--==-- ServerSide reward verify for the " + this.pFY + "th retry request");
            ax.this.jK();
        }
    }

    public interface pFY {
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
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar = this.Rct;
            String str = "";
            jSONObject.put("prime_rit", axVar != null ? axVar.kf() : "");
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = this.Db;
            jSONObject.put("adn_rit", axVar2 != null ? axVar2.lw() : "");
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 = this.Db;
            jSONObject.put("adn_name", axVar3 != null ? axVar3.BPf() : "");
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar4 = this.Rct;
            jSONObject.put("reward_name", axVar4 != null ? axVar4.ED() : "");
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar5 = this.Rct;
            jSONObject.put("reward_amount", axVar5 != null ? axVar5.bwT() : 0);
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar6 = this.Rct;
            if (axVar6 != null && axVar6.lw() != null) {
                str = this.Rct.lw().get("media_extra");
            }
            jSONObject.put("media_extra", str);
        } catch (JSONException unused) {
        }
        return com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(jSONObject).toString();
    }

    private void gq() {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Showlisten to come in, start timing");
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.ax.4
            @Override // java.lang.Runnable
            public void run() {
                if (ax.this.jK != -1 || ax.this.ax || ax.this.gq) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "--==-- showListen has timed out, has been destroyed, or skipped, or is later than complete/verify callback, return directly");
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Showlisten timing to time, initiate a request");
                ax.this.jK();
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(ax.this.new gb(1), 3000L);
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(ax.this.new gb(2), ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(ax.this.new gb(3), 9000L);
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
        jKVarPFY.gb(new com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.ax.5
            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
            public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy, final com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax axVar) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.ax.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ax.this.gb(axVar);
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
            public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy, final IOException iOException) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.ax.5.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "--==-- ServerSide verify http error: " + iOException.toString());
                    }
                });
            }
        });
    }

    public ax(String str) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVarGb;
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq gqVarAx = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax();
        if (gqVarAx != null && (jKVarGb = gqVarAx.gb(str)) != null) {
            this.gb = jKVarGb.MW();
            this.pFY = jKVarGb.nU();
        }
        if (this.gb < 0) {
            this.gb = 15000;
        }
    }

    public void ax() {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new AnonymousClass2());
    }

    public void pFY() {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.ax.1
            @Override // java.lang.Runnable
            public void run() {
                ax.this.ax = true;
            }
        });
    }

    public boolean gb() {
        boolean z = this.pFY == 1;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Judging whether the M server-side incentive verification is opened:".concat(String.valueOf(z)));
        return z;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2) {
        this.pn = System.currentTimeMillis();
        this.Rct = axVar;
        this.Db = axVar2;
        gq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax axVar) {
        if (!this.ax) {
            if (axVar == null) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "--==-- ServerSide verify netResponse is null");
                return;
            }
            try {
                JSONObject jSONObjectPFY = com.bytedance.sdk.openadsdk.mediation.Is.pFY.pFY(PangleNetworkBridge.jsonObjectInit(axVar.gb()));
                try {
                    if (jSONObjectPFY != null) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "--==-- responseBodyData: ".concat(String.valueOf(jSONObjectPFY)));
                        final boolean zOptBoolean = jSONObjectPFY.optBoolean("verify");
                        this.LQ = jSONObjectPFY.optInt("code");
                        this.Is = jSONObjectPFY.optString("err_msg", "");
                        JSONObject jSONObject = jSONObjectPFY.getJSONObject("data");
                        final int i = jSONObject.getInt("reason");
                        final String strOptString = jSONObject.optString("reward_name");
                        final int iOptInt = jSONObject.optInt("reward_amount");
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "isVerify=" + zOptBoolean + ", errorCode=" + this.LQ + ", reason=" + i + ", rewardName=" + strOptString + ", rewardAmount=" + iOptInt);
                        this.cHk = new com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.ax.3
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
                                map.put("transId", ax.this.kf);
                                map.put("reason", Integer.valueOf(i));
                                String str = "";
                                if (ax.this.Rct != null && ax.this.Rct.lw() != null) {
                                    str = ax.this.Rct.lw().get("media_extra");
                                }
                                map.put("media_extra", str);
                                map.put("errorCode", Integer.valueOf(ax.this.LQ));
                                map.put("errorMsg", ax.this.Is);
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
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "-==-Verify interface requests back, call back to developer verFy");
                            this.Ofk = true;
                            this.YM.gb(this.cHk);
                            return;
                        }
                        return;
                    }
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("SS_REWARD_VERIFY", "--==-- ServerSide verify responseBodyData is null");
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
            }
        }
    }

    public void gb(pFY pfy) {
        this.YM = pfy;
    }
}
