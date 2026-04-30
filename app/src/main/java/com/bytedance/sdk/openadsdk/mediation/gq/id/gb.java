package com.bytedance.sdk.openadsdk.mediation.gq.id;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.YM;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import com.bytedance.sdk.openadsdk.mediation.ax.ax;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.cHk;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.pFY;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb implements cHk, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb {
    private pFY ax;
    private ax gb;
    private InterfaceC0345gb gq;
    private com.bytedance.sdk.openadsdk.mediation.pFY.ax pFY;
    private boolean jK = false;
    private AtomicBoolean cHk = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.gq.id.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0345gb {
        void gb();

        void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar);
    }

    private void YM() {
        ((PAGMNativeAd) this.gb.gb()).pagmNativeAdCallback = new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.id.gb.1
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (gb.this.ax != null) {
                    gb.this.ax.onAdClicked();
                }
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(gb.this.gb, gb.this.pFY, 0, YM.gb(gb.this.gb) ? YM.pFY(Thread.currentThread().getStackTrace()) : null, gb.this.gb.gq());
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (gb.this.ax != null) {
                    gb.this.ax.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map) {
                if (gb.this.ax != null) {
                    gb.this.ax.onAdReturnRevenue(map);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (gb.this.ax != null) {
                    gb.this.ax.onAdShowFailed(pAGMErrorModel);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                gb.this.jK = true;
                if (gb.this.ax != null) {
                    if (gb.this.gb == null || !"admob_m".equals(gb.this.gb.BPf())) {
                        gb.this.ax.onAdShowed();
                    } else if (!gb.this.cHk.get()) {
                        gb.this.cHk.set(true);
                        gb.this.ax.onAdShowed();
                    }
                }
                if (gb.this.pFY != null && gb.this.gb != null) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(gb.this.pFY.kf(), "show_listen") + "adSlotId:" + gb.this.gb.lw() + ", Ad Type: " + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(gb.this.gb.Wm()));
                    Db dbGb = Db.gb();
                    StringBuilder sb = new StringBuilder();
                    sb.append(gb.this.pFY.kf());
                    dbGb.Czi(sb.toString());
                    Db.gb().pFY(gb.this.pFY.kf());
                    Is.gb().pFY(gb.this.pFY.kf(), gb.this.gb.lw());
                    Rct.gb().pFY(gb.this.pFY.kf(), gb.this.gb.lw());
                }
                gb.this.gq.gb(gb.this);
                String strPFY = YM.gb(gb.this.gb) ? YM.pFY(Thread.currentThread().getStackTrace()) : null;
                boolean zAx = gb.this.gb.ax();
                if (!zAx) {
                    com.bytedance.sdk.openadsdk.mediation.gq.Is.pFY.gb().gb(gb.this.gb.cP(), gb.this.gb.ixo());
                }
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(gb.this.gb, gb.this.pFY, 0, strPFY, zAx);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public View Czi() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.tR();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public boolean Db() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.Xia();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public int Is() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.bwT();
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    @Nullable
    public gq LQ() {
        if (this.gb != null && com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().UF()) {
            return com.bytedance.sdk.openadsdk.mediation.Is.Db.gb(this.gb, false);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public String Ofk() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.lw();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public Map<String, Object> Rct() {
        ax axVar = this.gb;
        return axVar != null ? axVar.Kj() : new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public String ax() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.xQf();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public String cHk() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.ChH();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public String gq() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.HMo();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    @Nullable
    public gq id() {
        ax axVar = this.gb;
        if (axVar == null || !this.jK) {
            return null;
        }
        return com.bytedance.sdk.openadsdk.mediation.Is.Db.gb(axVar, true);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public String jK() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.Bn();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public View kf() {
        ax axVar = this.gb;
        if (axVar != null) {
            return axVar.KiD();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public ax pFY() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public void pn() {
        ax axVar = this.gb;
        if (axVar != null) {
            axVar.Cp();
        }
    }

    public gb(ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, InterfaceC0345gb interfaceC0345gb) {
        this.gb = axVar;
        this.pFY = axVar2;
        this.gq = interfaceC0345gb;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public boolean gb() {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.gb);
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(arrayList, (List<ax>) null, (List<ax>) null, this.pFY, com.bytedance.sdk.openadsdk.mediation.Is.Db.gb(this.gb));
        ax axVar2 = this.gb;
        if (axVar2 == null || (axVar = this.pFY) == null) {
            return false;
        }
        return axVar2.YM(axVar.kf());
    }

    public void gb(boolean z) {
        ax axVar = this.gb;
        if (axVar != null) {
            axVar.gb(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public void gb(pFY pfy) {
        this.ax = pfy;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb
    public void gb(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, PAGMViewBinder pAGMViewBinder) {
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(this.pFY, com.bytedance.sdk.openadsdk.mediation.Is.Db.gb(this.gb));
        if (this.gb != null) {
            YM();
            this.gb.gb(context, viewGroup, list, list2, null, pAGMViewBinder);
            InterfaceC0345gb interfaceC0345gb = this.gq;
            if (interfaceC0345gb != null) {
                interfaceC0345gb.gb();
            }
            gb(this.gb);
            ax axVar = this.gb;
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar, this.pFY, axVar.pFY());
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb((List<ax>) null, this.pFY);
    }

    public void gb(ax axVar) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().HzY()) {
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar, this.pFY, YM.gb(Thread.currentThread().getStackTrace()), 2);
        }
    }
}
