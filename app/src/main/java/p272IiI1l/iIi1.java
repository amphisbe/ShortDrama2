package p272IiI1l;

import org.greenrobot.osgi.framework.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iIi1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final iIi1 f34018IL1Iii = new iIi1();

    public String IL1Iii(Object obj) {
        if (obj == null) {
            return null;
        }
        L11I.ILil(obj.getClass());
        return null;
    }

    public static iIi1 ILil() {
        return f34018IL1Iii;
    }

    public boolean I1I() {
        IiL.IL1Iii();
        String property = System.getProperty("eclipse.jobs.daemon");
        if (property == null) {
            return true;
        }
        return "true".equalsIgnoreCase(property);
    }
}
