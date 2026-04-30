package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Rect {
    public int bottom;
    public int left;
    public int right;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    public int f23548top;

    public int height() {
        return this.bottom - this.f23548top;
    }

    public int width() {
        return this.right - this.left;
    }
}
