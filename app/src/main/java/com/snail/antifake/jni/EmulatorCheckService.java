package com.snail.antifake.jni;

import I1iIl.IL1Iii;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class EmulatorCheckService extends Service {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Handler f14156ill = new Handler();

    public class IL1Iii extends IL1Iii.AbstractBinderC0002IL1Iii {

        /* JADX INFO: renamed from: com.snail.antifake.jni.EmulatorCheckService$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class RunnableC0922IL1Iii implements Runnable {
            @Override // java.lang.Runnable
            public void run() {
                System.exit(0);
            }

            public RunnableC0922IL1Iii() {
            }
        }

        public IL1Iii() {
        }

        @Override // I1iIl.IL1Iii
        public void ILL() {
            EmulatorCheckService.this.stopSelf();
            EmulatorCheckService.this.f14156ill.postDelayed(new RunnableC0922IL1Iii(), 500L);
        }

        @Override // I1iIl.IL1Iii
        public boolean ILil() {
            return EmulatorDetectUtil.ILil(EmulatorCheckService.this);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new IL1Iii();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }
}
