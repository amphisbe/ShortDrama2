package p123iliiL;

import com.google.android.datatransport.Priority;

/* JADX INFO: renamed from: il丨iiL丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL {
    public abstract Object I1I();

    public abstract Integer IL1Iii();

    public abstract lLi1LL ILil();

    public abstract iILLL1 Ilil();

    /* JADX INFO: renamed from: I丨L */
    public abstract Priority mo10706IL();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static IL m10707IiL(Object obj, iILLL1 iilll1) {
        return new IL1Iii(null, obj, Priority.DEFAULT, iilll1, null);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static IL m10708L11I(int i, Object obj) {
        return new IL1Iii(Integer.valueOf(i), obj, Priority.VERY_LOW, null, null);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static IL m10709iILLL1(Object obj) {
        return new IL1Iii(null, obj, Priority.DEFAULT, null, null);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL m10710lLi1LL(int i, Object obj) {
        return new IL1Iii(Integer.valueOf(i), obj, Priority.DEFAULT, null, null);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static IL m10711il(Object obj) {
        return new IL1Iii(null, obj, Priority.HIGHEST, null, null);
    }
}
