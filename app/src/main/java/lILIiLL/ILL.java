package lILIiLL;

import android.text.SpannableStringBuilder;
import net.nightwhistler.htmlspanner.style.Style;
import net.nightwhistler.htmlspanner.style.StyleValue;
import org.htmlcleaner.lL;
import p081LllI.L11I;
import p081LllI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILL extends L11I {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Style f31049ILil;

    public ILL() {
        this.f31049ILil = new Style();
    }

    /* JADX INFO: renamed from: iI丨LLL1 */
    public Style mo63iILLL1() {
        return this.f31049ILil;
    }

    public ILL(Style style) {
        this.f31049ILil = style;
    }

    @Override // p081LllI.L11I
    public void ILil(lL lLVar, SpannableStringBuilder spannableStringBuilder, iILLL1 iilll1) {
        Style styleILil = iilll1.ILil(lLVar, mo63iILLL1());
        if (spannableStringBuilder.length() > 0 && styleILil.m14247lLi1LL() == Style.DisplayStyle.BLOCK && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        if (styleILil.m14243lIiI() != null) {
            StyleValue styleValueM14243lIiI = styleILil.m14243lIiI();
            if (styleValueM14243lIiI.I1I() == StyleValue.Unit.PX) {
                if (styleValueM14243lIiI.ILil() > 0 && IL1Iii(spannableStringBuilder)) {
                    iilll1.Ilil(new p126i1.iILLL1(Integer.valueOf(styleValueM14243lIiI.ILil())), spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                    return;
                }
                return;
            }
            if (styleValueM14243lIiI.IL1Iii() > 0.0f && IL1Iii(spannableStringBuilder)) {
                iilll1.Ilil(new p126i1.iILLL1(Float.valueOf(styleValueM14243lIiI.IL1Iii())), spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
        }
    }

    @Override // p081LllI.L11I
    /* JADX INFO: renamed from: I丨L */
    public final void mo2863IL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, iILLL1 iilll1) {
        mo60IiL(lLVar, spannableStringBuilder, i, i2, iilll1.ILil(lLVar, mo63iILLL1()), iilll1);
    }

    /* JADX INFO: renamed from: I丨iL */
    public void mo60IiL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, Style style, iILLL1 iilll1) {
        if (style.m14247lLi1LL() == Style.DisplayStyle.BLOCK) {
            IL1Iii(spannableStringBuilder);
            if (style.ILL() != null) {
                StyleValue styleValueILL = style.ILL();
                if (styleValueILL.I1I() == StyleValue.Unit.PX) {
                    if (styleValueILL.ILil() > 0) {
                        IL1Iii(spannableStringBuilder);
                        iilll1.Ilil(new p126i1.iILLL1(Integer.valueOf(styleValueILL.ILil())), spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                    }
                } else if (styleValueILL.IL1Iii() > 0.0f) {
                    IL1Iii(spannableStringBuilder);
                    iilll1.Ilil(new p126i1.iILLL1(Float.valueOf(styleValueILL.IL1Iii())), spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                }
            }
        }
        if (spannableStringBuilder.length() > i) {
            iilll1.m2864IL(new net.nightwhistler.htmlspanner.style.IL1Iii(I1I().m2857iILLL1().IL1Iii(), style, i, spannableStringBuilder.length()));
        } else {
            spannableStringBuilder.length();
        }
    }
}
