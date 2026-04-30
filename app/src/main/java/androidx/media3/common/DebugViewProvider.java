package androidx.media3.common;

import android.view.SurfaceView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public interface DebugViewProvider {
    public static final DebugViewProvider NONE = new DebugViewProvider() { // from class: androidx.media3.common.iI丨LLL1
        @Override // androidx.media3.common.DebugViewProvider
        public final SurfaceView getDebugPreviewSurfaceView(int i, int i2) {
            return IiL.IL1Iii(i, i2);
        }
    };

    SurfaceView getDebugPreviewSurfaceView(int i, int i2);
}
