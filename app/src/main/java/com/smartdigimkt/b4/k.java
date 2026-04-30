package com.smartdigimkt.b4;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public interface k {

    public static final class a {
        public final l a;
        public final l b;

        public a(l lVar) {
            this(lVar, lVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public a(l lVar, l lVar2) {
            this.a = (l) com.smartdigimkt.p4.a.a(lVar);
            this.b = (l) com.smartdigimkt.p4.a.a(lVar2);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.a);
            if (this.a.equals(this.b)) {
                str = "";
            } else {
                str = ", " + this.b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }
    }

    public static final class b implements k {
        private final long d;
        private final a e;

        public b(long j) {
            this(j, 0L);
        }

        @Override // com.smartdigimkt.b4.k
        public boolean a() {
            return false;
        }

        public b(long j, long j2) {
            this.d = j;
            this.e = new a(j2 == 0 ? l.c : new l(0L, j2));
        }

        @Override // com.smartdigimkt.b4.k
        public a a(long j) {
            return this.e;
        }

        @Override // com.smartdigimkt.b4.k
        public long b() {
            return this.d;
        }
    }

    a a(long j);

    boolean a();

    long b();
}
