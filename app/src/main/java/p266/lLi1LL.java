package p266;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: 丨丨.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lLi1LL implements ILil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ArrayMap f33973ILil = new CachedHashCodeArrayMap();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        for (int i = 0; i < this.f33973ILil.getSize(); i++) {
            m17009iILLL1((IL) this.f33973ILil.keyAt(i), this.f33973ILil.valueAt(i), messageDigest);
        }
    }

    public Object I1I(IL il2) {
        return this.f33973ILil.containsKey(il2) ? this.f33973ILil.get(il2) : il2.I1I();
    }

    public lLi1LL Ilil(IL il2) {
        this.f33973ILil.remove(il2);
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m17010IL(lLi1LL lli1ll) {
        this.f33973ILil.putAll((SimpleArrayMap) lli1ll.f33973ILil);
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof lLi1LL) {
            return this.f33973ILil.equals(((lLi1LL) obj).f33973ILil);
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        return this.f33973ILil.hashCode();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public lLi1LL m17011lLi1LL(IL il2, Object obj) {
        this.f33973ILil.put(il2, obj);
        return this;
    }

    public String toString() {
        return "Options{values=" + this.f33973ILil + AbstractJsonLexerKt.END_OBJ;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m17009iILLL1(IL il2, Object obj, MessageDigest messageDigest) {
        il2.m17008iILLL1(obj, messageDigest);
    }
}
