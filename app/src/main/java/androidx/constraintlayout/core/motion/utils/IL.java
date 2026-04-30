package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract /* synthetic */ class IL {
    static {
        String str = TypedValues.MotionScene.NAME;
    }

    public static int ILil(int i) {
        if (i != 600) {
            return i != 601 ? -1 : 1;
        }
        return 2;
    }

    public static int IL1Iii(String str) {
        str.getClass();
        if (!str.equals(TypedValues.MotionScene.S_DEFAULT_DURATION)) {
            if (!str.equals(TypedValues.MotionScene.S_LAYOUT_DURING_TRANSITION)) {
                return -1;
            }
            return 601;
        }
        return 600;
    }
}
