package com.novelah.util;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LlLI1 {
    private static final int MSG = 1;
    private final long mCountdownInterval;
    private final long mMillisInFuture;
    private long mStopTimeInFuture;
    private boolean mCanceled = false;
    private Handler mHandler = new IL1Iii();

    public class IL1Iii extends Handler {
        public IL1Iii() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            synchronized (LlLI1.this) {
                try {
                    long jElapsedRealtime = LlLI1.this.mStopTimeInFuture - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime <= 0 || LlLI1.this.mCanceled) {
                        LlLI1.this.onFinish();
                    } else if (jElapsedRealtime < LlLI1.this.mCountdownInterval) {
                        sendMessageDelayed(obtainMessage(1), jElapsedRealtime);
                    } else {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        LlLI1.this.onTick(jElapsedRealtime);
                        long jElapsedRealtime3 = (jElapsedRealtime2 + LlLI1.this.mCountdownInterval) - SystemClock.elapsedRealtime();
                        while (jElapsedRealtime3 < 0) {
                            jElapsedRealtime3 += LlLI1.this.mCountdownInterval;
                        }
                        sendMessageDelayed(obtainMessage(1), jElapsedRealtime3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void onFinish();

    public abstract void onTick(long j);

    public final synchronized LlLI1 start() {
        if (this.mMillisInFuture <= 0) {
            onFinish();
            return this;
        }
        this.mStopTimeInFuture = SystemClock.elapsedRealtime() + this.mMillisInFuture;
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(1));
        this.mCanceled = false;
        return this;
    }

    public final void cancel() {
        this.mHandler.removeMessages(1);
        this.mCanceled = true;
    }

    public LlLI1(long j, long j2) {
        this.mMillisInFuture = j;
        this.mCountdownInterval = j2;
    }
}
