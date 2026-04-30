package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.pFY;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.bytedance.sdk.openadsdk.utils.pst;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq extends PAGAppOpenAd {
    private final boolean Czi;
    private boolean Ofk;
    private final AdSlot ax;
    private final Context gb;
    private com.bytedance.sdk.openadsdk.gb.gq.pFY gq;
    private boolean id;
    private final bwT pFY;
    private final AtomicBoolean jK = new AtomicBoolean(false);
    private final String cHk = lw.gb();

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    @Nullable
    public PAGRevenueInfo getPAGRevenueInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity activity) {
        int rotation;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (this.jK.getAndSet(true)) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
        }
        IPMiBroadcastReceiver.gb(this.gb, this.pFY);
        Context contextGb = activity != null ? activity : this.gb;
        if (contextGb == null) {
            contextGb = ZMn.gb();
        }
        try {
            rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        } catch (Exception unused) {
            rotation = 0;
        }
        Intent intent = new Intent(contextGb, (Class<?>) TTAppOpenAdActivity.class);
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("ad_source", this.Czi ? 1 : 2);
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.pFY.pp().toString());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.cHk);
        } else {
            ixo.gb().jK();
            intent.putExtra("meta_index", ixo.gb().gb(this.pFY));
            ixo.gb().gb(this.gq);
            this.gq = null;
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        com.bytedance.sdk.component.utils.pFY.gb(contextGb, intent, new pFY.InterfaceC0231pFY() { // from class: com.bytedance.sdk.openadsdk.component.gq.2
            @Override // com.bytedance.sdk.component.utils.pFY.InterfaceC0231pFY
            public void gb() {
            }

            @Override // com.bytedance.sdk.component.utils.pFY.InterfaceC0231pFY
            public void gb(Throwable th) {
            }
        });
        pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.gq.3
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.ax != null) {
                    try {
                        if (gq.this.pFY == null || bwT.Czi(gq.this.pFY) || gq.this.pFY.Hb()) {
                            return;
                        }
                        cHk chkGb = cHk.gb(gq.this.gb);
                        chkGb.cHk(Integer.parseInt(gq.this.ax.getCodeId()));
                        chkGb.gb(gq.this.ax);
                    } catch (Throwable unused2) {
                    }
                }
            }
        });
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
            CJb.ax("TTAppOpenAdImpl", th.getMessage());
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
        if (this.id) {
            return;
        }
        pst.gb(this.pFY, d, str, str2);
        this.id = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.gq = new jK(pAGAppOpenAdInteractionCallback);
        gb();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.gq = new jK(pAGAppOpenAdInteractionListener);
        gb();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.Ofk) {
            return;
        }
        pst.gb(this.pFY, d);
        this.Ofk = true;
    }

    public gq(Context context, @NonNull bwT bwt, boolean z, AdSlot adSlot) {
        this.gb = context;
        this.pFY = bwt;
        this.Czi = z;
        this.ax = adSlot;
    }

    private void gb() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            UF.ax(new Ofk("AppOpenAd_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.gq.1
                @Override // java.lang.Runnable
                public void run() {
                    IListenerManager iListenerManagerAsInterface;
                    com.bytedance.sdk.openadsdk.multipro.aidl.gb gbVarGb = com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb();
                    if (gq.this.gq != null && (iListenerManagerAsInterface = IListenerManager.Stub.asInterface(gbVarGb.gb(7))) != null) {
                        try {
                            iListenerManagerAsInterface.registerAppOpenAdListener(gq.this.cHk, new com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gb(gq.this.gq));
                            gq.this.gq = null;
                        } catch (RemoteException e) {
                            CJb.ax("TTAppOpenAdImpl", e.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(@Nullable Activity activity, Map<String, Object> map) {
        show(activity);
    }
}
