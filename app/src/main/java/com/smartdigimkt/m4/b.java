package com.smartdigimkt.m4;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.e0;
import com.smartdigimkt.w3.m;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class b implements f {
    protected final e0 a;
    protected final int b;
    protected final int[] c;
    private final m[] d;
    private final long[] e;
    private int f;

    /* JADX INFO: renamed from: com.smartdigimkt.m4.b$b, reason: collision with other inner class name */
    public static final class C0808b implements Comparator<m> {
        private C0808b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(m mVar, m mVar2) {
            return mVar2.b - mVar.b;
        }
    }

    @Override // com.smartdigimkt.m4.f
    public void a(float f) {
    }

    @Override // com.smartdigimkt.m4.f
    public final int b(int i) {
        return this.c[i];
    }

    @Override // com.smartdigimkt.m4.f
    public void c() {
    }

    @Override // com.smartdigimkt.m4.f
    public void d() {
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (this.a == bVar.a && Arrays.equals(this.c, bVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.smartdigimkt.m4.f
    public final m a(int i) {
        return this.d[i];
    }

    public final boolean b(int i, long j) {
        return this.e[i] > j;
    }

    @Override // com.smartdigimkt.m4.f
    public final int c(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.smartdigimkt.m4.f
    public final int e() {
        return this.c[i()];
    }

    @Override // com.smartdigimkt.m4.f
    public final e0 f() {
        return this.a;
    }

    @Override // com.smartdigimkt.m4.f
    public final m g() {
        return this.d[i()];
    }

    public int hashCode() {
        if (this.f == 0) {
            this.f = (System.identityHashCode(this.a) * 31) + Arrays.hashCode(this.c);
        }
        return this.f;
    }

    @Override // com.smartdigimkt.m4.f
    public final int j() {
        return this.c.length;
    }

    public b(e0 e0Var, int... iArr) {
        boolean z;
        int i = 0;
        if (iArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        com.smartdigimkt.p4.a.b(z);
        this.a = (e0) com.smartdigimkt.p4.a.a(e0Var);
        int length = iArr.length;
        this.b = length;
        this.d = new m[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.d[i2] = e0Var.a(iArr[i2]);
        }
        Arrays.sort(this.d, new C0808b());
        this.c = new int[this.b];
        while (true) {
            int i3 = this.b;
            if (i < i3) {
                this.c[i] = e0Var.a(this.d[i]);
                i++;
            } else {
                this.e = new long[i3];
                return;
            }
        }
    }

    @Override // com.smartdigimkt.m4.f
    public final int a(m mVar) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == mVar) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.smartdigimkt.m4.f
    public int a(long j, List<? extends com.smartdigimkt.l4.i> list) {
        return list.size();
    }

    @Override // com.smartdigimkt.m4.f
    public final boolean a(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zB = b(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !zB) {
            zB = (i2 == i || b(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zB) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], jElapsedRealtime + j);
        return true;
    }
}
