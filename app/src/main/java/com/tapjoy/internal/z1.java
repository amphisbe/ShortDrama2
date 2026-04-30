package com.tapjoy.internal;

import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class z1 implements Observer {
    public final /* synthetic */ CountDownLatch a;
    public final /* synthetic */ b2 b;

    public z1(b2 b2Var, CountDownLatch countDownLatch) {
        this.b = b2Var;
        this.a = countDownLatch;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        p.b.deleteObserver(this);
        if (obj instanceof Boolean) {
            this.b.a = Boolean.TRUE.equals(obj);
        } else if (obj instanceof String) {
            b2 b2Var = this.b;
            String str = (String) obj;
            b2Var.b = str;
            b2Var.e.j = str;
        }
        this.a.countDown();
    }
}
