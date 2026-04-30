package com.bytedance.sdk.component.cHk.gb.jK;

import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class jK implements Comparable<jK>, Runnable {
    private String ax;
    private int gb = 5;
    private String pFY = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public void gb(int i) {
        this.gb = i;
    }

    public int gb() {
        return this.gb;
    }

    public jK(String str) {
        this.ax = str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(jK jKVar) {
        if (gb() < jKVar.gb()) {
            return 1;
        }
        return gb() >= jKVar.gb() ? -1 : 0;
    }
}
