package com.bytedance.sdk.openadsdk.mediation.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class cHk {
    private float ax;
    private final boolean gb;
    private final boolean pFY;

    public static final class gb {
        private boolean ax;
        private boolean gb = true;
        private float pFY;

        /* JADX WARN: Removed duplicated region for block: B:4:0x0006 A[PHI: r0
  0x0006: PHI (r0v2 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.bytedance.sdk.openadsdk.mediation.pFY.cHk.gb gb(float r3) {
            /*
                r2 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r1 <= 0) goto L8
            L6:
                r3 = r0
                goto Le
            L8:
                r0 = 0
                int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r1 >= 0) goto Le
                goto L6
            Le:
                r2.pFY = r3
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.pFY.cHk.gb.gb(float):com.bytedance.sdk.openadsdk.mediation.pFY.cHk$gb");
        }

        public final gb pFY(boolean z) {
            this.ax = z;
            return this;
        }

        public final gb gb(boolean z) {
            this.gb = z;
            return this;
        }

        public final cHk gb() {
            return new cHk(this);
        }
    }

    private cHk(gb gbVar) {
        this.gb = gbVar.gb;
        this.ax = gbVar.pFY;
        this.pFY = gbVar.ax;
    }

    public float ax() {
        return this.ax;
    }

    public boolean gb() {
        return this.pFY;
    }

    public boolean pFY() {
        return this.gb;
    }
}
