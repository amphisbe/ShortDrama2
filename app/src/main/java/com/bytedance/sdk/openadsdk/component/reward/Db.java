package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.component.utils.lK;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Db {
    private static volatile Db gb;
    private com.bytedance.sdk.component.Ofk.Ofk jK;
    private final Context pFY;
    private final AtomicBoolean ax = new AtomicBoolean(false);
    private final List<pFY> gq = Collections.synchronizedList(new ArrayList());
    private final lK.gb cHk = new lK.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.2
        @Override // com.bytedance.sdk.component.utils.lK.gb
        public void gb(Context context, Intent intent, boolean z, int i) {
            if (z) {
                if (Db.this.jK == null) {
                    Db db = Db.this;
                    db.jK = new com.bytedance.sdk.openadsdk.component.reward.pFY("net connect task", db.gq);
                }
                com.bytedance.sdk.component.utils.id.gb().post(Db.this.jK);
            }
        }
    };

    public static class ax implements PAGRewardedAdLoadListener {
        private final AtomicInteger ax;
        private final PAGRewardedAdLoadListener gb;
        private final com.bytedance.sdk.openadsdk.core.model.gb gq;
        private final AtomicBoolean pFY;

        private ax(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
            this.pFY = new AtomicBoolean(false);
            this.gb = pAGRewardedAdLoadListener;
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
            if (this.ax.decrementAndGet() > 0 || this.gb == null || !this.pFY.compareAndSet(false, true)) {
                return;
            }
            this.gb.onError(i, str);
            com.bytedance.sdk.openadsdk.kf.ax.gb("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.ax.1
                @Override // com.bytedance.sdk.openadsdk.kf.pFY
                @Nullable
                public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", ax.this.gq.pFY());
                    return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("choose_ad_load_error").pFY(jSONObject.toString());
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.ax.decrementAndGet();
            if (this.gb == null || !this.pFY.compareAndSet(false, true)) {
                return;
            }
            this.gb.onAdLoaded(pAGRewardedAd);
        }
    }

    public static class gb implements PAGRewardedAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.gb ax;
        private final Context gb;
        private final PAGRewardedAdLoadListener gq;
        private final boolean jK;
        private final AdSlot pFY;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            Db.gb(this.gb).gb(this.pFY, this.ax, this.gq, pAGRewardedAd, this.jK);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
        public void onError(int i, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.gq;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i, str);
            }
        }

        public gb(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.gb gbVar, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z) {
            this.gb = context;
            this.pFY = adSlot;
            this.ax = gbVar;
            this.gq = pAGRewardedAdLoadListener;
            this.jK = z;
        }
    }

    public static class pFY extends com.bytedance.sdk.component.Ofk.Ofk {
        final com.bytedance.sdk.openadsdk.core.model.gb ax;
        final bwT gb;
        final AdSlot pFY;

        public pFY(bwT bwt, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
            super("Reward Task");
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
            com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(pfyGb, new com.bykv.vk.openvk.gb.gb.gb.jK.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.pFY.1
                @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i, String str) {
                }

                @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i) {
                    Rct rctGb = Rct.gb(ZMn.gb());
                    pFY pfy = pFY.this;
                    rctGb.gb(pfy.pFY, pfy.ax);
                }
            });
        }
    }

    private void gq(final AdSlot adSlot, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.kf.gq()) {
            com.bykv.vk.openvk.gb.gb.gb.Czi.pFY.gb(adSlot.getBidAdm());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.lK lKVar = new com.bytedance.sdk.openadsdk.core.model.lK();
        lKVar.pFY = 1;
        if (ZMn.gq().Is(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            lKVar.id = 2;
        }
        ZMn.ax().gb(adSlot, lKVar, 7, new ED.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.7
            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                com.bytedance.sdk.openadsdk.core.model.gb gbVar2;
                if (gbVar.gq() != null && !gbVar.gq().isEmpty()) {
                    kf kfVar = new kf(Db.this.pFY, gbVar, adSlot, false);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.CJb.gb.gq.gb().gb(gbVar.gq().isEmpty() ? null : gbVar.gq().get(0));
                        com.bytedance.sdk.openadsdk.kf.ax.gb(gbVar.cHk(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGRewardedAdLoadListener == null || ZMn.gq().ZMn() != 0) {
                        gbVar2 = gbVar;
                    } else {
                        Db.this.gb(adSlot, gbVar, pAGRewardedAdLoadListener, (PAGRewardedAd) kfVar.gb(), false);
                        gbVar2 = gbVar;
                    }
                    Db.this.gb(gbVar2, kfVar, adSlot, false, pAGRewardedAdLoadListener);
                    return;
                }
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.Ofk.gb(-3));
                    axVar.gb(-3);
                    axVar.ax(6);
                    com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
                }
            }
        });
    }

    private void ax(final AdSlot adSlot) {
        if (Rct.gb(this.pFY).pFY(adSlot.getCodeId(), false) != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.lK lKVar = new com.bytedance.sdk.openadsdk.core.model.lK();
        lKVar.pFY = 2;
        if (ZMn.gq().Is(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            lKVar.id = 2;
        }
        ZMn.ax().gb(adSlot, lKVar, 7, new ED.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.3
            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                if (gbVar.gq() == null || gbVar.gq().isEmpty()) {
                    return;
                }
                Db.this.gb(gbVar, new kf(Db.this.pFY, gbVar, adSlot, false), adSlot, true, (PAGRewardedAdLoadListener) null);
            }
        });
    }

    private void pFY(final AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.core.model.lK lKVar = new com.bytedance.sdk.openadsdk.core.model.lK();
        lKVar.pFY = 2;
        if (ZMn.gq().Is(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            lKVar.id = 2;
        }
        ZMn.ax().gb(adSlot, lKVar, 7, (CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.1
            boolean gb = false;

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public String gb() {
                return Rct.gb(Db.this.pFY).gb(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public boolean gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
                boolean zGb = Rct.gb(Db.this.pFY).gb(gbVar);
                this.gb = zGb;
                return zGb;
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                if (this.gb || gbVar.gq() == null || gbVar.gq().isEmpty()) {
                    return;
                }
                Db.this.gb(gbVar, new kf(Db.this.pFY, gbVar, adSlot, false), adSlot, true, (PAGRewardedAdLoadListener) null);
            }
        });
    }

    private Db(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = ZMn.gb();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.pFY = applicationContext;
        pFY();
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
        ax();
    }

    public static Db gb(Context context) {
        if (gb == null) {
            synchronized (Db.class) {
                try {
                    if (gb == null) {
                        gb = new Db(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private void pFY(final AdSlot adSlot, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.kf.gq()) {
            com.bykv.vk.openvk.gb.gb.gb.Czi.pFY.gb(adSlot.getBidAdm());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.lK lKVar = new com.bytedance.sdk.openadsdk.core.model.lK();
        lKVar.pFY = 1;
        if (ZMn.gq().Is(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            lKVar.id = 2;
        }
        ZMn.ax().gb(adSlot, lKVar, 7, (CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.4
            boolean gb = false;

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                com.bytedance.sdk.openadsdk.core.model.gb gbVar2;
                if (gbVar.gq() != null && !gbVar.gq().isEmpty()) {
                    kf kfVar = new kf(Db.this.pFY, gbVar, adSlot, false);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.CJb.gb.gq.gb().gb(gbVar.gq().isEmpty() ? null : gbVar.gq().get(0));
                        com.bytedance.sdk.openadsdk.kf.ax.gb(gbVar.cHk(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGRewardedAdLoadListener == null || ZMn.gq().ZMn() != 0) {
                        gbVar2 = gbVar;
                    } else {
                        Db.this.gb(adSlot, gbVar, pAGRewardedAdLoadListener, kfVar.gb(), this.gb);
                        gbVar2 = gbVar;
                    }
                    Db.this.gb(gbVar2, kfVar, adSlot, false, pAGRewardedAdLoadListener);
                    return;
                }
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.Ofk.gb(-3));
                    axVar.gb(-3);
                    axVar.ax(6);
                    com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public String gb() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strGb = Rct.gb(Db.this.pFY).gb(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strGb)) {
                    return null;
                }
                return strGb;
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public boolean gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
                boolean zGb = Rct.gb(Db.this.pFY).gb(gbVar);
                this.gb = zGb;
                return zGb;
            }
        });
    }

    private void ax(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVarPFY;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (gbVarPFY = Rct.gb(this.pFY).pFY(adSlot.getCodeId(), true)) != null && gbVarPFY.jK()) {
            gb(gbVarPFY, adSlot, pAGRewardedAdLoadListener);
        } else {
            gq(adSlot, pAGRewardedAdLoadListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq(AdSlot adSlot) {
        if (jK.pFY() != 2) {
            return;
        }
        Rct.gb(this.pFY).gb(adSlot.getCodeId());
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
            this.ax.set(false);
            try {
                lK.gb(this.cHk);
            } catch (Exception unused) {
            }
        }
    }

    public void gb(String str, bwT bwt) {
        Rct.gb(this.pFY).gb(str, bwt);
    }

    private void pFY() {
        if (this.ax.get()) {
            return;
        }
        this.ax.set(true);
        lK.gb(this.cHk, this.pFY);
    }

    public void gb() {
        try {
            Rct.gb(this.pFY).gb();
        } catch (Throwable unused) {
        }
    }

    public void gb(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
            pFY(adSlot, pAGRewardedAdLoadListener);
        } else {
            ax(adSlot, pAGRewardedAdLoadListener);
        }
    }

    private void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVar2;
        Db db;
        com.bytedance.sdk.openadsdk.core.model.gb gbVar3;
        AdSlot adSlot2;
        PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
        bwT bwtCHk = gbVar.cHk();
        for (bwT bwt : gbVar.gq()) {
            if (bwt.MIe() == null) {
                bwt.gb(adSlot);
            }
        }
        kf kfVar = new kf(this.pFY, gbVar, adSlot, true);
        if (!ixo.ax(bwtCHk)) {
            kfVar.pFY();
        }
        if (pAGRewardedAdLoadListener != null) {
            com.bytedance.sdk.openadsdk.core.Rct.ax.gq.gb(gbVar);
            if (ZMn.gq().ZMn() == 0) {
                db = this;
                gbVar3 = gbVar;
                adSlot2 = adSlot;
                pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                db.gb(adSlot2, gbVar3, pAGRewardedAdLoadListener2, (PAGRewardedAd) kfVar.gb(), true);
            } else {
                db = this;
                gbVar3 = gbVar;
                adSlot2 = adSlot;
                pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
            }
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener3 = pAGRewardedAdLoadListener2;
            AdSlot adSlot3 = adSlot2;
            com.bytedance.sdk.openadsdk.core.model.gb gbVar4 = gbVar3;
            gbVar2 = gbVar4;
            ax axVar = new ax(new gb(db.pFY, adSlot3, gbVar4, pAGRewardedAdLoadListener3, true), gbVar2);
            for (int i = 0; i < gbVar2.gq().size(); i++) {
                gb(gbVar2.gq().get(i), adSlot3, axVar, kfVar);
                if (gbVar2.LQ()) {
                    break;
                }
            }
        } else {
            gbVar2 = gbVar;
        }
        for (final int i2 = 0; i2 < gbVar2.gq().size(); i2++) {
            com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(gbVar2.gq().get(i2), new gb.InterfaceC0246gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.5
                @Override // com.bytedance.sdk.openadsdk.core.Db.ax.gb.InterfaceC0246gb
                public void gb(boolean z) {
                    com.bytedance.sdk.component.utils.CJb.gb("RewardVideoLoadManager", "onCachedResponse: i=" + i2 + ", isSuccess=" + z);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(com.bytedance.sdk.openadsdk.core.model.bwT r4, com.bytedance.sdk.openadsdk.AdSlot r5, final com.bytedance.sdk.openadsdk.component.reward.Db.ax r6, final com.bytedance.sdk.openadsdk.component.reward.kf r7) {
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
            if (r1 != 0) goto L39
            int r1 = r4.Wa()
            com.bykv.vk.openvk.gb.gb.gb.gb.pFY r1 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r1)
            java.lang.String r1 = r1.gb()
            com.bytedance.sdk.openadsdk.core.Db.gb.pFY r1 = com.bytedance.sdk.openadsdk.core.model.bwT.gb(r1, r4)
            java.lang.String r2 = "material_meta"
            r1.gb(r2, r4)
            java.lang.String r4 = "ad_slot"
            r1.gb(r4, r5)
            com.bytedance.sdk.openadsdk.component.reward.Db$6 r4 = new com.bytedance.sdk.openadsdk.component.reward.Db$6
            r4.<init>()
            com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(r1, r4)
            goto L3a
        L39:
            r0 = r2
        L3a:
            if (r0 == 0) goto L43
            com.bytedance.sdk.openadsdk.component.reward.Ofk r4 = r7.gb()
            r6.onAdLoaded(r4)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Db.gb(com.bytedance.sdk.openadsdk.core.model.bwT, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.Db$ax, com.bytedance.sdk.openadsdk.component.reward.kf):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, kf kfVar, AdSlot adSlot, boolean z, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (!z) {
            com.bytedance.sdk.openadsdk.Db.gb.gb().gb(gbVar.cHk());
        }
        AdSlot adSlot2 = adSlot;
        ax axVar = new ax(new gb(this.pFY, adSlot2, gbVar, pAGRewardedAdLoadListener, false), gbVar);
        gb(gbVar);
        int i = 0;
        while (i < gbVar.gq().size()) {
            bwT bwt = gbVar.gq().get(i);
            int iHMo = bwt.HMo();
            if (i == 0 && iHMo == 43) {
                bwt.hZZ().cHk(0);
            }
            kf kfVar2 = kfVar;
            boolean z2 = z;
            AdSlot adSlot3 = adSlot2;
            gb(gbVar, bwt, kfVar2, adSlot3, z2, axVar);
            adSlot2 = adSlot3;
            if (gbVar.LQ() && iHMo != 43) {
                return;
            }
            i++;
            kfVar = kfVar2;
            z = z2;
        }
    }

    private void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        Wm wmRct = gbVar.Rct();
        int iYM = gbVar.LQ() ? 10 : 1;
        if (wmRct != null) {
            iYM = wmRct.YM();
        }
        for (final int i = 0; i < gbVar.gq().size(); i++) {
            bwT bwt = gbVar.gq().get(i);
            if (i >= iYM) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(bwt, new gb.InterfaceC0246gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.8
                @Override // com.bytedance.sdk.openadsdk.core.Db.ax.gb.InterfaceC0246gb
                public void gb(boolean z) {
                    com.bytedance.sdk.component.utils.CJb.gb("RewardVideoLoadManager", "onCachedResponse: i=" + i + ", isSuccess=" + z);
                }
            });
        }
    }

    private void gb(final com.bytedance.sdk.openadsdk.core.model.gb gbVar, bwT bwt, kf kfVar, final AdSlot adSlot, final boolean z, ax axVar) {
        final kf kfVar2;
        final ax axVar2;
        if (z && !ixo.ax(bwt) && ZMn.gq().lw(adSlot.getCodeId()).gq == 1 && !fw.gq(this.pFY)) {
            gb(new pFY(bwt, adSlot, gbVar));
            return;
        }
        boolean z2 = false;
        boolean z3 = axVar != null && ZMn.gq().ZMn() == 1;
        if (ixo.ax(bwt)) {
            kfVar2 = kfVar;
            axVar2 = axVar;
            if (z) {
                Rct.gb(this.pFY).gb(adSlot, gbVar);
            }
        } else {
            if (bwt.hZZ() != null) {
                com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(bwt.Wa()).gb(), bwt);
                pfyGb.gb("material_meta", bwt);
                pfyGb.gb("ad_slot", adSlot);
                kfVar2 = kfVar;
                axVar2 = axVar;
                com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(pfyGb, new com.bykv.vk.openvk.gb.gb.gb.jK.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.9
                    @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                    public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar3, int i) {
                        kfVar2.pFY();
                        if (z) {
                            Rct.gb(Db.this.pFY).gb(adSlot, gbVar);
                        } else {
                            if (axVar2 == null || ZMn.gq().ZMn() != 1) {
                                return;
                            }
                            axVar2.onAdLoaded(kfVar2.gb());
                        }
                    }

                    @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                    public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar3, int i, String str) {
                        if (axVar2 == null || ZMn.gq().ZMn() != 1) {
                            return;
                        }
                        axVar2.onError(i, str);
                    }
                });
            } else {
                kfVar2 = kfVar;
                axVar2 = axVar;
                z2 = z3;
            }
            z3 = z2;
        }
        if (z3) {
            axVar2.onAdLoaded(kfVar2.gb());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.gb gbVar, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, final boolean z) {
        com.bytedance.sdk.openadsdk.core.pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Db.10
            @Override // java.lang.Runnable
            public void run() {
                int iPFY = jK.pFY();
                if (z) {
                    if (iPFY == 2) {
                        Db.this.gq(adSlot);
                        return;
                    } else {
                        if (iPFY == 1) {
                            Rct.gb(Db.this.pFY).gb(adSlot.getCodeId(), (bwT) null);
                            return;
                        }
                        return;
                    }
                }
                if (iPFY == 2) {
                    Rct.gb(Db.this.pFY).gb(adSlot, gbVar);
                    Db.this.gq(adSlot);
                }
            }
        });
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
    }

    private void gb(pFY pfy) {
        if (pfy == null) {
            return;
        }
        if (this.gq.size() > 0) {
            this.gq.remove(0);
        }
        this.gq.add(pfy);
    }
}
