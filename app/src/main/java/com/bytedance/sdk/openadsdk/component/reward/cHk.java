package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.pFY;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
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
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
class cHk extends PAGInterstitialAd {
    private boolean Ofk;
    private com.bytedance.sdk.openadsdk.gb.ax.pFY ax;
    private final Context gb;
    private boolean id;
    private final com.bytedance.sdk.openadsdk.core.model.gb pFY;
    private final AtomicBoolean jK = new AtomicBoolean(false);
    private boolean cHk = false;
    private boolean gq = false;
    private final String Czi = lw.gb();

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    @Nullable
    public PAGRevenueInfo getPAGRevenueInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(@Nullable Activity activity, Map<String, Object> map) {
    }

    public void gb(boolean z) {
        this.cHk = z;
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
            CJb.ax("TTFullScreenVideoAdImpl", th.getMessage());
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
        mapZBj.put("adn_cid", this.pFY.cHk().Dy());
        return mapZBj;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.id) {
            return;
        }
        pst.gb(this.pFY.cHk(), d, str, str2);
        this.id = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.ax = new com.bytedance.sdk.openadsdk.component.ax.gb(pAGInterstitialAdInteractionCallback);
        gb(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.ax = new com.bytedance.sdk.openadsdk.component.ax.gb(pAGInterstitialAdInteractionListener);
        gb(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(Activity activity) {
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.gb gbVar = this.pFY;
        if (gbVar != null && gbVar.jK()) {
            final bwT bwtCHk = this.pFY.cHk();
            if (!com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwtCHk, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
                throw new IllegalStateException("Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd");
            }
            List<bwT> listGq = this.pFY.gq();
            if (listGq != null) {
                Iterator<bwT> it = listGq.iterator();
                while (it.hasNext()) {
                    IPMiBroadcastReceiver.gb(this.gb, it.next());
                }
            }
            if (!this.jK.get()) {
                this.jK.set(true);
                if (bwtCHk == null || (bwtCHk.hZZ() == null && bwtCHk.lbW() == null)) {
                    com.bytedance.sdk.openadsdk.gq.ax.gb(bwtCHk, "fullscreen_interstitial_ad", "materialMeta error ");
                    return;
                }
                Context contextGb = activity == null ? this.gb : activity;
                if (contextGb == null) {
                    contextGb = ZMn.gb();
                }
                Intent intent = Ofk.gb(this.pFY) ? new Intent(contextGb, (Class<?>) TTAdActivity.class) : gb(bwtCHk) ? com.bytedance.sdk.openadsdk.component.reward.pFY.Ofk.gb(bwtCHk) ? new Intent(contextGb, (Class<?>) TTInterstitialExpressActivity.class) : new Intent(contextGb, (Class<?>) TTFullScreenExpressVideoActivity.class) : com.bytedance.sdk.openadsdk.component.reward.pFY.Ofk.gb(bwtCHk) ? new Intent(contextGb, (Class<?>) TTInterstitialActivity.class) : new Intent(contextGb, (Class<?>) TTFullScreenVideoActivity.class);
                intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
                com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(intent, activity, this.gq, this.pFY, this.Czi);
                intent.putExtra("is_verity_playable", this.cHk);
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    ixo.gb().gb(this.ax);
                    this.ax = null;
                }
                final boolean z = com.bytedance.sdk.openadsdk.eo.gb.gb("start_activity_async", 0) == 1;
                if (z) {
                    com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.component.reward.cHk.1
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            gbVar2.pFY("start_activity");
                            gbVar2.gq("fullscreen_interstitial_ad");
                            return gbVar2;
                        }
                    });
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.bytedance.sdk.component.utils.pFY.gb(contextGb, intent, new pFY.InterfaceC0231pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.cHk.2
                    @Override // com.bytedance.sdk.component.utils.pFY.InterfaceC0231pFY
                    public void gb() {
                        if (cHk.this.cHk) {
                            try {
                                com.bytedance.sdk.openadsdk.kf.ax.gb().gb(bwtCHk.hZZ().Rct());
                            } catch (Throwable unused) {
                            }
                        }
                        if (z) {
                            com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.component.reward.cHk.2.1
                                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                    gbVar2.pFY("start_activity");
                                    gbVar2.gq("fullscreen_interstitial_ad");
                                    return gbVar2;
                                }
                            });
                            final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            com.bytedance.sdk.openadsdk.kf.ax.gb("start_activity_action", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.cHk.2.2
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
                        if (cHk.this.cHk) {
                            try {
                                com.bytedance.sdk.openadsdk.kf.ax.gb().gb(bwtCHk.hZZ().Rct(), -1, th != null ? th.getMessage() : "playable tool error open");
                            } catch (Throwable unused) {
                            }
                        }
                        com.bytedance.sdk.openadsdk.gq.ax.gb(bwtCHk, "fullscreen_interstitial_ad", "activity start  fail ");
                        if (z) {
                            com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.component.reward.cHk.2.3
                                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                    gbVar2.pFY("start_activity");
                                    gbVar2.gq("fullscreen_interstitial_ad");
                                    return gbVar2;
                                }
                            });
                        }
                    }
                }, true);
                gb.gb(this.pFY.cHk(), this.gq, false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.Ofk) {
            return;
        }
        pst.gb(this.pFY.cHk(), d);
        this.Ofk = true;
    }

    public cHk(Context context, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        this.gb = context;
        this.pFY = gbVar;
    }

    public void gb() {
        if (this.jK.get()) {
            return;
        }
        this.gq = true;
    }

    private static boolean gb(bwT bwt) {
        if (bwt == null) {
            return false;
        }
        return bwt.jK();
    }

    private void gb(final int i) {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("FullScreen_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.cHk.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.gb gbVarGb = com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb();
                    if (i == 1 && cHk.this.ax != null) {
                        com.bytedance.sdk.openadsdk.multipro.aidl.pFY.ax axVar = new com.bytedance.sdk.openadsdk.multipro.aidl.pFY.ax(cHk.this.ax);
                        IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(gbVarGb.gb(1));
                        if (iListenerManagerAsInterface != null) {
                            try {
                                iListenerManagerAsInterface.registerFullVideoListener(cHk.this.Czi, axVar);
                            } catch (RemoteException e) {
                                CJb.ax("TTFullScreenVideoAdImpl", e.getMessage());
                            }
                        }
                    }
                }
            }, 5);
        }
    }
}
