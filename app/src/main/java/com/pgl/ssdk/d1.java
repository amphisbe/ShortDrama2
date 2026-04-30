package com.pgl.ssdk;

import com.pgl.ssdk.c1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class d1<T extends c1> {
    private int a;
    private BlockingQueue<T> b = new LinkedBlockingQueue();

    public static d1 a(int i) {
        return new d1(i);
    }

    public T a() {
        return this.b.poll();
    }

    private d1(int i) {
        this.a = i;
    }
}
