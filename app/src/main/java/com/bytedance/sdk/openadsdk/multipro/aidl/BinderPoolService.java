package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.id;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.multipro.aidl.gb.Czi;
import com.bytedance.sdk.openadsdk.multipro.aidl.gb.cHk;
import com.bytedance.sdk.openadsdk.multipro.aidl.gb.gq;
import com.bytedance.sdk.openadsdk.multipro.aidl.gb.jK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class BinderPoolService extends Service {
    private static boolean ax;
    public static volatile boolean gb;
    private final Binder pFY = new gb();

    public static class gb extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i) throws RemoteException {
            if (i == 0) {
                return Czi.gb();
            }
            if (i == 1) {
                return jK.gb();
            }
            if (i == 4) {
                return com.bytedance.sdk.openadsdk.multipro.aidl.gb.ax.gb();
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
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.pFY;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ZMn.pFY(getApplicationContext());
        gb = true;
        if (!ax) {
            id.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService.1
                @Override // java.lang.Runnable
                public void run() {
                    Db.Bt().gb(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        ax = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
