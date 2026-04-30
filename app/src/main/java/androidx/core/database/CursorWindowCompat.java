package androidx.core.database;

import android.database.CursorWindow;
import android.os.Build;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class CursorWindowCompat {

    @RequiresApi(28)
    public static class Api28Impl {
        public static CursorWindow createCursorWindow(String str, long j) {
            return new CursorWindow(str, j);
        }

        private Api28Impl() {
        }
    }

    public static CursorWindow create(String str, long j) {
        return Build.VERSION.SDK_INT >= 28 ? Api28Impl.createCursorWindow(str, j) : new CursorWindow(str);
    }

    private CursorWindowCompat() {
    }
}
