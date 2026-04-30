package p048LIl;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: LI丨l.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C1258il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Class f22570I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Class f22571IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Class f22572ILil;

    public C1258il() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1258il c1258il = (C1258il) obj;
        return this.f22571IL1Iii.equals(c1258il.f22571IL1Iii) && this.f22572ILil.equals(c1258il.f22572ILil) && Ll1.m2063IL(this.f22570I1I, c1258il.f22570I1I);
    }

    public C1258il(Class cls, Class cls2, Class cls3) {
        IL1Iii(cls, cls2, cls3);
    }

    public void IL1Iii(Class cls, Class cls2, Class cls3) {
        this.f22571IL1Iii = cls;
        this.f22572ILil = cls2;
        this.f22570I1I = cls3;
    }

    public int hashCode() {
        int iHashCode = ((this.f22571IL1Iii.hashCode() * 31) + this.f22572ILil.hashCode()) * 31;
        Class cls = this.f22570I1I;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f22571IL1Iii + ", second=" + this.f22572ILil + AbstractJsonLexerKt.END_OBJ;
    }
}
