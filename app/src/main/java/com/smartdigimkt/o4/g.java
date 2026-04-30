package com.smartdigimkt.o4;

import androidx.annotation.Nullable;
import com.smartdigimkt.o4.a;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.TreeSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class g {
    private static final int f = 2;
    private static final int g = Integer.MAX_VALUE;
    public final int a;
    public final String b;
    private boolean e;
    private l d = l.d;
    private final TreeSet<n> c = new TreeSet<>();

    public static g a(int i, DataInputStream dataInputStream) throws IOException {
        g gVar = new g(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i >= 2) {
            gVar.d = l.a(dataInputStream);
            return gVar;
        }
        long j = dataInputStream.readLong();
        k kVar = new k();
        j.a(kVar, j);
        gVar.a(kVar);
        return gVar;
    }

    public TreeSet<n> b() {
        return this.c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.a == gVar.a && this.b.equals(gVar.b) && this.c.equals(gVar.c) && this.d.equals(gVar.d)) {
                return true;
            }
        }
        return false;
    }

    public n b(n nVar) throws a.C0827a {
        com.smartdigimkt.p4.a.b(this.c.remove(nVar));
        n nVarA = nVar.a(this.a);
        if (nVar.e.renameTo(nVarA.e)) {
            this.c.add(nVarA);
            return nVarA;
        }
        throw new a.C0827a("Renaming of " + nVar.e + " to " + nVarA.e + " failed.");
    }

    public boolean c() {
        return this.c.isEmpty();
    }

    public boolean d() {
        return this.e;
    }

    public g(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public int hashCode() {
        return (a(Integer.MAX_VALUE) * 31) + this.c.hashCode();
    }

    public void a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.a);
        dataOutputStream.writeUTF(this.b);
        this.d.a(dataOutputStream);
    }

    public i a() {
        return this.d;
    }

    public boolean a(k kVar) {
        this.d = this.d.a(kVar);
        return !r2.equals(r0);
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void a(n nVar) {
        this.c.add(nVar);
    }

    public n a(long j) {
        n nVarA = n.a(this.b, j);
        n nVarFloor = this.c.floor(nVarA);
        if (nVarFloor != null && nVarFloor.b + nVarFloor.c > j) {
            return nVarFloor;
        }
        n nVarCeiling = this.c.ceiling(nVarA);
        if (nVarCeiling == null) {
            return n.b(this.b, j);
        }
        return n.a(this.b, j, nVarCeiling.b - j);
    }

    public long a(long j, long j2) {
        n nVarA = a(j);
        if (nVarA.a()) {
            return -Math.min(nVarA.b() ? Long.MAX_VALUE : nVarA.c, j2);
        }
        long j3 = j + j2;
        long jMax = nVarA.b + nVarA.c;
        if (jMax < j3) {
            for (n nVar : this.c.tailSet(nVarA, false)) {
                long j4 = nVar.b;
                if (j4 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j4 + nVar.c);
                if (jMax >= j3) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public boolean a(e eVar) {
        if (!this.c.remove(eVar)) {
            return false;
        }
        eVar.e.delete();
        return true;
    }

    public int a(int i) {
        int i2;
        int iHashCode;
        int iHashCode2 = (this.a * 31) + this.b.hashCode();
        if (i < 2) {
            long jA = j.a(this.d);
            i2 = iHashCode2 * 31;
            iHashCode = (int) (jA ^ (jA >>> 32));
        } else {
            i2 = iHashCode2 * 31;
            iHashCode = this.d.hashCode();
        }
        return i2 + iHashCode;
    }
}
