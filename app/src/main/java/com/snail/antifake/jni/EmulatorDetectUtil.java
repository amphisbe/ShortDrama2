package com.snail.antifake.jni;

import android.content.Context;
import p105iL.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class EmulatorDetectUtil {
    public static native boolean detect();

    static {
        System.loadLibrary("emulator_check");
    }

    public static boolean IL1Iii() {
        return detect();
    }

    public static boolean ILil(Context context) {
        if (!IL1Iii.ILil(context) && !detect()) {
            return false;
        }
        return true;
    }
}
