package com.mbridge.msdk.tracker;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class x {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final p g;
    public final d h;
    public final w i;
    public final f j;

    public static final class b {
        private p d;
        private d h;
        private w i;
        private f j;
        private int a = 50;
        private int b = 15000;
        private int c = 1;
        private int e = 2;
        private int f = 50;
        private int g = 604800000;

        public b a(int i, p pVar) {
            this.c = i;
            this.d = pVar;
            return this;
        }

        public b b(int i) {
            if (i <= 0) {
                this.a = 50;
                return this;
            }
            this.a = i;
            return this;
        }

        public b c(int i) {
            if (i < 0) {
                this.b = 15000;
                return this;
            }
            this.b = i;
            return this;
        }

        public b d(int i) {
            if (i < 0) {
                this.f = 50;
                return this;
            }
            this.f = i;
            return this;
        }

        public b e(int i) {
            if (i <= 0) {
                this.e = 2;
                return this;
            }
            this.e = i;
            return this;
        }

        public b a(int i) {
            if (i < 0) {
                this.g = 604800000;
                return this;
            }
            this.g = i;
            return this;
        }

        public b a(d dVar) {
            this.h = dVar;
            return this;
        }

        public b a(w wVar) {
            this.i = wVar;
            return this;
        }

        public b a(f fVar) {
            this.j = fVar;
            return this;
        }

        public x a() {
            if (y.b(this.h)) {
                boolean z = com.mbridge.msdk.tracker.a.a;
            }
            if (y.b(this.i)) {
                boolean z2 = com.mbridge.msdk.tracker.a.a;
            }
            if (y.b(this.d) || y.b(this.d.b())) {
                boolean z3 = com.mbridge.msdk.tracker.a.a;
            }
            return new x(this);
        }
    }

    private x(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.e;
        this.e = bVar.f;
        this.f = bVar.g;
        this.g = bVar.d;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
    }
}
