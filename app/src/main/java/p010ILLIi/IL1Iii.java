package p010ILLIi;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f21354IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: ILL丨Ii.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C0008IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Class f21355IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final p266.IL1Iii f21356ILil;

        public boolean IL1Iii(Class cls) {
            return this.f21355IL1Iii.isAssignableFrom(cls);
        }

        public C0008IL1Iii(Class cls, p266.IL1Iii iL1Iii) {
            this.f21355IL1Iii = cls;
            this.f21356ILil = iL1Iii;
        }
    }

    public synchronized void IL1Iii(Class cls, p266.IL1Iii iL1Iii) {
        this.f21354IL1Iii.add(new C0008IL1Iii(cls, iL1Iii));
    }

    public synchronized p266.IL1Iii ILil(Class cls) {
        for (C0008IL1Iii c0008IL1Iii : this.f21354IL1Iii) {
            if (c0008IL1Iii.IL1Iii(cls)) {
                return c0008IL1Iii.f21356ILil;
            }
        }
        return null;
    }
}
