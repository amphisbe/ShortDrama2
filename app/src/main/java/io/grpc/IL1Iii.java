package io.grpc;

import com.google.common.io.BaseEncoding;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Logger f30679IL1Iii = Logger.getLogger(IL1Iii.class.getName());

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final lLi1LL f30680ILil = new C1070IL1Iii();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final IL f30678I1I = new ILil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final BaseEncoding f16026IL = BaseEncoding.IL1Iii().ILil();

    public static class I1I extends iILLL1 {

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final IL f16027lLi1LL;

        public /* synthetic */ I1I(String str, boolean z, IL il2, C1070IL1Iii c1070IL1Iii) {
            this(str, z, il2);
        }

        public I1I(String str, boolean z, IL il2) {
            super(str, z, il2, null);
            LlLI1.m414lIiI(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.f16027lLi1LL = (IL) LlLI1.m415lIlii(il2, "marshaller");
        }
    }

    /* JADX INFO: renamed from: io.grpc.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1070IL1Iii implements lLi1LL {
    }

    public class ILil implements IL {
    }

    /* JADX INFO: renamed from: io.grpc.IL1Iii$I丨L, reason: invalid class name */
    public interface IL {
    }

    /* JADX INFO: renamed from: io.grpc.IL1Iii$I丨iL, reason: invalid class name */
    public static final class IiL extends iILLL1 {

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final L11I f16028lLi1LL;

        public /* synthetic */ IiL(String str, boolean z, L11I l11i, C1070IL1Iii c1070IL1Iii) {
            this(str, z, l11i);
        }

        public IiL(String str, boolean z, L11I l11i) {
            super(str, z, l11i, null);
            LlLI1.m414lIiI(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.f16028lLi1LL = (L11I) LlLI1.m415lIlii(l11i, "marshaller");
        }
    }

    /* JADX INFO: renamed from: io.grpc.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public interface L11I {
    }

    /* JADX INFO: renamed from: io.grpc.IL1Iii$iI丨LLL1, reason: invalid class name */
    public static abstract class iILLL1 {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final BitSet f30681Ilil = IL1Iii();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final byte[] f30682I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f30683IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f30684ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Object f16029IL;

        public /* synthetic */ iILLL1(String str, boolean z, Object obj, C1070IL1Iii c1070IL1Iii) {
            this(str, z, obj);
        }

        public static iILLL1 ILil(String str, IL il2) {
            return I1I(str, false, il2);
        }

        public iILLL1(String str, boolean z, Object obj) {
            String str2 = (String) LlLI1.m415lIlii(str, "name");
            this.f30683IL1Iii = str2;
            String strIlil = Ilil(str2.toLowerCase(Locale.ROOT), z);
            this.f30684ILil = strIlil;
            this.f30682I1I = strIlil.getBytes(p016IiL.lLi1LL.f21441IL1Iii);
            this.f16029IL = obj;
        }

        public static iILLL1 I1I(String str, boolean z, IL il2) {
            return new I1I(str, z, il2, null);
        }

        public static BitSet IL1Iii() {
            BitSet bitSet = new BitSet(127);
            bitSet.set(45);
            bitSet.set(95);
            bitSet.set(46);
            for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
                bitSet.set(c);
            }
            for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
                bitSet.set(c2);
            }
            return bitSet;
        }

        public static String Ilil(String str, boolean z) {
            LlLI1.m415lIlii(str, "name");
            LlLI1.Ilil(!str.isEmpty(), "token must have at least 1 tchar");
            if (str.equals("connection")) {
                IL1Iii.f30679IL1Iii.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
            }
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!z || cCharAt != ':' || i != 0) {
                    LlLI1.m413iILLL1(f30681Ilil.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, str);
                }
            }
            return str;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static iILLL1 m10975IL(String str, boolean z, L11I l11i) {
            return new IiL(str, z, l11i, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f30684ILil.equals(((iILLL1) obj).f30684ILil);
        }

        public final int hashCode() {
            return this.f30684ILil.hashCode();
        }

        public String toString() {
            return "Key{name='" + this.f30684ILil + "'}";
        }
    }

    /* JADX INFO: renamed from: io.grpc.IL1Iii$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL {
    }
}
