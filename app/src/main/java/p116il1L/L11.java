package p116il1L;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: il1L丨.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class L11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AtomicInteger f30342IL1Iii = new AtomicInteger();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final AtomicInteger f30343ILil = new AtomicInteger();

    public void I1I() {
        this.f30343ILil.set(0);
    }

    public void IL1Iii() {
        this.f30343ILil.getAndIncrement();
    }

    public void ILil() {
        this.f30342IL1Iii.getAndIncrement();
    }
}
