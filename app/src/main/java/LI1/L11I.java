package LI1;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: LI1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f22370IL1Iii;

    public final SharedPreferences I1I() {
        return this.f22370IL1Iii.getSharedPreferences("playcore_split_install_internal", 0);
    }

    public final Set IL1Iii() {
        Set<String> hashSet;
        synchronized (L11I.class) {
            try {
                hashSet = I1I().getStringSet("modules_to_uninstall_if_emulated", new HashSet());
            } catch (Exception unused) {
                hashSet = new HashSet<>();
            }
            if (hashSet == null) {
                hashSet = new HashSet<>();
            }
        }
        return hashSet;
    }

    public final void ILil() {
        synchronized (L11I.class) {
            I1I().edit().putStringSet("modules_to_uninstall_if_emulated", new HashSet()).apply();
        }
    }

    public L11I(Context context) {
        this.f22370IL1Iii = context;
    }
}
