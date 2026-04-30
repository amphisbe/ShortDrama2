package com.smartdigimkt.m4;

import androidx.annotation.Nullable;
import com.smartdigimkt.j4.e0;
import com.smartdigimkt.m4.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class d extends b {
    private final int g;

    @Nullable
    private final Object h;

    public d(e0 e0Var, int i) {
        this(e0Var, i, 0, null);
    }

    @Override // com.smartdigimkt.m4.f
    public void a(long j, long j2, long j3) {
    }

    @Override // com.smartdigimkt.m4.f
    public int i() {
        return 0;
    }

    public d(e0 e0Var, int i, int i2, @Nullable Object obj) {
        super(e0Var, i);
        this.g = i2;
        this.h = obj;
    }

    @Override // com.smartdigimkt.m4.f
    public int h() {
        return this.g;
    }

    @Override // com.smartdigimkt.m4.f
    @Nullable
    public Object k() {
        return this.h;
    }

    public static final class a implements f.a {
        private final int a;

        @Nullable
        private final Object b;

        public a() {
            this.a = 0;
            this.b = null;
        }

        @Override // com.smartdigimkt.m4.f.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(e0 e0Var, int... iArr) {
            com.smartdigimkt.p4.a.a(iArr.length == 1);
            return new d(e0Var, iArr[0], this.a, this.b);
        }

        public a(int i, @Nullable Object obj) {
            this.a = i;
            this.b = obj;
        }
    }
}
