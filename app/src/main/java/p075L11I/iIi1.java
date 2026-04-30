package p075L11I;

import android.graphics.Path;
import com.airbnb.lottie.C1750LLlI1;
import p014ILl.lIiI;
import p247il.C3803ILl;
import p247il.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iIi1 implements InterfaceC1305ILl, IL1Iii.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f23408I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f23410ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final C3803ILl f23411Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final C1750LLlI1 f2334IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f2336lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Path f23409IL1Iii = new Path();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ILil f2335iILLL1 = new ILil();

    private void ILil() {
        this.f2336lLi1LL = false;
        this.f2334IL.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // p075L11I.I1I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ilil(java.util.List r6, java.util.List r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L39
            java.lang.Object r1 = r6.get(r0)
            L丨1丨1丨I.I1I r1 = (p075L11I.I1I) r1
            boolean r2 = r1 instanceof p075L11I.lL
            if (r2 == 0) goto L26
            r2 = r1
            L丨1丨1丨I.丨lL r2 = (p075L11I.lL) r2
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r3 = r2.m2776il()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r4 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            L丨1丨1丨I.ILil r1 = r5.f2335iILLL1
            r1.IL1Iii(r2)
            r2.ILil(r5)
            goto L36
        L26:
            boolean r2 = r1 instanceof p075L11I.iIlLiL
            if (r2 == 0) goto L36
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            L丨1丨1丨I.iIlLiL r1 = (p075L11I.iIlLiL) r1
            r7.add(r1)
        L36:
            int r0 = r0 + 1
            goto L2
        L39:
            丨il.IL丨丨l r6 = r5.f23411Ilil
            r6.m16402llL1ii(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p075L11I.iIi1.Ilil(java.util.List, java.util.List):void");
    }

    @Override // p075L11I.InterfaceC1305ILl
    public Path getPath() {
        if (this.f2336lLi1LL) {
            return this.f23409IL1Iii;
        }
        this.f23409IL1Iii.reset();
        if (this.f23408I1I) {
            this.f2336lLi1LL = true;
            return this.f23409IL1Iii;
        }
        Path path = (Path) this.f23411Ilil.mo16391IiL();
        if (path == null) {
            return this.f23409IL1Iii;
        }
        this.f23409IL1Iii.set(path);
        this.f23409IL1Iii.setFillType(Path.FillType.EVEN_ODD);
        this.f2335iILLL1.ILil(this.f23409IL1Iii);
        this.f2336lLi1LL = true;
        return this.f23409IL1Iii;
    }

    public iIi1(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, lIiI liii) {
        this.f23410ILil = liii.ILil();
        this.f23408I1I = liii.m351IL();
        this.f2334IL = c1750LLlI1;
        C3803ILl c3803ILlIL1Iii = liii.I1I().IL1Iii();
        this.f23411Ilil = c3803ILlIL1Iii;
        iL1Iii.m3713L11I(c3803ILlIL1Iii);
        c3803ILlIL1Iii.IL1Iii(this);
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        ILil();
    }
}
