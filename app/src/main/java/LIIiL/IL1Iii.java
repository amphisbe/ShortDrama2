package LIIiL;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL1Iii {
    public static boolean I1I(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }

    public static boolean IL1Iii(Context context) {
        if (context instanceof Activity) {
            return !I1I((Activity) context);
        }
        if (context instanceof ContextWrapper) {
            if (((ContextWrapper) context).getBaseContext() instanceof Activity) {
                return !I1I((Activity) r2.getBaseContext());
            }
        }
        return true;
    }

    public static boolean ILil(FragmentActivity fragmentActivity, String str) {
        if (I1I(fragmentActivity) || fragmentActivity.getSupportFragmentManager().findFragmentByTag(str) != null) {
            return false;
        }
        return true;
    }
}
