package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: renamed from: com.airbnb.lottie.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class iILLl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f24675IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Throwable f24676ILil;

    public iILLl(Object obj) {
        this.f24675IL1Iii = obj;
        this.f24676ILil = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iILLl)) {
            return false;
        }
        iILLl iilll = (iILLl) obj;
        if (ILil() != null && ILil().equals(iilll.ILil())) {
            return true;
        }
        if (IL1Iii() == null || iilll.IL1Iii() == null) {
            return false;
        }
        return IL1Iii().toString().equals(IL1Iii().toString());
    }

    public Throwable IL1Iii() {
        return this.f24676ILil;
    }

    public Object ILil() {
        return this.f24675IL1Iii;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{ILil(), IL1Iii()});
    }

    public iILLl(Throwable th) {
        this.f24676ILil = th;
        this.f24675IL1Iii = null;
    }
}
