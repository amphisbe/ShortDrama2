package com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY;

import com.bytedance.sdk.component.cHk.pFY.gb.gq.gb;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class gq<T extends com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> {
    private Queue<String> ax;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gb;
    private String gq;
    private Queue<T> pFY = new ConcurrentLinkedQueue();

    public void gb(T t) {
        Queue<T> queue = this.pFY;
        if (queue == null || t == null) {
            return;
        }
        queue.offer(t);
    }

    public synchronized boolean pFY(int i, int i2) {
        int size = this.pFY.size();
        int iGb = this.gb.gb();
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb(this.gq + " size:" + size + " cacheCount:" + iGb + " message:" + i);
        return (i == 2 || i == 1) ? com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.ax() ? size > 0 : size >= iGb : size >= iGb;
    }

    public gq(com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar, Queue<String> queue, String str) {
        this.gb = gbVar;
        this.ax = queue;
        this.gq = str;
    }

    public synchronized List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> gb(int i, int i2) {
        if (!pFY(i, i2)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.gb.gb());
        do {
            T tPoll = this.pFY.poll();
            if (tPoll == null) {
                break;
            }
            arrayList.add(tPoll);
        } while (arrayList.size() != this.gb.pFY());
        return arrayList;
    }

    public synchronized void gb(int i, List<T> list) {
        if (i != -1 && i != 200 && i != 509) {
            this.pFY.addAll(list);
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb(this.gq + " memory size: " + this.pFY.size());
    }
}
