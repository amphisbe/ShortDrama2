package com.smartdigimkt.n5;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class a implements com.smartdigimkt.m5.b {
    protected View a;
    protected ValueAnimator b;
    protected int c;
    protected int d;

    /* JADX INFO: renamed from: com.smartdigimkt.n5.a$a, reason: collision with other inner class name */
    public class RunnableC0819a implements Runnable {
        public RunnableC0819a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator valueAnimator = a.this.b;
            if (valueAnimator == null || valueAnimator.isStarted()) {
                return;
            }
            a.this.b();
            try {
                a.this.b.start();
            } catch (Throwable unused) {
            }
        }
    }

    public ValueAnimator a() {
        return null;
    }

    @Override // com.smartdigimkt.m5.b
    public synchronized void start() {
        if (this.a == null) {
            return;
        }
        stop();
        ValueAnimator valueAnimatorA = a();
        this.b = valueAnimatorA;
        if (valueAnimatorA != null) {
            this.a.post(new RunnableC0819a());
        }
    }

    @Override // com.smartdigimkt.m5.b
    public void a(Canvas canvas) {
    }

    public void b() {
        View view = this.a;
        if (view == null) {
            return;
        }
        if (this.c == 0 || this.d == 0) {
            this.c = view.getWidth();
            this.d = this.a.getHeight();
        }
    }

    @Override // com.smartdigimkt.m5.b
    public void pause() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            try {
                valueAnimator.pause();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.smartdigimkt.m5.b
    public void resume() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            try {
                valueAnimator.resume();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.smartdigimkt.m5.b
    public void stop() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            try {
                valueAnimator.cancel();
                this.b = null;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public a(View view) {
        this.a = view;
    }

    @Override // com.smartdigimkt.m5.b
    public void a(int i, int i2) {
        this.c = i;
        this.d = i2;
    }
}
