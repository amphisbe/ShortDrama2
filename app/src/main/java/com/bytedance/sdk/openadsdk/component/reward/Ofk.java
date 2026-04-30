package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.pFY;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.bytedance.sdk.openadsdk.utils.pst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
class Ofk extends PAGRewardedAd {
    private boolean LQ;
    private final AdSlot ax;
    private boolean cHk;
    private final Context gb;
    private final boolean gq;
    private boolean id;
    private com.bytedance.sdk.openadsdk.gb.jK.gb jK;
    private final com.bytedance.sdk.openadsdk.core.model.gb pFY;
    private final AtomicBoolean Czi = new AtomicBoolean(false);
    private final String Ofk = lw.gb();

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity activity) {
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.gb gbVar = this.pFY;
        if (gbVar != null && gbVar.jK()) {
            final bwT bwtCHk = this.pFY.cHk();
            if (!com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwtCHk, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
                throw new IllegalStateException("Cannot be called in a child thread —— TTRewardVideoAd.showRewardVideoAd");
            }
            List<bwT> listGq = this.pFY.gq();
            if (listGq != null) {
                Iterator<bwT> it = listGq.iterator();
                while (it.hasNext()) {
                    IPMiBroadcastReceiver.gb(this.gb, it.next());
                }
            }
            if (this.Czi.compareAndSet(false, true)) {
                if (bwtCHk == null || bwtCHk.hZZ() == null) {
                    com.bytedance.sdk.openadsdk.gq.ax.gb(bwtCHk, "fullscreen_interstitial_ad", "materialMeta error ");
                    return;
                }
                Context contextGb = activity == null ? this.gb : activity;
                if (contextGb == null) {
                    contextGb = ZMn.gb();
                }
                Intent intent = gb(this.pFY) ? new Intent(contextGb, (Class<?>) TTAdActivity.class) : gb(bwtCHk) ? new Intent(contextGb, (Class<?>) TTRewardExpressVideoActivity.class) : new Intent(contextGb, (Class<?>) TTRewardVideoActivity.class);
                com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(intent, activity, this.cHk, this.pFY, this.Ofk);
                intent.putExtra("media_extra", this.ax.getMediaExtra());
                intent.putExtra("user_id", this.ax.getUserID());
                intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    ixo.gb().gb(this.jK);
                    this.jK = null;
                }
                final boolean z = com.bytedance.sdk.openadsdk.eo.gb.gb("start_activity_async", 0) == 1;
                if (z) {
                    com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ofk.1
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            gbVar2.pFY("start_activity");
                            gbVar2.gq("rewarded_video");
                            return gbVar2;
                        }
                    });
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.bytedance.sdk.component.utils.pFY.gb(contextGb, intent, new pFY.InterfaceC0231pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ofk.2
                    @Override // com.bytedance.sdk.component.utils.pFY.InterfaceC0231pFY
                    public void gb() {
                        if (z) {
                            com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ofk.2.1
                                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                    gbVar2.pFY("start_activity");
                                    gbVar2.gq("rewarded_video");
                                    return gbVar2;
                                }
                            });
                            final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            com.bytedance.sdk.openadsdk.kf.ax.gb("start_activity_action", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ofk.2.2
                                @Override // com.bytedance.sdk.openadsdk.kf.pFY
                                public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("duration", jElapsedRealtime2);
                                    return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("start_activity_action").pFY(jSONObject.toString());
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.sdk.component.utils.pFY.InterfaceC0231pFY
                    public void gb(Throwable th) {
                        com.bytedance.sdk.openadsdk.gq.ax.gb(bwtCHk, "fullscreen_interstitial_ad", "activity start  fail ");
                        if (z) {
                            com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ofk.2.3
                                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                    gbVar2.pFY("start_activity");
                                    gbVar2.gq("rewarded_video");
                                    return gbVar2;
                                }
                            });
                        }
                    }
                }, true);
                gb.gb(this.pFY.cHk(), this.cHk, true);
            }
        }
    }

    public void gb() {
        if (this.Czi.get()) {
            return;
        }
        this.cHk = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVar = this.pFY;
        if (gbVar == null || gbVar.cHk() == null || this.pFY.cHk().ZBj() == null) {
            return null;
        }
        try {
            return this.pFY.cHk().ZBj().get(str);
        } catch (Throwable th) {
            CJb.ax("TTRewardVideoAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.gb gbVar = this.pFY;
        if (gbVar == null || gbVar.cHk() == null) {
            return null;
        }
        Map<String, Object> mapZBj = this.pFY.cHk().ZBj();
        if (mapZBj == null) {
            mapZBj = new HashMap<>();
        }
        mapZBj.put("is_cache", Boolean.valueOf(this.gq));
        mapZBj.put("adn_cid", this.pFY.cHk().Dy());
        return mapZBj;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.LQ) {
            return;
        }
        pst.gb(this.pFY.cHk(), d, str, str2);
        this.LQ = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.jK = new id(pAGRewardedAdInteractionCallback);
        gb(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.jK = new id(pAGRewardedAdInteractionListener);
        gb(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.id) {
            return;
        }
        pst.gb(this.pFY.cHk(), d);
        this.id = true;
    }

    public Ofk(Context context, com.bytedance.sdk.openadsdk.core.model.gb gbVar, AdSlot adSlot, boolean z) {
        this.gb = context;
        this.pFY = gbVar;
        this.ax = adSlot;
        this.gq = z;
    }

    private static boolean gb(bwT bwt) {
        if (bwt == null) {
            return false;
        }
        return bwt.jK();
    }

    private void gb(final int i) {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("Reward_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.Ofk.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.gb gbVarGb = com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb();
                    if (i == 0 && Ofk.this.jK != null) {
                        com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gq gqVar = new com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gq(Ofk.this.jK);
                        IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(gbVarGb.gb(0));
                        if (iListenerManagerAsInterface != null) {
                            try {
                                iListenerManagerAsInterface.registerRewardVideoListener(Ofk.this.Ofk, gqVar);
                            } catch (RemoteException e) {
                                CJb.ax("TTRewardVideoAdImpl", e.getMessage());
                            }
                        }
                    }
                }
            }, 5);
        }
    }

    public static boolean gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        bwT bwtCHk;
        if (gbVar == null || (bwtCHk = gbVar.cHk()) == null || com.bytedance.sdk.openadsdk.core.model.CJb.ax(bwtCHk)) {
            return false;
        }
        if (bwtCHk.iwK()) {
            return true;
        }
        try {
            String strGb = com.bytedance.sdk.openadsdk.eo.gb.gb("rviv_new_arch", (String) null);
            if (TextUtils.isEmpty(strGb)) {
                return false;
            }
            JSONArray jSONArray = new JSONArray(strGb);
            for (int i = 0; i < jSONArray.length(); i++) {
                int i2 = jSONArray.getInt(i);
                if (bwT.HMo(bwtCHk.HMo())) {
                    if (bwtCHk.iwK() && bwtCHk.HMo() == i2) {
                        return true;
                    }
                } else if (bwtCHk.HMo() == i2) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity activity, Map<String, Object> map) {
        show(activity);
    }
}
