package p163li;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: li丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static volatile IL f31327ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Set f31328IL1Iii = new HashSet();

    public static IL IL1Iii() {
        IL il2;
        IL il3 = f31327ILil;
        if (il3 != null) {
            return il3;
        }
        synchronized (IL.class) {
            try {
                il2 = f31327ILil;
                if (il2 == null) {
                    il2 = new IL();
                    f31327ILil = il2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return il2;
    }

    public Set ILil() {
        Set setUnmodifiableSet;
        synchronized (this.f31328IL1Iii) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f31328IL1Iii);
        }
        return setUnmodifiableSet;
    }
}
