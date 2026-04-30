package LiiLIiIL;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL1Iii {
    public static void IL1Iii(AppCompatActivity appCompatActivity, int i, int i2, boolean z) {
        ILil(appCompatActivity, false, false, i, i2, z);
    }

    public static void I1I(Activity activity, boolean z) {
        Window window = activity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        View decorView = window.getDecorView();
        if (z) {
            decorView.setSystemUiVisibility(9472);
        } else {
            window.getDecorView().setSystemUiVisibility(1280);
        }
        View childAt = ((ViewGroup) window.findViewById(R.id.content)).getChildAt(0);
        if (childAt != null) {
            childAt.setFitsSystemWindows(false);
            ViewCompat.requestApplyInsets(childAt);
        }
    }

    public static void ILil(AppCompatActivity appCompatActivity, boolean z, boolean z2, int i, int i2, boolean z3) {
        boolean z4;
        try {
            Window window = appCompatActivity.getWindow();
            boolean z5 = false;
            boolean z6 = true;
            if (z && z2) {
                window.clearFlags(201326592);
                if (i == 0) {
                    z5 = true;
                }
                ILil.m2365IL(appCompatActivity, true, true, z5, z3);
                window.addFlags(Integer.MIN_VALUE);
            } else if (!z && !z2) {
                window.requestFeature(1);
                window.clearFlags(201326592);
                if (i != 0) {
                    z6 = false;
                }
                ILil.m2365IL(appCompatActivity, false, false, z6, z3);
                window.addFlags(Integer.MIN_VALUE);
            } else if (!z) {
                window.requestFeature(1);
                window.clearFlags(201326592);
                if (i == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ILil.m2365IL(appCompatActivity, false, true, z4, z3);
                window.addFlags(Integer.MIN_VALUE);
            } else {
                return;
            }
            window.setStatusBarColor(i);
            window.setNavigationBarColor(i2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
