package l1;

import android.widget.EditText;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL1Iii {
    public static void IL1Iii(EditText editText) {
        lLi1LL.m12778IL(editText, "");
    }

    public static void Ilil(EditText editText, int i) {
        if (editText != null) {
            editText.setTextColor(editText.getContext().getResources().getColor(i));
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m12776iILLL1(EditText editText, String str) {
        if (editText != null) {
            editText.setSelection(str.length());
        }
    }

    public static void I1I(EditText editText, int i) {
        lLi1LL.ILil(editText, i);
    }

    public static String ILil(EditText editText) {
        return lLi1LL.IL1Iii(editText);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m12775IL(EditText editText, String str) {
        lLi1LL.m12778IL(editText, str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m12777lLi1LL(EditText editText, String str) {
        m12775IL(editText, str);
        m12776iILLL1(editText, str);
    }
}
