package androidx.constraintlayout.motion.utils;

import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ViewState {
    public int bottom;
    public int left;
    public int right;
    public float rotation;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    public int f23553top;

    public int height() {
        return this.bottom - this.f23553top;
    }

    public int width() {
        return this.right - this.left;
    }

    public void getState(View view) {
        this.left = view.getLeft();
        this.f23553top = view.getTop();
        this.right = view.getRight();
        this.bottom = view.getBottom();
        this.rotation = view.getRotation();
    }
}
