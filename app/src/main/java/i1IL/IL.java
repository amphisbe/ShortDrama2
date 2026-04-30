package I1IL;

import android.text.SpannableStringBuilder;
import lILIiLL.ILL;
import net.nightwhistler.htmlspanner.style.Style;
import org.htmlcleaner.lL;
import p081LllI.iILLL1;

/* JADX INFO: renamed from: I1IL.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL extends ILL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ILL f21044I1I;

    public IL(ILL ill) {
        super(new Style());
        this.f21044I1I = ill;
    }

    @Override // lILIiLL.ILL, p081LllI.L11I
    public void ILil(lL lLVar, SpannableStringBuilder spannableStringBuilder, iILLL1 iilll1) {
        ILL ill = this.f21044I1I;
        if (ill != null) {
            ill.ILil(lLVar, spannableStringBuilder, iilll1);
        }
    }

    @Override // lILIiLL.ILL
    /* JADX INFO: renamed from: I丨iL */
    public void mo60IiL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, Style style, iILLL1 iilll1) {
        ILL ill = this.f21044I1I;
        if (ill != null) {
            ill.mo60IiL(lLVar, spannableStringBuilder, i, i2, style, iilll1);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ILL m62L11I() {
        return this.f21044I1I;
    }

    @Override // lILIiLL.ILL
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Style mo63iILLL1() {
        return this.f21044I1I.mo63iILLL1();
    }

    @Override // p081LllI.L11I
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo64lLi1LL(p081LllI.IL il2) {
        super.mo64lLi1LL(il2);
        if (m62L11I() != null) {
            m62L11I().mo64lLi1LL(il2);
        }
    }
}
