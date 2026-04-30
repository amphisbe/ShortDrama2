package com.smartdigimkt.j4;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface s {

    public static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final long d;

        public a(int i) {
            this(i, -1L);
        }

        public a a(int i) {
            return this.a == i ? this : new a(i, this.b, this.c, this.d);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d) {
                    return true;
                }
            }
            return false;
        }

        public a(int i, long j) {
            this(i, -1, -1, j);
        }

        public int hashCode() {
            return ((((((this.a + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d);
        }

        public a(int i, int i2, int i3, long j) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = j;
        }

        public boolean a() {
            return this.b != -1;
        }
    }

    public interface b {
        void a(s sVar, com.smartdigimkt.w3.e0 e0Var, @Nullable Object obj);
    }

    r a(a aVar, com.smartdigimkt.n4.b bVar);

    void a(Handler handler, t tVar);

    void a(r rVar);

    void a(b bVar);

    void a(t tVar);

    void a(com.smartdigimkt.w3.h hVar, boolean z, b bVar);

    void b() throws IOException;
}
