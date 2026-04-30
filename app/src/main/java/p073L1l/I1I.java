package p073L1l;

import java.util.Queue;
import p048LIl.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Queue f23335IL1Iii = Ll1.m2071lLi1LL(20);

    public abstract InterfaceC1303ILl IL1Iii();

    public void I1I(InterfaceC1303ILl interfaceC1303ILl) {
        if (this.f23335IL1Iii.size() < 20) {
            this.f23335IL1Iii.offer(interfaceC1303ILl);
        }
    }

    public InterfaceC1303ILl ILil() {
        InterfaceC1303ILl interfaceC1303ILl = (InterfaceC1303ILl) this.f23335IL1Iii.poll();
        return interfaceC1303ILl == null ? IL1Iii() : interfaceC1303ILl;
    }
}
