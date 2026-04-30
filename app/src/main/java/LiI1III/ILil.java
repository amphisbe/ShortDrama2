package LiI1III;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import es.dmoral.toasty.R$drawable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ILil {
    public static Drawable Ilil(Drawable drawable, int i) {
        drawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        return drawable;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Drawable m2304IL(Context context, int i) {
        return Ilil((NinePatchDrawable) ILil(context, R$drawable.toast_frame), i);
    }

    public static void I1I(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static int IL1Iii(Context context, int i) {
        return ContextCompat.getColor(context, i);
    }

    public static Drawable ILil(Context context, int i) {
        return AppCompatResources.getDrawable(context, i);
    }
}
