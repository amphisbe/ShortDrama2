package p143l1IIi1;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.IiL;
import p048LIl.Ll1;
import p266.ILil;
import p266.L11I;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class llliI implements ILil {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final IiL f16838il = new IiL(50);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil f30991I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p073L1l.ILil f30992ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f30993Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil f16839IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final lLi1LL f16840IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final L11I f16841L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Class f16842iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f16843lLi1LL;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final byte[] I1I() {
        IiL iiL = f16838il;
        byte[] bArr = (byte[]) iiL.m2058iILLL1(this.f16842iILLL1);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f16842iILLL1.getName().getBytes(ILil.f33968IL1Iii);
        iiL.ILL(this.f16842iILLL1, bytes);
        return bytes;
    }

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f30992ILil.mo2722IL(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f30993Ilil).putInt(this.f16843lLi1LL).array();
        this.f16839IL.IL1Iii(messageDigest);
        this.f30991I1I.IL1Iii(messageDigest);
        messageDigest.update(bArr);
        L11I l11i = this.f16841L11I;
        if (l11i != null) {
            l11i.IL1Iii(messageDigest);
        }
        this.f16840IiL.IL1Iii(messageDigest);
        messageDigest.update(I1I());
        this.f30992ILil.put(bArr);
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof llliI) {
            llliI lllii = (llliI) obj;
            if (this.f16843lLi1LL == lllii.f16843lLi1LL && this.f30993Ilil == lllii.f30993Ilil && Ll1.m2063IL(this.f16841L11I, lllii.f16841L11I) && this.f16842iILLL1.equals(lllii.f16842iILLL1) && this.f30991I1I.equals(lllii.f30991I1I) && this.f16839IL.equals(lllii.f16839IL) && this.f16840IiL.equals(lllii.f16840IiL)) {
                return true;
            }
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        int iHashCode = (((((this.f30991I1I.hashCode() * 31) + this.f16839IL.hashCode()) * 31) + this.f30993Ilil) * 31) + this.f16843lLi1LL;
        L11I l11i = this.f16841L11I;
        if (l11i != null) {
            iHashCode = (iHashCode * 31) + l11i.hashCode();
        }
        return (((iHashCode * 31) + this.f16842iILLL1.hashCode()) * 31) + this.f16840IiL.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f30991I1I + ", signature=" + this.f16839IL + ", width=" + this.f30993Ilil + ", height=" + this.f16843lLi1LL + ", decodedResourceClass=" + this.f16842iILLL1 + ", transformation='" + this.f16841L11I + "', options=" + this.f16840IiL + AbstractJsonLexerKt.END_OBJ;
    }

    public llliI(p073L1l.ILil iLil, ILil iLil2, ILil iLil3, int i, int i2, L11I l11i, Class cls, lLi1LL lli1ll) {
        this.f30992ILil = iLil;
        this.f30991I1I = iLil2;
        this.f16839IL = iLil3;
        this.f30993Ilil = i;
        this.f16843lLi1LL = i2;
        this.f16841L11I = l11i;
        this.f16842iILLL1 = cls;
        this.f16840IiL = lli1ll;
    }
}
