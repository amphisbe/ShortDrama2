package Liil;

import IL1lIiiI.lL;
import org.greenrobot.eclipse.jdt.internal.core.nd.field.StructDef;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Lil extends IL implements I11li1, llliI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final StructDef f23006I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f23007Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Lil f1861IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final lL.I1I f1862iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lL.I1I f1863lLi1LL;

    @Override // Liil.I11L
    public int IL1Iii() {
        return 4;
    }

    public static Lil Ilil(StructDef structDef, StructDef structDef2, Lil lil) {
        Lil lil2 = new Lil(structDef2, lil, false);
        structDef.IL1Iii(lil2);
        structDef.Ilil(lil2);
        return lil2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Lil m2368lLi1LL(StructDef structDef, StructDef structDef2, Lil lil) {
        Lil lil2 = new Lil(structDef2, lil, true);
        structDef.IL1Iii(lil2);
        structDef.Ilil(lil2);
        structDef.m15190il(lil2);
        return lil2;
    }

    public Lil(StructDef structDef, Lil lil, boolean z) {
        this.f23006I1I = structDef;
        if (lil != null) {
            Lil lil2 = lil.f1861IL;
            if (lil2 != null && lil2 != this) {
                throw new IllegalArgumentException("Attempted to construct a FieldOneToOne referring to a backpointer list that is already in use by another field");
            }
            lil.f1861IL = this;
        }
        this.f1861IL = lil;
        this.f23007Ilil = z;
        m2367IL("field " + structDef.m151931() + ", a " + getClass().getSimpleName() + " in struct " + structDef.m15186lIII());
        StringBuilder sb = new StringBuilder("Writing ");
        sb.append(ILil());
        this.f1863lLi1LL = lL.m319IL(sb.toString());
        StringBuilder sb2 = new StringBuilder("Destructing ");
        sb2.append(ILil());
        this.f1862iILLL1 = lL.m319IL(sb2.toString());
    }
}
