package com.bytedance.sdk.component.Ofk;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi<V> extends FutureTask<V> implements Comparable<Czi<V>> {
    private int gb;
    private int pFY;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(Czi czi) {
        if (gb() < czi.gb()) {
            return 1;
        }
        return gb() > czi.gb() ? -1 : 0;
    }

    public Czi(Callable<V> callable, int i, int i2) {
        super(callable);
        this.gb = i == -1 ? 5 : i;
        this.pFY = i2;
    }

    public int gb() {
        return this.gb;
    }
}
