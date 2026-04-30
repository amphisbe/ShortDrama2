package org.greenrobot.eclipse.jdt.internal.core.nd.field;

import IL1lIiiI.lL;
import Liil.C1282ILl;
import Liil.I11li1;
import Liil.IL;
import Liil.ILL;
import Liil.LlLI1;
import Liil.llliI;
import p156lL1Ll.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1Iii extends IL implements I11li1, llliI {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final ILL f32753ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final StructDef f18798Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final LlLI1 f18799il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public StructDef f32754I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public C1282ILl f32755Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final StructDef f18800IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final lL.I1I f18801IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f18802L11I = true;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final lL.I1I f18803iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f18804lLi1LL;

    static {
        StructDef structDefM15176lL = StructDef.m15176lL(IL1Iii.class);
        f18798Ll1 = structDefM15176lL;
        f18799il = structDefM15176lL.ILL();
        f32753ILL = structDefM15176lL.m15179IiL();
        structDefM15176lL.llliI();
    }

    public static IL1Iii Ilil(StructDef structDef, C1282ILl c1282ILl) {
        IL1Iii iL1Iii = new IL1Iii(structDef, c1282ILl, false);
        structDef.IL1Iii(iL1Iii);
        structDef.Ilil(iL1Iii);
        return iL1Iii;
    }

    @Override // Liil.I11L
    public int IL1Iii() {
        return f18798Ll1.m15180L111();
    }

    public IL1Iii(StructDef structDef, C1282ILl c1282ILl, boolean z) {
        this.f18800IL = structDef;
        this.f18804lLi1LL = z;
        if (c1282ILl != null) {
            IL1Iii iL1Iii = c1282ILl.f1860lLi1LL;
            if (iL1Iii != null && iL1Iii != this) {
                throw new IllegalArgumentException("Attempted to construct a FieldNodePointer referring to a backpointer list that is already in use by another field");
            }
            c1282ILl.f23001I1I = structDef;
            this.f32754I1I = c1282ILl.f1859IL;
            c1282ILl.f1860lLi1LL = this;
        }
        this.f32755Ilil = c1282ILl;
        m2367IL("field " + structDef.m151931() + ", a " + getClass().getSimpleName() + " in struct " + structDef.m15186lIII());
        StringBuilder sb = new StringBuilder("Writing ");
        sb.append(ILil());
        this.f18803iILLL1 = lL.m319IL(sb.toString());
        StringBuilder sb2 = new StringBuilder("Destructing ");
        sb2.append(ILil());
        this.f18801IiL = lL.m319IL(sb2.toString());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL1Iii m15175lLi1LL(StructDef structDef, C1282ILl c1282ILl) {
        if (L11I.class.isAssignableFrom(structDef.m15183LlLLL())) {
            IL1Iii iL1Iii = new IL1Iii(structDef, c1282ILl, true);
            structDef.IL1Iii(iL1Iii);
            structDef.Ilil(iL1Iii);
            structDef.m15190il(iL1Iii);
            return iL1Iii;
        }
        throw new IllegalArgumentException(IL1Iii.class.getSimpleName() + " can't be the owner of " + structDef.m15183LlLLL().getSimpleName() + " because the latter isn't a subclass of " + L11I.class.getSimpleName());
    }
}
