package com.bumptech.glide.manager;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p048LIl.Ll1;

/* JADX INFO: renamed from: com.bumptech.glide.manager.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class llL1ii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f24958I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Set f24959IL1Iii = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Set f24960ILil = new HashSet();

    public void I1I() {
        this.f24958I1I = true;
        for (p184li11.ILil iLil : Ll1.m2072il(this.f24959IL1Iii)) {
            if (iLil.isRunning() || iLil.mo4313iILLL1()) {
                iLil.clear();
                this.f24960ILil.add(iLil);
            }
        }
    }

    public boolean IL1Iii(p184li11.ILil iLil) {
        boolean z = true;
        if (iLil == null) {
            return true;
        }
        boolean zRemove = this.f24959IL1Iii.remove(iLil);
        if (!this.f24960ILil.remove(iLil) && !zRemove) {
            z = false;
        }
        if (z) {
            iLil.clear();
        }
        return z;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m4305IL() {
        this.f24958I1I = true;
        for (p184li11.ILil iLil : Ll1.m2072il(this.f24959IL1Iii)) {
            if (iLil.isRunning()) {
                iLil.pause();
                this.f24960ILil.add(iLil);
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m4307lLi1LL() {
        this.f24958I1I = false;
        for (p184li11.ILil iLil : Ll1.m2072il(this.f24959IL1Iii)) {
            if (!iLil.mo4313iILLL1() && !iLil.isRunning()) {
                iLil.mo4316il();
            }
        }
        this.f24960ILil.clear();
    }

    public void ILil() {
        Iterator it = Ll1.m2072il(this.f24959IL1Iii).iterator();
        while (it.hasNext()) {
            IL1Iii((p184li11.ILil) it.next());
        }
        this.f24960ILil.clear();
    }

    public void Ilil() {
        for (p184li11.ILil iLil : Ll1.m2072il(this.f24959IL1Iii)) {
            if (!iLil.mo4313iILLL1() && !iLil.mo4315lLi1LL()) {
                iLil.clear();
                if (this.f24958I1I) {
                    this.f24960ILil.add(iLil);
                } else {
                    iLil.mo4316il();
                }
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m4306iILLL1(p184li11.ILil iLil) {
        this.f24959IL1Iii.add(iLil);
        if (!this.f24958I1I) {
            iLil.mo4316il();
            return;
        }
        iLil.clear();
        Log.isLoggable("RequestTracker", 2);
        this.f24960ILil.add(iLil);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f24959IL1Iii.size() + ", isPaused=" + this.f24958I1I + "}";
    }
}
