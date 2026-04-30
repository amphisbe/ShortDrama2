package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.model.lK;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.Xia;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Czi {
    private com.bytedance.sdk.openadsdk.core.model.bwT Ofk;
    private final Context ax;
    private AdSlot gb;
    private PAGBannerAdLoadListener gq;
    private final AtomicBoolean jK = new AtomicBoolean(false);
    private int cHk = 5;
    private final Xia Czi = Xia.ax();
    private final com.bytedance.sdk.openadsdk.core.ED pFY = com.bytedance.sdk.openadsdk.core.ZMn.ax();

    private Czi(Context context) {
        if (context != null) {
            this.ax = context.getApplicationContext();
        } else {
            this.ax = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        }
    }

    public static Czi gb(Context context) {
        return new Czi(context);
    }

    public void gb(AdSlot adSlot, int i, @Nullable com.bytedance.sdk.openadsdk.common.cHk chk) {
        this.Czi.jK();
        if (this.jK.get()) {
            return;
        }
        this.cHk = i;
        this.jK.set(true);
        this.gb = adSlot;
        if (chk instanceof PAGBannerAdLoadListener) {
            this.gq = (PAGBannerAdLoadListener) chk;
        }
        gb(adSlot);
    }

    private void gb(final AdSlot adSlot) {
        if (adSlot == null) {
            return;
        }
        lK lKVar = new lK();
        lKVar.id = 2;
        if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
            this.pFY.gb(adSlot, lKVar, this.cHk, (com.bytedance.sdk.openadsdk.core.CJb) new com.bytedance.sdk.openadsdk.core.eo() { // from class: com.bytedance.sdk.openadsdk.core.id.Czi.1
                @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(int i, String str) {
                    Czi.this.gb(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                    Czi.this.gb(gbVar, axVar, adSlot);
                }
            });
        } else {
            this.pFY.gb(adSlot, lKVar, this.cHk, new ED.gb() { // from class: com.bytedance.sdk.openadsdk.core.id.Czi.2
                @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(int i, String str) {
                    Czi.this.gb(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                    Czi.this.gb(gbVar, axVar, adSlot);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar, AdSlot adSlot) {
        if (gbVar.gq() != null && !gbVar.gq().isEmpty()) {
            com.bytedance.sdk.openadsdk.core.model.bwT bwtIs = gbVar.Is();
            this.Ofk = bwtIs;
            gb(bwtIs, adSlot);
            if (com.bytedance.sdk.component.utils.kf.gq()) {
                this.Czi.gq();
                Thread.currentThread().getName();
            }
            if (this.jK.getAndSet(false)) {
                UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.Czi.3
                    @Override // java.lang.Runnable
                    public void run() {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (Czi.this.Ofk != null) {
                            Czi czi = Czi.this;
                            czi.gb(czi.Ofk, jElapsedRealtime);
                        }
                    }
                });
                return;
            }
            return;
        }
        gb(-3, com.bytedance.sdk.openadsdk.core.Ofk.gb(-3));
        axVar.gb(-3);
        axVar.ax(8);
        com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
    }

    private void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, AdSlot adSlot) {
        for (com.bytedance.sdk.openadsdk.core.model.bwT bwt2 : bwt.Sks()) {
            if (com.bytedance.sdk.openadsdk.core.model.bwT.jK(bwt2) && bwt2.hZZ() != null && bwt2.hZZ().Is() != null) {
                if (com.bytedance.sdk.openadsdk.core.ZMn.gq().gq(String.valueOf(bwt2.ItR())) && com.bytedance.sdk.openadsdk.core.ZMn.gq().Bn()) {
                    com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = com.bytedance.sdk.openadsdk.core.model.bwT.gb(CacheDirFactory.getICacheDir(bwt2.Wa()).ax(), bwt2);
                    pfyGb.gb("material_meta", bwt2);
                    pfyGb.gb("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(pfyGb, null);
                }
            }
        }
    }

    private PAGBannerAd gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        int width;
        int height;
        PAGBannerSize pAGBannerSizeAN = bwt.aN();
        float fMin = Math.min(this.gb.getExpressViewAcceptedHeight(), 250.0f);
        if (pAGBannerSizeAN != null) {
            width = pAGBannerSizeAN.getWidth();
            height = pAGBannerSizeAN.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        float expressViewAcceptedWidth = width > 0 ? width : this.gb.getExpressViewAcceptedWidth();
        if (height > 0) {
            fMin = height;
        }
        this.gb.setExpressViewAccepted(expressViewAcceptedWidth, fMin);
        return new com.bytedance.sdk.openadsdk.core.ax.Czi(this.ax, bwt, this.gb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, long j) {
        if (this.gq != null) {
            PAGBannerAd pAGBannerAdGb = gb(bwt);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jGq = this.Czi.gq();
            if (!TextUtils.isEmpty(this.gb.getBidAdm())) {
                com.bytedance.sdk.openadsdk.kf.ax.gb(bwt, jGq);
            }
            this.gq.onAdLoaded(pAGBannerAdGb);
            gb(bwt, jGq, j, jElapsedRealtime);
        }
    }

    private void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, final long j, final long j2, final long j3) {
        try {
            if (!com.bytedance.sdk.openadsdk.core.ZMn.gq().td() || !com.bytedance.sdk.openadsdk.eo.gb.gq() || this.cHk != 1 || bwt == null || bwt.Sks() == null || bwt.Sks().isEmpty() || bwt.ax().gb() == null) {
                return;
            }
            final JSONObject jSONObjectGb = bwt.ax().gb();
            com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, jSONObjectGb.optString(ViewHierarchyConstants.TAG_KEY, ""), "load_ad_time", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.core.id.Czi.4
                @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                public JSONObject gb() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        long jOptLong = jSONObjectGb.optLong("callback_start", 0L);
                        long j4 = j2;
                        long j5 = j4 - jOptLong;
                        long j6 = j3 - j4;
                        long jOptLong2 = jSONObjectGb.optLong("duration", 0L);
                        JSONObject jSONObjectOptJSONObject = jSONObjectGb.optJSONObject("extra_data");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObjectOptJSONObject.put("thread_dispatch_duration", j5);
                        jSONObjectOptJSONObject.put("build_banner_ad_duration", j6);
                        jSONObjectOptJSONObject.put("ad_load_duration_full", j);
                        jSONObject.put("duration", jOptLong2);
                        jSONObject.put("ad_extra_data", jSONObjectOptJSONObject.toString());
                        if (com.bytedance.sdk.component.utils.kf.gq()) {
                            jSONObject.toString();
                        }
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, String str) {
        PAGBannerAdLoadListener pAGBannerAdLoadListener;
        if (!this.jK.getAndSet(false) || (pAGBannerAdLoadListener = this.gq) == null) {
            return;
        }
        pAGBannerAdLoadListener.onError(i, str);
    }
}
