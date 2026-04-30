package lILIiLL;

import net.nightwhistler.htmlspanner.style.Style;
import net.nightwhistler.htmlspanner.style.StyleValue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ILil extends ILL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final StyleValue f31050I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final StyleValue f16916IL;

    public ILil(float f, float f2) {
        StyleValue.Unit unit = StyleValue.Unit.EM;
        this.f31050I1I = new StyleValue(f, unit);
        this.f16916IL = new StyleValue(f2, unit);
    }

    @Override // lILIiLL.ILL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public Style mo63iILLL1() {
        return super.mo63iILLL1().I11L(this.f31050I1I).m14250l(Style.FontWeight.BOLD).I11li1(Style.DisplayStyle.BLOCK).m142521(this.f16916IL).LL1IL(this.f16916IL);
    }
}
