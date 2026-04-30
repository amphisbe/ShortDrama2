package com.bytedance.sdk.openadsdk.multipro.aidl.pFY;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb extends IAppOpenAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.gb.gq.pFY gb;

    private void gb() {
        this.gb = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdClicked() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gb.2
            @Override // java.lang.Runnable
            public void run() {
                if (gb.this.gb != null) {
                    gb.this.gb.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gb.1
            @Override // java.lang.Runnable
            public void run() {
                if (gb.this.gb != null) {
                    gb.this.gb.gb();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdSkip() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gb.3
            @Override // java.lang.Runnable
            public void run() {
                if (gb.this.gb != null) {
                    gb.this.gb.pFY();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdTimeOver() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gb.4
            @Override // java.lang.Runnable
            public void run() {
                if (gb.this.gb != null) {
                    gb.this.gb.ax();
                }
            }
        });
    }

    public gb(com.bytedance.sdk.openadsdk.gb.gq.pFY pfy) {
        this.gb = pfy;
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onDestroy() throws RemoteException {
        gb();
    }
}
