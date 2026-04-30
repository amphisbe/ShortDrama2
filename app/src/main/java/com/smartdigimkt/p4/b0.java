package com.smartdigimkt.p4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class b0 implements k {
    private final Handler a;

    @Override // com.smartdigimkt.p4.k
    public Looper a() {
        return this.a.getLooper();
    }

    @Override // com.smartdigimkt.p4.k
    public Message a(int i, Object obj) {
        return this.a.obtainMessage(i, obj);
    }

    @Override // com.smartdigimkt.p4.k
    public void b(int i) {
        this.a.removeMessages(i);
    }

    @Override // com.smartdigimkt.p4.k
    public Message c(int i) {
        return this.a.obtainMessage(i);
    }

    public b0(Handler handler) {
        this.a = handler;
    }

    @Override // com.smartdigimkt.p4.k
    public Message a(int i, int i2, int i3) {
        return this.a.obtainMessage(i, i2, i3);
    }

    @Override // com.smartdigimkt.p4.k
    public Message a(int i, int i2, int i3, Object obj) {
        return this.a.obtainMessage(i, i2, i3, obj);
    }

    @Override // com.smartdigimkt.p4.k
    public boolean a(int i) {
        return this.a.sendEmptyMessage(i);
    }

    @Override // com.smartdigimkt.p4.k
    public boolean a(int i, long j) {
        return this.a.sendEmptyMessageAtTime(i, j);
    }

    @Override // com.smartdigimkt.p4.k
    public void a(Object obj) {
        this.a.removeCallbacksAndMessages(obj);
    }

    @Override // com.smartdigimkt.p4.k
    public boolean a(Runnable runnable) {
        return this.a.post(runnable);
    }

    @Override // com.smartdigimkt.p4.k
    public boolean a(Runnable runnable, long j) {
        return this.a.postDelayed(runnable, j);
    }
}
