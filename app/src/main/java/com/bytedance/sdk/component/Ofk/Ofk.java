package com.bytedance.sdk.component.Ofk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class Ofk implements Comparable<Ofk>, Runnable {
    private int gb;
    private String pFY;

    public Ofk(String str, int i) {
        this.gb = 0;
        this.gb = i == 0 ? 5 : i;
        this.pFY = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(Ofk ofk) {
        if (getPriority() < ofk.getPriority()) {
            return 1;
        }
        return getPriority() >= ofk.getPriority() ? -1 : 0;
    }

    public String getName() {
        return this.pFY;
    }

    public int getPriority() {
        return this.gb;
    }

    public void setPriority(int i) {
        this.gb = i;
    }

    public Ofk(String str) {
        this.gb = 5;
        this.pFY = str;
    }
}
