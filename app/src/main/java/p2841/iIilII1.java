package p2841;

import androidx.mediarouter.media.MediaRouter;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p259llii.IL1Iii;
import p259llii.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iIilII1 extends IL1Iii {

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public IL1Iii f20670iLl;

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public C1iIl f20671Lii;

    public iIilII1(IL1Iii iL1Iii, L111 l111, boolean z) {
        super(null);
        this.f20670iLl = iL1Iii;
        this.f19980i1I1I1l = l111;
        int iIL1Iii = iL1Iii.IL1Iii();
        if (iIL1Iii == 2) {
            this.f33744LIlLi = 3080192L;
        } else if (iIL1Iii != 3) {
            this.f33744LIlLi = 3342336L;
        } else {
            this.f33744LIlLi = 3211264L;
        }
        this.f33739ILI1Ll = z;
        this.f33750lI11lLL = MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public C1iIl m17486IIiI(int[] iArr) {
        int i = iArr[0];
        return m17487LlIl(i, iArr[1] - i);
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public void mo16511LIll() {
        for (int i = 0; i <= this.f19991IlL1ll1; i++) {
            this.f20671Lii.I1().add(this.f33748Lli[i]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, 丨丨丨1.I丨iL, 丨丨丨1.Li1丨IL1] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [丨丨丨1.丨丨LllL] */
    /* JADX WARN: Type inference failed for: r11v5, types: [丨丨丨1.丨丨LllL] */
    /* JADX WARN: Type inference failed for: r11v6, types: [丨丨丨1.I11L, 丨丨丨1.I丨iL] */
    /* JADX WARN: Type inference failed for: r11v7, types: [丨丨丨1.丨丨LllL] */
    /* JADX WARN: Type inference failed for: r8v15, types: [丨丨丨1.IL1Iii] */
    /* JADX WARN: Type inference failed for: r8v8, types: [丨丨丨1.IL1Iii] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p259llii.IL1Iii
    public Object I1I(char[] cArr, int i, boolean z, Object obj, long[] jArr, long j) throws InvalidInputException {
        ?? LlLI12;
        try {
            ?? M17264l = this.f20670iLl.m17264l();
            AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) obj;
            int iI11li1 = abstractC3824IiL.I11li1();
            int iI11li12 = (abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl()) - 1;
            if (i > 0) {
                iI11li12 = (int) jArr[i - 1];
            }
            if (j >= 0) {
                iI11li12 = (int) j;
            }
            if (cArr.length != 0) {
                iL11ll il11ll = new iL11ll(this.f20670iLl);
                il11ll.m17619i11i(new String(cArr));
                M17264l.m17410iILilI(il11ll);
                int i2 = (int) (j >>> 32);
                il11ll.m17305L11(i2, (iI11li12 - i2) + 1);
            }
            if (abstractC3824IiL.LlLI1() == 39) {
                LlLI12 = (LIIlL) abstractC3824IiL;
            } else {
                iIli1 iili1M17266LLlI1 = this.f20670iLl.m17266LLlI1((I11IIi) abstractC3824IiL);
                iili1M17266LLlI1.m17305L11(iI11li1, abstractC3824IiL.m17302ILl());
                LlLI12 = iili1M17266LLlI1;
            }
            if (i > 0 && !z) {
                ?? r8 = this.f20670iLl;
                int i3 = 0;
                LlLI12 = LlLI12;
                if (r8.f34137IL1Iii <= 4) {
                    while (i3 < i) {
                        I11L i11lLil = this.f20670iLl.Lil(LlLI12);
                        i11lLil.m17305L11(iI11li1, (((int) jArr[i3]) - iI11li1) + 1);
                        i3++;
                        LlLI12 = i11lLil;
                    }
                } else {
                    LlLI12 = r8.LlLI1(LlLI12, 0);
                    LlLI12.m17305L11(iI11li1, (((int) jArr[i - 1]) - iI11li1) + 1);
                    while (i3 < i) {
                        ILLIi iLLIiIIi1 = this.f20670iLl.iIi1();
                        long j2 = jArr[i3];
                        int i4 = (int) (j2 >>> 32);
                        iLLIiIIi1.m17305L11(i4, (((int) j2) - i4) + 1);
                        LlLI12.L1iI1().add(iLLIiIIi1);
                        i3++;
                    }
                }
            }
            M17264l.I1(LlLI12);
            if (this.f20670iLl.f34137IL1Iii > 8) {
                M17264l.m17411i11i(z);
            }
            M17264l.m17305L11(iI11li1, (iI11li12 - iI11li1) + 1);
            return M17264l;
        } catch (ClassCastException unused) {
            throw new InvalidInputException();
        }
    }

    @Override // p259llii.IL1Iii
    public Object Ilil(Object obj) throws InvalidInputException {
        try {
            IillIi iillIiI11L = this.f20670iLl.I11L();
            iL11ll il11ll = new iL11ll(this.f20670iLl);
            il11ll.m17619i11i(new String(this.f33752lIlIl[0]));
            iillIiI11L.m17759iiIIi11(il11ll);
            long j = this.f19971LLil[0];
            int i = (int) (j >>> 32);
            int i2 = (int) j;
            il11ll.m17305L11(i, (i2 - i) + 1);
            if (obj == null) {
                int i3 = this.f19968IL11L;
                iillIiI11L.m17305L11(i3, (i2 - i3) + 1);
                return iillIiI11L;
            }
            I11IIi i11IIi = (I11IIi) obj;
            iillIiI11L.m17758iILilI(i11IIi);
            int iI11li1 = i11IIi.I11li1();
            iillIiI11L.m17305L11(iI11li1, (((il11ll.I11li1() + il11ll.m17302ILl()) - 1) - iI11li1) + 1);
            return iillIiI11L;
        } catch (ClassCastException unused) {
            throw new InvalidInputException();
        }
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: I丨iL */
    public Object mo16510IiL(int i) {
        AbstractC3824IiL abstractC3824IiLM17255lIII;
        int i2 = this.f19998l1L[this.f19994iIIi1];
        String[] strArr = new String[i2];
        int i3 = (this.f33743LIiiILi - i2) + 1;
        for (int i4 = 0; i4 < i2; i4++) {
            strArr[i4] = new String(this.f33752lIlIl[i3 + i4]);
        }
        if (i != -1) {
            switch (i) {
                case 101:
                    abstractC3824IiLM17255lIII = this.f20670iLl.m17255lIII(LIIlL.f20563ILl);
                    break;
                case 102:
                    abstractC3824IiLM17255lIII = this.f20670iLl.m17255lIII(LIIlL.f34192iIi1);
                    break;
                case 103:
                case 104:
                case 108:
                default:
                    return null;
                case 105:
                    abstractC3824IiLM17255lIII = this.f20670iLl.m17255lIII(LIIlL.f20565lIiI);
                    break;
                case 106:
                    abstractC3824IiLM17255lIII = this.f20670iLl.m17255lIII(LIIlL.f20566lIlii);
                    break;
                case 107:
                    abstractC3824IiLM17255lIII = this.f20670iLl.m17255lIII(LIIlL.f20567llL1ii);
                    break;
                case 109:
                    abstractC3824IiLM17255lIII = this.f20670iLl.m17255lIII(LIIlL.f20564Ll1);
                    break;
                case 110:
                    abstractC3824IiLM17255lIII = this.f20670iLl.m17255lIII(LIIlL.f34191LlLI1);
                    break;
                case 111:
                    abstractC3824IiLM17255lIII = this.f20670iLl.m17255lIII(LIIlL.f34190Lil);
                    break;
                case 112:
                    abstractC3824IiLM17255lIII = this.f20670iLl.m17255lIII(LIIlL.f34193iIlLiL);
                    break;
            }
        } else {
            abstractC3824IiLM17255lIII = this.f20670iLl.m17249L11I(strArr);
        }
        long j = this.f19971LLil[i3];
        int i5 = (int) (j >>> 32);
        if (i2 <= 1) {
            abstractC3824IiLM17255lIII.m17305L11(i5, (((int) j) - i5) + 1);
            return abstractC3824IiLM17255lIII;
        }
        I11IIi i11IIiM17764i11i = (I11IIi) abstractC3824IiLM17255lIII;
        int i6 = this.f33743LIiiILi;
        while (i6 > i3) {
            long j2 = this.f19971LLil[i6];
            int i7 = (int) (j2 >>> 32);
            int i8 = (int) j2;
            i11IIiM17764i11i.f20441il = i2;
            C3842L c3842l = (C3842L) i11IIiM17764i11i;
            iL11ll il11llI1 = c3842l.I1();
            il11llI1.f20441il = i2;
            il11llI1.m17305L11(i7, (i8 - i7) + 1);
            i11IIiM17764i11i.m17305L11(i5, (i8 - i5) + 1);
            i11IIiM17764i11i = c3842l.m17764i11i();
            i6--;
            i2--;
        }
        i11IIiM17764i11i.m17305L11(i5, (((int) this.f19971LLil[i3]) - i5) + 1);
        i11IIiM17764i11i.f20441il = i2;
        return abstractC3824IiLM17255lIII;
    }

    public final void LLL(int i, int i2) {
        this.f20671Lii.m17751iILilI(new String(this.f19976iI1LI, i, i2));
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public C1iIl m17487LlIl(int i, int i2) {
        L111 l111 = this.f19980i1I1I1l;
        this.f19976iI1LI = l111.f33814LlLI1;
        this.f19967I11IIi = l111.f20085L1l;
        this.f20671Lii = new C1iIl(this.f20670iLl);
        if (this.f33739ILI1Ll) {
            this.f33749iIlL1 = i;
            this.f19988ILI = (i + i2) - 1;
            this.f19977iLiLI = i;
            IL1Iii();
        }
        this.f20671Lii.m17305L11(i, i2);
        if (this.f20670iLl.f34137IL1Iii == 2) {
            LLL(i, i2);
        }
        return this.f20671Lii;
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: L丨lLLL */
    public void mo16513LlLLL(int i, int i2) {
        IlILil ilILilLlI;
        Ili iliM17254l1IIi1 = this.f20670iLl.m17254l1IIi1();
        int i3 = i2 - i;
        iliM17254l1IIi1.m17283I(new String(this.f19976iI1LI, i, i3));
        iliM17254l1IIi1.m17305L11(i, i3);
        int i4 = this.f19991IlL1ll1;
        if (i4 == -1) {
            ilILilLlI = this.f20670iLl.llI();
            ilILilLlI.m17305L11(i, i3);
            llliI(ilILilLlI, true);
        } else {
            ilILilLlI = (IlILil) this.f33748Lli[i4];
            i = ilILilLlI.I11li1();
        }
        List listII = ilILilLlI.iI();
        if (this.f19987IL1iLI) {
            int size = listII.size();
            if (size == 0) {
                ilILilLlI = this.f20670iLl.llI();
                listII.add(ilILilLlI);
            } else {
                AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) listII.get(size - 1);
                if (abstractC3824IiL.LlLI1() == 65) {
                    ilILilLlI = (IlILil) abstractC3824IiL;
                    i = ilILilLlI.I11li1();
                }
            }
        }
        ilILilLlI.iI().add(iliM17254l1IIi1);
        ilILilLlI.m17305L11(i, i2 - i);
        this.f33741L1li1 = -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0269 A[FALL_THROUGH] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1060)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // p259llii.IL1Iii
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean iIlLiL(int r11) {
        /*
            Method dump skipped, instruction units count: 768
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p2841.iIilII1.iIlLiL(int):boolean");
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo16515iILLL1() {
        IlILil ilILilLlI;
        IlILil ilILilLlI2 = this.f20670iLl.llI();
        L111 l111 = this.f19980i1I1I1l;
        int i = l111.f20104il;
        l111.L1iI1(this.f33740L1ii1, this.f33746Li1l);
        StringBuffer stringBuffer = new StringBuffer();
        int i2 = this.f33740L1ii1;
        this.f19980i1I1I1l.m16598l();
        while (true) {
            L111 l1112 = this.f19980i1I1I1l;
            if (l1112.f20104il > this.f33746Li1l + 1) {
                break;
            }
            stringBuffer.append(l1112.f20077IiL);
            this.f19980i1I1I1l.m16598l();
        }
        ilILilLlI2.m17280iILilI(stringBuffer.toString());
        if (this.f19987IL1iLI) {
            i2 = this.f19997llI11I;
            int i3 = this.f19991IlL1ll1;
            if (i3 == -1) {
                ilILilLlI = this.f20670iLl.llI();
                ilILilLlI.m17305L11(i2, (this.f33746Li1l - i2) + 1);
                llliI(ilILilLlI, true);
            } else {
                ilILilLlI = (IlILil) this.f33748Lli[i3];
            }
            int iI11li1 = ilILilLlI.I11li1();
            ilILilLlI.iI().add(ilILilLlI2);
            ilILilLlI.m17305L11(iI11li1, (this.f33746Li1l - iI11li1) + 1);
        } else {
            llliI(ilILilLlI2, true);
        }
        ilILilLlI2.m17305L11(i2, (this.f33746Li1l - i2) + 1);
        this.f19980i1I1I1l.L1iI1(i, this.f19988ILI);
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: l1IIi1丨 */
    public void mo16516l1IIi1(int i) {
        int i2 = this.f19991IlL1ll1;
        if (i2 != -1) {
            IlILil ilILil = (IlILil) this.f33748Lli[i2];
            if (this.f19987IL1iLI) {
                int iI11li1 = ilILil.I11li1();
                ilILil.m17305L11(iI11li1, (i - iI11li1) + 1);
                if (ilILil.iI().size() > 0) {
                    AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) ilILil.iI().get(ilILil.iI().size() - 1);
                    if (abstractC3824IiL.LlLI1() == 65) {
                        int iI11li12 = abstractC3824IiL.I11li1();
                        abstractC3824IiL.m17305L11(iI11li12, (i - iI11li12) + 1);
                    }
                }
            }
        }
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: lI丨II */
    public boolean mo16517lIII(Object obj) {
        IlILil ilILilLlI = this.f20670iLl.llI();
        int i = this.f19983iLI;
        if (i == 4) {
            ilILilLlI.m17280iILilI("@throws");
        } else if (i == 5) {
            ilILilLlI.m17280iILilI("@exception");
        }
        ilILilLlI.m17305L11(this.f33740L1ii1, (this.f19980i1I1I1l.LlLI1() - this.f33740L1ii1) + 1);
        ilILilLlI.iI().add(obj);
        llliI(ilILilLlI, true);
        return true;
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public Object mo16519lLi1LL(Object obj, List list) throws InvalidInputException {
        int iI11li1;
        try {
            C3846ili c3846iliLlliI = this.f20670iLl.llliI();
            iL11ll il11ll = new iL11ll(this.f20670iLl);
            int i = this.f19998l1L[0] - 1;
            il11ll.m17619i11i(new String(this.f33752lIlIl[i]));
            c3846iliLlliI.m17784iILilI(il11ll);
            long j = this.f19971LLil[i];
            int i2 = (int) (j >>> 32);
            int i3 = (int) j;
            il11ll.m17305L11(i2, (i3 - i2) + 1);
            if (obj == null) {
                iI11li1 = this.f19968IL11L;
                c3846iliLlliI.m17305L11(iI11li1, (i3 - iI11li1) + 1);
            } else {
                I11IIi i11IIi = (I11IIi) obj;
                c3846iliLlliI.I1(i11IIi);
                iI11li1 = i11IIi.I11li1();
            }
            if (list != null) {
                ListIterator listIterator = list.listIterator();
                while (listIterator.hasNext()) {
                    c3846iliLlliI.m17782I().add((Li1IL1) listIterator.next());
                }
            }
            c3846iliLlliI.m17305L11(iI11li1, (this.f19980i1I1I1l.LlLI1() - iI11li1) + 1);
            return c3846iliLlliI;
        } catch (ClassCastException unused) {
            throw new InvalidInputException();
        }
    }

    @Override // p259llii.IL1Iii
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("javadoc: ");
        stringBuffer.append(this.f20671Lii);
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        stringBuffer.append(super.toString());
        return stringBuffer.toString();
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: 丨l丨 */
    public boolean mo16522l(boolean z) {
        iL11ll il11ll = new iL11ll(this.f20670iLl);
        il11ll.m17619i11i(new String(this.f33752lIlIl[z ? 1 : 0]));
        long j = this.f19971LLil[z ? 1 : 0];
        int i = (int) (j >>> 32);
        int i2 = (int) (j & 4294967295L);
        il11ll.m17305L11(i, (i2 - i) + 1);
        IlILil ilILilLlI = this.f20670iLl.llI();
        ilILilLlI.m17280iILilI("@param");
        if (z) {
            Ili iliM17254l1IIi1 = this.f20670iLl.m17254l1IIi1();
            iliM17254l1IIi1.m17283I(new String(this.f33752lIlIl[0]));
            long j2 = this.f19971LLil[0];
            int i3 = (int) (j2 >>> 32);
            iliM17254l1IIi1.m17305L11(i3, (((int) (j2 & 4294967295L)) - i3) + 1);
            ilILilLlI.iI().add(iliM17254l1IIi1);
            ilILilLlI.iI().add(il11ll);
            Ili iliM17254l1IIi12 = this.f20670iLl.m17254l1IIi1();
            iliM17254l1IIi12.m17283I(new String(this.f33752lIlIl[2]));
            long j3 = this.f19971LLil[2];
            int i4 = (int) (j3 >>> 32);
            int i5 = (int) (j3 & 4294967295L);
            iliM17254l1IIi12.m17305L11(i4, (i5 - i4) + 1);
            ilILilLlI.iI().add(iliM17254l1IIi12);
            int i6 = this.f33740L1ii1;
            ilILilLlI.m17305L11(i6, (i5 - i6) + 1);
        } else {
            int i7 = this.f33740L1ii1;
            ilILilLlI.m17305L11(i7, (i2 - i7) + 1);
            ilILilLlI.iI().add(il11ll);
        }
        llliI(ilILilLlI, true);
        return true;
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public boolean mo165231(Object obj) {
        IlILil ilILilLlI;
        IlILil ilILilLlI2 = this.f20670iLl.llI();
        AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) obj;
        ilILilLlI2.iI().add(abstractC3824IiL);
        int iI11li1 = (abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl()) - 1;
        if (this.f19987IL1iLI) {
            int i = this.f19997llI11I;
            ilILilLlI2.m17305L11(i, (iI11li1 - i) + 1);
            int i2 = this.f19983iLI;
            if (i2 == 7) {
                ilILilLlI2.m17280iILilI("@link");
            } else if (i2 == 8) {
                ilILilLlI2.m17280iILilI("@linkplain");
            } else if (i2 == 10) {
                ilILilLlI2.m17280iILilI("@value");
            }
            int iI11li12 = this.f19997llI11I;
            int i3 = this.f19991IlL1ll1;
            if (i3 == -1) {
                ilILilLlI = this.f20670iLl.llI();
                llliI(ilILilLlI, true);
            } else {
                ilILilLlI = (IlILil) this.f33748Lli[i3];
                iI11li12 = ilILilLlI.I11li1();
            }
            ilILilLlI.iI().add(ilILilLlI2);
            ilILilLlI.m17305L11(iI11li12, (iI11li1 - iI11li12) + 1);
        } else {
            ilILilLlI2.m17280iILilI("@see");
            int i4 = this.f33740L1ii1;
            ilILilLlI2.m17305L11(i4, (iI11li1 - i4) + 1);
            llliI(ilILilLlI2, true);
        }
        return true;
    }

    @Override // p259llii.IL1Iii
    public boolean Lil(boolean z) {
        if (super.Lil(z)) {
            mo16515iILLL1();
            int i = this.f33746Li1l + 1;
            this.f19995ili = i;
            this.f19980i1I1I1l.L1iI1(i, this.f19988ILI);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean m17488lliiI1() {
        mo16515iILLL1();
        return true;
    }
}
