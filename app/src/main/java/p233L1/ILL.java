package p233L1;

import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.text.edits.MalformedTreeException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILL extends lLi1LL {
    public ILL() {
        super(0, Integer.MAX_VALUE);
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: l1IIi1丨 */
    public int mo15819l1IIi1(iI11.ILL ill) {
        this.f33446Ilil = 0;
        return 0;
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo15820lIiI() {
        return false;
    }

    @Override // p233L1.lLi1LL
    public void I11L(lLi1LL lli1ll) {
        throw new MalformedTreeException(null, this, IiL.IL1Iii("UndoEdit.no_children"));
    }

    @Override // p233L1.lLi1LL
    public void IL1Iii(lLi1LL lli1ll) {
        throw new MalformedTreeException(lli1ll, this, IiL.IL1Iii("UndoEdit.can_not_be_added"));
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void mo15821ILl(L11I l11i) {
        l11i.ILil();
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public void m15822L11(IL il2) {
        List listLlliI = llliI();
        if (listLlliI == null) {
            listLlliI = new ArrayList(2);
            m15845l(listLlliI);
        }
        listLlliI.add(il2);
    }

    @Override // p233L1.lLi1LL
    public ILL Lil(L11I l11i) {
        return l11i.m15829iILLL1();
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m15823LlIl(int i, int i2) {
        m15836LlLLL(i);
        m158481(i2);
    }
}
