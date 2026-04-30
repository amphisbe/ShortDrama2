package com.smartdigimkt.q5;

import android.view.View;
import com.smartdigimkt.sdk.basead.ui.CountDownView;
import com.smartdigimkt.sdk.basead.ui.web.WebProgressBarView;
import com.smartdigimkt.w6.g;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class b {
    private g a;
    CountDownView b;
    WebProgressBarView c;
    int d = 4;
    private long e;

    public void a(long j) {
        CountDownView countDownView = this.b;
        if (countDownView != null) {
            countDownView.refresh(j);
        }
        WebProgressBarView webProgressBarView = this.c;
        if (webProgressBarView != null) {
            long j2 = this.e;
            if (j2 > 0) {
                webProgressBarView.setProgress((int) ((j * 100.0d) / j2));
            } else {
                webProgressBarView.setProgress(100);
            }
        }
    }

    public void b(long j) {
        this.e = j;
        CountDownView countDownView = this.b;
        if (countDownView != null) {
            countDownView.setDuration(j);
        }
    }

    private boolean c() {
        return this.a.I() == 2 || this.a.I() == 4;
    }

    public b(g gVar, CountDownView countDownView, WebProgressBarView webProgressBarView) {
        this.a = gVar;
        this.b = countDownView;
        this.c = webProgressBarView;
    }

    private boolean b() {
        return this.a.I() == 1 || this.a.I() == 4;
    }

    public void a() {
        CountDownView countDownView = this.b;
        if (countDownView != null) {
            countDownView.refreshToEnd();
        }
        WebProgressBarView webProgressBarView = this.c;
        if (webProgressBarView != null) {
            webProgressBarView.setProgress(100);
        }
    }

    public void a(int i) {
        this.d = i;
        if (b()) {
            a(this.b, i);
        } else {
            a(this.b, 8);
        }
        if (c()) {
            a(this.c, i);
        } else {
            a(this.c, 8);
        }
    }

    private void a(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        view.setVisibility(i);
    }
}
