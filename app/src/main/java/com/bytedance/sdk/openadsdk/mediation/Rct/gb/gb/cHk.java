package com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.gb;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbConfiguration;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class cHk<T extends PAGMAdConfiguration> {
    public static int gb = 2;
    protected AtomicBoolean pFY = new AtomicBoolean(false);
    private final AtomicBoolean ax = new AtomicBoolean(false);

    private PAGMAdapter ax(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, pFY pfy) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyAx = ofk.ax();
        Is isGq = ofk.gq();
        String strJK = isGq.jK();
        String strPFY = pfyAx.pFY();
        int iCzi = ofk.Czi();
        if (!com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is.gb().ax(strJK, strPFY)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "Adn request trigger number of times ................");
            Pair<String, String> pairGb = com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is.gb().gb(strJK, strPFY);
            String str = "";
            String str2 = "";
            if (pairGb != null) {
                str = (String) pairGb.second;
                str2 = (String) pairGb.first;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(isGq, pfyAx, 2, iCzi);
            pfy.pFY(gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY(41041, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41041), str, str2)));
            return null;
        }
        if (!Rct.gb().ax(isGq.jK(), pfyAx.pFY())) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "Adn request trigger time interval ...");
            com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVarJK = Rct.gb().jK(strJK, strPFY);
            String string = "";
            String strRct = "";
            if (idVarJK != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(Rct.gb().gb(strJK, strPFY));
                string = sb.toString();
                strRct = idVarJK.Rct();
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(isGq, pfyAx, 2, iCzi);
            pfy.pFY(gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq(41042, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41042), string, strRct)));
            return null;
        }
        if (!com.bytedance.sdk.openadsdk.mediation.gq.Czi.ax.gb().gb(pfyAx.gb(), strPFY)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "Adn request triggered the error code intercept ...");
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(isGq, pfyAx, 2, iCzi);
            pfy.pFY(gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(40044, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40044))));
            return null;
        }
        PAGMAdapter pAGMAdapterBwT = pfyAx.bwT();
        if (pAGMAdapterBwT == null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(isGq, pfyAx, 2, iCzi);
            pfy.pFY(gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(-99999, "adapter create fail !")));
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().gb(pfyAx, isGq);
        if (axVarGb != null && axVarGb.pFY() != null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, pfyAx.pFY(), "cb fill, hit cache");
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(isGq, pfyAx, 1, iCzi);
            pfy.gb(new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi(isGq, pfyAx, axVarGb.pFY()).gb(SystemClock.elapsedRealtime() - ofk.cHk()).gb(ofk.gb()).gb(ofk.pFY()).gb(gb));
            return null;
        }
        if (!pfyAx.Wm()) {
            return pAGMAdapterBwT;
        }
        synchronized (com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb) {
            try {
                if (com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb(pfyAx.pFY())) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(isGq, pfyAx, 2, iCzi);
                    if (pfy != null) {
                        pfy.pFY(gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40049, "ADN is loading")));
                        return null;
                    }
                } else {
                    com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb(pfyAx.pFY(), true);
                }
                return pAGMAdapterBwT;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, pFY pfy);

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi czi) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyAx;
        if (ofk == null || (pfyAx = ofk.ax()) == null || !pfyAx.Wm()) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb(pfyAx.pFY(), false);
    }

    public void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, final gb gbVar) {
        gb(ofk, new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk.1
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.pFY
            public void ax(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi czi) {
                if (ofk.Ofk()) {
                    ofk.gb(true);
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(czi.ax(), czi.cHk(), czi.Czi(), czi.pFY());
                    gbVar.gb(czi.ax());
                    cHk.this.pFY(ofk, czi);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.pFY
            public void gb(@NonNull final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi czi) {
                final boolean zOfk = ofk.Ofk();
                cHk.this.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarGb = czi.gb();
                        Is isGq = ofk.gq();
                        Runnable runnableGq = czi.gq();
                        if (runnableGq != null) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().removeCallbacks(runnableGq);
                            czi.gb((Runnable) null);
                        }
                        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyCzi = czi.Czi();
                        if (axVarGb == null) {
                            com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = new com.bytedance.sdk.openadsdk.mediation.pFY.gb(95103, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(95103));
                            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(gbVar2, isGq, pfyCzi, czi.pFY(), ofk.pFY());
                            if (zOfk) {
                                gbVar.gb(gbVar2);
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                cHk.this.pFY(ofk, czi);
                                return;
                            }
                            return;
                        }
                        AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                        cHk.this.gb(ofk, czi);
                        if (pfyCzi.ED()) {
                            int iIs = pfyCzi.Is();
                            if (iIs > 0 && iIs > axVarGb.Ofk()) {
                                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.mediation.pFY.gb(95101, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(95101));
                                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(gbVar3, isGq, pfyCzi, czi.pFY(), ofk.pFY(), String.valueOf(axVarGb.Ofk()));
                                if (zOfk) {
                                    gbVar.gb(gbVar3);
                                    AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                                    cHk.this.pFY(ofk, czi);
                                    return;
                                }
                                return;
                            }
                            if (!pfyCzi.fw()) {
                                double dOR = isGq.BPf().OR();
                                if (dOR > 0.0d && dOR > axVarGb.Ofk()) {
                                    com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar4 = new com.bytedance.sdk.openadsdk.mediation.pFY.gb(50100, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(50100));
                                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(gbVar4, isGq, pfyCzi, czi.pFY(), ofk.pFY(), String.valueOf(axVarGb.Ofk()));
                                    if (zOfk) {
                                        gbVar.gb(gbVar4);
                                        AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                                        cHk.this.pFY(ofk, czi);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (!cHk.this.pFY.get()) {
                            cHk.this.pFY.set(true);
                            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGb);
                        }
                        if (czi.jK() == cHk.gb) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(isGq, axVarGb, 1L, 2);
                        } else {
                            com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().gb(axVarGb);
                            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(isGq, axVarGb, czi.pFY(), 0, ofk.pFY());
                        }
                        if (!zOfk) {
                            gbVar.pFY(axVarGb);
                            return;
                        }
                        gbVar.gb(axVarGb);
                        AnonymousClass1 anonymousClass15 = AnonymousClass1.this;
                        cHk.this.pFY(ofk, czi);
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.pFY
            public void pFY(@NonNull final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi czi) {
                final boolean zOfk = ofk.Ofk();
                cHk.this.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Runnable runnableGq = czi.gq();
                        if (runnableGq != null) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().removeCallbacks(runnableGq);
                            czi.gb((Runnable) null);
                        }
                        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(czi.ax(), czi.cHk(), czi.Czi(), czi.pFY(), ofk.pFY());
                        if (zOfk) {
                            gbVar.gb(czi.ax());
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            cHk.this.pFY(ofk, czi);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi czi) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarGb;
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyAx;
        gb.C0292gb c0292gbGb;
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gb gbVarPFY;
        if (czi != null) {
            try {
                axVarGb = czi.gb();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.Is.id.gb("BaseAdapterLoader", th.getMessage());
                return;
            }
        } else {
            axVarGb = null;
        }
        PAGMBaseAd pAGMBaseAdCzi = axVarGb != null ? axVarGb.Czi() : null;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarGb = ofk != null ? com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb(ofk) : null;
        if (gbVarGb == null || pAGMBaseAdCzi == null || (pfyAx = ofk.ax()) == null) {
            return;
        }
        boolean z = com.bytedance.sdk.openadsdk.mediation.Rct.LQ.ax.pFY.equals(pfyAx.gb()) || com.bytedance.sdk.openadsdk.mediation.Rct.LQ.ax.gb.equals(pfyAx.gb());
        boolean zLw = pfyAx.lw();
        if (z && zLw) {
            Map<String, Object> mediaExtraInfo = pAGMBaseAdCzi.getMediaExtraInfo();
            Object obj = mediaExtraInfo.get(com.bytedance.sdk.openadsdk.mediation.Rct.LQ.ax.ax);
            Object obj2 = mediaExtraInfo.get(com.bytedance.sdk.openadsdk.mediation.Rct.LQ.ax.gq);
            if (obj == null || obj2 == null || (c0292gbGb = com.bytedance.sdk.openadsdk.mediation.Rct.LQ.gb.gb(obj, gbVarGb, Integer.parseInt(String.valueOf(obj2)))) == null) {
                return;
            }
            axVarGb.gb(c0292gbGb);
            if (!pfyAx.lK() || c0292gbGb.gb() <= 0 || (gbVarPFY = axVarGb.pFY()) == null) {
                return;
            }
            gbVarPFY.gb(((double) c0292gbGb.gb()) * gbVarGb.kf());
        }
    }

    @Nullable
    public PAGMAdapter pFY(@NonNull final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, @NonNull final pFY pfy) {
        PAGMAdapter pAGMAdapterAx = ax(ofk, pfy);
        if (pAGMAdapterAx == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(ofk.gq(), ofk.ax(), 0, ofk.Czi());
        int iRct = ofk.ax().Rct();
        if (iRct > 0) {
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk.2
                @Override // java.lang.Runnable
                public void run() {
                    pfy.ax(cHk.this.gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41012, "adn load timeout")));
                }
            };
            ofk.gb(runnable);
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(runnable, iRct);
        }
        return pAGMAdapterAx;
    }

    public static Bundle pFY(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax axVarGq;
        JSONObject jSONObjectGb;
        try {
            Is isGq = ofk.gq();
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyAx = ofk.ax();
            String strGb = pfyAx.gb();
            Bundle bundleGb = gb(pfyAx.cHk());
            if (isGq.Is() == 1 && (axVarGq = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().gq(strGb)) != null && (jSONObjectGb = axVarGq.gb()) != null) {
                Iterator<String> itKeys = jSONObjectGb.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!bundleGb.containsKey(next)) {
                        bundleGb.putString(next, jSONObjectGb.getString(next));
                    }
                }
            }
            return bundleGb;
        } catch (Throwable unused) {
            return null;
        }
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        return new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi(ofk.gq(), ofk.ax()).gb(SystemClock.elapsedRealtime() - ofk.cHk()).gb(ofk.gb()).gb(ofk.pFY()).gb(gbVar);
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, PAGMBaseAd pAGMBaseAd) {
        return new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Czi(ofk.gq(), ofk.ax(), pAGMBaseAd).gb(SystemClock.elapsedRealtime() - ofk.cHk()).gb(ofk.gb()).gb(ofk.pFY());
    }

    public static Bundle gb(@NonNull PAGMAdapter pAGMAdapter, Is is) {
        Bundle bundleAx = is.ax();
        if (bundleAx == null) {
            return new Bundle();
        }
        Bundle bundle = bundleAx.getBundle(pAGMAdapter.getClass().getName());
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString(PAGMConst.KEY_SCENARIO, is.Ofk());
        return bundle;
    }

    public static Bundle gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk) {
        Bundle bundlePFY = pFY(ofk);
        Is isGq = ofk.gq();
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyAx = ofk.ax();
        String strGb = pfyAx.gb();
        if (PAGMConst.ADN_NAME_PANGLE.equals(strGb)) {
            bundlePFY.putString(PAGMConst.KEY_MEDIATION_LINK_ID, isGq.cHk());
            bundlePFY.putString(PAGMConst.KEY_MEDIATION_REQ_ID, com.bytedance.sdk.openadsdk.mediation.Rct.LQ.gq.gb(isGq, pfyAx));
            bundlePFY.putString(PAGMConst.KEY_MEDIATION_PRIME_RIT, isGq.jK());
            bundlePFY.putLong(PAGMConst.KEY_MEDIATION_WATERFALL_ID, isGq.BPf().lK());
            bundlePFY.putString(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION, isGq.BPf().rpe());
        }
        bundlePFY.putInt("sub_ad_type", pfyAx.Czi());
        bundlePFY.putInt(PAGMConst.KEY_MEDIATION_REQ_TYPE, pfyAx.gq());
        bundlePFY.putString("adn_slot_id", pfyAx.pFY());
        bundlePFY.putString("adn_name", strGb);
        return bundlePFY;
    }

    public static Bundle gb(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle.putString(next, jSONObject.getString(next));
                }
            } catch (Throwable unused) {
            }
        }
        return bundle;
    }

    public static void gb(Context context, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, Is is, PAGMRtbCallback pAGMRtbCallback) {
        try {
            int iCJb = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb();
            if (iCJb >= -1 && iCJb <= 1) {
                PAGMAdapter pAGMAdapterBwT = pfy.bwT();
                if (pAGMAdapterBwT != null) {
                    Bundle bundleGb = gb(pfy.cHk());
                    bundleGb.putString("adn_slot_id", pfy.pFY());
                    bundleGb.putInt("ad_type", is.Is());
                    pAGMAdapterBwT.getBiddingToken(new PAGMRtbConfiguration(context, bundleGb, gb(pAGMAdapterBwT, is)), pAGMRtbCallback);
                    return;
                }
                pAGMRtbCallback.onFailure(new PAGMErrorModel(70003, "get adn adapter fail"));
                return;
            }
            pAGMRtbCallback.onFailure(new PAGMErrorModel(10004, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(10004)));
        } catch (Throwable th) {
            pAGMRtbCallback.onFailure(new PAGMErrorModel(70003, "get bidding token crash: " + th.getMessage()));
        }
    }

    public void gb(boolean z) {
        this.ax.set(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gq(new com.bytedance.sdk.component.Ofk.Ofk("pagm_adn_callback") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk.3
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            });
        } else {
            runnable.run();
        }
    }
}
