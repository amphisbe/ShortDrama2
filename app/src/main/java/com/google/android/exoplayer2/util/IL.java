package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.util.HandlerWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.exoplayer2.util.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IL implements HandlerWrapper {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final List f26304ILil = new ArrayList(50);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Handler f26305IL1Iii;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.util.I丨L$ILil */
    public static final class ILil implements HandlerWrapper.Message {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Message f26306IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public IL f26307ILil;

        public ILil() {
        }

        public final void IL1Iii() {
            this.f26306IL1Iii = null;
            this.f26307ILil = null;
            IL.I1I(this);
        }

        public ILil I1I(Message message, IL il2) {
            this.f26306IL1Iii = message;
            this.f26307ILil = il2;
            return this;
        }

        public boolean ILil(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) Assertions.checkNotNull(this.f26306IL1Iii));
            IL1Iii();
            return zSendMessageAtFrontOfQueue;
        }

        @Override // com.google.android.exoplayer2.util.HandlerWrapper.Message
        public HandlerWrapper getTarget() {
            return (HandlerWrapper) Assertions.checkNotNull(this.f26307ILil);
        }

        @Override // com.google.android.exoplayer2.util.HandlerWrapper.Message
        public void sendToTarget() {
            ((Message) Assertions.checkNotNull(this.f26306IL1Iii)).sendToTarget();
            IL1Iii();
        }
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i) {
        return ILil().I1I(this.f26305IL1Iii.obtainMessage(i), this);
    }

    public static void I1I(ILil iLil) {
        List list = f26304ILil;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(iLil);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ILil ILil() {
        ILil iLil;
        List list = f26304ILil;
        synchronized (list) {
            try {
                iLil = list.isEmpty() ? new ILil() : (ILil) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iLil;
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public Looper getLooper() {
        return this.f26305IL1Iii.getLooper();
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean hasMessages(int i) {
        return this.f26305IL1Iii.hasMessages(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i, Object obj) {
        return ILil().I1I(this.f26305IL1Iii.obtainMessage(i, obj), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean post(Runnable runnable) {
        return this.f26305IL1Iii.post(runnable);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean postAtFrontOfQueue(Runnable runnable) {
        return this.f26305IL1Iii.postAtFrontOfQueue(runnable);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean postDelayed(Runnable runnable, long j) {
        return this.f26305IL1Iii.postDelayed(runnable, j);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public void removeCallbacksAndMessages(Object obj) {
        this.f26305IL1Iii.removeCallbacksAndMessages(obj);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public void removeMessages(int i) {
        this.f26305IL1Iii.removeMessages(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean sendEmptyMessage(int i) {
        return this.f26305IL1Iii.sendEmptyMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean sendEmptyMessageAtTime(int i, long j) {
        return this.f26305IL1Iii.sendEmptyMessageAtTime(i, j);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean sendEmptyMessageDelayed(int i, int i2) {
        return this.f26305IL1Iii.sendEmptyMessageDelayed(i, i2);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean sendMessageAtFrontOfQueue(HandlerWrapper.Message message) {
        return ((ILil) message).ILil(this.f26305IL1Iii);
    }

    public IL(Handler handler) {
        this.f26305IL1Iii = handler;
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i, int i2, int i3) {
        return ILil().I1I(this.f26305IL1Iii.obtainMessage(i, i2, i3), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i, int i2, int i3, Object obj) {
        return ILil().I1I(this.f26305IL1Iii.obtainMessage(i, i2, i3, obj), this);
    }
}
