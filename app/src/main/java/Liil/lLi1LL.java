package Liil;

import org.greenrobot.eclipse.jdt.internal.core.nd.field.StructDef;

/* JADX INFO: renamed from: Liil.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class lLi1LL extends IL implements I11li1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final p156lL1Ll.lLi1LL f23031I1I;

    public static lLi1LL Ilil(StructDef structDef, StructDef structDef2) {
        lLi1LL lli1ll = new lLi1LL(structDef2.m15191l(), structDef.m15186lIII(), structDef.m151931());
        structDef.IL1Iii(lli1ll);
        structDef.Ilil(lli1ll);
        structDef2.m15178IL(structDef);
        return lli1ll;
    }

    @Override // Liil.I11L
    public int IL1Iii() {
        return this.f23031I1I.IL1Iii();
    }

    @Override // Liil.IL, Liil.I11L
    public int getAlignment() {
        return 8;
    }

    public lLi1LL(p156lL1Ll.lLi1LL lli1ll, String str, int i) {
        m2367IL("field " + i + ", a " + lLi1LL.class.getSimpleName() + " in struct " + str);
        this.f23031I1I = lli1ll;
    }
}
