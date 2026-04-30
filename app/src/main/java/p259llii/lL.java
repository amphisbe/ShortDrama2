package p259llii;

import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import p185lil.ILI;
import p185lil.iI1LI;

/* JADX INFO: renamed from: 丨llii丨.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lL extends iIi1 {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ILI f20265iILLL1;

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        return String.valueOf(I11li1(i)) + "Recovered Provides: " + super.toString();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public iI1LI m16917() {
        iI1LI ii1li = (iI1LI) this.f20157lLi1LL;
        if (ii1li.f32061ii1IlLLL == null) {
            ILI ili2 = this.f20265iILLL1;
            ii1li.f32061ii1IlLLL = ili2 != null ? new TypeReference[]{ili2} : new TypeReference[0];
        }
        return ii1li;
    }

    public lL(iI1LI ii1li, AbstractC3813il abstractC3813il, int i) {
        super(ii1li, abstractC3813il, i);
    }

    @Override // p259llii.iIi1, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        m16917();
    }
}
