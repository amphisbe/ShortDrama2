package p079LilIi;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Queue f23478IL1Iii = ILil(20);

    public abstract InterfaceC1311il IL1Iii();

    public static Queue ILil(int i) {
        return new ArrayDeque(i);
    }

    public InterfaceC1311il I1I() {
        InterfaceC1311il interfaceC1311il = (InterfaceC1311il) this.f23478IL1Iii.poll();
        return interfaceC1311il == null ? IL1Iii() : interfaceC1311il;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2828IL(InterfaceC1311il interfaceC1311il) {
        if (this.f23478IL1Iii.size() < 20) {
            this.f23478IL1Iii.offer(interfaceC1311il);
        }
    }
}
