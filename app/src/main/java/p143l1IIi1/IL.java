package p143l1IIi1;

import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p266.ILil;

/* JADX INFO: renamed from: l1IIi1丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IL implements ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil f30922I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILil f30923ILil;

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        this.f30923ILil.IL1Iii(messageDigest);
        this.f30922I1I.IL1Iii(messageDigest);
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof IL) {
            IL il2 = (IL) obj;
            if (this.f30923ILil.equals(il2.f30923ILil) && this.f30922I1I.equals(il2.f30922I1I)) {
                return true;
            }
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        return (this.f30923ILil.hashCode() * 31) + this.f30922I1I.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f30923ILil + ", signature=" + this.f30922I1I + AbstractJsonLexerKt.END_OBJ;
    }

    public IL(ILil iLil, ILil iLil2) {
        this.f30923ILil = iLil;
        this.f30922I1I = iLil2;
    }
}
