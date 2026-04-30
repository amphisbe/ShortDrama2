package p005IIiI;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: renamed from: IIi丨丨I.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static volatile boolean f21226IL1Iii = true;

    public static Drawable ILil(Context context, Context context2, int i) {
        return I1I(context, context2, i, null);
    }

    public static Drawable I1I(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f21226IL1Iii) {
                return Ilil(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return ContextCompat.getDrawable(context2, i);
        } catch (NoClassDefFoundError unused2) {
            f21226IL1Iii = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m247IL(context2, i, theme);
    }

    public static Drawable Ilil(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, theme);
            contextThemeWrapper.applyOverrideConfiguration(theme.getResources().getConfiguration());
            context = contextThemeWrapper;
        }
        return AppCompatResources.getDrawable(context, i);
    }

    public static Drawable IL1Iii(Context context, int i, Resources.Theme theme) {
        return I1I(context, context, i, theme);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Drawable m247IL(Context context, int i, Resources.Theme theme) {
        return ResourcesCompat.getDrawable(context.getResources(), i, theme);
    }
}
