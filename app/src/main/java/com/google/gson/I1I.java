package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.L11I;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class I1I {

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static final String f76081 = null;

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public final InterfaceC2072ILl f27316I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public final List f27317I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final com.google.gson.internal.I1I f27318I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ThreadLocal f27319IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final boolean f27320ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ConcurrentMap f27321ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean f7609ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f27322Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final JsonAdapterAnnotationTypeAdapterFactory f7610IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Map f7611IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final boolean f27323Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final boolean f27324LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean f7612Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean f7613L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public final int f27325iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final LongSerializationPolicy f27326iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final com.google.gson.ILil f7614iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean f7615lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final int f7616lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public final InterfaceC2072ILl f27327llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final String f7617llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Excluder f7618lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean f7619il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final List f7620lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final List f7621l;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static final com.google.gson.ILil f7606LlLLL = FieldNamingPolicy.IDENTITY;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static final InterfaceC2072ILl f7607lIII = ToNumberPolicy.DOUBLE;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public static final InterfaceC2072ILl f27315LL1IL = ToNumberPolicy.LAZILY_PARSED_NUMBER;

    /* JADX INFO: renamed from: com.google.gson.I1I$I1I, reason: collision with other inner class name */
    public class C0468I1I extends Lil {
        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
            if (number == null) {
                iLil.iIi1();
            } else {
                iLil.mo1138LIll(number.toString());
            }
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Number ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return Long.valueOf(iL1Iii.mo11311());
        }
    }

    public class IL1Iii extends Lil {
        public IL1Iii() {
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
            if (number == null) {
                iLil.iIi1();
                return;
            }
            double dDoubleValue = number.doubleValue();
            I1I.m6849IL(dDoubleValue);
            iLil.mo1148(dDoubleValue);
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Double ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return Double.valueOf(iL1Iii.I11li1());
        }
    }

    public class ILil extends Lil {
        public ILil() {
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
            if (number == null) {
                iLil.iIi1();
                return;
            }
            float fFloatValue = number.floatValue();
            I1I.m6849IL(fFloatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            iLil.mo1134IIi(number);
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Float ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return Float.valueOf((float) iL1Iii.I11li1());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.I1I$I丨L, reason: invalid class name */
    public class IL extends Lil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Lil f27330IL1Iii;

        public IL(Lil lil) {
            this.f27330IL1Iii = lil;
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public AtomicLong ILil(p028IILLI.IL1Iii iL1Iii) {
            return new AtomicLong(((Number) this.f27330IL1Iii.ILil(iL1Iii)).longValue());
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, AtomicLong atomicLong) {
            this.f27330IL1Iii.mo4432IL(iLil, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.I1I$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 extends com.google.gson.internal.bind.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Lil f27331IL1Iii = null;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        private Lil m6867lLi1LL() {
            Lil lil = this.f27331IL1Iii;
            if (lil != null) {
                return lil;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m6868iILLL1(Lil lil) {
            if (this.f27331IL1Iii != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f27331IL1Iii = lil;
        }

        @Override // com.google.gson.Lil
        public Object ILil(p028IILLI.IL1Iii iL1Iii) {
            return m6867lLi1LL().ILil(iL1Iii);
        }

        @Override // com.google.gson.internal.bind.IL
        public Lil Ilil() {
            return m6867lLi1LL();
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: I丨L */
        public void mo4432IL(p028IILLI.ILil iLil, Object obj) {
            m6867lLi1LL().mo4432IL(iLil, obj);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.I1I$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends Lil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Lil f27332IL1Iii;

        public lLi1LL(Lil lil) {
            this.f27332IL1Iii = lil;
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray ILil(p028IILLI.IL1Iii iL1Iii) {
            ArrayList arrayList = new ArrayList();
            iL1Iii.ILil();
            while (iL1Iii.Lil()) {
                arrayList.add(Long.valueOf(((Number) this.f27332IL1Iii.ILil(iL1Iii)).longValue()));
            }
            iL1Iii.mo1122iILLL1();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, AtomicLongArray atomicLongArray) throws IOException {
            iLil.mo1135IL();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.f27332IL1Iii.mo4432IL(iLil, Long.valueOf(atomicLongArray.get(i)));
            }
            iLil.mo1142iILLL1();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public I1I() {
        Excluder excluder = Excluder.f27344LLL;
        com.google.gson.ILil iLil = f7606LlLLL;
        Map map = Collections.EMPTY_MAP;
        LongSerializationPolicy longSerializationPolicy = LongSerializationPolicy.DEFAULT;
        String str = f76081;
        List list = Collections.EMPTY_LIST;
        this(excluder, iLil, map, false, false, false, true, false, false, false, true, longSerializationPolicy, str, 2, 2, list, list, list, f7607lIII, f27315LL1IL, list);
    }

    public static Lil I1I(Lil lil) {
        return new lLi1LL(lil).IL1Iii();
    }

    public static void IL1Iii(Object obj, p028IILLI.IL1Iii iL1Iii) {
        if (obj != null) {
            try {
                if (iL1Iii.llI() == JsonToken.END_DOCUMENT) {
                } else {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e) {
                throw new JsonSyntaxException(e);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            }
        }
    }

    public static Lil ILil(Lil lil) {
        return new IL(lil).IL1Iii();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static Lil m6850llL1ii(LongSerializationPolicy longSerializationPolicy) {
        return longSerializationPolicy == LongSerializationPolicy.DEFAULT ? TypeAdapters.f27428iIlLiL : new C0468I1I();
    }

    public String I11li1(Object obj) {
        return obj == null ? iIlLiL(L11I.f7634ill) : m6860lL(obj, obj.getClass());
    }

    public Object ILL(String str, iiLIL.IL1Iii iL1Iii) {
        if (str == null) {
            return null;
        }
        return m6859il(new StringReader(str), iL1Iii);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2.m6868iILLL1(r4);
        r0.put(r7, r4);
     */
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.gson.Lil m6851ILl(iiLIL.IL1Iii r7) {
        /*
            r6 = this;
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r7, r0)
            java.util.concurrent.ConcurrentMap r0 = r6.f27321ILil
            java.lang.Object r0 = r0.get(r7)
            com.google.gson.Lil r0 = (com.google.gson.Lil) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            java.lang.ThreadLocal r0 = r6.f27319IL1Iii
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L26
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ThreadLocal r1 = r6.f27319IL1Iii
            r1.set(r0)
            r1 = 1
            goto L30
        L26:
            java.lang.Object r1 = r0.get(r7)
            com.google.gson.Lil r1 = (com.google.gson.Lil) r1
            if (r1 == 0) goto L2f
            return r1
        L2f:
            r1 = 0
        L30:
            com.google.gson.I1I$iI丨LLL1 r2 = new com.google.gson.I1I$iI丨LLL1     // Catch: java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L58
            java.util.List r3 = r6.f27322Ilil     // Catch: java.lang.Throwable -> L58
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L58
            r4 = 0
        L3f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L58
            com.google.gson.LlLI1 r4 = (com.google.gson.LlLI1) r4     // Catch: java.lang.Throwable -> L58
            com.google.gson.Lil r4 = r4.IL1Iii(r6, r7)     // Catch: java.lang.Throwable -> L58
            if (r4 == 0) goto L3f
            r2.m6868iILLL1(r4)     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r4)     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r7 = move-exception
            goto L82
        L5a:
            if (r1 == 0) goto L61
            java.lang.ThreadLocal r2 = r6.f27319IL1Iii
            r2.remove()
        L61:
            if (r4 == 0) goto L6b
            if (r1 == 0) goto L6a
            java.util.concurrent.ConcurrentMap r7 = r6.f27321ILil
            r7.putAll(r0)
        L6a:
            return r4
        L6b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "GSON (2.10.1) cannot handle "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        L82:
            if (r1 == 0) goto L89
            java.lang.ThreadLocal r0 = r6.f27319IL1Iii
            r0.remove()
        L89:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.I1I.m6851ILl(iiLIL.IL1Iii):com.google.gson.Lil");
    }

    public final Lil Ilil(boolean z) {
        return z ? TypeAdapters.f7731lL : new IL1Iii();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Object m6852IiL(IiL iiL, iiLIL.IL1Iii iL1Iii) {
        if (iiL == null) {
            return null;
        }
        return m6855iILLL1(new com.google.gson.internal.bind.ILil(iiL), iL1Iii);
    }

    public Lil LlLI1(LlLI1 llLI1, iiLIL.IL1Iii iL1Iii) {
        if (!this.f27322Ilil.contains(llLI1)) {
            llLI1 = this.f7610IL;
        }
        boolean z = false;
        for (LlLI1 llLI12 : this.f27322Ilil) {
            if (z) {
                Lil lilIL1Iii = llLI12.IL1Iii(this, iL1Iii);
                if (lilIL1Iii != null) {
                    return lilIL1Iii;
                }
            } else if (llLI12 == llLI1) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + iL1Iii);
    }

    public p028IILLI.ILil iIi1(Writer writer) throws IOException {
        if (this.f27320ILL) {
            writer.write(")]}'\n");
        }
        p028IILLI.ILil iLil = new p028IILLI.ILil(writer);
        if (this.f7615lIiI) {
            iLil.m1144lIII("  ");
        }
        iLil.m1141LlLLL(this.f7612Ll1);
        iLil.LL1IL(this.f7609ILl);
        iLil.m1137L111(this.f7613L11I);
        return iLil;
    }

    public String iIlLiL(IiL iiL) {
        StringWriter stringWriter = new StringWriter();
        llliI(iiL, stringWriter);
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public p028IILLI.IL1Iii m6857lIlii(Reader reader) {
        p028IILLI.IL1Iii iL1Iii = new p028IILLI.IL1Iii(reader);
        iL1Iii.m1132(this.f7609ILl);
        return iL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Lil m6858lLi1LL(boolean z) {
        return z ? TypeAdapters.f27416I11li1 : new ILil();
    }

    public String toString() {
        return "{serializeNulls:" + this.f7613L11I + ",factories:" + this.f27322Ilil + ",instanceCreators:" + this.f27318I1I + "}";
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public String m6860lL(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m68621(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m6849IL(double d) {
        if (!Double.isNaN(d) && !Double.isInfinite(d)) {
            return;
        }
        throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    public void I11L(IiL iiL, p028IILLI.ILil iLil) {
        boolean zM1133ILl = iLil.m1133ILl();
        iLil.LL1IL(true);
        boolean zM1139Ll1 = iLil.m1139Ll1();
        iLil.m1141LlLLL(this.f7612Ll1);
        boolean zILL = iLil.ILL();
        iLil.m1137L111(this.f7613L11I);
        try {
            try {
                com.google.gson.internal.ILL.ILil(iiL, iLil);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e2.getMessage(), e2);
            }
        } finally {
            iLil.LL1IL(zM1133ILl);
            iLil.m1141LlLLL(zM1139Ll1);
            iLil.m1137L111(zILL);
        }
    }

    public Lil Lil(Class cls) {
        return m6851ILl(iiLIL.IL1Iii.get(cls));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Object m6853Ll1(String str, Class cls) {
        return L11I.ILil(cls).cast(ILL(str, iiLIL.IL1Iii.get(cls)));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Object m6854L11I(IiL iiL, Class cls) {
        return L11I.ILil(cls).cast(m6852IiL(iiL, iiLIL.IL1Iii.get(cls)));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Object m6855iILLL1(p028IILLI.IL1Iii iL1Iii, iiLIL.IL1Iii iL1Iii2) {
        boolean zLlLI1 = iL1Iii.LlLI1();
        boolean z = true;
        iL1Iii.m1132(true);
        try {
            try {
                try {
                    iL1Iii.llI();
                    z = false;
                    return m6851ILl(iL1Iii2).ILil(iL1Iii);
                } catch (EOFException e) {
                    if (z) {
                        iL1Iii.m1132(zLlLI1);
                        return null;
                    }
                    throw new JsonSyntaxException(e);
                } catch (IOException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (AssertionError e3) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e3.getMessage(), e3);
            } catch (IllegalStateException e4) {
                throw new JsonSyntaxException(e4);
            }
        } finally {
            iL1Iii.m1132(zLlLI1);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Object m6856lIiI(String str, Type type) {
        return ILL(str, iiLIL.IL1Iii.get(type));
    }

    public void llliI(IiL iiL, Appendable appendable) {
        try {
            I11L(iiL, iIi1(com.google.gson.internal.ILL.I1I(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Object m6859il(Reader reader, iiLIL.IL1Iii iL1Iii) {
        p028IILLI.IL1Iii iL1IiiM6857lIlii = m6857lIlii(reader);
        Object objM6855iILLL1 = m6855iILLL1(iL1IiiM6857lIlii, iL1Iii);
        IL1Iii(objM6855iILLL1, iL1IiiM6857lIlii);
        return objM6855iILLL1;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m6861l(Object obj, Type type, p028IILLI.ILil iLil) {
        Lil lilM6851ILl = m6851ILl(iiLIL.IL1Iii.get(type));
        boolean zM1133ILl = iLil.m1133ILl();
        iLil.LL1IL(true);
        boolean zM1139Ll1 = iLil.m1139Ll1();
        iLil.m1141LlLLL(this.f7612Ll1);
        boolean zILL = iLil.ILL();
        iLil.m1137L111(this.f7613L11I);
        try {
            try {
                lilM6851ILl.mo4432IL(iLil, obj);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e2.getMessage(), e2);
            }
        } finally {
            iLil.LL1IL(zM1133ILl);
            iLil.m1141LlLLL(zM1139Ll1);
            iLil.m1137L111(zILL);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m68621(Object obj, Type type, Appendable appendable) {
        try {
            m6861l(obj, type, iIi1(com.google.gson.internal.ILL.I1I(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public I1I(Excluder excluder, com.google.gson.ILil iLil, Map map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, LongSerializationPolicy longSerializationPolicy, String str, int i, int i2, List list, List list2, List list3, InterfaceC2072ILl interfaceC2072ILl, InterfaceC2072ILl interfaceC2072ILl2, List list4) {
        this.f27319IL1Iii = new ThreadLocal();
        this.f27321ILil = new ConcurrentHashMap();
        this.f7618lLi1LL = excluder;
        this.f7614iILLL1 = iLil;
        this.f7611IiL = map;
        com.google.gson.internal.I1I i1i = new com.google.gson.internal.I1I(map, z8, list4);
        this.f27318I1I = i1i;
        this.f7613L11I = z;
        this.f7619il = z2;
        this.f27320ILL = z3;
        this.f7612Ll1 = z4;
        this.f7615lIiI = z5;
        this.f7609ILl = z6;
        this.f27323Lil = z7;
        this.f27324LlLI1 = z8;
        this.f27326iIlLiL = longSerializationPolicy;
        this.f7617llL1ii = str;
        this.f7616lIlii = i;
        this.f27325iIi1 = i2;
        this.f27317I11li1 = list;
        this.f7620lL = list2;
        this.f27316I11L = interfaceC2072ILl;
        this.f27327llliI = interfaceC2072ILl2;
        this.f7621l = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f7728li11);
        arrayList.add(ObjectTypeAdapter.Ilil(interfaceC2072ILl));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f27422LL1IL);
        arrayList.add(TypeAdapters.f7722lIiI);
        arrayList.add(TypeAdapters.f7719iILLL1);
        arrayList.add(TypeAdapters.f7716L11I);
        arrayList.add(TypeAdapters.f27419ILL);
        Lil lilM6850llL1ii = m6850llL1ii(longSerializationPolicy);
        arrayList.add(TypeAdapters.I1I(Long.TYPE, Long.class, lilM6850llL1ii));
        arrayList.add(TypeAdapters.I1I(Double.TYPE, Double.class, Ilil(z7)));
        arrayList.add(TypeAdapters.I1I(Float.TYPE, Float.class, m6858lLi1LL(z7)));
        arrayList.add(NumberTypeAdapter.Ilil(interfaceC2072ILl2));
        arrayList.add(TypeAdapters.f27424Lil);
        arrayList.add(TypeAdapters.f7725llL1ii);
        arrayList.add(TypeAdapters.ILil(AtomicLong.class, ILil(lilM6850llL1ii)));
        arrayList.add(TypeAdapters.ILil(AtomicLongArray.class, I1I(lilM6850llL1ii)));
        arrayList.add(TypeAdapters.f27426iIi1);
        arrayList.add(TypeAdapters.f27430llliI);
        arrayList.add(TypeAdapters.f7734LLlI1);
        arrayList.add(TypeAdapters.f27429llI);
        arrayList.add(TypeAdapters.ILil(BigDecimal.class, TypeAdapters.f77351));
        arrayList.add(TypeAdapters.ILil(BigInteger.class, TypeAdapters.f7717LlLLL));
        arrayList.add(TypeAdapters.ILil(LazilyParsedNumber.class, TypeAdapters.f7723lIII));
        arrayList.add(TypeAdapters.f7715L1l);
        arrayList.add(TypeAdapters.f7707IIi);
        arrayList.add(TypeAdapters.f7710L11);
        arrayList.add(TypeAdapters.f7704IIiI);
        arrayList.add(TypeAdapters.f7703I1L11L);
        arrayList.add(TypeAdapters.f7720ill);
        arrayList.add(TypeAdapters.f7708IL);
        arrayList.add(DateTypeAdapter.f27379ILil);
        arrayList.add(TypeAdapters.f27423LLL);
        if (com.google.gson.internal.sql.IL1Iii.f27444IL1Iii) {
            arrayList.add(com.google.gson.internal.sql.IL1Iii.f27446Ilil);
            arrayList.add(com.google.gson.internal.sql.IL1Iii.f7749IL);
            arrayList.add(com.google.gson.internal.sql.IL1Iii.f7750lLi1LL);
        }
        arrayList.add(ArrayTypeAdapter.f27374I1I);
        arrayList.add(TypeAdapters.f27420ILil);
        arrayList.add(new CollectionTypeAdapterFactory(i1i));
        arrayList.add(new MapTypeAdapterFactory(i1i, z2));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(i1i);
        this.f7610IL = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.f27427iIilII1);
        arrayList.add(new ReflectiveTypeAdapterFactory(i1i, iLil, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.f27322Ilil = Collections.unmodifiableList(arrayList);
    }
}
