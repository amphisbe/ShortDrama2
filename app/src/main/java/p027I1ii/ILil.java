package p027I1ii;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f21894IL1Iii;

    public ILil() {
        this.f21894IL1Iii = new ArrayList();
    }

    public void IL1Iii() {
        for (Runnable runnable : this.f21894IL1Iii) {
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
