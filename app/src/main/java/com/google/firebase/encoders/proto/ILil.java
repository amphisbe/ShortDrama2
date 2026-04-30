package com.google.firebase.encoders.proto;

import LiiLI.I1I;
import LiiLI.IL;
import LiiLI.lLi1LL;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.Protobuf;
import ililL1L1.iILLL1;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILil implements lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f27095I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public OutputStream f27096IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f27097ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final iILLL1 f27098Ilil = new iILLL1(this);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL f7495IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Charset f7494lLi1LL = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final I1I f7493iILLL1 = I1I.IL1Iii("key").ILil(com.google.firebase.encoders.proto.IL1Iii.ILil().I1I(1).IL1Iii()).IL1Iii();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final I1I f7491IiL = I1I.IL1Iii("value").ILil(com.google.firebase.encoders.proto.IL1Iii.ILil().I1I(2).IL1Iii()).IL1Iii();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final IL f7492L11I = new IL() { // from class: ililL1L1.I1I
        @Override // LiiLI.ILil
        public final void IL1Iii(Object obj, Object obj2) throws IOException {
            com.google.firebase.encoders.proto.ILil.m6677lLi1LL((Map.Entry) obj, (lLi1LL) obj2);
        }
    };

    @Override // LiiLI.lLi1LL
    public lLi1LL IL1Iii(I1I i1i, Object obj) {
        return m6682L11I(i1i, obj, true);
    }

    @Override // LiiLI.lLi1LL
    public lLi1LL ILil(I1I i1i, double d) {
        return m6683iILLL1(i1i, d, true);
    }

    @Override // LiiLI.lLi1LL
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ILil Ilil(I1I i1i, boolean z) {
        return Lil(i1i, z, true);
    }

    @Override // LiiLI.lLi1LL
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ILil mo2357IL(I1I i1i, long j) {
        return m6684lIiI(i1i, j, true);
    }

    @Override // LiiLI.lLi1LL
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ILil I1I(I1I i1i, int i) {
        return ILL(i1i, i, true);
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27099IL1Iii;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            f27099IL1Iii = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27099IL1Iii[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27099IL1Iii[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static Protobuf I11li1(I1I i1i) {
        Protobuf protobuf = (Protobuf) i1i.I1I(Protobuf.class);
        if (protobuf != null) {
            return protobuf;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ void m6677lLi1LL(Map.Entry entry, lLi1LL lli1ll) throws IOException {
        lli1ll.IL1Iii(f7493iILLL1, entry.getKey());
        lli1ll.IL1Iii(f7491IiL, entry.getValue());
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static int m6678lL(I1I i1i) {
        Protobuf protobuf = (Protobuf) i1i.I1I(Protobuf.class);
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public final void I11L(int i) throws IOException {
        while ((i & (-128)) != 0) {
            this.f27096IL1Iii.write((i & 127) | 128);
            i >>>= 7;
        }
        this.f27096IL1Iii.write(i & 127);
    }

    public ILil ILL(I1I i1i, int i, boolean z) throws IOException {
        if (!z || i != 0) {
            Protobuf protobufI11li1 = I11li1(i1i);
            int i2 = IL1Iii.f27099IL1Iii[protobufI11li1.intEncoding().ordinal()];
            if (i2 == 1) {
                I11L(protobufI11li1.tag() << 3);
                I11L(i);
                return this;
            }
            if (i2 == 2) {
                I11L(protobufI11li1.tag() << 3);
                I11L((i << 1) ^ (i >> 31));
                return this;
            }
            if (i2 == 3) {
                I11L((protobufI11li1.tag() << 3) | 5);
                this.f27096IL1Iii.write(LlLI1(4).putInt(i).array());
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public lLi1LL m6680IiL(I1I i1i, float f, boolean z) throws IOException {
        if (z && f == 0.0f) {
            return this;
        }
        I11L((m6678lL(i1i) << 3) | 5);
        this.f27096IL1Iii.write(LlLI1(4).putFloat(f).array());
        return this;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lLi1LL m6682L11I(I1I i1i, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    I11L((m6678lL(i1i) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f7494lLi1LL);
                    I11L(bytes.length);
                    this.f27096IL1Iii.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m6682L11I(i1i, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m6685lIlii(f7492L11I, i1i, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return m6683iILLL1(i1i, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return m6680IiL(i1i, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return m6684lIiI(i1i, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return Lil(i1i, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    IL il2 = (IL) this.f27097ILil.get(obj.getClass());
                    if (il2 != null) {
                        return m6685lIlii(il2, i1i, obj, z);
                    }
                    LiiLI.iILLL1 iilll1 = (LiiLI.iILLL1) this.f27095I1I.get(obj.getClass());
                    return iilll1 != null ? iIi1(iilll1, i1i, obj, z) : obj instanceof ililL1L1.ILil ? I1I(i1i, ((ililL1L1.ILil) obj).getNumber()) : obj instanceof Enum ? I1I(i1i, ((Enum) obj).ordinal()) : m6685lIlii(this.f7495IL, i1i, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    I11L((m6678lL(i1i) << 3) | 2);
                    I11L(bArr.length);
                    this.f27096IL1Iii.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final ILil iIi1(LiiLI.iILLL1 iilll1, I1I i1i, Object obj, boolean z) throws IOException {
        this.f27098Ilil.ILil(i1i, z);
        iilll1.IL1Iii(obj, this.f27098Ilil);
        return this;
    }

    public ILil iIlLiL(Object obj) {
        if (obj == null) {
            return this;
        }
        IL il2 = (IL) this.f27097ILil.get(obj.getClass());
        if (il2 != null) {
            il2.IL1Iii(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public lLi1LL m6683iILLL1(I1I i1i, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        I11L((m6678lL(i1i) << 3) | 1);
        this.f27096IL1Iii.write(LlLI1(8).putDouble(d).array());
        return this;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public ILil m6684lIiI(I1I i1i, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            Protobuf protobufI11li1 = I11li1(i1i);
            int i = IL1Iii.f27099IL1Iii[protobufI11li1.intEncoding().ordinal()];
            if (i == 1) {
                I11L(protobufI11li1.tag() << 3);
                llliI(j);
                return this;
            }
            if (i == 2) {
                I11L(protobufI11li1.tag() << 3);
                llliI((j >> 63) ^ (j << 1));
                return this;
            }
            if (i == 3) {
                I11L((protobufI11li1.tag() << 3) | 1);
                this.f27096IL1Iii.write(LlLI1(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    public final void llliI(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.f27096IL1Iii.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.f27096IL1Iii.write(((int) j) & 127);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final long m6686llL1ii(IL il2, Object obj) throws IOException {
        ililL1L1.IL1Iii iL1Iii = new ililL1L1.IL1Iii();
        try {
            OutputStream outputStream = this.f27096IL1Iii;
            this.f27096IL1Iii = iL1Iii;
            try {
                il2.IL1Iii(obj, this);
                this.f27096IL1Iii = outputStream;
                long jILil = iL1Iii.ILil();
                iL1Iii.close();
                return jILil;
            } catch (Throwable th) {
                this.f27096IL1Iii = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                iL1Iii.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public ILil(OutputStream outputStream, Map map, Map map2, IL il2) {
        this.f27096IL1Iii = outputStream;
        this.f27097ILil = map;
        this.f27095I1I = map2;
        this.f7495IL = il2;
    }

    public static ByteBuffer LlLI1(int i) {
        return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    public ILil Lil(I1I i1i, boolean z, boolean z2) {
        return ILL(i1i, z ? 1 : 0, z2);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final ILil m6685lIlii(IL il2, I1I i1i, Object obj, boolean z) throws IOException {
        long jM6686llL1ii = m6686llL1ii(il2, obj);
        if (z && jM6686llL1ii == 0) {
            return this;
        }
        I11L((m6678lL(i1i) << 3) | 2);
        llliI(jM6686llL1ii);
        il2.IL1Iii(obj, this);
        return this;
    }
}
