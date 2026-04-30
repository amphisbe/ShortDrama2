package com.smartdigimkt.w3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.smartdigimkt.p4.f0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class m implements Parcelable {
    public static final int B = -1;
    public static final long C = Long.MAX_VALUE;
    public static final Parcelable.Creator<m> CREATOR = new a();
    private int A;

    @Nullable
    public final String a;
    public final int b;

    @Nullable
    public final String c;

    @Nullable
    public final com.smartdigimkt.e4.a d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;
    public final int g;
    public final List<byte[]> h;

    @Nullable
    public final com.smartdigimkt.a4.e i;
    public final long j;
    public final int k;
    public final int l;
    public final float m;
    public final int n;
    public final float o;
    public final int p;

    @Nullable
    public final byte[] q;

    @Nullable
    public final com.smartdigimkt.q4.b r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;

    @Nullable
    public final String y;
    public final int z;

    public class a implements Parcelable.Creator<m> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i) {
            return new m[i];
        }
    }

    public m(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, int i4, float f, int i5, float f2, @Nullable byte[] bArr, int i6, @Nullable com.smartdigimkt.q4.b bVar, int i7, int i8, int i9, int i10, int i11, int i12, @Nullable String str5, int i13, long j, @Nullable List<byte[]> list, @Nullable com.smartdigimkt.a4.e eVar, @Nullable com.smartdigimkt.e4.a aVar) {
        this.a = str;
        this.e = str2;
        this.f = str3;
        this.c = str4;
        this.b = i;
        this.g = i2;
        this.k = i3;
        this.l = i4;
        this.m = f;
        this.n = i5 == -1 ? 0 : i5;
        this.o = f2 == -1.0f ? 1.0f : f2;
        this.q = bArr;
        this.p = i6;
        this.r = bVar;
        this.s = i7;
        this.t = i8;
        this.u = i9;
        int i14 = i10;
        this.v = i14 == -1 ? 0 : i14;
        this.w = i11 != -1 ? i11 : 0;
        this.x = i12;
        this.y = str5;
        this.z = i13;
        this.j = j;
        this.h = list == null ? Collections.EMPTY_LIST : list;
        this.i = eVar;
        this.d = aVar;
    }

    public static m a(@Nullable String str, @Nullable String str2, String str3, String str4, int i, int i2, int i3, float f, List<byte[]> list, int i4) {
        return new m(str, str2, str3, str4, i, -1, i2, i3, f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i4, null, -1, Long.MAX_VALUE, list, null, null);
    }

    public static m b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return a(str, str2, str3, str4, i, i2, str5, -1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (this.b == mVar.b && this.g == mVar.g && this.k == mVar.k && this.l == mVar.l && this.m == mVar.m && this.n == mVar.n && this.o == mVar.o && this.p == mVar.p && this.s == mVar.s && this.t == mVar.t && this.u == mVar.u && this.v == mVar.v && this.w == mVar.w && this.j == mVar.j && this.x == mVar.x && f0.a((Object) this.a, (Object) mVar.a) && f0.a((Object) this.y, (Object) mVar.y) && this.z == mVar.z && f0.a((Object) this.e, (Object) mVar.e) && f0.a((Object) this.f, (Object) mVar.f) && f0.a((Object) this.c, (Object) mVar.c) && f0.a(this.i, mVar.i) && f0.a(this.d, mVar.d) && f0.a(this.r, mVar.r) && Arrays.equals(this.q, mVar.q) && b(mVar)) {
                return true;
            }
        }
        return false;
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, @Nullable com.smartdigimkt.a4.e eVar) {
        return a(str, str2, str3, i, i2, i3, i4, f, list, -1, -1.0f, eVar);
    }

    public static String c(m mVar) {
        if (mVar == null) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(mVar.a);
        sb.append(", mimeType=");
        sb.append(mVar.f);
        if (mVar.b != -1) {
            sb.append(", bitrate=");
            sb.append(mVar.b);
        }
        if (mVar.k != -1 && mVar.l != -1) {
            sb.append(", res=");
            sb.append(mVar.k);
            sb.append("x");
            sb.append(mVar.l);
        }
        if (mVar.m != -1.0f) {
            sb.append(", fps=");
            sb.append(mVar.m);
        }
        if (mVar.s != -1) {
            sb.append(", channels=");
            sb.append(mVar.s);
        }
        if (mVar.t != -1) {
            sb.append(", sample_rate=");
            sb.append(mVar.t);
        }
        if (mVar.y != null) {
            sb.append(", language=");
            sb.append(mVar.y);
        }
        return sb.toString();
    }

    public m b(int i) {
        return new m(this.a, this.e, this.f, this.c, this.b, this.g, this.k, this.l, this.m, i, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.j, this.h, this.i, this.d);
    }

    public int hashCode() {
        if (this.A == 0) {
            String str = this.a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 527) * 31;
            String str2 = this.e;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.c;
            int iHashCode4 = (((((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.b) * 31) + this.k) * 31) + this.l) * 31) + this.s) * 31) + this.t) * 31;
            String str5 = this.y;
            int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.z) * 31;
            com.smartdigimkt.a4.e eVar = this.i;
            int iHashCode6 = (iHashCode5 + (eVar == null ? 0 : eVar.hashCode())) * 31;
            com.smartdigimkt.e4.a aVar = this.d;
            this.A = iHashCode6 + (aVar != null ? aVar.hashCode() : 0);
        }
        return this.A;
    }

    public String toString() {
        return "Format(" + this.a + ", " + this.e + ", " + this.f + ", " + this.b + ", " + this.y + ", [" + this.k + ", " + this.l + ", " + this.m + "], [" + this.s + ", " + this.t + "])";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.c);
        parcel.writeInt(this.b);
        parcel.writeInt(this.g);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeFloat(this.m);
        parcel.writeInt(this.n);
        parcel.writeFloat(this.o);
        f0.a(parcel, this.q != null);
        byte[] bArr = this.q;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.p);
        parcel.writeParcelable(this.r, i);
        parcel.writeInt(this.s);
        parcel.writeInt(this.t);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
        parcel.writeString(this.y);
        parcel.writeInt(this.z);
        parcel.writeLong(this.j);
        int size = this.h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.h.get(i2));
        }
        parcel.writeParcelable(this.i, 0);
        parcel.writeParcelable(this.d, 0);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, @Nullable com.smartdigimkt.a4.e eVar) {
        return a(str, str2, str3, i, i2, i3, i4, f, list, i5, f2, (byte[]) null, -1, (com.smartdigimkt.q4.b) null, eVar);
    }

    public boolean b(m mVar) {
        if (this.h.size() != mVar.h.size()) {
            return false;
        }
        for (int i = 0; i < this.h.size(); i++) {
            if (!Arrays.equals(this.h.get(i), mVar.h.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, byte[] bArr, int i6, @Nullable com.smartdigimkt.q4.b bVar, @Nullable com.smartdigimkt.a4.e eVar) {
        return new m(str, null, str2, str3, i, i2, i3, i4, f, i5, f2, bArr, i6, bVar, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, list, eVar, null);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, List<byte[]> list, int i4, @Nullable String str5) {
        return new m(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i2, i3, -1, -1, -1, i4, str5, -1, Long.MAX_VALUE, list, null, null);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, List<byte[]> list, @Nullable com.smartdigimkt.a4.e eVar, int i5, @Nullable String str4) {
        return a(str, str2, str3, i, i2, i3, i4, -1, list, eVar, i5, str4);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, List<byte[]> list, @Nullable com.smartdigimkt.a4.e eVar, int i6, @Nullable String str4) {
        return a(str, str2, str3, i, i2, i3, i4, i5, -1, -1, list, eVar, i6, str4, (com.smartdigimkt.e4.a) null);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, List<byte[]> list, @Nullable com.smartdigimkt.a4.e eVar, int i8, @Nullable String str4, @Nullable com.smartdigimkt.e4.a aVar) {
        return new m(str, null, str2, str3, i, i2, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i3, i4, i5, i6, i7, i8, str4, -1, Long.MAX_VALUE, list, eVar, aVar);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5, int i3) {
        return new m(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, i3, Long.MAX_VALUE, null, null, null);
    }

    public static m a(@Nullable String str, String str2, int i, @Nullable String str3) {
        return a(str, str2, i, str3, (com.smartdigimkt.a4.e) null);
    }

    public static m a(@Nullable String str, String str2, int i, @Nullable String str3, @Nullable com.smartdigimkt.a4.e eVar) {
        return a(str, str2, (String) null, -1, i, str3, -1, eVar, Long.MAX_VALUE, (List<byte[]>) Collections.EMPTY_LIST);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable com.smartdigimkt.a4.e eVar) {
        return a(str, str2, str3, i, i2, str4, i3, eVar, Long.MAX_VALUE, (List<byte[]>) Collections.EMPTY_LIST);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, @Nullable com.smartdigimkt.a4.e eVar, long j) {
        return a(str, str2, str3, i, i2, str4, -1, eVar, j, (List<byte[]>) Collections.EMPTY_LIST);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable com.smartdigimkt.a4.e eVar, long j, List<byte[]> list) {
        return new m(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, i3, j, list, eVar, null);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, List<byte[]> list, @Nullable String str4, @Nullable com.smartdigimkt.a4.e eVar) {
        return new m(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, -1, Long.MAX_VALUE, list, eVar, null);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return new m(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, -1, Long.MAX_VALUE, null, null, null);
    }

    public static m a(@Nullable String str, @Nullable String str2, long j) {
        return new m(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, j, null, null, null);
    }

    public static m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, @Nullable com.smartdigimkt.a4.e eVar) {
        return new m(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, eVar, null);
    }

    public m a(int i) {
        return new m(this.a, this.e, this.f, this.c, this.b, i, this.k, this.l, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.j, this.h, this.i, this.d);
    }

    public m a(long j) {
        return new m(this.a, this.e, this.f, this.c, this.b, this.g, this.k, this.l, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, j, this.h, this.i, this.d);
    }

    public m a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, @Nullable String str4) {
        return new m(str, this.e, str2, str3, i, this.g, i2, i3, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, i4, str4, this.z, this.j, this.h, this.i, this.d);
    }

    public m a(m mVar) {
        if (this == mVar) {
            return this;
        }
        String str = mVar.a;
        String str2 = this.c;
        if (str2 == null) {
            str2 = mVar.c;
        }
        String str3 = str2;
        int i = this.b;
        if (i == -1) {
            i = mVar.b;
        }
        int i2 = i;
        float f = this.m;
        if (f == -1.0f) {
            f = mVar.m;
        }
        float f2 = f;
        int i3 = this.x | mVar.x;
        String str4 = this.y;
        if (str4 == null) {
            str4 = mVar.y;
        }
        return new m(str, this.e, this.f, str3, i2, this.g, this.k, this.l, f2, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, i3, str4, this.z, this.j, this.h, com.smartdigimkt.a4.e.a(mVar.i, this.i), this.d);
    }

    public m(Parcel parcel) {
        this.a = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.c = parcel.readString();
        this.b = parcel.readInt();
        this.g = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.m = parcel.readFloat();
        this.n = parcel.readInt();
        this.o = parcel.readFloat();
        this.q = f0.a(parcel) ? parcel.createByteArray() : null;
        this.p = parcel.readInt();
        this.r = (com.smartdigimkt.q4.b) parcel.readParcelable(com.smartdigimkt.q4.b.class.getClassLoader());
        this.s = parcel.readInt();
        this.t = parcel.readInt();
        this.u = parcel.readInt();
        this.v = parcel.readInt();
        this.w = parcel.readInt();
        this.x = parcel.readInt();
        this.y = parcel.readString();
        this.z = parcel.readInt();
        this.j = parcel.readLong();
        int i = parcel.readInt();
        this.h = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.h.add(parcel.createByteArray());
        }
        this.i = (com.smartdigimkt.a4.e) parcel.readParcelable(com.smartdigimkt.a4.e.class.getClassLoader());
        this.d = (com.smartdigimkt.e4.a) parcel.readParcelable(com.smartdigimkt.e4.a.class.getClassLoader());
    }

    public m a(int i, int i2) {
        return new m(this.a, this.e, this.f, this.c, this.b, this.g, this.k, this.l, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, i, i2, this.x, this.y, this.z, this.j, this.h, this.i, this.d);
    }

    public m a(@Nullable com.smartdigimkt.a4.e eVar) {
        return new m(this.a, this.e, this.f, this.c, this.b, this.g, this.k, this.l, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.j, this.h, eVar, this.d);
    }

    public m a(@Nullable com.smartdigimkt.e4.a aVar) {
        return new m(this.a, this.e, this.f, this.c, this.b, this.g, this.k, this.l, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.j, this.h, this.i, aVar);
    }

    public int a() {
        int i;
        int i2 = this.k;
        if (i2 == -1 || (i = this.l) == -1) {
            return -1;
        }
        return i2 * i;
    }
}
