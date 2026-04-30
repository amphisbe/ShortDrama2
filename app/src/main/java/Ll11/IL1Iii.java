package Ll11;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import com.gyf.immersionbar.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f23082I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f23083IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f23084ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f23085Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f1942IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final float f1943iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f1944lLi1LL;

    public final int I1I(Context context, String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", "android");
            if (identifier > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                int dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier);
                if (dimensionPixelSize2 >= dimensionPixelSize) {
                    return dimensionPixelSize2;
                }
                float f = (dimensionPixelSize * Resources.getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density;
                return (int) (f >= 0.0f ? f + 0.5f : f - 0.5f);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return 0;
    }

    public final int Ilil(Context context) {
        if (m2414il((Activity) context)) {
            return I1I(context, this.f1944lLi1LL ? "navigation_bar_height" : "navigation_bar_height_landscape");
        }
        return 0;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m2412iILLL1(Context context) {
        if (m2414il((Activity) context)) {
            return I1I(context, "navigation_bar_width");
        }
        return 0;
    }

    public int IL1Iii() {
        return this.f23084ILil;
    }

    public boolean ILL() {
        return this.f23082I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m2408IL() {
        return this.f1942IL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final float m2409IiL(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        float f = displayMetrics.widthPixels;
        float f2 = displayMetrics.density;
        return Math.min(f / f2, displayMetrics.heightPixels / f2);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m2410Ll1() {
        return this.f1943iILLL1 >= 600.0f || this.f1944lLi1LL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m2411L11I() {
        return this.f23083IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m2413lLi1LL() {
        return this.f23085Ilil;
    }

    public IL1Iii(Activity activity) {
        boolean z;
        if (activity.getResources().getConfiguration().orientation == 1) {
            z = true;
        } else {
            z = false;
        }
        this.f1944lLi1LL = z;
        this.f1943iILLL1 = m2409IiL(activity);
        this.f23083IL1Iii = I1I(activity, "status_bar_height");
        this.f23084ILil = ILil(activity);
        int iIlil = Ilil(activity);
        this.f1942IL = iIlil;
        this.f23085Ilil = m2412iILLL1(activity);
        this.f23082I1I = iIlil > 0;
    }

    public final int ILil(Activity activity) {
        int measuredHeight;
        View viewFindViewById = activity.getWindow().findViewById(R$id.action_bar_container);
        if (viewFindViewById != null) {
            measuredHeight = viewFindViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (measuredHeight == 0) {
            TypedValue typedValue = new TypedValue();
            activity.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
            return TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
        }
        return measuredHeight;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m2414il(Activity activity) {
        if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
            return false;
        }
        if (lIiI.m2476lLi1LL()) {
            if (!lIiI.m2473L11I()) {
                if (Settings.Global.getInt(activity.getContentResolver(), "navigationbar_is_min", 0) != 0) {
                    return false;
                }
            } else if (Settings.System.getInt(activity.getContentResolver(), "navigationbar_is_min", 0) != 0) {
                return false;
            }
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        int i3 = displayMetrics2.heightPixels;
        if (i2 - displayMetrics2.widthPixels <= 0 && i - i3 <= 0) {
            return false;
        }
        return true;
    }
}
