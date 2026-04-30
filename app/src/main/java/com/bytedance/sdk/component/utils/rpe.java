package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class rpe extends Handler {
    protected WeakReference<gb> gb;

    public interface gb {
        void gb(Message message);
    }

    public rpe(gb gbVar) {
        if (gbVar != null) {
            this.gb = new WeakReference<>(gbVar);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        gb gbVar;
        WeakReference<gb> weakReference = this.gb;
        if (weakReference == null || (gbVar = weakReference.get()) == null || message == null) {
            return;
        }
        gbVar.gb(message);
    }

    public rpe(Looper looper, gb gbVar) {
        super(looper);
        if (gbVar != null) {
            this.gb = new WeakReference<>(gbVar);
        }
    }
}
