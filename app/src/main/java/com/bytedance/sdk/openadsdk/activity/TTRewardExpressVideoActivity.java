package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.view.MotionEvent;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.gb.YM;
import com.bytedance.sdk.openadsdk.component.reward.view.LQ;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.kf;
import com.bytedance.sdk.openadsdk.utils.oD;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean Wm() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void jK() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        lw();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public boolean gb(long j, boolean z) {
        LQ lq = this.pFY.lK;
        com.bytedance.sdk.openadsdk.gq.Czi czi = (lq == null || lq.gb() == null) ? new com.bytedance.sdk.openadsdk.gq.Czi() : this.pFY.lK.gb().getAdShowTime();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        gbVar.bwT.gb(gbVar.lK.pFY(), czi);
        HashMap map = new HashMap();
        LQ lq2 = this.pFY.lK;
        if (lq2 != null) {
            map.put("dynamic_show_type", Integer.valueOf(lq2.LQ()));
            JSONObject jSONObjectGb = this.pFY.lK.gb((JSONObject) null);
            if (jSONObjectGb != null) {
                Iterator<String> itKeys = jSONObjectGb.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectGb.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        this.pFY.bwT.gb(new ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.1
            boolean gb;

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb(long j2, int i) {
                if (this.gb) {
                    return;
                }
                this.gb = true;
                TTRewardExpressVideoActivity.this.gq.removeMessages(300);
                TTRewardExpressVideoActivity.this.eo();
                TTRewardExpressVideoActivity.this.pFY.bwT.gb(j2, j2);
                TTRewardExpressVideoActivity.this.pFY.lK.pFY(true);
                ((TTRewardVideoActivity) TTRewardExpressVideoActivity.this).pn = (int) (System.currentTimeMillis() / 1000);
                TTRewardExpressVideoActivity.this.lK();
                if (TTRewardExpressVideoActivity.this.pFY.pFY.HMo() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = TTRewardExpressVideoActivity.this.pFY;
                    if (gbVar2.ax) {
                        gbVar2.Wm.ax().ax(TTRewardExpressVideoActivity.this.pFY.pFY);
                        kf.pFY();
                    }
                }
                if (TTRewardExpressVideoActivity.this.pFY.pFY.HMo() == 21 && !TTRewardExpressVideoActivity.this.pFY.pFY.pn()) {
                    TTRewardExpressVideoActivity.this.pFY.pFY.gq(true);
                    TTRewardExpressVideoActivity.this.pFY.Xia.ZMn();
                }
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.Is && tTRewardExpressVideoActivity.pFY.lK.Is()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = TTRewardExpressVideoActivity.this.pFY;
                if (!gbVar3.ax) {
                    if (gbVar3.pFY.QLD()) {
                        if (TTRewardExpressVideoActivity.this.pFY.lK.LQ() == 1) {
                            TTRewardExpressVideoActivity.this.pFY.vA.ax();
                            return;
                        }
                        return;
                    } else {
                        if (!bwT.jK(TTRewardExpressVideoActivity.this.pFY.pFY)) {
                            TTRewardExpressVideoActivity.this.pFY.bwT.gb("skip", true);
                        }
                        TTRewardExpressVideoActivity.this.finish();
                        return;
                    }
                }
                if (gbVar3.pFY.QLD()) {
                    if (TTRewardExpressVideoActivity.this.pFY.lK.LQ() == 1) {
                        TTRewardExpressVideoActivity.this.pFY.vA.ax();
                    }
                } else {
                    TTRewardExpressVideoActivity.this.gb(false, 5);
                    if (bwT.jK(TTRewardExpressVideoActivity.this.pFY.pFY)) {
                        return;
                    }
                    TTRewardExpressVideoActivity.this.pFY.bwT.gb("skip", true);
                }
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void pFY(long j2, int i) {
                TTRewardExpressVideoActivity.this.gq.removeMessages(300);
                CJb cJb = TTRewardExpressVideoActivity.this.pFY.Xia.kf;
                if (cJb != null) {
                    cJb.LQ();
                }
                if (TTRewardExpressVideoActivity.this.pFY.bwT.cHk()) {
                    TTRewardExpressVideoActivity.this.CJb();
                    return;
                }
                TTRewardExpressVideoActivity.this.lK();
                TTRewardExpressVideoActivity.this.pFY.bwT.BPf();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = tTRewardExpressVideoActivity.pFY;
                if (gbVar2.ax) {
                    YM ym = gbVar2.bwT;
                    ym.gb(!ym.vA() ? 1 : 0, 2);
                    TTRewardExpressVideoActivity.this.gb(false, 3);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                TTRewardExpressVideoActivity.this.pFY.lK.gb(true);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb() {
                TTRewardExpressVideoActivity.this.gq.removeMessages(300);
                TTRewardExpressVideoActivity.this.eo();
                TTRewardExpressVideoActivity.this.lK();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = tTRewardExpressVideoActivity.pFY;
                if (gbVar2.ax) {
                    YM ym = gbVar2.bwT;
                    ym.gb(!ym.vA() ? 1 : 0, !TTRewardExpressVideoActivity.this.pFY.bwT.vA() ? 1 : 0);
                    TTRewardExpressVideoActivity.this.gb(false, 6);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                TTRewardExpressVideoActivity.this.pFY.bwT.BPf();
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = TTRewardExpressVideoActivity.this.pFY;
                if (!gbVar2.Bn && gbVar2.bwT.cHk()) {
                    TTRewardExpressVideoActivity.this.pFY.bwT.eo();
                }
                if (TTRewardExpressVideoActivity.this.pFY.LQ.get()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.gq.removeMessages(300);
                if (j2 != TTRewardExpressVideoActivity.this.pFY.bwT.Db()) {
                    TTRewardExpressVideoActivity.this.eo();
                }
                if (TTRewardExpressVideoActivity.this.pFY.bwT.cHk()) {
                    TTRewardExpressVideoActivity.this.pFY.bwT.gb(j2, j3);
                    int iZU = TTRewardExpressVideoActivity.this.pFY.pFY.zU();
                    boolean z2 = TTRewardExpressVideoActivity.this.pFY.lK.id() && iZU >= 0;
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                    long j4 = j2 / 1000;
                    tTRewardExpressVideoActivity.cHk = (int) (tTRewardExpressVideoActivity.pFY.bwT.UF() - j4);
                    int i = (int) j4;
                    if ((TTRewardExpressVideoActivity.this.pFY.CJb.get() || TTRewardExpressVideoActivity.this.pFY.Is.get()) && TTRewardExpressVideoActivity.this.pFY.bwT.cHk()) {
                        TTRewardExpressVideoActivity.this.pFY.bwT.eo();
                    }
                    TTRewardExpressVideoActivity.this.pFY.Xia.jK(i);
                    if (TTRewardExpressVideoActivity.this.pFY.bwT.gq()) {
                        oD oDVar = TTRewardExpressVideoActivity.this.id;
                        if (oDVar != null) {
                            oDVar.gb(j2);
                            return;
                        }
                        return;
                    }
                    oD oDVar2 = TTRewardExpressVideoActivity.this.id;
                    if (oDVar2 == null || !oDVar2.gb()) {
                        TTRewardExpressVideoActivity.this.pFY(j2, j3);
                        LQ lq3 = TTRewardExpressVideoActivity.this.pFY.lK;
                        if (lq3 != null && lq3.gb() != null) {
                            TTRewardExpressVideoActivity.this.pFY.lK.gb().setTime(String.valueOf(TTRewardExpressVideoActivity.this.cHk), i, 0, false);
                            TTRewardExpressVideoActivity.this.pFY.lK.gb().gb(j2, j3);
                        }
                        TTRewardExpressVideoActivity tTRewardExpressVideoActivity2 = TTRewardExpressVideoActivity.this;
                        int i2 = tTRewardExpressVideoActivity2.cHk;
                        if (i2 > 0) {
                            if (!z2) {
                                tTRewardExpressVideoActivity2.pFY.vA.gb(String.valueOf(i2), null);
                                return;
                            }
                            if (i < iZU) {
                                tTRewardExpressVideoActivity2.pFY.vA.gb(String.valueOf(i2), null);
                                return;
                            }
                            if (tTRewardExpressVideoActivity2.pFY.pFY.HMo() != 5 && TTRewardExpressVideoActivity.this.pFY.pFY.HMo() != 33) {
                                TTRewardExpressVideoActivity.this.pFY.gb(true);
                                TTRewardExpressVideoActivity tTRewardExpressVideoActivity3 = TTRewardExpressVideoActivity.this;
                                tTRewardExpressVideoActivity3.pFY.vA.gb(String.valueOf(tTRewardExpressVideoActivity3.cHk), TTAdDislikeToast.getSkipText());
                                TTRewardExpressVideoActivity.this.pFY.vA.jK(true);
                                return;
                            }
                            TTRewardExpressVideoActivity tTRewardExpressVideoActivity4 = TTRewardExpressVideoActivity.this;
                            tTRewardExpressVideoActivity4.pFY.vA.gb(String.valueOf(tTRewardExpressVideoActivity4.cHk), null);
                        }
                    }
                }
            }
        });
        boolean zGb = this.pFY.bwT.gb(j, z, map, this.ax);
        if (zGb && !z) {
            ((TTRewardVideoActivity) this).Db = (int) (System.currentTimeMillis() / 1000);
        }
        return zGb;
    }
}
