package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.component.utils.lK;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.core.CJb;
import com.bytedance.sdk.openadsdk.core.Db.ax.gb;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.eo;
import com.bytedance.sdk.openadsdk.core.model.Wm;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class jK {
    private static volatile jK gb;
    private com.bytedance.sdk.component.Ofk.Ofk jK;
    private final Context pFY;
    private final AtomicBoolean ax = new AtomicBoolean(false);
    private final List<ax> gq = Collections.synchronizedList(new ArrayList());
    private final lK.gb cHk = new lK.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.2
        @Override // com.bytedance.sdk.component.utils.lK.gb
        public void gb(Context context, Intent intent, boolean z, int i) {
            if (z) {
                if (jK.this.jK == null) {
                    jK jKVar = jK.this;
                    jKVar.jK = new com.bytedance.sdk.openadsdk.component.reward.pFY("fsv net connect task", jKVar.gq);
                }
                com.bytedance.sdk.component.utils.id.gb().post(jK.this.jK);
            }
        }
    };

    public static class ax extends com.bytedance.sdk.component.Ofk.Ofk {
        final com.bytedance.sdk.openadsdk.core.model.gb ax;
        final bwT gb;
        final AdSlot pFY;

        public ax(bwT bwt, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
            super("Fullscreen Task");
            this.gb = bwt;
            this.pFY = adSlot;
            this.ax = gbVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            bwT bwt = this.gb;
            if (bwt == null || bwt.hZZ() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(this.gb.Wa()).gb(), this.gb);
            pfyGb.gb("material_meta", this.gb);
            pfyGb.gb("ad_slot", this.pFY);
            com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(pfyGb, new com.bykv.vk.openvk.gb.gb.gb.jK.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.ax.1
                @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i, String str) {
                }

                @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i) {
                    gq gqVarGb = gq.gb(ZMn.gb());
                    ax axVar2 = ax.this;
                    gqVarGb.gb(axVar2.pFY, axVar2.ax);
                }
            });
        }
    }

    public static class gb implements PAGInterstitialAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.gb ax;
        private final Context gb;
        private final PAGInterstitialAdLoadListener gq;
        private final boolean jK;
        private final AdSlot pFY;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            jK.gb(this.gb).gb(this.pFY, this.ax, this.gq, pAGInterstitialAd, this.jK);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
        public void onError(int i, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = this.gq;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i, str);
            }
        }

        public gb(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.gb gbVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, boolean z) {
            this.gb = context;
            this.pFY = adSlot;
            this.ax = gbVar;
            this.gq = pAGInterstitialAdLoadListener;
            this.jK = z;
        }
    }

    public static class pFY implements PAGInterstitialAdLoadListener {
        private final AtomicInteger ax;
        private final PAGInterstitialAdLoadListener gb;
        private final com.bytedance.sdk.openadsdk.core.model.gb gq;
        private final AtomicBoolean pFY;

        private pFY(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
            this.pFY = new AtomicBoolean(false);
            this.gb = pAGInterstitialAdLoadListener;
            this.gq = gbVar;
            this.ax = new AtomicInteger(gb());
        }

        private int gb() {
            if (!this.gq.jK()) {
                return 0;
            }
            int i = 0;
            for (int i2 = 0; i2 < this.gq.gq().size(); i2++) {
                bwT bwt = this.gq.gq().get(i2);
                if (bwt != null && !ixo.ax(bwt) && bwt.hZZ() != null) {
                    i++;
                }
            }
            return i;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
        public void onError(int i, String str) {
            if (this.ax.decrementAndGet() > 0 || !this.pFY.compareAndSet(false, true)) {
                return;
            }
            this.gb.onError(i, str);
            com.bytedance.sdk.openadsdk.kf.ax.gb("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.pFY.1
                @Override // com.bytedance.sdk.openadsdk.kf.pFY
                @Nullable
                public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", pFY.this.gq.pFY());
                    return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("choose_ad_load_error").pFY(jSONObject.toString());
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.ax.decrementAndGet();
            if (this.gb == null || !this.pFY.compareAndSet(false, true)) {
                return;
            }
            this.gb.onAdLoaded(pAGInterstitialAd);
        }
    }

    private void gq(final AdSlot adSlot, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.lK lKVar = new com.bytedance.sdk.openadsdk.core.model.lK();
        lKVar.ax = 1;
        if (ZMn.gq().Is(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            lKVar.id = 2;
        }
        ZMn.ax().gb(adSlot, lKVar, 8, new ED.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.8
            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                com.bytedance.sdk.openadsdk.core.model.gb gbVar2;
                if (gbVar.gq() != null && !gbVar.gq().isEmpty()) {
                    pn pnVar = new pn(jK.this.pFY, gbVar);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.CJb.gb.gq.gb().gb(gbVar.gq().isEmpty() ? null : gbVar.gq().get(0));
                        com.bytedance.sdk.openadsdk.kf.ax.gb(gbVar.cHk(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGInterstitialAdLoadListener == null || ZMn.gq().ZMn() != 0) {
                        gbVar2 = gbVar;
                    } else {
                        jK.this.gb(adSlot, gbVar, pAGInterstitialAdLoadListener, (PAGInterstitialAd) pnVar.gb(), false);
                        gbVar2 = gbVar;
                    }
                    jK.this.gb(gbVar2, pnVar, adSlot, false, pAGInterstitialAdLoadListener);
                    return;
                }
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.Ofk.gb(-3));
                    axVar.gb(-3);
                    axVar.ax(5);
                    com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
                }
            }
        });
    }

    private void ax(final AdSlot adSlot) {
        if (gq.gb(this.pFY).pFY(adSlot.getCodeId(), false) != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.lK lKVar = new com.bytedance.sdk.openadsdk.core.model.lK();
        lKVar.ax = 2;
        if (ZMn.gq().Is(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            lKVar.id = 2;
        }
        ZMn.ax().gb(adSlot, lKVar, 8, new ED.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.3
            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                if (gbVar.gq() == null || gbVar.gq().isEmpty()) {
                    return;
                }
                jK.this.gb(gbVar, new pn(jK.this.pFY, gbVar), adSlot, true, (PAGInterstitialAdLoadListener) null);
            }
        });
    }

    private void pFY(final AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.core.model.lK lKVar = new com.bytedance.sdk.openadsdk.core.model.lK();
        lKVar.ax = 2;
        if (ZMn.gq().Is(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            lKVar.id = 2;
        }
        ZMn.ax().gb(adSlot, lKVar, 8, (CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.1
            boolean gb = false;

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public String gb() {
                return gq.gb(jK.this.pFY).gb(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public boolean gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
                boolean zGb = gq.gb(jK.this.pFY).gb(gbVar);
                this.gb = zGb;
                return zGb;
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                if (this.gb || gbVar.gq() == null || gbVar.gq().isEmpty()) {
                    return;
                }
                jK.this.gb(gbVar, new pn(jK.this.pFY, gbVar), adSlot, true, (PAGInterstitialAdLoadListener) null);
            }
        });
    }

    private jK(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = ZMn.gb();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.pFY = applicationContext;
        ax();
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.jK != null) {
            try {
                com.bytedance.sdk.component.utils.id.gb().removeCallbacks(this.jK);
            } catch (Exception unused) {
            }
            this.jK = null;
        }
        gq();
    }

    public static jK gb(Context context) {
        if (gb == null) {
            synchronized (jK.class) {
                try {
                    if (gb == null) {
                        gb = new jK(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq(AdSlot adSlot) {
        if (pFY() != 2) {
            return;
        }
        gq.gb(this.pFY).gb(adSlot.getCodeId());
    }

    private void pFY(final AdSlot adSlot, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.lK lKVar = new com.bytedance.sdk.openadsdk.core.model.lK();
        lKVar.ax = 1;
        if (ZMn.gq().Is(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            lKVar.id = 2;
        }
        ZMn.ax().gb(adSlot, lKVar, 8, (CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.4
            boolean gb = false;

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                com.bytedance.sdk.openadsdk.core.model.gb gbVar2;
                if (gbVar.gq() != null && !gbVar.gq().isEmpty()) {
                    pn pnVar = new pn(jK.this.pFY, gbVar);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.CJb.gb.gq.gb().gb(gbVar.gq().isEmpty() ? null : gbVar.gq().get(0));
                        com.bytedance.sdk.openadsdk.kf.ax.gb(gbVar.cHk(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGInterstitialAdLoadListener == null || ZMn.gq().ZMn() != 0) {
                        gbVar2 = gbVar;
                    } else {
                        jK.this.gb(adSlot, gbVar, pAGInterstitialAdLoadListener, pnVar.gb(), this.gb);
                        gbVar2 = gbVar;
                    }
                    jK.this.gb(gbVar2, pnVar, adSlot, false, pAGInterstitialAdLoadListener);
                    return;
                }
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.Ofk.gb(-3));
                    axVar.gb(-3);
                    axVar.ax(5);
                    com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public String gb() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strGb = gq.gb(jK.this.pFY).gb(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strGb)) {
                    return null;
                }
                return strGb;
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public boolean gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
                boolean zGb = gq.gb(jK.this.pFY).gb(gbVar);
                this.gb = zGb;
                return zGb;
            }
        });
    }

    private void ax(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVarPFY;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (gbVarPFY = gq.gb(this.pFY).pFY(adSlot.getCodeId(), true)) != null && gbVarPFY.jK()) {
            gb(adSlot, gbVarPFY, pAGInterstitialAdLoadListener);
        } else {
            gq(adSlot, pAGInterstitialAdLoadListener);
        }
    }

    private void gq() {
        if (this.ax.get()) {
            this.ax.set(false);
            try {
                lK.gb(this.cHk);
            } catch (Exception unused) {
            }
        }
    }

    public void gb() {
        try {
            gq.gb(this.pFY).gb();
        } catch (Throwable unused) {
        }
    }

    public void gb(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
            pFY(adSlot);
        } else {
            ax(adSlot);
        }
    }

    private void ax() {
        if (this.ax.get()) {
            return;
        }
        this.ax.set(true);
        lK.gb(this.cHk, this.pFY);
    }

    public static int pFY() {
        return com.bytedance.sdk.openadsdk.eo.gb.gb("ivrv_load_ad_cache_strategy", 0);
    }

    public void gb(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
            pFY(adSlot, pAGInterstitialAdLoadListener);
        } else {
            ax(adSlot, pAGInterstitialAdLoadListener);
        }
    }

    private void gb(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.gb gbVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVar2;
        jK jKVar;
        AdSlot adSlot2;
        com.bytedance.sdk.openadsdk.core.model.gb gbVar3;
        PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2;
        bwT bwtCHk = gbVar.cHk();
        for (bwT bwt : gbVar.gq()) {
            if (bwt.MIe() == null) {
                bwt.gb(adSlot);
            }
        }
        pn pnVar = new pn(this.pFY, gbVar);
        if (!ixo.ax(bwtCHk)) {
            pnVar.pFY();
        }
        if (pAGInterstitialAdLoadListener != null) {
            com.bytedance.sdk.openadsdk.core.Rct.ax.gq.gb(gbVar);
            if (ZMn.gq().ZMn() == 0) {
                jKVar = this;
                adSlot2 = adSlot;
                gbVar3 = gbVar;
                pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                jKVar.gb(adSlot2, gbVar3, pAGInterstitialAdLoadListener2, (PAGInterstitialAd) pnVar.gb(), true);
            } else {
                jKVar = this;
                adSlot2 = adSlot;
                gbVar3 = gbVar;
                pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
            }
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener3 = pAGInterstitialAdLoadListener2;
            AdSlot adSlot3 = adSlot2;
            com.bytedance.sdk.openadsdk.core.model.gb gbVar4 = gbVar3;
            gbVar2 = gbVar4;
            pFY pfy = new pFY(new gb(jKVar.pFY, adSlot3, gbVar4, pAGInterstitialAdLoadListener3, true), gbVar2);
            for (int i = 0; i < gbVar2.gq().size(); i++) {
                gb(gbVar2.gq().get(i), adSlot3, pfy, pnVar);
                if (gbVar2.LQ()) {
                    break;
                }
            }
        } else {
            gbVar2 = gbVar;
        }
        for (int i2 = 0; i2 < gbVar2.gq().size(); i2++) {
            com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(gbVar2.gq().get(i2), new gb.InterfaceC0246gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.5
                @Override // com.bytedance.sdk.openadsdk.core.Db.ax.gb.InterfaceC0246gb
                public void gb(boolean z) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.gb gbVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialAd pAGInterstitialAd, final boolean z) {
        com.bytedance.sdk.openadsdk.core.pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.6
            @Override // java.lang.Runnable
            public void run() {
                int iPFY = jK.pFY();
                if (z) {
                    if (iPFY == 2) {
                        jK.this.gq(adSlot);
                        return;
                    } else {
                        if (iPFY == 1) {
                            gq.gb(jK.this.pFY).gb(adSlot.getCodeId(), (bwT) null);
                            return;
                        }
                        return;
                    }
                }
                if (iPFY == 2) {
                    gq.gb(jK.this.pFY).gb(adSlot, gbVar);
                    jK.this.gq(adSlot);
                }
            }
        });
        if (pAGInterstitialAdLoadListener != null) {
            pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(com.bytedance.sdk.openadsdk.core.model.bwT r4, com.bytedance.sdk.openadsdk.AdSlot r5, final com.bytedance.sdk.openadsdk.component.reward.jK.pFY r6, final com.bytedance.sdk.openadsdk.component.reward.pn r7) {
        /*
            r3 = this;
            r0 = 0
            if (r6 == 0) goto Lf
            com.bytedance.sdk.openadsdk.core.settings.cHk r1 = com.bytedance.sdk.openadsdk.core.ZMn.gq()
            int r1 = r1.ZMn()
            r2 = 1
            if (r1 != r2) goto Lf
            goto L10
        Lf:
            r2 = r0
        L10:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ixo.ax(r4)
            if (r1 != 0) goto L3f
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.bwT.jK(r4)
            if (r1 == 0) goto L3f
            int r1 = r4.Wa()
            com.bykv.vk.openvk.gb.gb.gb.gb.pFY r1 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r1)
            java.lang.String r1 = r1.gb()
            com.bytedance.sdk.openadsdk.core.Db.gb.pFY r1 = com.bytedance.sdk.openadsdk.core.model.bwT.gb(r1, r4)
            java.lang.String r2 = "material_meta"
            r1.gb(r2, r4)
            java.lang.String r4 = "ad_slot"
            r1.gb(r4, r5)
            com.bytedance.sdk.openadsdk.component.reward.jK$7 r4 = new com.bytedance.sdk.openadsdk.component.reward.jK$7
            r4.<init>()
            com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(r1, r4)
            goto L40
        L3f:
            r0 = r2
        L40:
            if (r0 == 0) goto L49
            com.bytedance.sdk.openadsdk.component.reward.cHk r4 = r7.gb()
            r6.onAdLoaded(r4)
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.jK.gb(com.bytedance.sdk.openadsdk.core.model.bwT, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.jK$pFY, com.bytedance.sdk.openadsdk.component.reward.pn):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, pn pnVar, AdSlot adSlot, boolean z, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        if (!z) {
            com.bytedance.sdk.openadsdk.Db.gb.gb().gb(gbVar.cHk());
        }
        AdSlot adSlot2 = adSlot;
        pFY pfy = new pFY(new gb(this.pFY, adSlot2, gbVar, pAGInterstitialAdLoadListener, false), gbVar);
        gb(gbVar);
        int i = 0;
        while (i < gbVar.gq().size()) {
            bwT bwt = gbVar.gq().get(i);
            int iHMo = bwt.HMo();
            if (i == 0 && iHMo == 43) {
                bwt.hZZ().cHk(0);
            }
            pn pnVar2 = pnVar;
            boolean z2 = z;
            AdSlot adSlot3 = adSlot2;
            gb(gbVar, bwt, pnVar2, adSlot3, z2, pfy);
            adSlot2 = adSlot3;
            if (gbVar.LQ() && bwt.HMo() != 43) {
                return;
            }
            i++;
            pnVar = pnVar2;
            z = z2;
        }
    }

    private void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        Wm wmRct = gbVar.Rct();
        int iYM = gbVar.LQ() ? 10 : 1;
        if (wmRct != null) {
            iYM = wmRct.YM();
        }
        for (final int i = 0; i < gbVar.gq().size() && i < iYM; i++) {
            com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(gbVar.gq().get(i), new gb.InterfaceC0246gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.9
                @Override // com.bytedance.sdk.openadsdk.core.Db.ax.gb.InterfaceC0246gb
                public void gb(boolean z) {
                    com.bytedance.sdk.component.utils.CJb.gb("ScreenVideoLoadM", "onCachedResponse: i=" + i + ", isSuccess=" + z);
                }
            });
        }
    }

    private void gb(final com.bytedance.sdk.openadsdk.core.model.gb gbVar, bwT bwt, pn pnVar, final AdSlot adSlot, final boolean z, pFY pfy) {
        final pn pnVar2;
        final pFY pfy2;
        if (z && !ixo.ax(bwt) && bwT.jK(bwt) && ZMn.gq().lw(adSlot.getCodeId()).gq == 1 && !fw.gq(this.pFY)) {
            gb(new ax(bwt, adSlot, gbVar));
            return;
        }
        boolean z2 = false;
        boolean z3 = pfy != null && ZMn.gq().ZMn() == 1;
        if (ixo.ax(bwt)) {
            pnVar2 = pnVar;
            pfy2 = pfy;
            if (z) {
                gq.gb(this.pFY).gb(adSlot, gbVar);
            }
        } else if (bwT.jK(bwt)) {
            if (bwt.hZZ() != null) {
                com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(bwt.Wa()).gb(), bwt);
                pfyGb.gb("material_meta", bwt);
                pfyGb.gb("ad_slot", adSlot);
                pnVar2 = pnVar;
                pfy2 = pfy;
                com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(pfyGb, new com.bykv.vk.openvk.gb.gb.gb.jK.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.jK.10
                    @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                    public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i) {
                        pnVar2.pFY();
                        if (z) {
                            gq.gb(jK.this.pFY).gb(adSlot, gbVar);
                        } else {
                            if (pfy2 == null || ZMn.gq().ZMn() != 1) {
                                return;
                            }
                            pfy2.onAdLoaded(pnVar2.gb());
                        }
                    }

                    @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                    public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i, String str) {
                        if (pfy2 == null || ZMn.gq().ZMn() != 1) {
                            return;
                        }
                        pfy2.onError(i, str);
                    }
                });
            } else {
                pnVar2 = pnVar;
                pfy2 = pfy;
                z2 = z3;
            }
            z3 = z2;
        } else {
            pnVar2 = pnVar;
            pfy2 = pfy;
            if (z) {
                gq.gb(this.pFY).gb(adSlot, gbVar);
            }
        }
        if (z3) {
            pfy2.onAdLoaded(pnVar2.gb());
        }
    }

    private void gb(ax axVar) {
        if (axVar == null) {
            return;
        }
        if (this.gq.size() > 0) {
            this.gq.remove(0);
        }
        this.gq.add(axVar);
    }

    public void gb(String str, bwT bwt) {
        gq.gb(this.pFY).gb(str, bwt);
    }
}
