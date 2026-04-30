package p143l1IIi1;

import java.security.MessageDigest;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.ILL;
import p266.ILil;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Lil implements ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f30931I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Object f30932ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Class f30933Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f16781IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Map f16782IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final lLi1LL f16783L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ILil f16784iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Class f16785lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f16786il;

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof Lil) {
            Lil lil = (Lil) obj;
            if (this.f30932ILil.equals(lil.f30932ILil) && this.f16784iILLL1.equals(lil.f16784iILLL1) && this.f16781IL == lil.f16781IL && this.f30931I1I == lil.f30931I1I && this.f16782IiL.equals(lil.f16782IiL) && this.f30933Ilil.equals(lil.f30933Ilil) && this.f16785lLi1LL.equals(lil.f16785lLi1LL) && this.f16783L11I.equals(lil.f16783L11I)) {
                return true;
            }
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        if (this.f16786il == 0) {
            int iHashCode = this.f30932ILil.hashCode();
            this.f16786il = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f16784iILLL1.hashCode()) * 31) + this.f30931I1I) * 31) + this.f16781IL;
            this.f16786il = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f16782IiL.hashCode();
            this.f16786il = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f30933Ilil.hashCode();
            this.f16786il = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f16785lLi1LL.hashCode();
            this.f16786il = iHashCode5;
            this.f16786il = (iHashCode5 * 31) + this.f16783L11I.hashCode();
        }
        return this.f16786il;
    }

    public String toString() {
        return "EngineKey{model=" + this.f30932ILil + ", width=" + this.f30931I1I + ", height=" + this.f16781IL + ", resourceClass=" + this.f30933Ilil + ", transcodeClass=" + this.f16785lLi1LL + ", signature=" + this.f16784iILLL1 + ", hashCode=" + this.f16786il + ", transformations=" + this.f16782IiL + ", options=" + this.f16783L11I + AbstractJsonLexerKt.END_OBJ;
    }

    public Lil(Object obj, ILil iLil, int i, int i2, Map map, Class cls, Class cls2, lLi1LL lli1ll) {
        this.f30932ILil = ILL.m2054IL(obj);
        this.f16784iILLL1 = (ILil) ILL.Ilil(iLil, "Signature must not be null");
        this.f30931I1I = i;
        this.f16781IL = i2;
        this.f16782IiL = (Map) ILL.m2054IL(map);
        this.f30933Ilil = (Class) ILL.Ilil(cls, "Resource class must not be null");
        this.f16785lLi1LL = (Class) ILL.Ilil(cls2, "Transcode class must not be null");
        this.f16783L11I = (lLi1LL) ILL.m2054IL(lli1ll);
    }
}
