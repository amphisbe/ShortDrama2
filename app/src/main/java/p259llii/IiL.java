package p259llii;

import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import p185lil.IL11L;

/* JADX INFO: renamed from: 丨llii丨.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IiL extends AbstractC3813il {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f33787ILL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f20046IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Annotation f20047Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f20048L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f20049iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f20050lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f20051il;

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il Ilil(IL11L il11l, int i) {
        return (this.f20047Ll1 != null || (il11l.f18149lILiL & 512) == 0) ? super.Ilil(il11l, i) : this;
    }

    @Override // p259llii.AbstractC3813il
    public void iIlLiL() {
        AbstractC3813il abstractC3813il = this.f33923IL1Iii;
        if (abstractC3813il != null) {
            abstractC3813il.iIlLiL();
        }
    }

    public Annotation llI() {
        return this.f20047Ll1;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public IL1Iii mo16549llL1ii() {
        return this.f20047Ll1;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨il */
    public AbstractC3813il mo16546il(int i, int i2, int i3, int i4) {
        return new IiL(i, i2, i3, this, i4);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        if (this.f20047Ll1 != null) {
            return String.valueOf(I11li1(i)) + "Recovered annotation:\n" + ((Object) this.f20047Ll1.LLL(i + 1, new StringBuffer(10)));
        }
        return String.valueOf(I11li1(i)) + "Recovered annotation: identiferPtr=" + this.f20049iILLL1 + " identiferlengthPtr=" + this.f20046IiL + IOUtils.LINE_SEPARATOR_UNIX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    /* JADX WARN: Type inference failed for: r17v0, types: [丨llii丨.I丨iL, 丨llii丨.丨il] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii] */
    /* JADX WARN: Type inference failed for: r7v8, types: [l丨丨il.I丨, org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii] */
    /* JADX WARN: Type inference failed for: r7v9, types: [l丨丨il.ill1LI1l, org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii] */
    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo16550l() {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p259llii.IiL.mo16550l():void");
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m16551(int i) {
        this.f20050lLi1LL = i;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public AbstractC3813il m16552LLlI1(Annotation annotation, int i) {
        this.f20047Ll1 = annotation;
        AbstractC3813il abstractC3813il = this.f33923IL1Iii;
        return abstractC3813il != null ? abstractC3813il : this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public AbstractC3813il mo165481(int i, int i2) {
        int i3 = this.f33924ILil;
        if (i3 > 0) {
            this.f33924ILil = i3 - 1;
            return this;
        }
        AbstractC3813il abstractC3813il = this.f33923IL1Iii;
        return abstractC3813il != null ? abstractC3813il.mo165481(i, i2) : this;
    }

    public IiL(int i, int i2, int i3, AbstractC3813il abstractC3813il, int i4) {
        super(abstractC3813il, i4);
        this.f33787ILL = -1;
        this.f20050lLi1LL = 0;
        this.f20049iILLL1 = i;
        this.f20046IiL = i2;
        this.f20048L11I = i3;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        llI();
    }
}
