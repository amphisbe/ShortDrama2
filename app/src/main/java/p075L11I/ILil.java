package p075L11I;

import android.graphics.Path;
import iIi1.ILL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f23375IL1Iii = new ArrayList();

    public void IL1Iii(lL lLVar) {
        this.f23375IL1Iii.add(lLVar);
    }

    public void ILil(Path path) {
        for (int size = this.f23375IL1Iii.size() - 1; size >= 0; size--) {
            ILL.ILil(path, (lL) this.f23375IL1Iii.get(size));
        }
    }
}
