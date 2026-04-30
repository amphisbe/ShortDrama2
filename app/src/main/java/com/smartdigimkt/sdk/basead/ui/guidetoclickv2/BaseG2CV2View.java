package com.smartdigimkt.sdk.basead.ui.guidetoclickv2;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.smartdigimkt.w5.c;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class BaseG2CV2View extends RelativeLayout {
    private long e0;
    protected c f0;
    private long g0;
    protected Runnable h0;
    protected c.a i0;
    private boolean j0;
    private boolean k0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseG2CV2View.this.a();
        }
    }

    public class b {
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int g = 6;
        public static final int h = 7;
        public static final int i = 8;
        public static final int j = 9;
        public static final int k = 10;
        public static final int l = 11;
        public static final int m = 12;
        public static final int n = 13;

        public b() {
        }
    }

    public interface c {
        void a();

        void b();
    }

    public BaseG2CV2View(Context context) {
        this(context, null);
    }

    public void a() {
        if (this.f0 == null || this.j0 || !canStartNextAnim()) {
            return;
        }
        this.j0 = true;
        this.f0.b();
        b();
    }

    public abstract void a(int i, int i2);

    public void b() {
    }

    public void c() {
    }

    public boolean canStartNextAnim() {
        return true;
    }

    public void release() {
    }

    public BaseG2CV2View(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void init(long j, int i, int i2, c.a aVar, c cVar) {
        this.e0 = j;
        this.i0 = aVar;
        this.f0 = cVar;
        this.j0 = false;
        this.h0 = new a();
        a(i, i2);
    }

    public void pauseAnimPlay() {
        if (this.k0) {
            this.k0 = false;
            long j = this.e0;
            if (j > 0) {
                this.e0 = Math.max(j - (SystemClock.elapsedRealtime() - this.g0), 0L);
            }
            com.smartdigimkt.l7.b.a().a(this.h0);
            b();
        }
    }

    public void resumeAnimPlay() {
        if (this.k0) {
            return;
        }
        this.k0 = true;
        this.g0 = SystemClock.elapsedRealtime();
        if (this.e0 <= 0) {
            this.f0.b();
        } else {
            c();
            com.smartdigimkt.l7.b.a().b(this.h0, this.e0);
        }
    }

    public BaseG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e0 = 5000L;
        this.k0 = false;
    }
}
