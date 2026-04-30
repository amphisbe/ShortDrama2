package com.bytedance.sdk.openadsdk.core.ax;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.pst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Czi extends PAGBannerAd {
    private boolean Czi;
    private List<com.bytedance.sdk.openadsdk.core.ax.gb> Is;
    private final AtomicBoolean LQ = new AtomicBoolean(false);
    private int Ofk;
    protected AdSlot ax;
    private jK cHk;
    protected Context gb;
    private boolean gq;
    private int id;
    private boolean jK;
    protected bwT pFY;

    public interface gb {
        void gb();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    @Nullable
    public PAGRevenueInfo getPAGRevenueInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(com.bytedance.sdk.openadsdk.core.model.bwT r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L1d
            com.bytedance.sdk.openadsdk.core.model.gb r2 = r2.ax()
            if (r2 == 0) goto L1d
            boolean r0 = r2.LQ()
            if (r0 == 0) goto L1a
            java.util.List r2 = r2.gq()
            int r2 = r2.size()
            r0 = 1
            if (r2 <= r0) goto L1a
            goto L1b
        L1a:
            r0 = 0
        L1b:
            r1.Czi = r0
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ax.Czi.gb(com.bytedance.sdk.openadsdk.core.model.bwT):void");
    }

    private void pFY(bwT bwt) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVarAx;
        if (bwt == null || (gbVarAx = bwt.ax()) == null) {
            return;
        }
        this.Is = new ArrayList();
        int size = gbVarAx.gq().size();
        if (!this.Czi) {
            this.Is.add(new com.bytedance.sdk.openadsdk.core.ax.gb(this.gb, bwt, this.ax, this, false));
            return;
        }
        this.cHk = new jK(gbVarAx.Czi(), this.gb, this.Ofk, this.id);
        for (int i = 0; i < size; i++) {
            this.ax.setExpressViewAccepted(((this.Ofk - Lb.ax(this.gb, gbVarAx.Czi().jK())) - Lb.ax(this.gb, gbVarAx.Czi().cHk())) - (Lb.ax(this.gb, gbVarAx.Czi().Czi()) * 2), this.id);
            bwT bwt2 = gbVarAx.gq().get(i);
            if (i != 0) {
                gb(i, bwt2);
            }
            com.bytedance.sdk.openadsdk.core.ax.gb gbVar = new com.bytedance.sdk.openadsdk.core.ax.gb(this.gb, bwt2, this.ax, this, true);
            gbVar.gb(i);
            this.Is.add(gbVar);
        }
        this.cHk.gb(this.Is);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        try {
            List<com.bytedance.sdk.openadsdk.core.ax.gb> list = this.Is;
            if (list == null || list.isEmpty()) {
                return;
            }
            if (this.Czi) {
                this.cHk.gb();
            } else {
                this.Is.get(0).Czi();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public PAGBannerSize getBannerSize() {
        return this.ax != null ? new PAGBannerSize(this.Ofk, this.id) : new PAGBannerSize(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        try {
            List<com.bytedance.sdk.openadsdk.core.ax.gb> list = this.Is;
            if (list != null && !list.isEmpty()) {
                return this.Czi ? this.cHk.pFY() : this.Is.get(0).gb();
            }
        } catch (Throwable unused) {
        }
        return new View(this.gb);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        bwT bwt = this.pFY;
        if (bwt == null || bwt.ZBj() == null) {
            return null;
        }
        try {
            return this.pFY.ZBj().get(str);
        } catch (Throwable th) {
            CJb.ax("PAGBannerAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        bwT bwt = this.pFY;
        if (bwt == null) {
            return null;
        }
        Map<String, Object> mapZBj = bwt.ZBj();
        if (mapZBj == null) {
            mapZBj = new HashMap<>();
        }
        mapZBj.put("adn_cid", this.pFY.Dy());
        return mapZBj;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.jK) {
            return;
        }
        pst.gb(this.pFY, d, str, str2);
        this.jK = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(final PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        List<com.bytedance.sdk.openadsdk.core.ax.gb> list = this.Is;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.Is.size(); i++) {
            this.Is.get(i).gb(new PAGBannerAdInteractionCallback() { // from class: com.bytedance.sdk.openadsdk.core.ax.Czi.1
                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdClicked() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdClicked();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdDismissed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdDismissed();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
                public void onAdShowFailed(@NonNull PAGErrorModel pAGErrorModel) {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdShowFailed(pAGErrorModel);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdShowed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2;
                    if (!Czi.this.LQ.compareAndSet(false, true) || (pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback) == null) {
                        return;
                    }
                    pAGBannerAdInteractionCallback2.onAdShowed();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(final PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        List<com.bytedance.sdk.openadsdk.core.ax.gb> list = this.Is;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.Is.size(); i++) {
            this.Is.get(i).gb(new PAGBannerAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.Czi.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdClicked() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdClicked();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdDismissed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdDismissed();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdShowed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2;
                    if (!Czi.this.LQ.compareAndSet(false, true) || (pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener) == null) {
                        return;
                    }
                    pAGBannerAdInteractionListener2.onAdShowed();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.gq) {
            return;
        }
        pst.gb(this.pFY, d);
        this.gq = true;
    }

    public Czi(Context context, bwT bwt, AdSlot adSlot) {
        this.Ofk = 0;
        this.id = 0;
        this.gb = context;
        this.pFY = bwt;
        this.ax = adSlot;
        this.Ofk = (int) adSlot.getExpressViewAcceptedWidth();
        this.id = (int) this.ax.getExpressViewAcceptedHeight();
        gb(this.pFY);
        pFY(bwt);
    }

    public boolean gb() {
        return this.Czi;
    }

    private void gb(int i, bwT bwt) {
        if (i != 0) {
            if (!TextUtils.isEmpty(bwt.lm())) {
                bwt.pn("0");
            }
            Map<String, Object> mapZBj = bwt.ZBj();
            if (mapZBj == null || !mapZBj.containsKey("price")) {
                return;
            }
            mapZBj.put("price", "0");
        }
    }
}
