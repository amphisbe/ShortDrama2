package p233L1;

import iI11.ILL;
import org.greenrobot.eclipse.jface.text.BadLocationException;
import p165lil.LlLLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ILil extends lLi1LL {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String f19708IiL;

    public ILil(int i, String str) {
        super(i, 0);
        LlLLL.I1I(str);
        this.f19708IiL = str;
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo15820lIiI() {
        return false;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String m15824L11() {
        return this.f19708IiL;
    }

    @Override // p233L1.lLi1LL
    public void LL1IL(StringBuilder sb, int i) {
        super.LL1IL(sb, i);
        sb.append(" <<");
        sb.append(this.f19708IiL);
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: l1IIi1丨 */
    public int mo15819l1IIi1(ILL ill) throws BadLocationException {
        ill.IL1Iii(iIlLiL(), iIi1(), this.f19708IiL);
        int length = this.f19708IiL.length() - iIi1();
        this.f33446Ilil = length;
        return length;
    }
}
