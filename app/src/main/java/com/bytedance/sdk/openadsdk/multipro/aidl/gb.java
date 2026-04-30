package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.multipro.aidl.gb.Czi;
import com.bytedance.sdk.openadsdk.multipro.aidl.gb.cHk;
import com.bytedance.sdk.openadsdk.multipro.aidl.gb.gq;
import com.bytedance.sdk.openadsdk.multipro.aidl.gb.jK;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    private static final gb pFY = new gb();
    private pFY ax;
    private IBinderPool gb;
    private long gq = 0;
    private final ServiceConnection jK = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.gb.2
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            UF.gb(new Ofk("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.gb.2.1
                @Override // java.lang.Runnable
                public void run() {
                    gb.this.gb = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        gb.this.gb.asBinder().linkToDeath(gb.this.cHk, 0);
                    } catch (RemoteException e) {
                        CJb.gb("TTAD.BinderPool", "onServiceConnected throws :", e);
                    }
                    System.currentTimeMillis();
                    long unused = gb.this.gq;
                    if (gb.this.ax != null) {
                        gb.this.ax.onServiceConnected();
                    }
                }
            }, 5);
        }
    };
    private final IBinder.DeathRecipient cHk = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.gb.3
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            UF.gb(new Ofk("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.gb.3.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (gb.this.gb.asBinder().isBinderAlive()) {
                            gb.this.gb.asBinder().unlinkToDeath(gb.this.cHk, 0);
                        }
                    } catch (Exception e) {
                        CJb.ax("TTAD.BinderPool", e.getMessage());
                    }
                    gb.this.gb = null;
                    gb.this.gq();
                }
            }, 5);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void gq() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            ax();
        }
    }

    public void ax() {
        try {
            Context contextGb = ZMn.gb();
            contextGb.bindService(new Intent(contextGb, (Class<?>) BinderPoolService.class), this.jK, 1);
            this.gq = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    public void pFY() {
        try {
            Context contextGb = ZMn.gb();
            contextGb.startService(new Intent(contextGb, (Class<?>) BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    private gb() {
        gq();
    }

    public static gb gb() {
        return pFY;
    }

    public void gb(pFY pfy) {
        this.ax = pfy;
        if (this.gb != null) {
            UF.gb(new Ofk("onServiceConnected2") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    if (gb.this.ax != null) {
                        gb.this.ax.onServiceConnected();
                    }
                }
            }, 5);
        }
    }

    public IBinder gb(int i) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                try {
                    IBinderPool iBinderPool = this.gb;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i);
                    }
                    return null;
                } catch (RemoteException e) {
                    CJb.ax("TTAD.BinderPool", e.getMessage());
                    iwK.Ofk("queryBinder error");
                    return null;
                }
            }
            if (i == 0) {
                return Czi.gb();
            }
            if (i == 1) {
                return jK.gb();
            }
            if (i == 5) {
                return cHk.pFY();
            }
            if (i == 6) {
                return gq.gb();
            }
            if (i != 7) {
                return null;
            }
            return com.bytedance.sdk.openadsdk.multipro.aidl.gb.pFY.gb();
        } catch (Throwable unused) {
            return null;
        }
    }
}
