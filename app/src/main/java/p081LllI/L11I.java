package p081LllI;

import android.text.SpannableStringBuilder;
import org.apache.commons.io.IOUtils;
import org.htmlcleaner.lL;

/* JADX INFO: renamed from: L丨llI.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL f23505IL1Iii;

    public void ILil(lL lLVar, SpannableStringBuilder spannableStringBuilder, iILLL1 iilll1) {
    }

    public boolean Ilil() {
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract void mo2863IL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, iILLL1 iilll1);

    public IL I1I() {
        return this.f23505IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo64lLi1LL(IL il2) {
        this.f23505IL1Iii = il2;
    }

    public boolean IL1Iii(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length();
        if (this.f23505IL1Iii.m2860il() && length > 2 && spannableStringBuilder.charAt(length - 1) == '\n' && spannableStringBuilder.charAt(length - 2) == '\n') {
            return false;
        }
        spannableStringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
        return true;
    }
}
