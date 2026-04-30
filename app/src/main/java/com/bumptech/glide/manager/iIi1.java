package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p048LIl.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class iIi1 implements Ll1 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Set f4597ill = Collections.newSetFromMap(new WeakHashMap());

    public void I1I(iIilII1.ILL ill) {
        this.f4597ill.add(ill);
    }

    public void IL1Iii() {
        this.f4597ill.clear();
    }

    public List ILil() {
        return Ll1.m2072il(this.f4597ill);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m4302IL(iIilII1.ILL ill) {
        this.f4597ill.remove(ill);
    }

    @Override // com.bumptech.glide.manager.Ll1
    public void onDestroy() {
        Iterator it = Ll1.m2072il(this.f4597ill).iterator();
        while (it.hasNext()) {
            ((iIilII1.ILL) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.Ll1
    public void onStart() {
        Iterator it = Ll1.m2072il(this.f4597ill).iterator();
        while (it.hasNext()) {
            ((iIilII1.ILL) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.Ll1
    public void onStop() {
        Iterator it = Ll1.m2072il(this.f4597ill).iterator();
        while (it.hasNext()) {
            ((iIilII1.ILL) it.next()).onStop();
        }
    }
}
