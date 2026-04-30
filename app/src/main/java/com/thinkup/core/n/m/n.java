package com.thinkup.core.n.m;

import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUBiddingListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class n implements TUBiddingListener {
    protected TUBaseAdAdapter n;

    private void o() {
        this.n = null;
    }

    public n(TUBaseAdAdapter tUBaseAdAdapter) {
        this.n = tUBaseAdAdapter;
    }
}
