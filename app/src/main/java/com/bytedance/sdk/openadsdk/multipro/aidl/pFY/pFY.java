package com.bytedance.sdk.openadsdk.multipro.aidl.pFY;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.ax.LQ;
import com.bytedance.sdk.openadsdk.core.ax.Czi;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY extends IDislikeClosedListener.Stub {
    private final Czi.gb gb;
    private final String pFY;

    @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
    public void onItemClickClosed() throws RemoteException {
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.pFY.pFY.1
            @Override // java.lang.Runnable
            public void run() {
                if (pFY.this.gb != null) {
                    pFY.this.gb.gb();
                    LQ.gb(6, pFY.this.pFY);
                }
            }
        });
    }

    public pFY(String str, Czi.gb gbVar) {
        this.pFY = str;
        this.gb = gbVar;
    }
}
