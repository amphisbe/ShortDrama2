package Liil;

import org.greenrobot.eclipse.jdt.internal.core.nd.field.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.core.nd.field.StructDef;
import p156lL1Ll.lIiI;

/* JADX INFO: renamed from: Liil.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C1282ILl extends IL implements I11li1, llliI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public StructDef f23001I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final lIiI f23002Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final StructDef f1859IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL1Iii f1860lLi1LL;

    public static C1282ILl Ilil(StructDef structDef, IL1Iii iL1Iii) {
        return m2366lLi1LL(structDef, iL1Iii, 0);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static C1282ILl m2366lLi1LL(StructDef structDef, IL1Iii iL1Iii, int i) {
        C1282ILl c1282ILl = new C1282ILl(structDef, iL1Iii, i);
        structDef.IL1Iii(c1282ILl);
        structDef.Ilil(c1282ILl);
        structDef.m15181Ll1(c1282ILl);
        return c1282ILl;
    }

    @Override // Liil.I11L
    public int IL1Iii() {
        return this.f23002Ilil.IL1Iii();
    }

    public C1282ILl(StructDef structDef, IL1Iii iL1Iii, int i) {
        this.f1859IL = structDef;
        if (iL1Iii != null) {
            C1282ILl c1282ILl = iL1Iii.f32755Ilil;
            if (c1282ILl != null && c1282ILl != this) {
                throw new IllegalArgumentException("Attempted to construct a FieldBackPointer referring to a forward pointer that is already in use by another field");
            }
            iL1Iii.f32754I1I = structDef;
            this.f23001I1I = iL1Iii.f18800IL;
            iL1Iii.f32755Ilil = this;
        }
        this.f1860lLi1LL = iL1Iii;
        m2367IL("field " + structDef.m151931() + ", a " + getClass().getSimpleName() + " in struct " + structDef.m15186lIII());
        this.f23002Ilil = new lIiI(i);
    }
}
