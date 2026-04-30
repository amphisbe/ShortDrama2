package com.smartdigimkt.m4;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.e0;
import com.smartdigimkt.j4.f0;
import com.smartdigimkt.m4.a;
import com.smartdigimkt.m4.e;
import com.smartdigimkt.m4.f;
import com.smartdigimkt.w3.a0;
import com.smartdigimkt.w3.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class c extends com.smartdigimkt.m4.e {
    private static final float e = 0.98f;
    private static final int[] f = new int[0];
    private static final int g = 1000;

    @Nullable
    private final f.a c;
    private final AtomicReference<d> d;

    public static final class b {
        public final int a;
        public final int b;

        @Nullable
        public final String c;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.a == bVar.a && this.b == bVar.b && TextUtils.equals(this.c, bVar.c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = ((this.a * 31) + this.b) * 31;
            String str = this.c;
            return i + (str != null ? str.hashCode() : 0);
        }

        public b(int i, int i2, @Nullable String str) {
            this.a = i;
            this.b = i2;
            this.c = str;
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.m4.c$c, reason: collision with other inner class name */
    public static final class C0809c implements Comparable<C0809c> {
        private final d a;
        private final int b;
        private final int c;
        private final int d;
        private final int e;
        private final int f;
        private final int g;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0809c.class == obj.getClass()) {
                C0809c c0809c = (C0809c) obj;
                if (this.b == c0809c.b && this.c == c0809c.c && this.d == c0809c.d && this.e == c0809c.e && this.f == c0809c.f && this.g == c0809c.g) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0809c c0809c) {
            int iC;
            int i = this.b;
            int i2 = c0809c.b;
            if (i != i2) {
                return c.c(i, i2);
            }
            int i3 = this.c;
            int i4 = c0809c.c;
            if (i3 != i4) {
                return c.c(i3, i4);
            }
            int i5 = this.d;
            int i6 = c0809c.d;
            if (i5 != i6) {
                return c.c(i5, i6);
            }
            if (this.a.n) {
                return c.c(c0809c.g, this.g);
            }
            int i7 = i != 1 ? -1 : 1;
            int i8 = this.e;
            int i9 = c0809c.e;
            if (i8 != i9) {
                iC = c.c(i8, i9);
            } else {
                int i10 = this.f;
                int i11 = c0809c.f;
                iC = i10 != i11 ? c.c(i10, i11) : c.c(this.g, c0809c.g);
            }
            return i7 * iC;
        }

        public int hashCode() {
            return (((((((((this.b * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g;
        }

        public C0809c(m mVar, d dVar, int i) {
            this.a = dVar;
            this.b = c.a(i, false) ? 1 : 0;
            this.c = c.a(mVar, dVar.c) ? 1 : 0;
            this.d = (mVar.x & 1) != 0 ? 1 : 0;
            this.e = mVar.s;
            this.f = mVar.t;
            this.g = mVar.b;
        }
    }

    public static final class d implements Parcelable {
        private final SparseArray<Map<f0, f>> a;
        private final SparseBooleanArray b;

        @Nullable
        public final String c;

        @Nullable
        public final String d;
        public final boolean e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final boolean j;
        public final int k;
        public final int l;
        public final boolean m;
        public final boolean n;
        public final boolean o;
        public final boolean p;
        public final boolean q;
        public final int r;
        public static final d s = new d();
        public static final Parcelable.Creator<d> CREATOR = new a();

        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i) {
                return new d[i];
            }
        }

        private d() {
            this(new SparseArray(), new SparseBooleanArray(), null, null, false, 0, false, false, true, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, true, true, Integer.MAX_VALUE, Integer.MAX_VALUE, true, 0);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.e == dVar.e && this.f == dVar.f && this.n == dVar.n && this.o == dVar.o && this.p == dVar.p && this.g == dVar.g && this.h == dVar.h && this.j == dVar.j && this.q == dVar.q && this.m == dVar.m && this.k == dVar.k && this.l == dVar.l && this.i == dVar.i && this.r == dVar.r && TextUtils.equals(this.c, dVar.c) && TextUtils.equals(this.d, dVar.d) && a(this.b, dVar.b) && a(this.a, dVar.a)) {
                    return true;
                }
            }
            return false;
        }

        public d(SparseArray<Map<f0, f>> sparseArray, SparseBooleanArray sparseBooleanArray, @Nullable String str, @Nullable String str2, boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, boolean z5, boolean z6, int i5, int i6, boolean z7, int i7) {
            this.a = sparseArray;
            this.b = sparseBooleanArray;
            this.c = com.smartdigimkt.p4.f0.h(str);
            this.d = com.smartdigimkt.p4.f0.h(str2);
            this.e = z;
            this.f = i;
            this.n = z2;
            this.o = z3;
            this.p = z4;
            this.g = i2;
            this.h = i3;
            this.i = i4;
            this.j = z5;
            this.q = z6;
            this.k = i5;
            this.l = i6;
            this.m = z7;
            this.r = i7;
        }

        public final boolean a(int i) {
            return this.b.get(i);
        }

        public final boolean b(int i, f0 f0Var) {
            Map<f0, f> map = this.a.get(i);
            return map != null && map.containsKey(f0Var);
        }

        public int hashCode() {
            int i = (((((((((((((((((((((((((((this.e ? 1 : 0) * 31) + this.f) * 31) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + (this.p ? 1 : 0)) * 31) + this.g) * 31) + this.h) * 31) + (this.j ? 1 : 0)) * 31) + (this.q ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31) + this.k) * 31) + this.l) * 31) + this.i) * 31) + this.r) * 31;
            String str = this.c;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.d;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            a(parcel, this.a);
            parcel.writeSparseBooleanArray(this.b);
            parcel.writeString(this.c);
            parcel.writeString(this.d);
            com.smartdigimkt.p4.f0.a(parcel, this.e);
            parcel.writeInt(this.f);
            com.smartdigimkt.p4.f0.a(parcel, this.n);
            com.smartdigimkt.p4.f0.a(parcel, this.o);
            com.smartdigimkt.p4.f0.a(parcel, this.p);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            com.smartdigimkt.p4.f0.a(parcel, this.j);
            com.smartdigimkt.p4.f0.a(parcel, this.q);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            com.smartdigimkt.p4.f0.a(parcel, this.m);
            parcel.writeInt(this.r);
        }

        @Nullable
        public final f a(int i, f0 f0Var) {
            Map<f0, f> map = this.a.get(i);
            if (map != null) {
                return map.get(f0Var);
            }
            return null;
        }

        public e a() {
            return new e(this);
        }

        private static SparseArray<Map<f0, f>> a(Parcel parcel) {
            int i = parcel.readInt();
            SparseArray<Map<f0, f>> sparseArray = new SparseArray<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                HashMap map = new HashMap(i4);
                for (int i5 = 0; i5 < i4; i5++) {
                    map.put((f0) parcel.readParcelable(f0.class.getClassLoader()), (f) parcel.readParcelable(f.class.getClassLoader()));
                }
                sparseArray.put(i3, map);
            }
            return sparseArray;
        }

        private static void a(Parcel parcel, SparseArray<Map<f0, f>> sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                Map<f0, f> mapValueAt = sparseArray.valueAt(i);
                int size2 = mapValueAt.size();
                parcel.writeInt(iKeyAt);
                parcel.writeInt(size2);
                for (Map.Entry<f0, f> entry : mapValueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
        }

        public d(Parcel parcel) {
            this.a = a(parcel);
            this.b = parcel.readSparseBooleanArray();
            this.c = parcel.readString();
            this.d = parcel.readString();
            this.e = com.smartdigimkt.p4.f0.a(parcel);
            this.f = parcel.readInt();
            this.n = com.smartdigimkt.p4.f0.a(parcel);
            this.o = com.smartdigimkt.p4.f0.a(parcel);
            this.p = com.smartdigimkt.p4.f0.a(parcel);
            this.g = parcel.readInt();
            this.h = parcel.readInt();
            this.i = parcel.readInt();
            this.j = com.smartdigimkt.p4.f0.a(parcel);
            this.q = com.smartdigimkt.p4.f0.a(parcel);
            this.k = parcel.readInt();
            this.l = parcel.readInt();
            this.m = com.smartdigimkt.p4.f0.a(parcel);
            this.r = parcel.readInt();
        }

        private static boolean a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean a(SparseArray<Map<f0, f>> sparseArray, SparseArray<Map<f0, f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (iIndexOfKey < 0 || !a(sparseArray.valueAt(i), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean a(Map<f0, f> map, Map<f0, f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<f0, f> entry : map.entrySet()) {
                f0 key = entry.getKey();
                if (!map2.containsKey(key) || !com.smartdigimkt.p4.f0.a(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static final class e {
        private final SparseArray<Map<f0, f>> a;
        private final SparseBooleanArray b;

        @Nullable
        private String c;

        @Nullable
        private String d;
        private boolean e;
        private int f;
        private boolean g;
        private boolean h;
        private boolean i;
        private int j;
        private int k;
        private int l;
        private boolean m;
        private boolean n;
        private int o;
        private int p;
        private boolean q;
        private int r;

        public e a(String str) {
            this.c = str;
            return this;
        }

        public e b(String str) {
            this.d = str;
            return this;
        }

        public e c() {
            return a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        public e d(boolean z) {
            this.m = z;
            return this;
        }

        public e e(boolean z) {
            this.g = z;
            return this;
        }

        public e() {
            this(d.s);
        }

        public e a(boolean z) {
            this.h = z;
            return this;
        }

        public e b(int i) {
            this.f = i;
            return this;
        }

        public e c(int i) {
            this.l = i;
            return this;
        }

        public e d() {
            return a(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        public e e() {
            return a(1279, 719);
        }

        public e f(boolean z) {
            this.e = z;
            return this;
        }

        private e(d dVar) {
            this.a = a((SparseArray<Map<f0, f>>) dVar.a);
            this.b = dVar.b.clone();
            this.c = dVar.c;
            this.d = dVar.d;
            this.e = dVar.e;
            this.f = dVar.f;
            this.g = dVar.n;
            this.h = dVar.o;
            this.i = dVar.p;
            this.j = dVar.g;
            this.k = dVar.h;
            this.l = dVar.i;
            this.m = dVar.j;
            this.n = dVar.q;
            this.o = dVar.k;
            this.p = dVar.l;
            this.q = dVar.m;
            this.r = dVar.r;
        }

        public e a(int i, int i2) {
            this.j = i;
            this.k = i2;
            return this;
        }

        public e b(boolean z) {
            this.i = z;
            return this;
        }

        public e c(boolean z) {
            this.n = z;
            return this;
        }

        public e d(int i) {
            if (this.r != i) {
                this.r = i;
            }
            return this;
        }

        public final e b() {
            if (this.a.size() == 0) {
                return this;
            }
            this.a.clear();
            return this;
        }

        public e a(Context context, boolean z) {
            Point pointA = com.smartdigimkt.p4.f0.a(context);
            return a(pointA.x, pointA.y, z);
        }

        public e a(int i, int i2, boolean z) {
            this.o = i;
            this.p = i2;
            this.q = z;
            return this;
        }

        public final e a(int i, boolean z) {
            if (this.b.get(i) == z) {
                return this;
            }
            if (z) {
                this.b.put(i, true);
                return this;
            }
            this.b.delete(i);
            return this;
        }

        public final e a(int i, f0 f0Var, f fVar) {
            Map<f0, f> map = this.a.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.a.put(i, map);
            }
            if (map.containsKey(f0Var) && com.smartdigimkt.p4.f0.a(map.get(f0Var), fVar)) {
                return this;
            }
            map.put(f0Var, fVar);
            return this;
        }

        public final e a(int i, f0 f0Var) {
            Map<f0, f> map = this.a.get(i);
            if (map != null && map.containsKey(f0Var)) {
                map.remove(f0Var);
                if (map.isEmpty()) {
                    this.a.remove(i);
                }
            }
            return this;
        }

        public final e a(int i) {
            Map<f0, f> map = this.a.get(i);
            if (map != null && !map.isEmpty()) {
                this.a.remove(i);
            }
            return this;
        }

        public d a() {
            return new d(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
        }

        private static SparseArray<Map<f0, f>> a(SparseArray<Map<f0, f>> sparseArray) {
            SparseArray<Map<f0, f>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }
    }

    public static final class f implements Parcelable {
        public static final Parcelable.Creator<f> CREATOR = new a();
        public final int a;
        public final int[] b;
        public final int c;

        public class a implements Parcelable.Creator<f> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i) {
                return new f[i];
            }
        }

        public f(int i, int... iArr) {
            this.a = i;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.b = iArrCopyOf;
            this.c = iArr.length;
            Arrays.sort(iArrCopyOf);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && f.class == obj.getClass()) {
                f fVar = (f) obj;
                if (this.a == fVar.a && Arrays.equals(this.b, fVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public boolean a(int i) {
            for (int i2 : this.b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.a * 31) + Arrays.hashCode(this.b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b.length);
            parcel.writeIntArray(this.b);
        }

        public f(Parcel parcel) {
            this.a = parcel.readInt();
            int i = parcel.readByte();
            this.c = i;
            int[] iArr = new int[i];
            this.b = iArr;
            parcel.readIntArray(iArr);
        }
    }

    public c() {
        this((f.a) null);
    }

    public static boolean a(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    private static int b(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public c(com.smartdigimkt.n4.d dVar) {
        this(new a.C0807a(dVar));
    }

    @Deprecated
    public final void b(int i, boolean z) {
        a(c().a(i, z));
    }

    public e c() {
        return e().a();
    }

    public d e() {
        return this.d.get();
    }

    public c(@Nullable f.a aVar) {
        this.c = aVar;
        this.d = new AtomicReference<>(d.s);
    }

    public void a(d dVar) {
        com.smartdigimkt.p4.a.a(dVar);
        if (this.d.getAndSet(dVar).equals(dVar)) {
            return;
        }
        a();
    }

    @Deprecated
    public final boolean b(int i) {
        return e().a(i);
    }

    @Deprecated
    public final boolean c(int i, f0 f0Var) {
        return e().b(i, f0Var);
    }

    @Deprecated
    public final void d() {
        a(c().b());
    }

    @Nullable
    @Deprecated
    public final f b(int i, f0 f0Var) {
        return e().a(i, f0Var);
    }

    @Deprecated
    public void c(int i) {
        a(c().d(i));
    }

    private static int b(e0 e0Var, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int iIntValue = list.get(i6).intValue();
            if (a(e0Var.a(iIntValue), str, iArr[iIntValue], i, i2, i3, i4)) {
                i5++;
            }
        }
        return i5;
    }

    @Nullable
    public com.smartdigimkt.m4.f c(f0 f0Var, int[][] iArr, int i, d dVar, @Nullable f.a aVar) throws com.smartdigimkt.w3.g {
        com.smartdigimkt.m4.f fVarA = (dVar.n || aVar == null) ? null : a(f0Var, iArr, i, dVar, aVar);
        return fVarA == null ? a(f0Var, iArr, dVar) : fVarA;
    }

    public void a(e eVar) {
        a(eVar.a());
    }

    @Deprecated
    public final void a(int i, f0 f0Var, f fVar) {
        a(c().a(i, f0Var, fVar));
    }

    @Deprecated
    public final void a(int i, f0 f0Var) {
        a(c().a(i, f0Var));
    }

    @Nullable
    public com.smartdigimkt.m4.f b(f0 f0Var, int[][] iArr, int i, d dVar, @Nullable f.a aVar) throws com.smartdigimkt.w3.g {
        int i2 = -1;
        int i3 = -1;
        C0809c c0809c = null;
        for (int i4 = 0; i4 < f0Var.a; i4++) {
            e0 e0VarA = f0Var.a(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < e0VarA.a; i5++) {
                if (a(iArr2[i5], dVar.q)) {
                    C0809c c0809c2 = new C0809c(e0VarA.a(i5), dVar, iArr2[i5]);
                    if (c0809c == null || c0809c2.compareTo(c0809c) > 0) {
                        i2 = i4;
                        i3 = i5;
                        c0809c = c0809c2;
                    }
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        e0 e0VarA2 = f0Var.a(i2);
        if (!dVar.n && aVar != null) {
            int[] iArrA = a(e0VarA2, iArr[i2], dVar.o);
            if (iArrA.length > 0) {
                return aVar.a(e0VarA2, iArrA);
            }
        }
        return new com.smartdigimkt.m4.d(e0VarA2, i3);
    }

    @Deprecated
    public final void a(int i) {
        a(c().a(i));
    }

    @Override // com.smartdigimkt.m4.e
    public final Pair<a0[], com.smartdigimkt.m4.f[]> a(e.a aVar, int[][][] iArr, int[] iArr2) throws com.smartdigimkt.w3.g {
        d dVar = this.d.get();
        int iA = aVar.a();
        com.smartdigimkt.m4.f[] fVarArrA = a(aVar, iArr, iArr2, dVar);
        for (int i = 0; i < iA; i++) {
            if (dVar.a(i)) {
                fVarArrA[i] = null;
            } else {
                f0 f0VarC = aVar.c(i);
                if (dVar.b(i, f0VarC)) {
                    f fVarA = dVar.a(i, f0VarC);
                    if (fVarA == null) {
                        fVarArrA[i] = null;
                    } else if (fVarA.c == 1) {
                        fVarArrA[i] = new com.smartdigimkt.m4.d(f0VarC.a(fVarA.a), fVarA.b[0]);
                    } else {
                        fVarArrA[i] = ((f.a) com.smartdigimkt.p4.a.a(this.c)).a(f0VarC.a(fVarA.a), fVarA.b);
                    }
                }
            }
        }
        a0[] a0VarArr = new a0[iA];
        for (int i2 = 0; i2 < iA; i2++) {
            a0VarArr[i2] = (dVar.a(i2) || (aVar.b(i2) != 5 && fVarArrA[i2] == null)) ? null : a0.b;
        }
        a(aVar, iArr, a0VarArr, fVarArrA, dVar.r);
        return Pair.create(a0VarArr, fVarArrA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public com.smartdigimkt.m4.f b(f0 f0Var, int[][] iArr, d dVar) throws com.smartdigimkt.w3.g {
        int i = 0;
        int i2 = 0;
        e0 e0Var = null;
        for (int i3 = 0; i3 < f0Var.a; i3++) {
            e0 e0VarA = f0Var.a(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < e0VarA.a; i4++) {
                if (a(iArr2[i4], dVar.q)) {
                    m mVarA = e0VarA.a(i4);
                    int i5 = mVarA.x & (~dVar.f);
                    int i6 = 1;
                    byte b2 = (i5 & 1) != 0;
                    byte b3 = (i5 & 2) != 0;
                    boolean zA = a(mVarA, dVar.d);
                    if (zA || (dVar.e && a(mVarA))) {
                        i6 = (b2 != false ? 8 : b3 == false ? 6 : 4) + (zA ? 1 : 0);
                    } else if (b2 == true) {
                        i6 = 3;
                    } else if (b3 != false) {
                        if (a(mVarA, dVar.c)) {
                            i6 = 2;
                        }
                    }
                    if (a(iArr2[i4], false)) {
                        i6 += 1000;
                    }
                    if (i6 > i2) {
                        e0Var = e0VarA;
                        i = i4;
                        i2 = i6;
                    }
                }
            }
        }
        if (e0Var == null) {
            return null;
        }
        return new com.smartdigimkt.m4.d(e0Var, i);
    }

    public com.smartdigimkt.m4.f[] a(e.a aVar, int[][][] iArr, int[] iArr2, d dVar) throws com.smartdigimkt.w3.g {
        int iA = aVar.a();
        com.smartdigimkt.m4.f[] fVarArr = new com.smartdigimkt.m4.f[iA];
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        while (true) {
            if (i >= iA) {
                break;
            }
            if (2 == aVar.b(i)) {
                if (!z) {
                    com.smartdigimkt.m4.f fVarC = c(aVar.c(i), iArr[i], iArr2[i], dVar, this.c);
                    fVarArr[i] = fVarC;
                    z = fVarC != null;
                }
                z2 |= aVar.c(i).a > 0;
            }
            i++;
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i2 = 0; i2 < iA; i2++) {
            int iB = aVar.b(i2);
            if (iB != 1) {
                if (iB != 2) {
                    if (iB != 3) {
                        fVarArr[i2] = a(iB, aVar.c(i2), iArr[i2], dVar);
                    } else if (!z4) {
                        com.smartdigimkt.m4.f fVarB = b(aVar.c(i2), iArr[i2], dVar);
                        fVarArr[i2] = fVarB;
                        z4 = fVarB != null;
                    }
                }
            } else if (!z3) {
                com.smartdigimkt.m4.f fVarB2 = b(aVar.c(i2), iArr[i2], iArr2[i2], dVar, z2 ? null : this.c);
                fVarArr[i2] = fVarB2;
                z3 = fVarB2 != null;
            }
        }
        return fVarArr;
    }

    @Nullable
    private static com.smartdigimkt.m4.f a(f0 f0Var, int[][] iArr, int i, d dVar, f.a aVar) throws com.smartdigimkt.w3.g {
        int i2 = dVar.p ? 24 : 16;
        boolean z = dVar.o && (i & i2) != 0;
        for (int i3 = 0; i3 < f0Var.a; i3++) {
            e0 e0VarA = f0Var.a(i3);
            int[] iArrA = a(e0VarA, iArr[i3], z, i2, dVar.g, dVar.h, dVar.i, dVar.k, dVar.l, dVar.m);
            if (iArrA.length > 0) {
                return ((f.a) com.smartdigimkt.p4.a.a(aVar)).a(e0VarA, iArrA);
            }
        }
        return null;
    }

    private static int[] a(e0 e0Var, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        int i7;
        int i8;
        int i9;
        String str;
        int i10;
        int i11;
        int i12;
        int[] iArr2;
        e0 e0Var2;
        if (e0Var.a < 2) {
            return f;
        }
        List<Integer> listA = a(e0Var, i5, i6, z2);
        if (listA.size() < 2) {
            return f;
        }
        if (z) {
            i7 = i3;
            i8 = i2;
            i9 = i4;
            str = null;
        } else {
            HashSet hashSet = new HashSet();
            int i13 = 0;
            int i14 = 0;
            String str2 = null;
            while (i13 < listA.size()) {
                String str3 = e0Var.a(listA.get(i13).intValue()).f;
                if (hashSet.add(str3)) {
                    int i15 = i4;
                    i12 = i3;
                    i10 = i2;
                    iArr2 = iArr;
                    e0Var2 = e0Var;
                    int iB = b(e0Var2, iArr2, i, str3, i10, i12, i15, listA);
                    i11 = i15;
                    if (iB > i14) {
                        i14 = iB;
                        str2 = str3;
                    }
                } else {
                    int i16 = i3;
                    i10 = i2;
                    i11 = i4;
                    i12 = i16;
                    iArr2 = iArr;
                    e0Var2 = e0Var;
                }
                i13++;
                int i17 = i12;
                i4 = i11;
                i2 = i10;
                i3 = i17;
                e0Var = e0Var2;
                iArr = iArr2;
            }
            i7 = i3;
            i8 = i2;
            i9 = i4;
            str = str2;
        }
        a(e0Var, iArr, i, str, i8, i7, i9, listA);
        return listA.size() < 2 ? f : com.smartdigimkt.p4.f0.a(listA);
    }

    private static void a(e0 e0Var, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = list.get(size).intValue();
            if (!a(e0Var.a(iIntValue), str, iArr[iIntValue], i, i2, i3, i4)) {
                list.remove(size);
            }
        }
    }

    private static boolean a(m mVar, @Nullable String str, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        return a(i, false) && (i & i2) != 0 && (str == null || com.smartdigimkt.p4.f0.a((Object) mVar.f, (Object) str)) && (((i6 = mVar.k) == -1 || i6 <= i3) && (((i7 = mVar.l) == -1 || i7 <= i4) && ((i8 = mVar.b) == -1 || i8 <= i5)));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.smartdigimkt.m4.f a(com.smartdigimkt.j4.f0 r18, int[][] r19, com.smartdigimkt.m4.c.d r20) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.m4.c.a(com.smartdigimkt.j4.f0, int[][], com.smartdigimkt.m4.c$d):com.smartdigimkt.m4.f");
    }

    private static int[] a(e0 e0Var, int[] iArr, boolean z) {
        int iA;
        HashSet hashSet = new HashSet();
        int i = 0;
        b bVar = null;
        for (int i2 = 0; i2 < e0Var.a; i2++) {
            m mVarA = e0Var.a(i2);
            b bVar2 = new b(mVarA.s, mVarA.t, z ? null : mVarA.f);
            if (hashSet.add(bVar2) && (iA = a(e0Var, iArr, bVar2)) > i) {
                i = iA;
                bVar = bVar2;
            }
        }
        if (i > 1) {
            int[] iArr2 = new int[i];
            int i3 = 0;
            for (int i4 = 0; i4 < e0Var.a; i4++) {
                if (a(e0Var.a(i4), iArr[i4], (b) com.smartdigimkt.p4.a.a(bVar))) {
                    iArr2[i3] = i4;
                    i3++;
                }
            }
            return iArr2;
        }
        return f;
    }

    private static int a(e0 e0Var, int[] iArr, b bVar) {
        int i = 0;
        for (int i2 = 0; i2 < e0Var.a; i2++) {
            if (a(e0Var.a(i2), iArr[i2], bVar)) {
                i++;
            }
        }
        return i;
    }

    private static boolean a(m mVar, int i, b bVar) {
        String str;
        return a(i, false) && mVar.s == bVar.a && mVar.t == bVar.b && ((str = bVar.c) == null || TextUtils.equals(str, mVar.f));
    }

    @Nullable
    public com.smartdigimkt.m4.f a(int i, f0 f0Var, int[][] iArr, d dVar) throws com.smartdigimkt.w3.g {
        e0 e0Var = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < f0Var.a; i4++) {
            e0 e0VarA = f0Var.a(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < e0VarA.a; i5++) {
                if (a(iArr2[i5], dVar.q)) {
                    int i6 = (e0VarA.a(i5).x & 1) != 0 ? 2 : 1;
                    if (a(iArr2[i5], false)) {
                        i6 += 1000;
                    }
                    if (i6 > i3) {
                        e0Var = e0VarA;
                        i2 = i5;
                        i3 = i6;
                    }
                }
            }
        }
        if (e0Var == null) {
            return null;
        }
        return new com.smartdigimkt.m4.d(e0Var, i2);
    }

    private static void a(e.a aVar, int[][][] iArr, a0[] a0VarArr, com.smartdigimkt.m4.f[] fVarArr, int i) {
        boolean z;
        if (i == 0) {
            return;
        }
        boolean z2 = false;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < aVar.a(); i4++) {
            int iB = aVar.b(i4);
            com.smartdigimkt.m4.f fVar = fVarArr[i4];
            if ((iB == 1 || iB == 2) && fVar != null && a(iArr[i4], aVar.c(i4), fVar)) {
                if (iB == 1) {
                    if (i3 != -1) {
                        z = false;
                        break;
                    }
                    i3 = i4;
                } else {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i4;
                }
            }
        }
        z = true;
        if (i3 != -1 && i2 != -1) {
            z2 = true;
        }
        if (z && z2) {
            a0 a0Var = new a0(i);
            a0VarArr[i3] = a0Var;
            a0VarArr[i2] = a0Var;
        }
    }

    private static boolean a(int[][] iArr, f0 f0Var, com.smartdigimkt.m4.f fVar) {
        if (fVar == null) {
            return false;
        }
        int iA = f0Var.a(fVar.f());
        for (int i = 0; i < fVar.j(); i++) {
            if ((iArr[iA][fVar.b(i)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(m mVar) {
        return TextUtils.isEmpty(mVar.y) || a(mVar, "und");
    }

    public static boolean a(m mVar, @Nullable String str) {
        return str != null && TextUtils.equals(str, com.smartdigimkt.p4.f0.h(mVar.y));
    }

    private static List<Integer> a(e0 e0Var, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(e0Var.a);
        for (int i4 = 0; i4 < e0Var.a; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < e0Var.a; i6++) {
                m mVarA = e0Var.a(i6);
                int i7 = mVarA.k;
                if (i7 > 0 && (i3 = mVarA.l) > 0) {
                    Point pointA = a(z, i, i2, i7, i3);
                    int i8 = mVarA.k;
                    int i9 = mVarA.l;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (pointA.x * e)) && i9 >= ((int) (pointA.y * e)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iA = e0Var.a(((Integer) arrayList.get(size)).intValue()).a();
                    if (iA == -1 || iA > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Point a(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto Lf
            r3 = 0
            r0 = 1
            if (r6 <= r7) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r3
        L9:
            if (r4 <= r5) goto Lc
            r3 = r0
        Lc:
            if (r1 == r3) goto Lf
            goto L12
        Lf:
            r2 = r5
            r5 = r4
            r4 = r2
        L12:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L22
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = com.smartdigimkt.p4.f0.a(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L22:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.smartdigimkt.p4.f0.a(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.m4.c.a(boolean, int, int, int, int):android.graphics.Point");
    }
}
