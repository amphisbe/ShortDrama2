package com.smartdigimkt.h8;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.smartdigimkt.h8.b;
import com.smartdigimkt.h8.e;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class a implements SharedPreferences, SharedPreferences.Editor {
    protected static final String A = "parse dara failed";
    protected static final String B = "open file failed";
    protected static final String C = "map failed";
    protected static final String D = "miss cipher";
    protected static final String E = "Encrypt failed";
    static final String F = "truncate finish";
    static final String G = "gc finish";
    protected static final String H = ".kva";
    protected static final String I = ".kvb";
    protected static final String J = ".kvc";
    protected static final String K = ".tmp";
    protected static final int L = 268435456;
    protected static final int M = 1073741824;
    private static final byte[] N = new byte[0];
    protected static final int[] O = {0, 1, 4, 4, 8, 8};
    protected static final int P = 12;
    protected static final int Q;
    protected static final int R;
    protected static final int S = 8192;
    protected static final int T = 80;
    protected static final String z = "both files error";
    protected final String b;
    protected final String c;
    protected final Map<String, com.smartdigimkt.i8.b> d;
    protected final com.smartdigimkt.i8.a f;
    protected int g;
    protected long h;
    protected f k;
    protected int l;
    protected int m;
    protected String q;
    protected int v;
    protected final int a = h.c;
    protected final com.smartdigimkt.i8.c e = h.a;
    protected final HashMap<String, b.AbstractC0772b> i = new HashMap<>();
    protected volatile boolean j = false;
    protected final List<String> n = new ArrayList();
    protected boolean o = false;
    protected boolean p = false;
    protected final m r = new m();
    protected final m s = new m();
    protected final e t = new e();
    protected final Executor u = new i();
    protected final ArrayList<C0771a> w = new ArrayList<>();
    protected final ArrayList<SharedPreferences.OnSharedPreferenceChangeListener> x = new ArrayList<>();
    private final Handler y = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.smartdigimkt.h8.a$a, reason: collision with other inner class name */
    public static class C0771a implements Comparable<C0771a> {
        int a;
        int b;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0771a c0771a) {
            return this.a - c0771a.a;
        }

        public C0771a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    static {
        int iA = l.a();
        Q = iA;
        R = Math.max(iA, 32768);
    }

    public static boolean d(int i) {
        return (i & 1073741824) != 0;
    }

    public static int f(int i) {
        return i & (-1073741825);
    }

    private void g() {
        f fVar = this.k;
        if (fVar == null || fVar.b.length != Q) {
            this.k = new f(Q);
        } else {
            fVar.a(4, 0L);
        }
        this.k.b(0, e(0));
    }

    public final long a(long j, int i) {
        int i2 = (i & 7) << 3;
        return (j >>> (64 - i2)) | (j << i2);
    }

    public abstract void a(byte b, int i);

    public abstract void a(int i, int i2, int i3);

    public abstract void a(int i, long j, int i2);

    public abstract void a(long j, long j2, int i);

    public abstract void a(g gVar);

    public final int b(int i, int i2) {
        if (i2 >= 268435456) {
            throw new IllegalStateException("data size out of limit");
        }
        int i3 = Q;
        if (i2 <= i3) {
            return i3;
        }
        while (i < i2) {
            i <<= 1;
        }
        return i;
    }

    public abstract void b();

    public abstract void b(int i);

    public void c(int i) {
        a(this.w);
        C0771a c0771a = this.w.get(0);
        int i2 = c0771a.a;
        int i3 = this.g;
        int i4 = i3 - this.v;
        int i5 = i4 - 12;
        int i6 = i4 - i2;
        int i7 = i3 - i2;
        int i8 = 1;
        boolean z2 = i5 < i7 + i6;
        if (!z2) {
            this.h ^= this.k.a(i2, i7);
        }
        int size = this.w.size();
        int i9 = size - 1;
        int i10 = this.g - this.w.get(i9).b;
        int i11 = i10 > 0 ? size : i9;
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        int i12 = c0771a.a;
        int i13 = c0771a.b;
        while (i8 < size) {
            C0771a c0771a2 = this.w.get(i8);
            int i14 = c0771a2.a - i13;
            boolean z3 = z2;
            byte[] bArr = this.k.b;
            System.arraycopy(bArr, i13, bArr, i12, i14);
            int i15 = i8 - 1;
            iArr[i15] = i13;
            iArr2[i15] = i13 - i12;
            i12 += i14;
            i13 = c0771a2.b;
            i8++;
            z2 = z3;
        }
        boolean z4 = z2;
        if (i10 > 0) {
            byte[] bArr2 = this.k.b;
            System.arraycopy(bArr2, i13, bArr2, i12, i10);
            iArr[i9] = i13;
            iArr2[i9] = i13 - i12;
        }
        c();
        if (z4) {
            this.h = this.k.a(12, i5);
        } else {
            this.h ^= this.k.a(i2, i6);
        }
        this.g = i4;
        a(i2, i, i6);
        a(i2, iArr, iArr2);
        n(G);
    }

    @Override // android.content.SharedPreferences
    public synchronized boolean contains(String str) {
        return this.i.containsKey(str);
    }

    public void e() {
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    @Override // android.content.SharedPreferences
    public synchronized Map<String, Object> getAll() {
        Object objValueOf;
        int size = this.i.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, b.AbstractC0772b> entry : this.i.entrySet()) {
            String key = entry.getKey();
            b.AbstractC0772b value = entry.getValue();
            switch (value.a()) {
                case 1:
                    objValueOf = Boolean.valueOf(((b.c) value).b);
                    break;
                case 2:
                    objValueOf = Integer.valueOf(((b.f) value).b);
                    break;
                case 3:
                    objValueOf = Float.valueOf(((b.e) value).b);
                    break;
                case 4:
                    objValueOf = Long.valueOf(((b.g) value).b);
                    break;
                case 5:
                    objValueOf = Double.valueOf(((b.d) value).b);
                    break;
                case 6:
                    b.i iVar = (b.i) value;
                    objValueOf = iVar.e ? a(iVar, this.f) : iVar.b;
                    break;
                case 7:
                    b.a aVar = (b.a) value;
                    objValueOf = aVar.e ? a(aVar, this.f) : aVar.b;
                    break;
                case 8:
                    b.h hVar = (b.h) value;
                    objValueOf = hVar.e ? a(hVar, this.f) : hVar.b;
                    break;
                default:
                    objValueOf = null;
                    break;
            }
            if (objValueOf != null) {
                map.put(key, objValueOf);
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public synchronized boolean getBoolean(String str, boolean z2) {
        b.AbstractC0772b abstractC0772b = this.i.get(str);
        if (abstractC0772b != null && abstractC0772b.a() == 1) {
            z2 = ((b.c) abstractC0772b).b;
        }
        return z2;
    }

    @Override // android.content.SharedPreferences
    public synchronized float getFloat(String str, float f) {
        b.AbstractC0772b abstractC0772b = this.i.get(str);
        if (abstractC0772b != null && abstractC0772b.a() == 3) {
            f = ((b.e) abstractC0772b).b;
        }
        return f;
    }

    @Override // android.content.SharedPreferences
    public synchronized int getInt(String str, int i) {
        b.AbstractC0772b abstractC0772b = this.i.get(str);
        if (abstractC0772b != null && abstractC0772b.a() == 2) {
            i = ((b.f) abstractC0772b).b;
        }
        return i;
    }

    @Override // android.content.SharedPreferences
    public synchronized long getLong(String str, long j) {
        b.AbstractC0772b abstractC0772b = this.i.get(str);
        if (abstractC0772b != null && abstractC0772b.a() == 4) {
            j = ((b.g) abstractC0772b).b;
        }
        return j;
    }

    @Override // android.content.SharedPreferences
    public synchronized String getString(String str, String str2) {
        b.AbstractC0772b abstractC0772b = this.i.get(str);
        if (abstractC0772b != null && abstractC0772b.a() == 6) {
            b.i iVar = (b.i) abstractC0772b;
            if (!iVar.e) {
                return (String) iVar.b;
            }
            Object objA = this.s.a(str);
            if (objA instanceof String) {
                return (String) objA;
            }
            String strA = a(iVar, this.f);
            if (strA != null && !strA.isEmpty()) {
                this.s.a(str, strA);
                return strA;
            }
            remove(str);
            return str2;
        }
        return str2;
    }

    public void h() {
        this.g = 12;
        this.h = 0L;
        this.i.clear();
        this.s.b();
        this.r.b();
        c();
    }

    public final void i() {
        h();
        g();
    }

    public void j() throws Throwable {
        com.smartdigimkt.i8.b bVar;
        com.smartdigimkt.i8.b[] bVarArr = (com.smartdigimkt.i8.b[]) this.d.values().toArray(new com.smartdigimkt.i8.b[this.d.size()]);
        String str = "temp_" + this.c;
        g gVar = new g(this.b, str, bVarArr, this.f, 2);
        gVar.a0 = false;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b.AbstractC0772b> entry : this.i.entrySet()) {
            String key = entry.getKey();
            b.AbstractC0772b value = entry.getValue();
            if (value instanceof b.i) {
                b.i iVar = (b.i) value;
                if (iVar.e) {
                    arrayList.add((String) iVar.b);
                    String strA = a(iVar, (com.smartdigimkt.i8.a) null);
                    if (strA != null) {
                        gVar.putString(key, strA);
                    }
                } else {
                    gVar.putString(key, (String) iVar.b);
                }
            } else if (value instanceof b.c) {
                gVar.putBoolean(key, ((b.c) value).b);
            } else if (value instanceof b.f) {
                gVar.putInt(key, ((b.f) value).b);
            } else if (value instanceof b.g) {
                gVar.putLong(key, ((b.g) value).b);
            } else if (value instanceof b.e) {
                gVar.putFloat(key, ((b.e) value).b);
            } else if (value instanceof b.d) {
                gVar.b(key, ((b.d) value).b);
            } else if (value instanceof b.a) {
                b.a aVar = (b.a) value;
                if (aVar.e) {
                    arrayList.add((String) aVar.b);
                    byte[] bArrA = a(aVar, (com.smartdigimkt.i8.a) null);
                    if (bArrA != null) {
                        gVar.b(key, bArrA);
                    }
                } else {
                    gVar.b(key, (byte[]) aVar.b);
                }
            } else if (value instanceof b.h) {
                b.h hVar = (b.h) value;
                if (hVar.e) {
                    arrayList.add((String) hVar.b);
                    Object objA = a(hVar, (com.smartdigimkt.i8.a) null);
                    if (objA != null && (bVar = hVar.f) != null) {
                        gVar.a(key, objA, (com.smartdigimkt.i8.b<Object>) bVar);
                    }
                } else {
                    com.smartdigimkt.i8.b bVar2 = hVar.f;
                    if (bVar2 != null) {
                        gVar.a(key, hVar.b, (com.smartdigimkt.i8.b<Object>) bVar2);
                    }
                }
            }
        }
        gVar.contains("");
        this.k = gVar.k;
        this.h = gVar.h;
        this.g = gVar.g;
        c();
        this.i.clear();
        this.i.putAll(gVar.i);
        a(gVar);
        while (gVar.t.a()) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
        File file = new File(this.b, str);
        String str2 = this.b + this.c;
        l.a(file, str2);
        l.a(file);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l.a(new File(str2, (String) it.next()));
        }
        this.o = false;
    }

    public String k(String str) {
        return getString(str, "");
    }

    public abstract void k();

    public synchronized Set<String> l(String str) {
        return (Set) j(str);
    }

    public abstract void m(String str);

    public synchronized void p(final String str) {
        if (this.x.isEmpty()) {
            return;
        }
        for (final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.x) {
            this.y.post(new Runnable() { // from class: com.smartdigimkt.h8.I1I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14149ill.a(onSharedPreferenceChangeListener, str);
                }
            });
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putBoolean(String str, boolean z2) {
        try {
            if (this.p) {
                return this;
            }
            a(str);
            e();
            b.AbstractC0772b abstractC0772b = this.i.get(str);
            if (abstractC0772b != null && abstractC0772b.a() != 1) {
                remove(str);
                abstractC0772b = null;
            }
            b.c cVar = (b.c) abstractC0772b;
            if (cVar == null) {
                if (!a(str, (byte) 1)) {
                    return this;
                }
                f fVar = this.k;
                int i = fVar.c;
                fVar.a(z2 ? (byte) 1 : (byte) 0);
                k();
                this.i.put(str, new b.c(i, z2));
                m(str);
            } else if (cVar.b != z2) {
                cVar.b = z2;
                a(z2 ? (byte) 1 : (byte) 0, cVar.a);
                m(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putFloat(String str, float f) {
        try {
            if (this.p) {
                return this;
            }
            a(str);
            e();
            b.AbstractC0772b abstractC0772b = this.i.get(str);
            if (abstractC0772b != null && abstractC0772b.a() != 3) {
                remove(str);
                abstractC0772b = null;
            }
            b.e eVar = (b.e) abstractC0772b;
            if (eVar == null) {
                if (!a(str, (byte) 3)) {
                    return this;
                }
                f fVar = this.k;
                int i = fVar.c;
                fVar.g(a(f));
                k();
                this.i.put(str, new b.e(i, f));
                m(str);
            } else if (eVar.b != f) {
                int iA = a(f);
                long jC = ((long) (this.k.c(eVar.a) ^ iA)) & 4294967295L;
                eVar.b = f;
                a(iA, jC, eVar.a);
                m(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putInt(String str, int i) {
        try {
            if (this.p) {
                return this;
            }
            a(str);
            e();
            b.AbstractC0772b abstractC0772b = this.i.get(str);
            if (abstractC0772b != null && abstractC0772b.a() != 2) {
                remove(str);
                abstractC0772b = null;
            }
            b.f fVar = (b.f) abstractC0772b;
            if (fVar == null) {
                if (!a(str, (byte) 2)) {
                    return this;
                }
                f fVar2 = this.k;
                int i2 = fVar2.c;
                com.smartdigimkt.i8.a aVar = this.f;
                fVar2.g(aVar != null ? aVar.a(i) : i);
                k();
                this.i.put(str, new b.f(i2, i));
                m(str);
            } else if (fVar.b != i) {
                com.smartdigimkt.i8.a aVar2 = this.f;
                int iA = aVar2 != null ? aVar2.a(i) : i;
                int iC = this.f != null ? this.k.c(fVar.a) : fVar.b;
                fVar.b = i;
                a(iA, ((long) (iC ^ iA)) & 4294967295L, fVar.a);
                m(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putLong(String str, long j) throws Throwable {
        Throwable th;
        a aVar;
        try {
            try {
                if (this.p) {
                    return this;
                }
                a(str);
                e();
                b.AbstractC0772b abstractC0772b = this.i.get(str);
                if (abstractC0772b != null) {
                    try {
                        if (abstractC0772b.a() != 4) {
                            remove(str);
                            abstractC0772b = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                b.g gVar = (b.g) abstractC0772b;
                if (gVar != null) {
                    if (gVar.b != j) {
                        com.smartdigimkt.i8.a aVar2 = this.f;
                        long jA = aVar2 != null ? aVar2.a(j) : j;
                        long jD = (this.f != null ? this.k.d(gVar.a) : gVar.b) ^ jA;
                        gVar.b = j;
                        aVar = this;
                        aVar.a(jA, jD, gVar.a);
                        m(str);
                    }
                    return aVar;
                }
                if (!a(str, (byte) 4)) {
                    return this;
                }
                f fVar = this.k;
                int i = fVar.c;
                com.smartdigimkt.i8.a aVar3 = this.f;
                fVar.a(aVar3 != null ? aVar3.a(j) : j);
                k();
                this.i.put(str, new b.g(i, j));
                m(str);
                aVar = this;
                return aVar;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putString(String str, String str2) throws Throwable {
        Throwable th;
        a aVar;
        String str3;
        try {
            try {
                if (this.p) {
                    return this;
                }
                a(str);
                try {
                    if (str2 == null) {
                        remove(str);
                        aVar = this;
                    } else {
                        b.AbstractC0772b abstractC0772b = this.i.get(str);
                        if (abstractC0772b != null && abstractC0772b.a() != 6) {
                            remove(str);
                            abstractC0772b = null;
                        }
                        b.i iVar = (b.i) abstractC0772b;
                        if (iVar != null && !iVar.e && str2.equals(iVar.b)) {
                            return this;
                        }
                        e();
                        if (this.f != null || str2.length() * 3 >= this.a) {
                            byte[] bytes = str2.isEmpty() ? N : str2.getBytes(StandardCharsets.UTF_8);
                            com.smartdigimkt.i8.a aVar2 = this.f;
                            if (aVar2 != null) {
                                bytes = aVar2.a(bytes);
                            }
                            byte[] bArr = bytes;
                            if (bArr == null) {
                                a(new Exception(E));
                                return this;
                            }
                            aVar = this;
                            str3 = str;
                            aVar.a(str3, str2, bArr, iVar, (byte) 6);
                        } else {
                            a(str, str2, iVar);
                            aVar = this;
                            str3 = str;
                        }
                        m(str3);
                    }
                    return aVar;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        try {
            if (this.p) {
                return this;
            }
            if (set == null) {
                remove(str);
            } else {
                a(str, set, k.a);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract void q(String str);

    @Override // android.content.SharedPreferences
    public synchronized void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener == null) {
            return;
        }
        if (!this.x.contains(onSharedPreferenceChangeListener)) {
            this.x.add(onSharedPreferenceChangeListener);
        }
    }

    @Override // android.content.SharedPreferences
    public synchronized void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.x.remove(onSharedPreferenceChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(String str) {
        if (this.t.a(str)) {
            return;
        }
        l.a(new File(this.b + this.c, str));
    }

    public final boolean a(File file) throws IOException {
        long length = file.length();
        if (length != 0 && length < 268435456) {
            int i = (int) length;
            int iB = b(Q, i);
            f fVar = this.k;
            if (fVar == null || fVar.b.length != iB) {
                fVar = new f(new byte[iB]);
                this.k = fVar;
            } else {
                fVar.c = 0;
            }
            l.a(file, fVar.b, i);
            int iB2 = fVar.b();
            if (iB2 < 0) {
                return false;
            }
            int iF = f(iB2);
            boolean zD = d(iB2);
            long jC = fVar.c();
            this.g = iF + 12;
            if (iF >= 0 && iF <= i - 12 && jC == fVar.a(12, iF) && a(zD)) {
                this.h = jC;
                return true;
            }
        }
        return false;
    }

    public final void d() {
        try {
            l.a(new File(this.b, this.c + J));
            l.a(new File(this.b, this.c + K));
        } catch (Exception e) {
            a(e);
        }
    }

    public final int e(int i) {
        return this.f == null ? i : i | 1073741824;
    }

    public double f(String str) {
        return a(str, 0.0d);
    }

    public final void n(String str) {
        com.smartdigimkt.i8.c cVar = this.e;
        if (cVar != null) {
            cVar.a(this.c, str);
        }
    }

    public a(String str, String str2, com.smartdigimkt.i8.b[] bVarArr, com.smartdigimkt.i8.a aVar) {
        this.b = str;
        this.c = str2;
        this.f = aVar;
        HashMap map = new HashMap();
        if (bVarArr != null) {
            for (com.smartdigimkt.i8.b bVar : bVarArr) {
                String strA = bVar.a();
                if (map.containsKey(strA)) {
                    c("duplicate encoder tag:" + strA);
                } else {
                    map.put(strA, bVar);
                }
            }
        }
        k kVar = k.a;
        map.put(kVar.a(), kVar);
        this.d = map;
    }

    public final void b(final String str) {
        h.a().execute(new Runnable() { // from class: com.smartdigimkt.h8.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                this.f14151ill.o(str);
            }
        });
    }

    public synchronized boolean e(String str) {
        return getBoolean(str, false);
    }

    public void f() {
        b(this.m);
        int i = this.g;
        this.l = i;
        this.g = this.m + i;
        this.k.c = i;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> setL = l(str);
        if (setL != null) {
            return setL;
        }
        return set;
    }

    public long i(String str) {
        return getLong(str, 0L);
    }

    public final void b(Exception exc) {
        com.smartdigimkt.i8.c cVar = this.e;
        if (cVar != null) {
            cVar.a(this.c, exc);
        }
    }

    public byte[] d(String str) {
        return a(str, N);
    }

    public float g(String str) {
        return getFloat(str, 0.0f);
    }

    public synchronized SharedPreferences.Editor b(String str, double d) throws Throwable {
        Throwable th;
        a aVar;
        try {
            try {
                if (this.p) {
                    return this;
                }
                a(str);
                e();
                b.AbstractC0772b abstractC0772b = this.i.get(str);
                if (abstractC0772b != null) {
                    try {
                        if (abstractC0772b.a() != 5) {
                            remove(str);
                            abstractC0772b = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                b.d dVar = (b.d) abstractC0772b;
                if (dVar != null) {
                    if (dVar.b != d) {
                        long jA = a(d);
                        long jD = jA ^ this.k.d(dVar.a);
                        dVar.b = d;
                        aVar = this;
                        aVar.a(jA, jD, dVar.a);
                        m(str);
                    }
                    return aVar;
                }
                if (!a(str, (byte) 5)) {
                    return this;
                }
                f fVar = this.k;
                int i = fVar.c;
                fVar.a(a(d));
                k();
                this.i.put(str, new b.d(i, d));
                m(str);
                aVar = this;
                return aVar;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    public int h(String str) {
        return getInt(str, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x014c, code lost:
    
        throw new java.lang.Exception(com.smartdigimkt.h8.a.A);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(boolean r16) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.h8.a.a(boolean):boolean");
    }

    public synchronized SharedPreferences.Editor b(String str, byte[] bArr) throws Throwable {
        Throwable th;
        a aVar;
        try {
            try {
                if (this.p) {
                    return this;
                }
                a(str);
                try {
                    if (bArr == null) {
                        remove(str);
                        aVar = this;
                    } else {
                        e();
                        b.AbstractC0772b abstractC0772b = this.i.get(str);
                        if (abstractC0772b != null && abstractC0772b.a() != 7) {
                            remove(str);
                            abstractC0772b = null;
                        }
                        b.a aVar2 = (b.a) abstractC0772b;
                        com.smartdigimkt.i8.a aVar3 = this.f;
                        byte[] bArrA = aVar3 != null ? aVar3.a(bArr) : bArr;
                        if (bArrA == null) {
                            a(new Exception(E));
                            return this;
                        }
                        aVar = this;
                        aVar.a(str, bArr, bArrA, aVar2, (byte) 7);
                        m(str);
                    }
                    return aVar;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    public final void c() {
        this.v = 0;
        this.w.clear();
    }

    public final void c(String str) {
        com.smartdigimkt.i8.c cVar = this.e;
        if (cVar != null) {
            cVar.b(this.c, new Exception(str));
        }
    }

    private void b(String str, int i) {
        this.k.a((short) i);
        if (i == str.length()) {
            f fVar = this.k;
            str.getBytes(0, i, fVar.b, fVar.c);
        } else {
            this.k.c(str);
        }
    }

    private int b(String str, byte[] bArr, byte b) {
        if (!a(str, b, bArr.length + 2)) {
            return 0;
        }
        this.k.a((short) bArr.length);
        f fVar = this.k;
        int i = fVar.c;
        fVar.a(bArr);
        return i;
    }

    private void a(int i, String str, int i2, int i3, com.smartdigimkt.i8.a aVar) throws Exception {
        f fVar;
        int length;
        if (aVar == null) {
            fVar = this.k;
            length = i;
        } else {
            byte[] bArr = new byte[i];
            f fVar2 = this.k;
            System.arraycopy(fVar2.b, fVar2.c, bArr, 0, i);
            byte[] bArrB = aVar.b(bArr);
            fVar = new f(bArrB);
            length = bArrB.length;
        }
        int iA = fVar.a() & 255;
        String strE = fVar.e(iA);
        com.smartdigimkt.i8.b bVar = this.d.get(strE);
        int i4 = length - (iA + 1);
        if (i4 < 0) {
            throw new Exception(A);
        }
        if (bVar != null) {
            try {
                Object objA = bVar.a(fVar.b, fVar.c, i4);
                if (objA != null) {
                    b.h hVar = new b.h(i2, i3 + 2, objA, i, false);
                    hVar.f = bVar;
                    this.i.put(str, hVar);
                    return;
                }
                return;
            } catch (Exception e) {
                a(e);
                return;
            }
        }
        c("object with tag: " + strE + " without encoder");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public synchronized <T> T j(String str) {
        b.AbstractC0772b abstractC0772b = this.i.get(str);
        if (abstractC0772b != null && abstractC0772b.a() == 8) {
            b.h hVar = (b.h) abstractC0772b;
            if (hVar.e) {
                T t = (T) this.s.a(str);
                if (t != null) {
                    return t;
                }
                T t2 = (T) a(hVar, this.f);
                if (t2 == null) {
                    remove(str);
                    return null;
                }
                this.s.a(str, t2);
                return t2;
            }
            return (T) hVar.b;
        }
        return null;
    }

    public final void a(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    public final void a(int i) {
        if (i > 255) {
            throw new IllegalArgumentException("key's length must less than 256");
        }
    }

    public static void a(ArrayList<C0771a> arrayList) {
        Collections.sort(arrayList);
        int i = 0;
        C0771a c0771a = arrayList.get(0);
        int size = arrayList.size();
        for (int i2 = 1; i2 < size; i2++) {
            C0771a c0771a2 = arrayList.get(i2);
            if (c0771a2.a == c0771a.b) {
                c0771a.b = c0771a2.b;
            } else {
                i++;
                if (i != i2) {
                    arrayList.set(i, c0771a2);
                }
                c0771a = c0771a2;
            }
        }
        int i3 = i + 1;
        if (size > i3) {
            arrayList.subList(i3, size).clear();
        }
    }

    public final void a(int i, int[] iArr, int[] iArr2) {
        for (b.AbstractC0772b abstractC0772b : this.i.values()) {
            int i2 = abstractC0772b.a;
            if (i2 > i) {
                int i3 = iArr2[l.a(iArr, i2)];
                abstractC0772b.a -= i3;
                if (abstractC0772b.a() >= 6) {
                    ((b.j) abstractC0772b).c -= i3;
                }
            }
        }
    }

    public final void a(File file, File file2) {
        try {
            if (a(file)) {
                return;
            }
        } catch (IOException e) {
            b(e);
        }
        i();
        try {
            if (a(file2)) {
                return;
            }
        } catch (IOException e2) {
            b(e2);
        }
        i();
    }

    private void a(int i, int i2) {
        this.v += i2 - i;
        this.w.add(new C0771a(i, i2));
    }

    public final void a(Exception exc) {
        com.smartdigimkt.i8.c cVar = this.e;
        if (cVar != null) {
            cVar.b(this.c, exc);
        }
    }

    public final int a() {
        return this.g <= 16384 ? 8192 : 16384;
    }

    public synchronized double a(String str, double d) {
        b.AbstractC0772b abstractC0772b = this.i.get(str);
        if (abstractC0772b != null && abstractC0772b.a() == 5) {
            d = ((b.d) abstractC0772b).b;
        }
        return d;
    }

    public String a(b.i iVar, com.smartdigimkt.i8.a aVar) {
        String str = (String) iVar.b;
        byte[] bArrC = (byte[]) this.r.a(str);
        if (bArrC == null) {
            try {
                bArrC = l.c(new File(this.b + this.c, str));
            } catch (Exception e) {
                a(e);
            }
        }
        if (bArrC != null) {
            if (aVar != null) {
                bArrC = aVar.b(bArrC);
            }
            if (bArrC != null) {
                return new String(bArrC, StandardCharsets.UTF_8);
            }
            return null;
        }
        return null;
    }

    public synchronized byte[] a(String str, byte[] bArr) {
        b.AbstractC0772b abstractC0772b = this.i.get(str);
        if (abstractC0772b != null && abstractC0772b.a() == 7) {
            b.a aVar = (b.a) abstractC0772b;
            if (aVar.e) {
                Object objA = this.s.a(str);
                if (objA instanceof byte[]) {
                    return (byte[]) objA;
                }
                byte[] bArrA = a(aVar, this.f);
                if (bArrA != null && bArrA.length != 0) {
                    this.s.a(str, bArrA);
                    return bArrA;
                }
                remove(str);
                return bArr;
            }
            return (byte[]) aVar.b;
        }
        return bArr;
    }

    public byte[] a(b.a aVar, com.smartdigimkt.i8.a aVar2) {
        String str = (String) aVar.b;
        byte[] bArrC = (byte[]) this.r.a(str);
        if (bArrC == null) {
            try {
                bArrC = l.c(new File(this.b + this.c, str));
            } catch (Exception e) {
                a(e);
                return null;
            }
        }
        if (bArrC != null) {
            return aVar2 != null ? aVar2.b(bArrC) : bArrC;
        }
        return null;
    }

    private Object a(b.h hVar, com.smartdigimkt.i8.a aVar) {
        String str = (String) hVar.b;
        byte[] bArrC = (byte[]) this.r.a(str);
        if (bArrC == null) {
            try {
                bArrC = l.c(new File(this.b + this.c, str));
            } catch (Exception e) {
                a(e);
                return null;
            }
        }
        if (bArrC != null) {
            if (aVar != null) {
                bArrC = aVar.b(bArrC);
            }
            int i = bArrC[0] & 255;
            String strA = this.k.a(bArrC, 1, i);
            com.smartdigimkt.i8.b bVar = this.d.get(strA);
            if (bVar != null) {
                hVar.f = bVar;
                int i2 = i + 1;
                return bVar.a(bArrC, i2, bArrC.length - i2);
            }
            b(new Exception("No encoder for tag:" + strA));
            return null;
        }
        b(new Exception("Read object data failed"));
        return null;
    }

    public void a(String str, String str2, b.i iVar) {
        int iB = f.b(str2);
        if (iVar == null) {
            int iB2 = f.b(str);
            a(iB2);
            int i = iB2 + 4;
            this.m = i + iB;
            f();
            this.k.a((byte) 6);
            a(str, iB2);
            b(str2, iB);
            HashMap<String, b.AbstractC0772b> map = this.i;
            int i2 = this.l;
            map.put(str, new b.i(i2, i + i2, str2, iB, false));
            k();
            return;
        }
        int i3 = iVar.a;
        int i4 = i3 - iVar.c;
        int i5 = iVar.d;
        boolean z2 = false;
        if (i5 == iB) {
            this.h = this.k.a(i3, i5) ^ this.h;
            if (iB == str2.length()) {
                str2.getBytes(0, iB, this.k.b, iVar.a);
            } else {
                f fVar = this.k;
                fVar.c = iVar.a;
                fVar.c(str2);
            }
            this.l = iVar.a;
            this.m = iB;
        } else {
            this.m = i4 + iB;
            f();
            this.k.a((byte) 6);
            int i6 = i4 - 3;
            f fVar2 = this.k;
            byte[] bArr = fVar2.b;
            System.arraycopy(bArr, iVar.c + 1, bArr, fVar2.c, i6);
            this.k.c += i6;
            b(str2, iB);
            a((byte) 6, iVar.c, iVar.a + iVar.d);
            str = iVar.e ? (String) iVar.b : null;
            iVar.e = false;
            int i7 = this.l;
            iVar.c = i7;
            iVar.a = i7 + i4;
            iVar.d = iB;
            z2 = true;
        }
        iVar.b = str2;
        k();
        if (z2) {
            b();
        }
        if (str != null) {
            q(str);
        }
    }

    public synchronized <T> SharedPreferences.Editor a(String str, T t, com.smartdigimkt.i8.b<T> bVar) throws Throwable {
        Throwable th;
        byte[] bArrA;
        try {
            try {
                if (this.p) {
                    return this;
                }
                a(str);
                if (bVar != null) {
                    String strA = bVar.a();
                    if (strA != null && !strA.isEmpty() && strA.length() <= 50) {
                        if (!this.d.containsKey(strA)) {
                            throw new IllegalArgumentException("Encoder hasn't been registered");
                        }
                        try {
                            if (t == null) {
                                remove(str);
                                return this;
                            }
                            b.AbstractC0772b abstractC0772b = null;
                            try {
                                bArrA = bVar.a(t);
                            } catch (Exception e) {
                                a(e);
                                bArrA = null;
                            }
                            if (bArrA == null) {
                                remove(str);
                                return this;
                            }
                            e();
                            b.AbstractC0772b abstractC0772b2 = this.i.get(str);
                            if (abstractC0772b2 == null || abstractC0772b2.a() == 8) {
                                abstractC0772b = abstractC0772b2;
                            } else {
                                remove(str);
                            }
                            b.h hVar = (b.h) abstractC0772b;
                            int iB = f.b(strA);
                            f fVar = new f(iB + 1 + bArrA.length);
                            fVar.a((byte) iB);
                            fVar.c(strA);
                            fVar.a(bArrA);
                            byte[] bArrA2 = fVar.b;
                            com.smartdigimkt.i8.a aVar = this.f;
                            if (aVar != null) {
                                bArrA2 = aVar.a(bArrA2);
                            }
                            byte[] bArr = bArrA2;
                            if (bArr == null) {
                                return this;
                            }
                            a(str, t, bArr, hVar, (byte) 8);
                            m(str);
                            return this;
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    throw new IllegalArgumentException("Invalid encoder tag:" + strA);
                }
                throw new IllegalArgumentException("Encoder is null");
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener, String str) {
        onSharedPreferenceChangeListener.onSharedPreferenceChanged(this, str);
    }

    public synchronized void a(Map<String, Object> map, Map<Class, com.smartdigimkt.i8.b> map2) {
        try {
            if (this.p) {
                return;
            }
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && !key.isEmpty()) {
                    if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        b(key, ((Double) value).doubleValue());
                    } else if (value instanceof byte[]) {
                        b(key, (byte[]) value);
                    } else {
                        a(key, value, map2);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(Map<String, Object> map) {
        a(map, (Map<Class, com.smartdigimkt.i8.b>) null);
    }

    private void a(String str, Object obj, Map<Class, com.smartdigimkt.i8.b> map) throws Throwable {
        if (obj instanceof Set) {
            Set<String> set = (Set) obj;
            if (set.isEmpty() || (set.iterator().next() instanceof String)) {
                putStringSet(str, set);
                return;
            }
        }
        if (map != null) {
            com.smartdigimkt.i8.b bVar = map.get(obj.getClass());
            if (bVar != null) {
                a(str, obj, (com.smartdigimkt.i8.b<Object>) bVar);
                return;
            }
            b(new Exception("missing encoder for type:" + obj.getClass()));
            return;
        }
        b(new Exception("missing encoders"));
    }

    private boolean a(String str, byte b) {
        return a(str, b, O[b]);
    }

    private boolean a(String str, byte b, int i) {
        com.smartdigimkt.i8.a aVar = this.f;
        if (aVar != null) {
            byte[] bArrA = aVar.a(str.getBytes(StandardCharsets.UTF_8));
            if (bArrA == null) {
                a(new Exception(E));
                return false;
            }
            int length = bArrA.length;
            a(length, i, b);
            this.k.a((byte) length);
            f fVar = this.k;
            System.arraycopy(bArrA, 0, fVar.b, fVar.c, length);
            this.k.c += length;
            return true;
        }
        int iB = f.b(str);
        a(iB, i, b);
        a(str, iB);
        return true;
    }

    private void a(int i, int i2, byte b) {
        a(i);
        this.m = i + 2 + i2;
        f();
        this.k.a(b);
    }

    private void a(String str, int i) {
        this.k.a((byte) i);
        if (i == str.length()) {
            f fVar = this.k;
            str.getBytes(0, i, fVar.b, fVar.c);
            this.k.c += i;
            return;
        }
        this.k.c(str);
    }

    public void a(byte b, int i, int i2) {
        a(i, i2);
        byte b2 = (byte) (b | (-128));
        byte[] bArr = this.k.b;
        this.h = ((((long) (bArr[i] ^ b2)) & 255) << ((i & 7) << 3)) ^ this.h;
        bArr[i] = b2;
    }

    public void a(int i, byte[] bArr) {
        int length = bArr.length;
        this.h ^= this.k.a(i, length);
        f fVar = this.k;
        fVar.c = i;
        fVar.a(bArr);
        this.h = this.k.a(i, length) ^ this.h;
    }

    private int a(float f) {
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        com.smartdigimkt.i8.a aVar = this.f;
        return aVar != null ? aVar.a(iFloatToRawIntBits) : iFloatToRawIntBits;
    }

    private long a(double d) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        com.smartdigimkt.i8.a aVar = this.f;
        return aVar != null ? aVar.a(jDoubleToRawLongBits) : jDoubleToRawLongBits;
    }

    public void a(String str, Object obj, byte[] bArr, b.j jVar, byte b) {
        if (jVar == null) {
            a(str, obj, bArr, b);
        } else if (!jVar.e && jVar.d == bArr.length) {
            a(jVar.a, bArr);
            jVar.b = obj;
        } else {
            a(str, obj, bArr, jVar);
        }
    }

    private void a(String str, Object obj, byte[] bArr, byte b) {
        int length;
        b.AbstractC0772b hVar;
        int iA = a(str, bArr, b);
        if (iA > 0) {
            boolean z2 = this.q != null;
            if (z2) {
                this.s.a(str, obj);
                obj = this.q;
                this.q = null;
                length = 32;
            } else {
                length = bArr.length;
            }
            Object obj2 = obj;
            int i = length;
            if (b == 6) {
                hVar = new b.i(this.l, iA, (String) obj2, i, z2);
            } else if (b == 7) {
                hVar = new b.a(this.l, iA, obj2, i, z2);
            } else {
                hVar = new b.h(this.l, iA, obj2, i, z2);
            }
            this.i.put(str, hVar);
            k();
        }
    }

    private void a(String str, Object obj, byte[] bArr, b.j jVar) {
        int iA = a(str, bArr, jVar.a());
        if (iA > 0) {
            String str2 = jVar.e ? (String) jVar.b : null;
            a(jVar.a(), jVar.c, jVar.a + jVar.d);
            boolean z2 = this.q != null;
            jVar.c = this.l;
            jVar.a = iA;
            jVar.e = z2;
            if (z2) {
                this.s.a(str, obj);
                jVar.b = this.q;
                jVar.d = 32;
                this.q = null;
            } else {
                jVar.b = obj;
                jVar.d = bArr.length;
            }
            k();
            b();
            if (str2 != null) {
                q(str2);
            }
        }
    }

    private int a(final String str, final byte[] bArr, byte b) {
        this.q = null;
        if (bArr.length < this.a) {
            return b(str, bArr, b);
        }
        n("Large value, key: " + str + ", size: " + bArr.length);
        final String strB = l.b();
        byte[] bArr2 = new byte[32];
        strB.getBytes(0, 32, bArr2, 0);
        int iB = b(str, bArr2, (byte) (b | 64));
        if (iB > 0) {
            this.r.a(strB, bArr);
            this.t.a(strB, new e.b() { // from class: com.smartdigimkt.h8.ILil
                @Override // com.smartdigimkt.h8.e.b
                public final void a(AtomicBoolean atomicBoolean) {
                    this.f29297IL1Iii.a(strB, bArr, str, atomicBoolean);
                }
            });
            this.q = strB;
        }
        return iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, byte[] bArr, String str2, AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get()) {
            return;
        }
        if (l.a(new File(this.b + this.c, str), bArr, atomicBoolean)) {
            return;
        }
        n("Write large value with key:" + str2 + " failed");
    }
}
