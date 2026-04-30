package p010ILLIi;

import java.util.ArrayList;
import java.util.List;
import p266.IiL;

/* JADX INFO: renamed from: ILL丨Ii.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f21360IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: ILL丨Ii.iI丨LLL1$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Class f21361IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final IiL f21362ILil;

        public boolean IL1Iii(Class cls) {
            return this.f21361IL1Iii.isAssignableFrom(cls);
        }

        public IL1Iii(Class cls, IiL iiL) {
            this.f21361IL1Iii = cls;
            this.f21362ILil = iiL;
        }
    }

    public synchronized void IL1Iii(Class cls, IiL iiL) {
        this.f21360IL1Iii.add(new IL1Iii(cls, iiL));
    }

    public synchronized IiL ILil(Class cls) {
        int size = this.f21360IL1Iii.size();
        for (int i = 0; i < size; i++) {
            IL1Iii iL1Iii = (IL1Iii) this.f21360IL1Iii.get(i);
            if (iL1Iii.IL1Iii(cls)) {
                return iL1Iii.f21362ILil;
            }
        }
        return null;
    }
}
