package LlLl111l;

import LiiLI.IL;
import LiiLI.IiL;
import LiiLI.iILLL1;
import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.json.NumberedEnum;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: LlLl111l.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class lLi1LL implements LiiLI.lLi1LL, IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final JsonWriter f23238I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lLi1LL f23239IL1Iii = null;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f23240ILil = true;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Map f23241Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Map f2205IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f2206iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final IL f2207lLi1LL;

    public lLi1LL ILL(Object obj, boolean z) {
        int i = 0;
        if (z && iIlLiL(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f23238I1I.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f23238I1I.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f23238I1I.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    ILL(it.next(), false);
                }
                this.f23238I1I.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f23238I1I.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        LlLI1((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.f23238I1I.endObject();
                return this;
            }
            IL il2 = (IL) this.f2205IL.get(obj.getClass());
            if (il2 != null) {
                return m2662lL(il2, obj, z);
            }
            iILLL1 iilll1 = (iILLL1) this.f23241Ilil.get(obj.getClass());
            if (iilll1 != null) {
                iilll1.IL1Iii(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return m2662lL(this.f2207lLi1LL, obj, z);
            }
            if (obj instanceof NumberedEnum) {
                m2657L11I(((NumberedEnum) obj).getNumber());
                return this;
            }
            mo2356lLi1LL(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return iIi1((byte[]) obj);
        }
        this.f23238I1I.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i < length) {
                this.f23238I1I.value(r7[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                m2661il(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.f23238I1I.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.f23238I1I.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                ILL(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                ILL(obj2, false);
            }
        }
        this.f23238I1I.endArray();
        return this;
    }

    public lLi1LL LlLI1(String str, Object obj) {
        return this.f2206iILLL1 ? llliI(str, obj) : I11L(str, obj);
    }

    public final boolean iIlLiL(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    public final lLi1LL llliI(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        m2663l();
        this.f23238I1I.name(str);
        return ILL(obj, false);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public lLi1LL m2662lL(IL il2, Object obj, boolean z) throws IOException {
        if (!z) {
            this.f23238I1I.beginObject();
        }
        il2.IL1Iii(obj, this);
        if (!z) {
            this.f23238I1I.endObject();
        }
        return this;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m2663l() throws IOException {
        if (!this.f23240ILil) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        lLi1LL lli1ll = this.f23239IL1Iii;
        if (lli1ll != null) {
            lli1ll.m2663l();
            this.f23239IL1Iii.f23240ILil = false;
            this.f23239IL1Iii = null;
            this.f23238I1I.endObject();
        }
    }

    public lLi1LL(Writer writer, Map map, Map map2, IL il2, boolean z) {
        this.f23238I1I = new JsonWriter(writer);
        this.f2205IL = map;
        this.f23241Ilil = map2;
        this.f2207lLi1LL = il2;
        this.f2206iILLL1 = z;
    }

    public final lLi1LL I11L(String str, Object obj) throws IOException {
        m2663l();
        this.f23238I1I.name(str);
        if (obj == null) {
            this.f23238I1I.nullValue();
            return this;
        }
        return ILL(obj, false);
    }

    public void I11li1() {
        m2663l();
        this.f23238I1I.flush();
    }

    @Override // LiiLI.lLi1LL
    public LiiLI.lLi1LL I1I(LiiLI.I1I i1i, int i) {
        return m2654ILl(i1i.ILil(), i);
    }

    @Override // LiiLI.lLi1LL
    public LiiLI.lLi1LL IL1Iii(LiiLI.I1I i1i, Object obj) {
        return LlLI1(i1i.ILil(), obj);
    }

    @Override // LiiLI.lLi1LL
    public LiiLI.lLi1LL ILil(LiiLI.I1I i1i, double d) {
        return m2658lIiI(i1i.ILil(), d);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public lLi1LL m2654ILl(String str, int i) throws IOException {
        m2663l();
        this.f23238I1I.name(str);
        return m2657L11I(i);
    }

    @Override // LiiLI.lLi1LL
    public LiiLI.lLi1LL Ilil(LiiLI.I1I i1i, boolean z) {
        return m2660llL1ii(i1i.ILil(), z);
    }

    @Override // LiiLI.lLi1LL
    /* JADX INFO: renamed from: I丨L */
    public LiiLI.lLi1LL mo2357IL(LiiLI.I1I i1i, long j) {
        return Lil(i1i.ILil(), j);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public lLi1LL m2655IiL(double d) throws IOException {
        m2663l();
        this.f23238I1I.value(d);
        return this;
    }

    public lLi1LL Lil(String str, long j) throws IOException {
        m2663l();
        this.f23238I1I.name(str);
        return m2661il(j);
    }

    @Override // LiiLI.IiL
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public lLi1LL mo2356lLi1LL(String str) throws IOException {
        m2663l();
        this.f23238I1I.value(str);
        return this;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lLi1LL m2657L11I(int i) throws IOException {
        m2663l();
        this.f23238I1I.value(i);
        return this;
    }

    public lLi1LL iIi1(byte[] bArr) throws IOException {
        m2663l();
        if (bArr == null) {
            this.f23238I1I.nullValue();
            return this;
        }
        this.f23238I1I.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public lLi1LL m2658lIiI(String str, double d) throws IOException {
        m2663l();
        this.f23238I1I.name(str);
        return m2655IiL(d);
    }

    @Override // LiiLI.IiL
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public lLi1LL mo2355iILLL1(boolean z) throws IOException {
        m2663l();
        this.f23238I1I.value(z);
        return this;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public lLi1LL m2660llL1ii(String str, boolean z) throws IOException {
        m2663l();
        this.f23238I1I.name(str);
        return mo2355iILLL1(z);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public lLi1LL m2661il(long j) throws IOException {
        m2663l();
        this.f23238I1I.value(j);
        return this;
    }
}
