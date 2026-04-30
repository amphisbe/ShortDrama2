package p042L1ll;

import java.lang.ref.WeakReference;
import org.zeroturnaround.javarebel.ClassEventListener;
import org.zeroturnaround.javarebel.ReloaderFactory;

/* JADX INFO: renamed from: L1丨ll.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1 implements InterfaceC1235ILl {

    /* JADX INFO: renamed from: L1丨ll.丨丨丨1丨$IL1Iii */
    public static class IL1Iii implements ClassEventListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final WeakReference f22315IL1Iii;

        public IL1Iii(C1236Lil c1236Lil) {
            this.f22315IL1Iii = new WeakReference(c1236Lil);
        }
    }

    @Override // p042L1ll.InterfaceC1235ILl
    public void IL1Iii(C1236Lil c1236Lil) {
        ReloaderFactory.getInstance().addClassReloadListener(new IL1Iii(c1236Lil));
    }
}
