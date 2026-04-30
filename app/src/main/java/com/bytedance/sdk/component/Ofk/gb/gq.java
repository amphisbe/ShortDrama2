package com.bytedance.sdk.component.Ofk.gb;

import com.bytedance.sdk.component.Ofk.gb.ax;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gq<T extends ax> {
    private int gb;
    private BlockingQueue<T> pFY = new LinkedBlockingQueue();

    public static gq gb(int i) {
        return new gq(i);
    }

    public T gb() {
        return this.pFY.poll();
    }

    private gq(int i) {
        this.gb = i;
    }

    public boolean gb(T t) {
        if (t == null) {
            return false;
        }
        t.gb();
        if (this.pFY.size() >= this.gb) {
            return false;
        }
        return this.pFY.offer(t);
    }
}
