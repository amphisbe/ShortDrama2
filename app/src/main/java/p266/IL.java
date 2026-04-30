package p266;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.ILL;

/* JADX INFO: renamed from: 丨丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IL {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final ILil f33969Ilil = new IL1Iii();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f33970I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f33971IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILil f33972ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public volatile byte[] f20336IL;

    /* JADX INFO: renamed from: 丨丨.I丨L$IL1Iii */
    public class IL1Iii implements ILil {
        @Override // p266.IL.ILil
        public void IL1Iii(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    /* JADX INFO: renamed from: 丨丨.I丨L$ILil */
    public interface ILil {
        void IL1Iii(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest);
    }

    public static IL IL1Iii(String str, Object obj, ILil iLil) {
        return new IL(str, obj, iLil);
    }

    public static ILil ILil() {
        return f33969Ilil;
    }

    public static IL Ilil(String str) {
        return new IL(str, null, ILil());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL m17006lLi1LL(String str, Object obj) {
        return new IL(str, obj, ILil());
    }

    public Object I1I() {
        return this.f33971IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final byte[] m17007IL() {
        if (this.f20336IL == null) {
            this.f20336IL = this.f33970I1I.getBytes(p266.ILil.f33968IL1Iii);
        }
        return this.f20336IL;
    }

    public boolean equals(Object obj) {
        if (obj instanceof IL) {
            return this.f33970I1I.equals(((IL) obj).f33970I1I);
        }
        return false;
    }

    public int hashCode() {
        return this.f33970I1I.hashCode();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m17008iILLL1(Object obj, MessageDigest messageDigest) {
        this.f33972ILil.IL1Iii(m17007IL(), obj, messageDigest);
    }

    public String toString() {
        return "Option{key='" + this.f33970I1I + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public IL(String str, Object obj, ILil iLil) {
        this.f33970I1I = ILL.ILil(str);
        this.f33971IL1Iii = obj;
        this.f33972ILil = (ILil) ILL.m2054IL(iLil);
    }
}
