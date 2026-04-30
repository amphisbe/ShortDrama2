package p139il1Li;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i丨l1Li.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ILLIi {
    public static final boolean IL1Iii(Throwable th, Class expected) {
        Intrinsics.checkNotNullParameter(expected, "expected");
        if (th != null) {
            return expected.isInstance(th) || IL1Iii(th.getCause(), expected);
        }
        return false;
    }
}
