package com.bytedance.sdk.openadsdk.multipro.aidl.pFY;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gq extends IRewardAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.gb.jK.gb gb;

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb() {
        this.gb = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gq.3
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.gb != null) {
                    gq.this.gb.pFY();
                }
                gq.this.gb();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gq.1
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.gb != null) {
                    gq.this.gb.gb();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gq.2
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.gb != null) {
                    gq.this.gb.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onRewardVerify(final boolean z, final int i, final String str, final int i2, final String str2) throws RemoteException {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.gq.4
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.gb != null) {
                    gq.this.gb.gb(z, i, str, i2, str2);
                }
            }
        });
    }

    public gq(com.bytedance.sdk.openadsdk.gb.jK.gb gbVar) {
        this.gb = gbVar;
    }
}
