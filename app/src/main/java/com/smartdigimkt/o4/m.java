package com.smartdigimkt.o4;

import android.os.ConditionVariable;
import androidx.annotation.NonNull;
import com.smartdigimkt.o4.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class m implements com.smartdigimkt.o4.a {
    private static final String g = "SimpleCache";
    private static final HashSet<File> h = new HashSet<>();
    private static boolean i;
    private final File a;
    private final d b;
    private final h c;
    private final HashMap<String, ArrayList<a.b>> d;
    private long e;
    private boolean f;

    public class a extends Thread {
        final /* synthetic */ ConditionVariable X;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.X = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (m.this) {
                this.X.open();
                m.this.d();
                m.this.b.a();
            }
        }
    }

    public m(File file, d dVar) {
        this(file, dVar, null, false);
    }

    private n d(String str, long j) throws Throwable {
        n nVarA;
        g gVarC = this.c.c(str);
        if (gVarC == null) {
            return n.b(str, j);
        }
        while (true) {
            nVarA = gVarC.a(j);
            if (!nVarA.d || nVarA.e.exists()) {
                break;
            }
            e();
        }
        return nVarA;
    }

    @Override // com.smartdigimkt.o4.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized n b(String str, long j) throws InterruptedException, a.C0827a {
        n nVarC;
        while (true) {
            nVarC = c(str, j);
            if (nVarC == null) {
                wait();
            }
        }
        return nVarC;
    }

    @Override // com.smartdigimkt.o4.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized n c(String str, long j) throws a.C0827a {
        com.smartdigimkt.p4.a.b(!this.f);
        n nVarD = d(str, j);
        if (nVarD.d) {
            n nVarB = this.c.c(str).b(nVarD);
            a(nVarD, nVarB);
            return nVarB;
        }
        g gVarE = this.c.e(str);
        if (gVarE.d()) {
            return null;
        }
        gVarE.a(true);
        return nVarD;
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized void release() throws a.C0827a {
        if (this.f) {
            return;
        }
        this.d.clear();
        try {
            e();
        } finally {
            d(this.a);
            this.f = true;
        }
    }

    public m(File file, d dVar, byte[] bArr) {
        this(file, dVar, bArr, bArr != null);
    }

    @Deprecated
    public static synchronized void c() {
        i = true;
        h.clear();
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized void a(String str, a.b bVar) {
        if (this.f) {
            return;
        }
        ArrayList<a.b> arrayList = this.d.get(str);
        if (arrayList != null) {
            arrayList.remove(bVar);
            if (arrayList.isEmpty()) {
                this.d.remove(str);
            }
        }
    }

    public m(File file, d dVar, byte[] bArr, boolean z) {
        this(file, dVar, new h(file, bArr, z));
    }

    public static synchronized boolean b(File file) {
        return h.contains(file.getAbsoluteFile());
    }

    private void e() throws Throwable {
        ArrayList arrayList = new ArrayList();
        Iterator<g> it = this.c.a().iterator();
        while (it.hasNext()) {
            for (n nVar : it.next().b()) {
                if (!nVar.e.exists()) {
                    arrayList.add(nVar);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            a((e) arrayList.get(i2), false);
        }
        this.c.f();
        this.c.g();
    }

    public m(File file, d dVar, h hVar) {
        if (c(file)) {
            this.a = file;
            this.b = dVar;
            this.c = hVar;
            this.d = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("SimpleCache.initialize()", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized NavigableSet<e> b(String str, a.b bVar) {
        try {
            com.smartdigimkt.p4.a.b(!this.f);
            ArrayList<a.b> arrayList = this.d.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.d.put(str, arrayList);
            }
            arrayList.add(bVar);
        } catch (Throwable th) {
            throw th;
        }
        return c(str);
    }

    @Override // com.smartdigimkt.o4.a
    @NonNull
    public synchronized NavigableSet<e> c(String str) {
        TreeSet treeSet;
        try {
            com.smartdigimkt.p4.a.b(!this.f);
            g gVarC = this.c.c(str);
            if (gVarC != null && !gVarC.c()) {
                treeSet = new TreeSet((Collection) gVarC.b());
            } else {
                treeSet = new TreeSet();
            }
        } catch (Throwable th) {
            throw th;
        }
        return treeSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() throws Throwable {
        if (!this.a.exists()) {
            this.a.mkdirs();
            return;
        }
        this.c.d();
        File[] fileArrListFiles = this.a.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.getName().equals("cached_content_index.exi")) {
                n nVarA = file.length() > 0 ? n.a(file, this.c) : null;
                if (nVarA != null) {
                    a(nVarA);
                } else {
                    file.delete();
                }
            }
        }
        this.c.f();
        try {
            this.c.g();
        } catch (a.C0827a unused) {
        }
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized long a() {
        com.smartdigimkt.p4.a.b(!this.f);
        return this.e;
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized File a(String str, long j, long j2) throws Throwable {
        Throwable th;
        try {
            try {
                com.smartdigimkt.p4.a.b(!this.f);
                g gVarC = this.c.c(str);
                com.smartdigimkt.p4.a.a(gVarC);
                com.smartdigimkt.p4.a.b(gVarC.d());
                if (!this.a.exists()) {
                    try {
                        this.a.mkdirs();
                        e();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.b.a(this, str, j, j2);
                return n.a(this.a, gVarC.a, j, System.currentTimeMillis());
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

    @Override // com.smartdigimkt.o4.a
    public synchronized long c(String str, long j, long j2) {
        g gVarC;
        com.smartdigimkt.p4.a.b(!this.f);
        gVarC = this.c.c(str);
        return gVarC != null ? gVarC.a(j, j2) : -j2;
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized Set<String> b() {
        com.smartdigimkt.p4.a.b(!this.f);
        return new HashSet(this.c.c());
    }

    private void c(e eVar) {
        ArrayList<a.b> arrayList = this.d.get(eVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).b(this, eVar);
            }
        }
        this.b.b(this, eVar);
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized void b(e eVar) {
        com.smartdigimkt.p4.a.b(!this.f);
        g gVarC = this.c.c(eVar.a);
        com.smartdigimkt.p4.a.a(gVarC);
        com.smartdigimkt.p4.a.b(gVarC.d());
        gVarC.a(false);
        this.c.f(gVarC.b);
        notifyAll();
    }

    private static synchronized boolean c(File file) {
        if (i) {
            return true;
        }
        return h.add(file.getAbsoluteFile());
    }

    private static synchronized void d(File file) {
        if (!i) {
            h.remove(file.getAbsoluteFile());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    @Override // com.smartdigimkt.o4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean b(java.lang.String r3, long r4, long r6) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f     // Catch: java.lang.Throwable -> L19
            r1 = 1
            r0 = r0 ^ r1
            com.smartdigimkt.p4.a.b(r0)     // Catch: java.lang.Throwable -> L19
            com.smartdigimkt.o4.h r0 = r2.c     // Catch: java.lang.Throwable -> L19
            com.smartdigimkt.o4.g r3 = r0.c(r3)     // Catch: java.lang.Throwable -> L19
            if (r3 == 0) goto L1b
            long r3 = r3.a(r4, r6)     // Catch: java.lang.Throwable -> L19
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 < 0) goto L1b
            goto L1c
        L19:
            r3 = move-exception
            goto L1e
        L1b:
            r1 = 0
        L1c:
            monitor-exit(r2)
            return r1
        L1e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.o4.m.b(java.lang.String, long, long):boolean");
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized void a(File file) throws a.C0827a {
        boolean z = true;
        com.smartdigimkt.p4.a.b(!this.f);
        n nVarA = n.a(file, this.c);
        com.smartdigimkt.p4.a.b(nVarA != null);
        g gVarC = this.c.c(nVarA.a);
        com.smartdigimkt.p4.a.a(gVarC);
        com.smartdigimkt.p4.a.b(gVarC.d());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long jA = j.a(gVarC.a());
            if (jA != -1) {
                if (nVarA.b + nVarA.c > jA) {
                    z = false;
                }
                com.smartdigimkt.p4.a.b(z);
            }
            a(nVarA);
            this.c.g();
            notifyAll();
        }
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized long b(String str) {
        return j.a(a(str));
    }

    private void b(n nVar) {
        ArrayList<a.b> arrayList = this.d.get(nVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, nVar);
            }
        }
        this.b.a(this, nVar);
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized void a(e eVar) throws a.C0827a {
        com.smartdigimkt.p4.a.b(!this.f);
        a(eVar, true);
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized void a(String str, long j) throws a.C0827a {
        k kVar = new k();
        j.a(kVar, j);
        a(str, kVar);
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized void a(String str, k kVar) throws a.C0827a {
        com.smartdigimkt.p4.a.b(!this.f);
        this.c.a(str, kVar);
        this.c.g();
    }

    @Override // com.smartdigimkt.o4.a
    public synchronized i a(String str) {
        com.smartdigimkt.p4.a.b(!this.f);
        return this.c.d(str);
    }

    private void a(n nVar) {
        this.c.e(nVar.a).a(nVar);
        this.e += nVar.c;
        b(nVar);
    }

    private void a(e eVar, boolean z) throws a.C0827a {
        g gVarC = this.c.c(eVar.a);
        if (gVarC == null || !gVarC.a(eVar)) {
            return;
        }
        this.e -= eVar.c;
        if (z) {
            try {
                this.c.f(gVarC.b);
                this.c.g();
            } finally {
                c(eVar);
            }
        }
    }

    private void a(n nVar, e eVar) {
        ArrayList<a.b> arrayList = this.d.get(nVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, nVar, eVar);
            }
        }
        this.b.a(this, nVar, eVar);
    }
}
