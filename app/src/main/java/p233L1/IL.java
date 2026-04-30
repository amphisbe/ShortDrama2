package p233L1;

import iI11.ILL;
import org.greenrobot.eclipse.jface.text.BadLocationException;
import p165lil.LlLLL;

/* JADX INFO: renamed from: 丨L丨1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IL extends lLi1LL {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String f19709IiL;

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo15820lIiI() {
        return true;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String m15825L11() {
        return this.f19709IiL;
    }

    public IL(int i, int i2, String str) {
        super(i, i2);
        LlLLL.I1I(str);
        this.f19709IiL = str;
    }

    @Override // p233L1.lLi1LL
    public void LL1IL(StringBuilder sb, int i) {
        super.LL1IL(sb, i);
        sb.append(" <<");
        sb.append(this.f19709IiL);
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: l1IIi1丨 */
    public int mo15819l1IIi1(ILL ill) throws BadLocationException {
        ill.IL1Iii(iIlLiL(), iIi1(), this.f19709IiL);
        int length = this.f19709IiL.length() - iIi1();
        this.f33446Ilil = length;
        return length;
    }
}
