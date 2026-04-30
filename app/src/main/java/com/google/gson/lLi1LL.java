package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.gson.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class lLi1LL extends IiL implements Iterable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ArrayList f7751ill = new ArrayList();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m6971IiL(IiL iiL) {
        if (iiL == null) {
            iiL = L11I.f7634ill;
        }
        this.f7751ill.add(iiL);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof lLi1LL) && ((lLi1LL) obj).f7751ill.equals(this.f7751ill);
        }
        return true;
    }

    public int hashCode() {
        return this.f7751ill.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f7751ill.iterator();
    }
}
