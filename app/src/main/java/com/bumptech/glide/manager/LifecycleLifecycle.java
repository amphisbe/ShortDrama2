package com.bumptech.glide.manager;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p048LIl.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class LifecycleLifecycle implements ILL, LifecycleObserver {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Set f4585ill = new HashSet();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Lifecycle f4586;

    @Override // com.bumptech.glide.manager.ILL
    public void IL1Iii(Ll1 ll1) {
        this.f4585ill.remove(ll1);
    }

    @Override // com.bumptech.glide.manager.ILL
    public void ILil(Ll1 ll1) {
        this.f4585ill.add(ll1);
        if (this.f4586.getCurrentState() == Lifecycle.State.DESTROYED) {
            ll1.onDestroy();
        } else if (this.f4586.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            ll1.onStart();
        } else {
            ll1.onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        Iterator it = Ll1.m2072il(this.f4585ill).iterator();
        while (it.hasNext()) {
            ((Ll1) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(LifecycleOwner lifecycleOwner) {
        Iterator it = Ll1.m2072il(this.f4585ill).iterator();
        while (it.hasNext()) {
            ((Ll1) it.next()).onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(LifecycleOwner lifecycleOwner) {
        Iterator it = Ll1.m2072il(this.f4585ill).iterator();
        while (it.hasNext()) {
            ((Ll1) it.next()).onStop();
        }
    }

    public LifecycleLifecycle(Lifecycle lifecycle) {
        this.f4586 = lifecycle;
        lifecycle.addObserver(this);
    }
}
