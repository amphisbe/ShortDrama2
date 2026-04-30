package com.bytedance.sdk.openadsdk.Wm.pFY;

import android.view.View;
import androidx.core.view.InputDeviceCompat;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class pFY {
    private final int Czi;
    private final Integer Ofk;
    protected final AtomicBoolean ax;
    private final jK.gb cHk;
    protected WeakReference<View> gb;
    private final AtomicLong gq;
    private volatile boolean id = false;
    private final AtomicBoolean jK;
    protected bwT pFY;

    public static pFY gb(boolean z, Integer num, View view, bwT bwt, jK.gb gbVar) {
        return z ? new Ofk(num, view, bwt, gbVar) : new ax(num, view, bwt, gbVar);
    }

    public void LQ() {
        this.id = true;
        Czi.pFY(this);
    }

    public abstract boolean ax();

    public abstract int cHk();

    public int pFY() {
        if (id()) {
            return 1;
        }
        WeakReference<View> weakReference = this.gb;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.id) {
            return 3;
        }
        if (Is().equals(view.getTag(InputDeviceCompat.SOURCE_HDMI))) {
            return (Is().equals(view.getTag(InputDeviceCompat.SOURCE_HDMI)) && ax()) ? 1 : 2;
        }
        LQ();
        jK.pFY(Is());
        return 3;
    }

    public abstract void pFY(int i);

    public void Db() {
        this.ax.set(false);
        Ofk();
    }

    public Integer Is() {
        return this.Ofk;
    }

    public void Ofk() {
        this.gq.set(-1L);
    }

    public boolean Rct() {
        return this.ax.get();
    }

    public void gb() {
        if (this.ax.compareAndSet(false, true)) {
            Czi.gb(this);
        }
    }

    public void gq() {
        if (this.jK.compareAndSet(false, true)) {
            gq.gb(this.pFY, jK(), this.cHk);
        }
    }

    public boolean id() {
        return this.jK.get();
    }

    public gb jK() {
        WeakReference<View> weakReference = this.gb;
        if (weakReference == null) {
            return new gb(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        return view == null ? new gb(0, 0, 0.0f) : new gb(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    public pFY(Integer num, View view, bwT bwt, int i, jK.gb gbVar) {
        this.Ofk = num;
        this.Czi = i;
        this.pFY = bwt;
        this.cHk = gbVar;
        gb(view);
        this.ax = new AtomicBoolean(false);
        this.gq = new AtomicLong(-1L);
        this.jK = new AtomicBoolean(false);
    }

    public void Czi() {
        if (!id()) {
            if (!this.ax.get()) {
                Ofk();
            } else if (!this.gq.compareAndSet(-1L, System.currentTimeMillis()) && System.currentTimeMillis() - this.gq.get() >= this.Czi) {
                gq();
            }
        }
    }

    public void gb(int i) {
        if (i == 4) {
            gb();
            return;
        }
        if (i == 8) {
            Db();
        } else if (i == 9) {
            gq();
        } else {
            pFY(i);
        }
    }

    public void gb(View view) {
        if (view != null) {
            view.setTag(InputDeviceCompat.SOURCE_HDMI, Is());
        }
        this.gb = new WeakReference<>(view);
    }
}
