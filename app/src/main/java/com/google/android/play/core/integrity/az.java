package com.google.android.play.core.integrity;

import p019IlILil.iIi1;
import p019IlILil.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class az implements iIi1 {
    private final lL a;
    private final lL b;

    public static az c(lL lLVar, lL lLVar2) {
        return new az(lLVar, lLVar2);
    }

    @Override // p019IlILil.llliI
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ay a() {
        return new ay(this.a, this.b);
    }

    private az(lL lLVar, lL lLVar2) {
        this.a = lLVar;
        this.b = lLVar2;
    }
}
