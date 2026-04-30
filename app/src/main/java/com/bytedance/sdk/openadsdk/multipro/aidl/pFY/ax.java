package com.bytedance.sdk.openadsdk.multipro.aidl.pFY;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax extends IFullScreenVideoAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.gb.ax.pFY gb;

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb() {
        this.gb = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.ax.3
            @Override // java.lang.Runnable
            public void run() {
                if (ax.this.gb != null) {
                    ax.this.gb.pFY();
                }
                ax.this.gb();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.ax.1
            @Override // java.lang.Runnable
            public void run() {
                if (ax.this.gb != null) {
                    ax.this.gb.gb();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.ax.2
            @Override // java.lang.Runnable
            public void run() {
                if (ax.this.gb != null) {
                    ax.this.gb.onAdClicked();
                }
            }
        });
    }

    public ax(com.bytedance.sdk.openadsdk.gb.ax.pFY pfy) {
        this.gb = pfy;
    }
}
