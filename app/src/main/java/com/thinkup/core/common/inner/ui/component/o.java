package com.thinkup.core.common.inner.ui.component;

import android.view.View;
import com.thinkup.core.basead.ui.web.WebProgressBarView;
import com.thinkup.core.common.inner.ui.CountDownView;
import com.thinkup.core.common.on.oon;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class o {
    WebProgressBarView m;
    int n = 4;
    CountDownView o;
    private oon o0;
    private long oo;

    public final void m(long j) {
        CountDownView countDownView = this.o;
        if (countDownView != null) {
            countDownView.refresh(j);
        }
        WebProgressBarView webProgressBarView = this.m;
        if (webProgressBarView != null) {
            long j2 = this.oo;
            if (j2 > 0) {
                webProgressBarView.setProgress((int) ((j * 100.0d) / j2));
            } else {
                webProgressBarView.setProgress(100);
            }
        }
    }

    public final void o(long j) {
        this.oo = j;
        CountDownView countDownView = this.o;
        if (countDownView != null) {
            countDownView.setDuration(j);
        }
    }

    private boolean n() {
        return this.o0.mm0() == 2 || this.o0.mm0() == 4;
    }

    public o(oon oonVar, CountDownView countDownView, WebProgressBarView webProgressBarView) {
        this.o0 = oonVar;
        this.o = countDownView;
        this.m = webProgressBarView;
    }

    public final void o() {
        CountDownView countDownView = this.o;
        if (countDownView != null) {
            countDownView.refreshToEnd();
        }
        WebProgressBarView webProgressBarView = this.m;
        if (webProgressBarView != null) {
            webProgressBarView.setProgress(100);
        }
    }

    private boolean m() {
        return this.o0.mm0() == 1 || this.o0.mm0() == 4;
    }

    public final void o(int i) {
        this.n = i;
        if (this.o0.mm0() != 1 && this.o0.mm0() != 4) {
            o(this.o, 8);
        } else {
            o(this.o, i);
        }
        if (this.o0.mm0() != 2 && this.o0.mm0() != 4) {
            o(this.m, 8);
        } else {
            o(this.m, i);
        }
    }

    private static void o(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        view.setVisibility(i);
    }
}
