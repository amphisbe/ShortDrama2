package p262lILiL;

import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;

/* JADX INFO: renamed from: 丨l丨ILiL.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class lIiI {

    /* JADX INFO: renamed from: 丨l丨ILiL.lIi丨I$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f33959IL1Iii;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f33959IL1Iii = iArr;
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

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m16997IL(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (IL1Iii.f33959IL1Iii[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalStateException("Matrix scale type is not supported");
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
