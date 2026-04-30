package p121ili11;

import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.ILL;
import p266.ILil;

/* JADX INFO: renamed from: ili丨11.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL implements ILil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Object f30442ILil;

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        messageDigest.update(this.f30442ILil.toString().getBytes(ILil.f33968IL1Iii));
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof IL) {
            return this.f30442ILil.equals(((IL) obj).f30442ILil);
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        return this.f30442ILil.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f30442ILil + AbstractJsonLexerKt.END_OBJ;
    }

    public IL(Object obj) {
        this.f30442ILil = ILL.m2054IL(obj);
    }
}
