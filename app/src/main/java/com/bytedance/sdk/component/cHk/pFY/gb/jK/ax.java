package com.bytedance.sdk.component.cHk.pFY.gb.jK;

import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class ax implements Comparable<ax>, Runnable {
    private String ax;
    private int gb = 5;
    private String pFY = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public int gb() {
        return this.gb;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(ax axVar) {
        if (gb() < axVar.gb()) {
            return 1;
        }
        return gb() >= axVar.gb() ? -1 : 0;
    }

    public ax(String str) {
        this.ax = str;
    }
}
