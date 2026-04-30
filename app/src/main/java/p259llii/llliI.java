package p259llii;

import java.util.HashSet;
import java.util.Set;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Lil;
import p185lil.C3706ILl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class llliI extends AbstractC3813il {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public L11I f20253iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L111 f20254lLi1LL;

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il IL1Iii(C3706ILl c3706ILl, int i) {
        L111 l111 = this.f20254lLi1LL;
        if (!(l111 instanceof Lil)) {
            return super.IL1Iii(c3706ILl, i);
        }
        Lil lil = (Lil) l111;
        iIlLiL();
        int i2 = lil.f32218ILiL;
        if (i2 != 0 && lil.f32260LlIILI != null && c3706ILl.f32219ilIlIiI > i2) {
            return this.f33923IL1Iii.IL1Iii(c3706ILl, i);
        }
        lil.f32260LlIILI = c3706ILl;
        L11I l11i = new L11I(c3706ILl, this, i);
        if (m16916lIlii().f20212iILiiLl) {
            ILL(l11i);
        }
        this.f20253iILLL1 = l11i;
        return c3706ILl.f32218ILiL == 0 ? l11i : this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo16541L111(int i, int i2) {
        L111 l111 = this.f20254lLi1LL;
        if (l111.f32218ILiL == 0) {
            l111.f32218ILiL = i2;
        }
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public AbstractC3813il mo16543L11I(L111 l111, int i) {
        L111 l1112 = this.f20254lLi1LL;
        if (l1112 instanceof Lil) {
            Lil lil = (Lil) l1112;
            if (lil.f32260LlIILI == null) {
                lil.f32260LlIILI = l111;
                return this;
            }
        }
        return super.mo16543L11I(l111, i);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        mo16606LLlI1(0, new HashSet());
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: ll丨L1ii */
    public IL1Iii mo16549llL1ii() {
        return this.f20254lLi1LL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        return String.valueOf(I11li1(i)) + "Recovered statement:\n" + ((Object) this.f20254lLi1LL.LLL(i + 1, new StringBuffer(10)));
    }

    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public L111 mo16606LLlI1(int i, Set set) {
        L11I l11i = this.f20253iILLL1;
        if (l11i != null) {
            l11i.mo16606LLlI1(i, set);
        }
        return this.f20254lLi1LL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public AbstractC3813il mo165481(int i, int i2) {
        int i3 = this.f33924ILil - 1;
        this.f33924ILil = i3;
        if (i3 > 0 || this.f33923IL1Iii == null) {
            return this;
        }
        mo16541L111(i, i2);
        return this.f33923IL1Iii.mo165481(i, i2);
    }

    public llliI(L111 l111, AbstractC3813il abstractC3813il, int i) {
        super(abstractC3813il, i);
        this.f20254lLi1LL = l111;
    }
}
