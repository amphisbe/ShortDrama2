package com.bytedance.adsdk.ugeno.Czi;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class id extends Handler {
    private final WeakReference<gb> gb;

    public interface gb {
        void gb(Message message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        gb gbVar = this.gb.get();
        if (gbVar == null || message == null) {
            return;
        }
        gbVar.gb(message);
    }

    public id(Looper looper, gb gbVar) {
        super(looper);
        this.gb = new WeakReference<>(gbVar);
    }
}
