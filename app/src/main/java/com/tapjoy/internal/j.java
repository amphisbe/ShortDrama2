package com.tapjoy.internal;

import java.util.ArrayList;
import java.util.Observable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class j extends Observable {
    public final ArrayList a = new ArrayList();

    @Override // java.util.Observable
    public final void setChanged() {
        super.setChanged();
        notifyObservers();
    }
}
