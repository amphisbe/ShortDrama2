package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Rct extends YogaNodeJNIBase {
    public void Db() {
        long j = this.gb;
        if (j != 0) {
            this.gb = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }

    public void finalize() throws Throwable {
        try {
            Db();
        } finally {
            super.finalize();
        }
    }
}
