package p233L1;

import iI11.ILL;
import iI11.LlLI1;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I extends lLi1LL {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f19707IiL;

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean mo15814IiL() {
        return true;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public void m15815L11() {
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public int mo15819l1IIi1(ILL ill) {
        this.f33446Ilil = 0;
        return 0;
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean mo15820lIiI() {
        return false;
    }

    @Override // p233L1.lLi1LL
    public void Ilil(int i) {
        if (this.f19707IiL) {
            super.Ilil(i);
        }
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo15813IL(int i) {
        if (this.f19707IiL) {
            super.mo15813IL(i);
        }
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final boolean mo15816L111() {
        if (this.f19707IiL) {
            return true;
        }
        return m15844lL();
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m15817LlIl(int i) {
        if (this.f19707IiL) {
            return;
        }
        if (m15844lL()) {
            LlLI1 llLI1M15831llL1ii = lLi1LL.m15831llL1ii(LlLI1());
            m15836LlLLL(llLI1M15831llL1ii.getOffset());
            m158481(llLI1M15831llL1ii.getLength());
        } else {
            m15836LlLLL(i);
            m158481(0);
        }
        this.f19707IiL = true;
    }

    @Override // p233L1.lLi1LL
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean mo15818Ll1(lLi1LL lli1ll) {
        if (this.f19707IiL) {
            return super.mo15818Ll1(lli1ll);
        }
        return true;
    }

    @Override // p233L1.lLi1LL
    public final int iIi1() {
        if (this.f19707IiL) {
            return super.iIi1();
        }
        List listLlliI = llliI();
        if (listLlliI == null || listLlliI.isEmpty()) {
            return 0;
        }
        lLi1LL lli1ll = (lLi1LL) listLlliI.get(0);
        lLi1LL lli1ll2 = (lLi1LL) listLlliI.get(listLlliI.size() - 1);
        return (lli1ll2.iIlLiL() - lli1ll.iIlLiL()) + lli1ll2.iIi1();
    }

    @Override // p233L1.lLi1LL
    public final int iIlLiL() {
        if (this.f19707IiL) {
            return super.iIlLiL();
        }
        List listLlliI = llliI();
        if (listLlliI == null || listLlliI.isEmpty()) {
            return 0;
        }
        return ((lLi1LL) listLlliI.get(0)).iIlLiL();
    }

    public I1I() {
        super(0, Integer.MAX_VALUE);
        this.f19707IiL = false;
    }

    @Override // p233L1.lLi1LL
    public void IL1Iii(lLi1LL lli1ll) {
        m15817LlIl(lli1ll.iIlLiL());
    }

    @Override // p233L1.lLi1LL
    public void LL1IL(StringBuilder sb, int i) {
        super.LL1IL(sb, i);
        if (!this.f19707IiL) {
            sb.append(" [undefined]");
        }
    }

    @Override // p233L1.lLi1LL
    public void llI(L11I l11i, ILL ill) {
        m15815L11();
    }
}
