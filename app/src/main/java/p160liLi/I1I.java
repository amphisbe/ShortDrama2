package p160liLi;

import org.greenrobot.eclipse.core.runtime.CoreException;
import p165lil.li11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class I1I {
    public static void IL1Iii(int i, String str) throws CoreException {
        ILil(i, str, null);
    }

    public static void ILil(int i, String str, Throwable th) throws CoreException {
        throw new CoreException(new li11(i == 0 ? 0 : 1 << ((i % 100) / 33), "org.greenrobot.eclipse.core.filesystem", i, str, th));
    }
}
