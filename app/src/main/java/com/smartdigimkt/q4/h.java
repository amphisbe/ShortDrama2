package com.smartdigimkt.q4;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.smartdigimkt.w3.m;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface h {

    public static final class a {

        @Nullable
        private final Handler a;

        @Nullable
        private final h b;

        /* JADX INFO: renamed from: com.smartdigimkt.q4.h$a$a, reason: collision with other inner class name */
        public class RunnableC0838a implements Runnable {
            final /* synthetic */ com.smartdigimkt.z3.d X;

            public RunnableC0838a(com.smartdigimkt.z3.d dVar) {
                this.X = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.d(this.X);
            }
        }

        public class b implements Runnable {
            final /* synthetic */ String X;
            final /* synthetic */ long Y;
            final /* synthetic */ long Z;

            public b(String str, long j, long j2) {
                this.X = str;
                this.Y = j;
                this.Z = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.X, this.Y, this.Z);
            }
        }

        public class c implements Runnable {
            final /* synthetic */ m X;

            public c(m mVar) {
                this.X = mVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.b(this.X);
            }
        }

        public class d implements Runnable {
            final /* synthetic */ int X;
            final /* synthetic */ long Y;

            public d(int i, long j) {
                this.X = i;
                this.Y = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.X, this.Y);
            }
        }

        public class e implements Runnable {
            final /* synthetic */ int X;
            final /* synthetic */ int Y;
            final /* synthetic */ int Z;
            final /* synthetic */ float e0;

            public e(int i, int i2, int i3, float f) {
                this.X = i;
                this.Y = i2;
                this.Z = i3;
                this.e0 = f;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.X, this.Y, this.Z, this.e0);
            }
        }

        public class f implements Runnable {
            final /* synthetic */ Surface X;

            public f(Surface surface) {
                this.X = surface;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.X);
            }
        }

        public class g implements Runnable {
            final /* synthetic */ com.smartdigimkt.z3.d X;

            public g(com.smartdigimkt.z3.d dVar) {
                this.X = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.X.a();
                a.this.b.c(this.X);
            }
        }

        public void a(String str, long j, long j2) {
            if (this.b != null) {
                this.a.post(new b(str, j, j2));
            }
        }

        public void b(com.smartdigimkt.z3.d dVar) {
            if (this.b != null) {
                this.a.post(new RunnableC0838a(dVar));
            }
        }

        public a(@Nullable Handler handler, @Nullable h hVar) {
            Handler handler2;
            if (hVar != null) {
                handler2 = (Handler) com.smartdigimkt.p4.a.a(handler);
            } else {
                handler2 = null;
            }
            this.a = handler2;
            this.b = hVar;
        }

        public void a(m mVar) {
            if (this.b != null) {
                this.a.post(new c(mVar));
            }
        }

        public void a(int i, long j) {
            if (this.b != null) {
                this.a.post(new d(i, j));
            }
        }

        public void a(int i, int i2, int i3, float f2) {
            if (this.b != null) {
                this.a.post(new e(i, i2, i3, f2));
            }
        }

        public void a(Surface surface) {
            if (this.b != null) {
                this.a.post(new f(surface));
            }
        }

        public void a(com.smartdigimkt.z3.d dVar) {
            if (this.b != null) {
                this.a.post(new g(dVar));
            }
        }
    }

    void a(int i, int i2, int i3, float f);

    void a(int i, long j);

    void a(Surface surface);

    void a(String str, long j, long j2);

    void b(m mVar);

    void c(com.smartdigimkt.z3.d dVar);

    void d(com.smartdigimkt.z3.d dVar);
}
