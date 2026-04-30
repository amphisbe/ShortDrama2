package LiI1III;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import es.dmoral.toasty.R$color;
import es.dmoral.toasty.R$drawable;
import es.dmoral.toasty.R$id;
import es.dmoral.toasty.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static int f22909I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Typeface f22910IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Typeface f22911ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static boolean f22912Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean f1745IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Toast f1746lLi1LL;

    public static Toast I1I(Context context, CharSequence charSequence, int i) {
        return m2303IL(context, charSequence, i, null, false);
    }

    static {
        Typeface typefaceCreate = Typeface.create("sans-serif-condensed", 0);
        f22910IL1Iii = typefaceCreate;
        f22911ILil = typefaceCreate;
        f22909I1I = 16;
        f1745IL = true;
        f22912Ilil = true;
        f1746lLi1LL = null;
    }

    public static Toast IL1Iii(Context context, CharSequence charSequence, Drawable drawable, int i, int i2, int i3, boolean z, boolean z2) {
        Toast toastMakeText = Toast.makeText(context, "", i3);
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.toast_layout, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.toast_icon);
        TextView textView = (TextView) viewInflate.findViewById(R$id.toast_text);
        ILil.I1I(viewInflate, z2 ? ILil.m2304IL(context, i) : ILil.ILil(context, R$drawable.toast_frame));
        if (!z) {
            imageView.setVisibility(8);
        } else {
            if (drawable == null) {
                throw new IllegalArgumentException("Avoid passing 'icon' as null if 'withIcon' is set to true");
            }
            if (f1745IL) {
                drawable = ILil.Ilil(drawable, i2);
            }
            ILil.I1I(imageView, drawable);
        }
        textView.setText(charSequence);
        textView.setTextColor(i2);
        textView.setTypeface(f22911ILil);
        textView.setTextSize(2, f22909I1I);
        toastMakeText.setView(viewInflate);
        if (!f22912Ilil) {
            Toast toast = f1746lLi1LL;
            if (toast != null) {
                toast.cancel();
            }
            f1746lLi1LL = toastMakeText;
        }
        return toastMakeText;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Toast m2303IL(Context context, CharSequence charSequence, int i, Drawable drawable, boolean z) {
        return IL1Iii(context, charSequence, drawable, ILil.IL1Iii(context, R$color.normalColor), ILil.IL1Iii(context, R$color.defaultTextColor), i, z, true);
    }

    public static Toast ILil(Context context, int i, int i2) {
        return m2303IL(context, context.getString(i), i2, null, false);
    }
}
