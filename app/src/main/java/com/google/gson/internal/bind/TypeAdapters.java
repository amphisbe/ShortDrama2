package com.google.gson.internal.bind;

import com.google.gson.C2080il;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import com.thinkup.core.common.oo.o;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class TypeAdapters {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public static final com.google.gson.Lil f27415I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final com.google.gson.Lil f27416I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final com.google.gson.Lil f27417I1I;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7703I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7704IIiI;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final com.google.gson.Lil f27418IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final com.google.gson.LlLI1 f27419ILL;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final com.google.gson.Lil f7705ILLIi;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final com.google.gson.LlLI1 f27420ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final com.google.gson.Lil f7706ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final com.google.gson.Lil f27421Ilil;

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7707IIi;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7708IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final com.google.gson.Lil f7709IiL;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7710L11;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static final com.google.gson.Lil f7711L111;

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static final com.google.gson.Lil f7712LIll;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public static final com.google.gson.LlLI1 f27422LL1IL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final com.google.gson.LlLI1 f27423LLL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final com.google.gson.LlLI1 f27424Lil;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final com.google.gson.Lil f7713LlIl;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final com.google.gson.Lil f27425LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final com.google.gson.Lil f7714Ll1;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7715L1l;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7716L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static final com.google.gson.Lil f7717LlLLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final com.google.gson.Lil f7718iI1iI;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final com.google.gson.LlLI1 f27426iIi1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final com.google.gson.LlLI1 f27427iIilII1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final com.google.gson.Lil f27428iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7719iILLL1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7720ill;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static final com.google.gson.Lil f7721l1IIi1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7722lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static final com.google.gson.Lil f7723lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final com.google.gson.Lil f7724lIlii;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public static final com.google.gson.LlLI1 f27429llI;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static final com.google.gson.LlLI1 f27430llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7725llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final com.google.gson.Lil f7726lLi1LL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final com.google.gson.Lil f7727lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7728li11;

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static final com.google.gson.Lil f7729iILLl;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final com.google.gson.Lil f7730il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static final com.google.gson.Lil f7731lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static final com.google.gson.Lil f7732l;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static final com.google.gson.Lil f7733;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static final com.google.gson.LlLI1 f7734LLlI1;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static final com.google.gson.Lil f77351;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final com.google.gson.Lil f7736;

    public class I11li1 extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public com.google.gson.IiL ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii instanceof com.google.gson.internal.bind.ILil) {
                return ((com.google.gson.internal.bind.ILil) iL1Iii).m6917li11();
            }
            JsonToken jsonTokenLlI = iL1Iii.llI();
            com.google.gson.IiL iiLM6937iILLL1 = m6937iILLL1(iL1Iii, jsonTokenLlI);
            if (iiLM6937iILLL1 == null) {
                return m6938lLi1LL(iL1Iii, jsonTokenLlI);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (iL1Iii.Lil()) {
                    String strMo1121LlLLL = iiLM6937iILLL1 instanceof C2080il ? iL1Iii.mo1121LlLLL() : null;
                    JsonToken jsonTokenLlI2 = iL1Iii.llI();
                    com.google.gson.IiL iiLM6937iILLL12 = m6937iILLL1(iL1Iii, jsonTokenLlI2);
                    boolean z = iiLM6937iILLL12 != null;
                    if (iiLM6937iILLL12 == null) {
                        iiLM6937iILLL12 = m6938lLi1LL(iL1Iii, jsonTokenLlI2);
                    }
                    if (iiLM6937iILLL1 instanceof com.google.gson.lLi1LL) {
                        ((com.google.gson.lLi1LL) iiLM6937iILLL1).m6971IiL(iiLM6937iILLL12);
                    } else {
                        ((C2080il) iiLM6937iILLL1).m6972IiL(strMo1121LlLLL, iiLM6937iILLL12);
                    }
                    if (z) {
                        arrayDeque.addLast(iiLM6937iILLL1);
                        iiLM6937iILLL1 = iiLM6937iILLL12;
                    }
                } else {
                    if (iiLM6937iILLL1 instanceof com.google.gson.lLi1LL) {
                        iL1Iii.mo1122iILLL1();
                    } else {
                        iL1Iii.mo1115IiL();
                    }
                    if (arrayDeque.isEmpty()) {
                        return iiLM6937iILLL1;
                    }
                    iiLM6937iILLL1 = (com.google.gson.IiL) arrayDeque.removeLast();
                }
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, com.google.gson.IiL iiL) throws IOException {
            if (iiL == null || iiL.Ilil()) {
                iLil.iIi1();
                return;
            }
            if (iiL.m6874iILLL1()) {
                com.google.gson.Ll1 ll1I1I = iiL.I1I();
                if (ll1I1I.LlLI1()) {
                    iLil.mo1134IIi(ll1I1I.m6878Ll1());
                    return;
                } else if (ll1I1I.m6876ILl()) {
                    iLil.mo1143ill(ll1I1I.m6877IiL());
                    return;
                } else {
                    iLil.mo1138LIll(ll1I1I.m6880lIiI());
                    return;
                }
            }
            if (iiL.m6873IL()) {
                iLil.mo1135IL();
                Iterator it = iiL.IL1Iii().iterator();
                while (it.hasNext()) {
                    mo4432IL(iLil, (com.google.gson.IiL) it.next());
                }
                iLil.mo1142iILLL1();
                return;
            }
            if (!iiL.m6875lLi1LL()) {
                throw new IllegalArgumentException("Couldn't write " + iiL.getClass());
            }
            iLil.Ilil();
            for (Map.Entry entry : iiL.ILil().entrySet()) {
                iLil.LlLI1((String) entry.getKey());
                mo4432IL(iLil, (com.google.gson.IiL) entry.getValue());
            }
            iLil.mo1136IiL();
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final com.google.gson.IiL m6937iILLL1(p028IILLI.IL1Iii iL1Iii, JsonToken jsonToken) throws IOException {
            int i = I11L.f27433IL1Iii[jsonToken.ordinal()];
            if (i == 4) {
                iL1Iii.ILil();
                return new com.google.gson.lLi1LL();
            }
            if (i != 5) {
                return null;
            }
            iL1Iii.I1I();
            return new C2080il();
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final com.google.gson.IiL m6938lLi1LL(p028IILLI.IL1Iii iL1Iii, JsonToken jsonToken) {
            int i = I11L.f27433IL1Iii[jsonToken.ordinal()];
            if (i == 1) {
                return new com.google.gson.Ll1(new LazilyParsedNumber(iL1Iii.mo1130LLlI1()));
            }
            if (i == 2) {
                return new com.google.gson.Ll1(iL1Iii.mo1130LLlI1());
            }
            if (i == 3) {
                return new com.google.gson.Ll1(Boolean.valueOf(iL1Iii.iIlLiL()));
            }
            if (i == 6) {
                iL1Iii.LL1IL();
                return com.google.gson.L11I.f7634ill;
            }
            throw new IllegalStateException("Unexpected token: " + jsonToken);
        }
    }

    public class I1I extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
            if (number == null) {
                iLil.iIi1();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            iLil.mo1134IIi(number);
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Number ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return Float.valueOf((float) iL1Iii.I11li1());
        }
    }

    public class IL1Iii extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray ILil(p028IILLI.IL1Iii iL1Iii) {
            ArrayList arrayList = new ArrayList();
            iL1Iii.ILil();
            while (iL1Iii.Lil()) {
                try {
                    arrayList.add(Integer.valueOf(iL1Iii.mo1128l()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            iL1Iii.mo1122iILLL1();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, AtomicIntegerArray atomicIntegerArray) throws IOException {
            iLil.mo1135IL();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                iLil.llI(atomicIntegerArray.get(i));
            }
            iLil.mo1142iILLL1();
        }
    }

    public class ILL extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, StringBuilder sb) throws IOException {
            iLil.mo1138LIll(sb == null ? null : sb.toString());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public StringBuilder ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return new StringBuilder(iL1Iii.mo1130LLlI1());
        }
    }

    public class ILil extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
            if (number == null) {
                iLil.iIi1();
            } else {
                iLil.llI(number.longValue());
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Number ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            try {
                return Long.valueOf(iL1Iii.mo11311());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C2075ILl extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, URL url) throws IOException {
            iLil.mo1138LIll(url == null ? null : url.toExternalForm());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public URL ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
            if (AbstractJsonLexerKt.NULL.equals(strMo1130LLlI1)) {
                return null;
            }
            return new URL(strMo1130LLlI1);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$I丨L, reason: invalid class name */
    public class IL extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
            if (number == null) {
                iLil.iIi1();
            } else {
                iLil.mo1148(number.doubleValue());
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Number ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return Double.valueOf(iL1Iii.I11li1());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$L11丨丨丨1, reason: invalid class name */
    public class L111 extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean ILil(p028IILLI.IL1Iii iL1Iii) {
            return new AtomicBoolean(iL1Iii.iIlLiL());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, AtomicBoolean atomicBoolean) throws IOException {
            iLil.mo1143ill(atomicBoolean.get());
        }
    }

    public class LL1IL extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public AtomicInteger ILil(p028IILLI.IL1Iii iL1Iii) {
            try {
                return new AtomicInteger(iL1Iii.mo1128l());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, AtomicInteger atomicInteger) throws IOException {
            iLil.llI(atomicInteger.get());
        }
    }

    public class Lil extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, URI uri) throws IOException {
            iLil.mo1138LIll(uri == null ? null : uri.toASCIIString());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public URI ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            try {
                String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
                if (AbstractJsonLexerKt.NULL.equals(strMo1130LLlI1)) {
                    return null;
                }
                return new URI(strMo1130LLlI1);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }
    }

    public class LlLI1 extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, InetAddress inetAddress) throws IOException {
            iLil.mo1138LIll(inetAddress == null ? null : inetAddress.getHostAddress());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public InetAddress ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return InetAddress.getByName(iL1Iii.mo1130LLlI1());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$Ll丨1, reason: invalid class name */
    public class Ll1 extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Class ILil(p028IILLI.IL1Iii iL1Iii) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$L丨lLLL, reason: invalid class name */
    public class LlLLL extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
            if (number == null) {
                iLil.iIi1();
            } else {
                iLil.llI(number.shortValue());
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Number ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            try {
                int iMo1128l = iL1Iii.mo1128l();
                if (iMo1128l <= 65535 && iMo1128l >= -32768) {
                    return Short.valueOf((short) iMo1128l);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iMo1128l + " to short; at path " + iL1Iii.mo1112ILl());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }
    }

    public class iIi1 extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Calendar calendar) throws IOException {
            if (calendar == null) {
                iLil.iIi1();
                return;
            }
            iLil.Ilil();
            iLil.LlLI1("year");
            iLil.llI(calendar.get(1));
            iLil.LlLI1(o.C0953o.mm);
            iLil.llI(calendar.get(2));
            iLil.LlLI1("dayOfMonth");
            iLil.llI(calendar.get(5));
            iLil.LlLI1("hourOfDay");
            iLil.llI(calendar.get(11));
            iLil.LlLI1("minute");
            iLil.llI(calendar.get(12));
            iLil.LlLI1("second");
            iLil.llI(calendar.get(13));
            iLil.mo1136IiL();
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Calendar ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            iL1Iii.I1I();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (iL1Iii.llI() != JsonToken.END_OBJECT) {
                String strMo1121LlLLL = iL1Iii.mo1121LlLLL();
                int iMo1128l = iL1Iii.mo1128l();
                if ("year".equals(strMo1121LlLLL)) {
                    i = iMo1128l;
                } else if (o.C0953o.mm.equals(strMo1121LlLLL)) {
                    i2 = iMo1128l;
                } else if ("dayOfMonth".equals(strMo1121LlLLL)) {
                    i3 = iMo1128l;
                } else if ("hourOfDay".equals(strMo1121LlLLL)) {
                    i4 = iMo1128l;
                } else if ("minute".equals(strMo1121LlLLL)) {
                    i5 = iMo1128l;
                } else if ("second".equals(strMo1121LlLLL)) {
                    i6 = iMo1128l;
                }
            }
            iL1Iii.mo1115IiL();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }
    }

    public class iIlLiL extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Locale locale) throws IOException {
            iLil.mo1138LIll(locale == null ? null : locale.toString());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Locale ILil(p028IILLI.IL1Iii iL1Iii) {
            String strNextToken;
            String strNextToken2;
            String strNextToken3 = null;
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(iL1Iii.mo1130LLlI1(), "_");
            if (stringTokenizer.hasMoreElements()) {
                strNextToken = stringTokenizer.nextToken();
            } else {
                strNextToken = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                strNextToken2 = stringTokenizer.nextToken();
            } else {
                strNextToken2 = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                strNextToken3 = stringTokenizer.nextToken();
            }
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            if (strNextToken3 == null) {
                return new Locale(strNextToken, strNextToken2);
            }
            return new Locale(strNextToken, strNextToken2, strNextToken3);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$lIi丨I, reason: invalid class name */
    public class lIiI extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, StringBuffer stringBuffer) throws IOException {
            iLil.mo1138LIll(stringBuffer == null ? null : stringBuffer.toString());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public StringBuffer ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return new StringBuffer(iL1Iii.mo1130LLlI1());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$lI丨II, reason: invalid class name and case insensitive filesystem */
    public class C2076lIII extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
            if (number == null) {
                iLil.iIi1();
            } else {
                iLil.llI(number.intValue());
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Number ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            try {
                return Integer.valueOf(iL1Iii.mo1128l());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$ll丨L1ii, reason: invalid class name */
    public class llL1ii extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, UUID uuid) throws IOException {
            iLil.mo1138LIll(uuid == null ? null : uuid.toString());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public UUID ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
            try {
                return UUID.fromString(strMo1130LLlI1);
            } catch (IllegalArgumentException e) {
                throw new JsonSyntaxException("Failed parsing '" + strMo1130LLlI1 + "' as UUID; at path " + iL1Iii.mo1112ILl(), e);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Character ch) throws IOException {
            iLil.mo1138LIll(ch == null ? null : String.valueOf(ch));
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Character ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
            if (strMo1130LLlI1.length() == 1) {
                return Character.valueOf(strMo1130LLlI1.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strMo1130LLlI1 + "; at " + iL1Iii.mo1112ILl());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$丨lL, reason: invalid class name */
    public class lL extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public BitSet ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            BitSet bitSet = new BitSet();
            iL1Iii.ILil();
            JsonToken jsonTokenLlI = iL1Iii.llI();
            int i = 0;
            while (jsonTokenLlI != JsonToken.END_ARRAY) {
                int i2 = I11L.f27433IL1Iii[jsonTokenLlI.ordinal()];
                boolean zIIlLiL = true;
                if (i2 == 1 || i2 == 2) {
                    int iMo1128l = iL1Iii.mo1128l();
                    if (iMo1128l == 0) {
                        zIIlLiL = false;
                    } else if (iMo1128l != 1) {
                        throw new JsonSyntaxException("Invalid bitset value " + iMo1128l + ", expected 0 or 1; at path " + iL1Iii.mo1112ILl());
                    }
                } else {
                    if (i2 != 3) {
                        throw new JsonSyntaxException("Invalid bitset value type: " + jsonTokenLlI + "; at path " + iL1Iii.getPath());
                    }
                    zIIlLiL = iL1Iii.iIlLiL();
                }
                if (zIIlLiL) {
                    bitSet.set(i);
                }
                i++;
                jsonTokenLlI = iL1Iii.llI();
            }
            iL1Iii.mo1122iILLL1();
            return bitSet;
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, BitSet bitSet) throws IOException {
            iLil.mo1135IL();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                iLil.llI(bitSet.get(i) ? 1L : 0L);
            }
            iLil.mo1142iILLL1();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$丨l丨, reason: invalid class name */
    public class l extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Boolean bool) throws IOException {
            iLil.mo1138LIll(bool == null ? AbstractJsonLexerKt.NULL : bool.toString());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Boolean ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return Boolean.valueOf(iL1Iii.mo1130LLlI1());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
    public static final class C2078LLlI1 extends com.google.gson.Lil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Map f27435IL1Iii = new HashMap();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Map f27436ILil = new HashMap();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Map f27434I1I = new HashMap();

        /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$丨丨LLlI1$IL1Iii */
        public class IL1Iii implements PrivilegedAction {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ Class f27437IL1Iii;

            public IL1Iii(Class cls) {
                this.f27437IL1Iii = cls;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Field[] run() {
                Field[] declaredFields = this.f27437IL1Iii.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Enum r3) throws IOException {
            iLil.mo1138LIll(r3 == null ? null : (String) this.f27434I1I.get(r3));
        }

        public C2078LLlI1(Class cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new IL1Iii(cls))) {
                    Enum r4 = (Enum) field.get(null);
                    String strName = r4.name();
                    String string = r4.toString();
                    Ii11i.I1I i1i = (Ii11i.I1I) field.getAnnotation(Ii11i.I1I.class);
                    if (i1i != null) {
                        strName = i1i.value();
                        for (String str : i1i.alternate()) {
                            this.f27435IL1Iii.put(str, r4);
                        }
                    }
                    this.f27435IL1Iii.put(strName, r4);
                    this.f27436ILil.put(string, r4);
                    this.f27434I1I.put(r4, strName);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Enum ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
            Enum r0 = (Enum) this.f27435IL1Iii.get(strMo1130LLlI1);
            if (r0 == null) {
                return (Enum) this.f27436ILil.get(strMo1130LLlI1);
            }
            return r0;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$丨丨丨1丨, reason: invalid class name */
    public class C1 extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
            if (number == null) {
                iLil.iIi1();
            } else {
                iLil.llI(number.byteValue());
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Number ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            try {
                int iMo1128l = iL1Iii.mo1128l();
                if (iMo1128l <= 255 && iMo1128l >= -128) {
                    return Byte.valueOf((byte) iMo1128l);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iMo1128l + " to byte; at path " + iL1Iii.mo1112ILl());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }
    }

    public static /* synthetic */ class I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27433IL1Iii;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f27433IL1Iii = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27433IL1Iii[JsonToken.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27433IL1Iii[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27433IL1Iii[JsonToken.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27433IL1Iii[JsonToken.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27433IL1Iii[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$I丨iL, reason: invalid class name */
    public class IiL extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public BigDecimal ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
            try {
                return new BigDecimal(strMo1130LLlI1);
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException("Failed parsing '" + strMo1130LLlI1 + "' as BigDecimal; at path " + iL1Iii.mo1112ILl(), e);
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, BigDecimal bigDecimal) throws IOException {
            iLil.mo1134IIi(bigDecimal);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public BigInteger ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
            try {
                return new BigInteger(strMo1130LLlI1);
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException("Failed parsing '" + strMo1130LLlI1 + "' as BigInteger; at path " + iL1Iii.mo1112ILl(), e);
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, BigInteger bigInteger) throws IOException {
            iLil.mo1134IIi(bigInteger);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public String ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            JsonToken jsonTokenLlI = iL1Iii.llI();
            if (jsonTokenLlI == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            if (jsonTokenLlI == JsonToken.BOOLEAN) {
                return Boolean.toString(iL1Iii.iIlLiL());
            }
            return iL1Iii.mo1130LLlI1();
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, String str) throws IOException {
            iLil.mo1138LIll(str);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$lI丨lii, reason: invalid class name */
    public class lIlii extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Currency ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
            try {
                return Currency.getInstance(strMo1130LLlI1);
            } catch (IllegalArgumentException e) {
                throw new JsonSyntaxException("Failed parsing '" + strMo1130LLlI1 + "' as Currency; at path " + iL1Iii.mo1112ILl(), e);
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Currency currency) throws IOException {
            iLil.mo1138LIll(currency.getCurrencyCode());
        }
    }

    public class llliI extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Boolean ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            JsonToken jsonTokenLlI = iL1Iii.llI();
            if (jsonTokenLlI == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            if (jsonTokenLlI == JsonToken.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(iL1Iii.mo1130LLlI1()));
            }
            return Boolean.valueOf(iL1Iii.iIlLiL());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Boolean bool) throws IOException {
            iLil.mo1140L1l(bool);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2077il extends com.google.gson.Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public LazilyParsedNumber ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return new LazilyParsedNumber(iL1Iii.mo1130LLlI1());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, LazilyParsedNumber lazilyParsedNumber) throws IOException {
            iLil.mo1134IIi(lazilyParsedNumber);
        }
    }

    static {
        com.google.gson.Lil lilIL1Iii = new Ll1().IL1Iii();
        f27418IL1Iii = lilIL1Iii;
        f27420ILil = ILil(Class.class, lilIL1Iii);
        com.google.gson.Lil lilIL1Iii2 = new lL().IL1Iii();
        f27417I1I = lilIL1Iii2;
        f7708IL = ILil(BitSet.class, lilIL1Iii2);
        llliI lllii = new llliI();
        f27421Ilil = lllii;
        f7726lLi1LL = new l();
        f7719iILLL1 = I1I(Boolean.TYPE, Boolean.class, lllii);
        C1 c1 = new C1();
        f7709IiL = c1;
        f7716L11I = I1I(Byte.TYPE, Byte.class, c1);
        LlLLL llLLL = new LlLLL();
        f7730il = llLLL;
        f27419ILL = I1I(Short.TYPE, Short.class, llLLL);
        C2076lIII c2076lIII = new C2076lIII();
        f7714Ll1 = c2076lIII;
        f7722lIiI = I1I(Integer.TYPE, Integer.class, c2076lIII);
        com.google.gson.Lil lilIL1Iii3 = new LL1IL().IL1Iii();
        f7706ILl = lilIL1Iii3;
        f27424Lil = ILil(AtomicInteger.class, lilIL1Iii3);
        com.google.gson.Lil lilIL1Iii4 = new L111().IL1Iii();
        f27425LlLI1 = lilIL1Iii4;
        f7725llL1ii = ILil(AtomicBoolean.class, lilIL1Iii4);
        com.google.gson.Lil lilIL1Iii5 = new IL1Iii().IL1Iii();
        f7724lIlii = lilIL1Iii5;
        f27426iIi1 = ILil(AtomicIntegerArray.class, lilIL1Iii5);
        f27428iIlLiL = new ILil();
        f27416I11li1 = new I1I();
        f7731lL = new IL();
        lLi1LL lli1ll = new lLi1LL();
        f27415I11L = lli1ll;
        f27430llliI = I1I(Character.TYPE, Character.class, lli1ll);
        iILLL1 iilll1 = new iILLL1();
        f7732l = iilll1;
        f77351 = new IiL();
        f7717LlLLL = new L11I();
        f7723lIII = new C2077il();
        f27422LL1IL = ILil(String.class, iilll1);
        ILL ill = new ILL();
        f7711L111 = ill;
        f7734LLlI1 = ILil(StringBuilder.class, ill);
        lIiI liii = new lIiI();
        f7733 = liii;
        f27429llI = ILil(StringBuffer.class, liii);
        C2075ILl c2075ILl = new C2075ILl();
        f7721l1IIi1 = c2075ILl;
        f7715L1l = ILil(URL.class, c2075ILl);
        Lil lil = new Lil();
        f7729iILLl = lil;
        f7707IIi = ILil(URI.class, lil);
        LlLI1 llLI1 = new LlLI1();
        f7712LIll = llLI1;
        f7720ill = Ilil(InetAddress.class, llLI1);
        llL1ii lll1ii = new llL1ii();
        f7736 = lll1ii;
        f7710L11 = ILil(UUID.class, lll1ii);
        com.google.gson.Lil lilIL1Iii6 = new lIlii().IL1Iii();
        f7713LlIl = lilIL1Iii6;
        f7704IIiI = ILil(Currency.class, lilIL1Iii6);
        iIi1 iii1 = new iIi1();
        f7727lliiI1 = iii1;
        f27423LLL = m6935IL(Calendar.class, GregorianCalendar.class, iii1);
        iIlLiL iillil = new iIlLiL();
        f7718iI1iI = iillil;
        f7703I1L11L = ILil(Locale.class, iillil);
        I11li1 i11li1 = new I11li1();
        f7705ILLIi = i11li1;
        f7728li11 = Ilil(com.google.gson.IiL.class, i11li1);
        f27427iIilII1 = new com.google.gson.LlLI1() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            @Override // com.google.gson.LlLI1
            public com.google.gson.Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
                Class rawType = iL1Iii.getRawType();
                if (Enum.class.isAssignableFrom(rawType) && rawType != Enum.class) {
                    if (!rawType.isEnum()) {
                        rawType = rawType.getSuperclass();
                    }
                    return new C2078LLlI1(rawType);
                }
                return null;
            }
        };
    }

    public static com.google.gson.LlLI1 I1I(final Class cls, final Class cls2, final com.google.gson.Lil lil) {
        return new com.google.gson.LlLI1() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + lil + "]";
            }

            @Override // com.google.gson.LlLI1
            public com.google.gson.Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
                Class rawType = iL1Iii.getRawType();
                if (rawType != cls && rawType != cls2) {
                    return null;
                }
                return lil;
            }
        };
    }

    public static com.google.gson.LlLI1 IL1Iii(final iiLIL.IL1Iii iL1Iii, final com.google.gson.Lil lil) {
        return new com.google.gson.LlLI1() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // com.google.gson.LlLI1
            public com.google.gson.Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii2) {
                if (iL1Iii2.equals(iL1Iii)) {
                    return lil;
                }
                return null;
            }
        };
    }

    public static com.google.gson.LlLI1 ILil(final Class cls, final com.google.gson.Lil lil) {
        return new com.google.gson.LlLI1() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + lil + "]";
            }

            @Override // com.google.gson.LlLI1
            public com.google.gson.Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
                if (iL1Iii.getRawType() == cls) {
                    return lil;
                }
                return null;
            }
        };
    }

    public static com.google.gson.LlLI1 Ilil(final Class cls, final com.google.gson.Lil lil) {
        return new com.google.gson.LlLI1() { // from class: com.google.gson.internal.bind.TypeAdapters.34

            /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$34$IL1Iii */
            public class IL1Iii extends com.google.gson.Lil {

                /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
                public final /* synthetic */ Class f27431IL1Iii;

                public IL1Iii(Class cls) {
                    this.f27431IL1Iii = cls;
                }

                @Override // com.google.gson.Lil
                public Object ILil(p028IILLI.IL1Iii iL1Iii) {
                    Object objILil = lil.ILil(iL1Iii);
                    if (objILil == null || this.f27431IL1Iii.isInstance(objILil)) {
                        return objILil;
                    }
                    throw new JsonSyntaxException("Expected a " + this.f27431IL1Iii.getName() + " but was " + objILil.getClass().getName() + "; at path " + iL1Iii.mo1112ILl());
                }

                @Override // com.google.gson.Lil
                /* JADX INFO: renamed from: I丨L */
                public void mo4432IL(p028IILLI.ILil iLil, Object obj) {
                    lil.mo4432IL(iLil, obj);
                }
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + lil + "]";
            }

            @Override // com.google.gson.LlLI1
            public com.google.gson.Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
                Class<?> rawType = iL1Iii.getRawType();
                if (!cls.isAssignableFrom(rawType)) {
                    return null;
                }
                return new IL1Iii(rawType);
            }
        };
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static com.google.gson.LlLI1 m6935IL(final Class cls, final Class cls2, final com.google.gson.Lil lil) {
        return new com.google.gson.LlLI1() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + lil + "]";
            }

            @Override // com.google.gson.LlLI1
            public com.google.gson.Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
                Class rawType = iL1Iii.getRawType();
                if (rawType != cls && rawType != cls2) {
                    return null;
                }
                return lil;
            }
        };
    }
}
