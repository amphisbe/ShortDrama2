package l1;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

/* JADX INFO: renamed from: l1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class lLi1LL {
    public static void I1I(TextView textView, int i) {
        if (textView != null) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, textView.getContext().getResources().getDrawable(i), (Drawable) null);
        }
    }

    public static String IL1Iii(TextView textView) {
        return textView != null ? textView.getText().toString().trim() : "";
    }

    public static void ILil(TextView textView, int i) {
        if (textView != null) {
            textView.setBackground(ContextCompat.getDrawable(textView.getContext(), i));
        }
    }

    public static void Ilil(TextView textView, int i) {
        if (textView != null) {
            textView.setTextColor(textView.getContext().getResources().getColor(i));
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m12778IL(TextView textView, String str) {
        if (textView == null || TextUtils.isEmpty(str)) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m12779lLi1LL(TextView textView, int i) {
        if (textView != null) {
            textView.setTextColor(i);
        }
    }
}
