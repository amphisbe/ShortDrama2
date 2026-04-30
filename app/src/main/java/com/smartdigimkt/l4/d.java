package com.smartdigimkt.l4;

import android.util.SparseArray;
import com.smartdigimkt.b4.k;
import com.smartdigimkt.b4.m;
import com.smartdigimkt.p4.s;
import com.smartdigimkt.w3.m;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class d implements com.smartdigimkt.b4.g {
    public final com.smartdigimkt.b4.e X;
    private final int Y;
    private final m Z;
    private final SparseArray<a> e0 = new SparseArray<>();
    private boolean f0;
    private b g0;
    private k h0;
    private m[] i0;

    public interface b {
        com.smartdigimkt.b4.m a(int i, int i2);
    }

    public void a(b bVar, long j) {
        this.g0 = bVar;
        if (!this.f0) {
            this.X.a(this);
            if (j != -9223372036854775807L) {
                this.X.a(0L, j);
            }
            this.f0 = true;
            return;
        }
        com.smartdigimkt.b4.e eVar = this.X;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        eVar.a(0L, j);
        for (int i = 0; i < this.e0.size(); i++) {
            this.e0.valueAt(i).a(bVar);
        }
    }

    public static final class a implements com.smartdigimkt.b4.m {
        private final int a;
        private final int b;
        private final m c;
        public m d;
        private com.smartdigimkt.b4.m e;

        public void a(b bVar) {
            if (bVar == null) {
                this.e = new com.smartdigimkt.b4.d();
                return;
            }
            com.smartdigimkt.b4.m mVarA = bVar.a(this.a, this.b);
            this.e = mVarA;
            m mVar = this.d;
            if (mVar != null) {
                mVarA.a(mVar);
            }
        }

        public a(int i, int i2, m mVar) {
            this.a = i;
            this.b = i2;
            this.c = mVar;
        }

        @Override // com.smartdigimkt.b4.m
        public void a(m mVar) {
            m mVar2 = this.c;
            if (mVar2 != null) {
                mVar = mVar.a(mVar2);
            }
            this.d = mVar;
            this.e.a(mVar);
        }

        @Override // com.smartdigimkt.b4.m
        public int a(com.smartdigimkt.b4.f fVar, int i, boolean z) throws InterruptedException, IOException {
            return this.e.a(fVar, i, z);
        }

        @Override // com.smartdigimkt.b4.m
        public void a(s sVar, int i) {
            this.e.a(sVar, i);
        }

        @Override // com.smartdigimkt.b4.m
        public void a(long j, int i, int i2, int i3, m.a aVar) {
            this.e.a(j, i, i2, i3, aVar);
        }
    }

    public com.smartdigimkt.w3.m[] b() {
        return this.i0;
    }

    public k c() {
        return this.h0;
    }

    public d(com.smartdigimkt.b4.e eVar, int i, com.smartdigimkt.w3.m mVar) {
        this.X = eVar;
        this.Y = i;
        this.Z = mVar;
    }

    @Override // com.smartdigimkt.b4.g
    public com.smartdigimkt.b4.m a(int i, int i2) {
        a aVar = this.e0.get(i);
        if (aVar == null) {
            com.smartdigimkt.p4.a.b(this.i0 == null);
            aVar = new a(i, i2, i2 == this.Y ? this.Z : null);
            aVar.a(this.g0);
            this.e0.put(i, aVar);
        }
        return aVar;
    }

    @Override // com.smartdigimkt.b4.g
    public void a() {
        com.smartdigimkt.w3.m[] mVarArr = new com.smartdigimkt.w3.m[this.e0.size()];
        for (int i = 0; i < this.e0.size(); i++) {
            mVarArr[i] = this.e0.valueAt(i).d;
        }
        this.i0 = mVarArr;
    }

    @Override // com.smartdigimkt.b4.g
    public void a(k kVar) {
        this.h0 = kVar;
    }
}
