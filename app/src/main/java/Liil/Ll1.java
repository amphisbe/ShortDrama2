package Liil;

import IL1lIiiI.C1163ILl;
import IL1lIiiI.lL;
import org.greenrobot.eclipse.jdt.internal.core.nd.field.StructDef;
import p220L1LLL.ILil;

/* JADX INFO: renamed from: Liil.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ll1 extends IL implements I11li1 {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final StructDef f23009ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final int f1864Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final LlLI1 f1865L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final long f1866lIiI = C1163ILl.m292ILl(1);

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final LlLI1 f1867il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final StructDef f23010I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final StructDef f23011Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f1868IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final lL.I1I f1869IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final lL.I1I f1870iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lL.I1I f1871lLi1LL;

    static {
        StructDef structDefM15176lL = StructDef.m15176lL(Ll1.class);
        f23009ILL = structDefM15176lL;
        f1865L11I = structDefM15176lL.ILL();
        f1867il = structDefM15176lL.ILL();
        structDefM15176lL.llliI();
        f1864Ll1 = ILil.ILil(structDefM15176lL.m15180L111(), 8);
    }

    public static Ll1 Ilil(StructDef structDef, StructDef structDef2) {
        return m2369lLi1LL(structDef, structDef2, 1);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Ll1 m2369lLi1LL(StructDef structDef, StructDef structDef2, int i) {
        Ll1 ll1 = new Ll1(structDef, structDef2, i);
        structDef.IL1Iii(ll1);
        structDef.Ilil(ll1);
        return ll1;
    }

    @Override // Liil.I11L
    public int IL1Iii() {
        return f1864Ll1;
    }

    public Ll1(StructDef structDef, StructDef structDef2, int i) {
        this.f23010I1I = structDef2;
        this.f1868IL = i;
        this.f23011Ilil = structDef;
        m2367IL("field " + structDef.m151931() + ", a " + getClass().getSimpleName() + " in struct " + structDef.m15186lIII());
        StringBuilder sb = new StringBuilder("Allocating elements for ");
        sb.append(ILil());
        this.f1871lLi1LL = lL.m319IL(sb.toString());
        StringBuilder sb2 = new StringBuilder("Appending to ");
        sb2.append(ILil());
        this.f1870iILLL1 = lL.m319IL(sb2.toString());
        this.f1869IiL = lL.m319IL("Deallocating " + ILil());
    }
}
