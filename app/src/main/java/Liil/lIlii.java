package Liil;

import IL1lIiiI.C1163ILl;
import IL1lIiiI.lL;
import org.greenrobot.eclipse.jdt.internal.core.nd.field.StructDef;
import p156lL1Ll.IiL;

/* JADX INFO: renamed from: Liil.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class lIlii extends IL implements I11li1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public llL1ii f23018I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final lL.I1I f23019Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lL.I1I f1873IL;

    @Override // Liil.I11L
    public int IL1Iii() {
        return 4;
    }

    public static lIlii Ilil(StructDef structDef, llL1ii lll1ii) {
        lIlii lilii = new lIlii(lll1ii, structDef.m15186lIII(), structDef.m151931());
        structDef.IL1Iii(lilii);
        structDef.Ilil(lilii);
        return lilii;
    }

    public lIlii(llL1ii lll1ii, String str, int i) {
        if (lll1ii != null) {
            lIlii lilii = lll1ii.f1875IL;
            if (lilii != null && lilii != this) {
                throw new IllegalArgumentException("Attempted to construct a FieldSearchKey referring to a search index that is already in use by a different key");
            }
            lll1ii.f1875IL = this;
        }
        this.f23018I1I = lll1ii;
        m2367IL("field " + i + ", a " + getClass().getSimpleName() + " in struct " + str);
        StringBuilder sb = new StringBuilder("Writing ");
        sb.append(ILil());
        this.f23019Ilil = lL.m319IL(sb.toString());
        StringBuilder sb2 = new StringBuilder("Destructing ");
        sb2.append(ILil());
        this.f1873IL = lL.m319IL(sb2.toString());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL1lIiiI.lIlii m2370lLi1LL(IiL iiL, long j) {
        C1163ILl c1163ILlM12935lLi1LL = iiL.m12935lLi1LL();
        long jIIi1 = c1163ILlM12935lLi1LL.iIi1(j + ((long) this.f23003IL1Iii));
        if (jIIi1 == 0) {
            return IL1lIiiI.Lil.m315lLi1LL();
        }
        return c1163ILlM12935lLi1LL.m306lL(jIIi1);
    }
}
