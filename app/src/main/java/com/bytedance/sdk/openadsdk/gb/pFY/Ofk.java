package com.bytedance.sdk.openadsdk.gb.pFY;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGViewBinder;
import com.bytedance.sdk.openadsdk.core.YM;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.ax.Czi;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.bytedance.sdk.openadsdk.utils.pst;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Ofk extends PAGNativeAd {
    protected String Czi;
    private boolean Ofk;
    protected final Context ax;
    protected int cHk;
    protected YM gb;
    protected gb gq;
    private boolean id;
    protected int jK;
    protected final bwT pFY;

    private List<View> gb(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(list.get(i));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedList.add(list2.get(i2));
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null || list == null || list.size() <= 0) {
            return;
        }
        gb(viewGroup, null, list, list2, view, new Czi(pAGNativeAdInteractionListener));
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void unregisterView() {
    }

    public boolean Czi() {
        bwT bwt = this.pFY;
        return (bwt == null || bwt.Kq() == 5 || ZMn.gq().ax(this.cHk) != 1) ? false : true;
    }

    public gb Ofk() {
        return this.gq;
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
            CJb.ax("TTNativeAdImpl", th.getMessage());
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

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new gq(Ofk());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.id) {
            return;
        }
        pst.gb(this.pFY, d, str, str2);
        this.id = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.Ofk) {
            return;
        }
        pst.gb(this.pFY, d);
        this.Ofk = true;
    }

    public Ofk(@NonNull Context context, @NonNull bwT bwt, int i, boolean z) {
        this.pFY = bwt;
        this.ax = context;
        this.jK = i;
        this.cHk = bwt.ItR();
        String strAx = iwK.ax(i);
        this.Czi = strAx;
        if (z) {
            this.gq = new gb(context, bwt, strAx);
            this.gb = new YM(context, this, bwt, gb(i), this.gq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull PAGViewBinder pAGViewBinder, @NonNull List<View> list, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(pAGViewBinder.containerViewGroup, list, list, pAGViewBinder.dislikeView, pAGNativeAdInteractionCallback);
    }

    private String gb(int i) {
        if (i == 1) {
            return "banner_ad";
        }
        if (i != 2) {
            return "embeded_ad";
        }
        return "interaction";
    }

    public void gb(String str) {
        this.Czi = str;
    }

    public void gb(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @NonNull List<View> list2, @Nullable List<View> list3, @Nullable View view, final cHk chk) {
        if (viewGroup == null || list2 == null || list2.size() <= 0) {
            return;
        }
        if (Czi()) {
            list3 = gb(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && chk != null && chk.pFY()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.Ofk.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/gb/pFY/Ofk$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_Ofk$1_onClick_509e28076f1a857d14d9f44d9fe9bca3(view2);
                }

                public void safedk_Ofk$1_onClick_509e28076f1a857d14d9f44d9fe9bca3(View p0) {
                    final String strGb = lw.gb();
                    TTDelegateActivity.gb(Ofk.this.pFY, strGb, new Czi.gb() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.Ofk.1.1
                        @Override // com.bytedance.sdk.openadsdk.core.ax.Czi.gb
                        public void gb() {
                            chk.gb();
                            id.pFY().cHk(strGb);
                            PAGMediaView pAGMediaViewGb = Ofk.this.Ofk().gb();
                            if (pAGMediaViewGb != null) {
                                pAGMediaViewGb.close();
                            }
                        }
                    });
                }
            });
        }
        this.gb.gb(viewGroup, list, list2, list4, view, chk);
        bwT bwt = this.pFY;
        com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(viewGroup, this.pFY, (bwt == null || bwt.sF() != 2) ? null : new jK.gb(this.pFY.KiD()));
    }
}
