package LIL;

import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;

/* JADX INFO: renamed from: LIL.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class lIiI {
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m2025IL(ImageView.ScaleType scaleType) {
        return (scaleType == null || IL1Iii.f22475IL1Iii[scaleType.ordinal()] == 1) ? false : true;
    }

    /* JADX INFO: renamed from: LIL.lIi丨I$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f22475IL1Iii;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f22475IL1Iii = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static void IL1Iii(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        }
        if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    public static boolean I1I(ImageView imageView) {
        if (imageView.getDrawable() != null) {
            return true;
        }
        return false;
    }

    public static int ILil(int i) {
        return (i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
    }
}
