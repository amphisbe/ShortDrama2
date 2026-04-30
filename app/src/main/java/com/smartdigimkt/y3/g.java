package com.smartdigimkt.y3;

import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface g {

    public static final class a {

        @Nullable
        private final Handler a;

        @Nullable
        private final g b;

        /* JADX INFO: renamed from: com.smartdigimkt.y3.g$a$a, reason: collision with other inner class name */
        public class RunnableC0913a implements Runnable {
            final /* synthetic */ com.smartdigimkt.z3.d X;

            public RunnableC0913a(com.smartdigimkt.z3.d dVar) {
                this.X = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.b(this.X);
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
                a.this.b.b(this.X, this.Y, this.Z);
            }
        }

        public class c implements Runnable {
            final /* synthetic */ com.smartdigimkt.w3.m X;

            public c(com.smartdigimkt.w3.m mVar) {
                this.X = mVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.X);
            }
        }

        public class d implements Runnable {
            final /* synthetic */ int X;
            final /* synthetic */ long Y;
            final /* synthetic */ long Z;

            public d(int i, long j, long j2) {
                this.X = i;
                this.Y = j;
                this.Z = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.X, this.Y, this.Z);
            }
        }

        public class e implements Runnable {
            final /* synthetic */ com.smartdigimkt.z3.d X;

            public e(com.smartdigimkt.z3.d dVar) {
                this.X = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.X.a();
                a.this.b.a(this.X);
            }
        }

        public class f implements Runnable {
            final /* synthetic */ int X;

            public f(int i) {
                this.X = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.X);
            }
        }

        public void a(String str, long j, long j2) {
            if (this.b != null) {
                this.a.post(new b(str, j, j2));
            }
        }

        public void b(com.smartdigimkt.z3.d dVar) {
            if (this.b != null) {
                this.a.post(new RunnableC0913a(dVar));
            }
        }

        public a(@Nullable Handler handler, @Nullable g gVar) {
            Handler handler2;
            if (gVar != null) {
                handler2 = (Handler) com.smartdigimkt.p4.a.a(handler);
            } else {
                handler2 = null;
            }
            this.a = handler2;
            this.b = gVar;
        }

        public void a(com.smartdigimkt.w3.m mVar) {
            if (this.b != null) {
                this.a.post(new c(mVar));
            }
        }

        public void a(int i, long j, long j2) {
            if (this.b != null) {
                this.a.post(new d(i, j, j2));
            }
        }

        public void a(com.smartdigimkt.z3.d dVar) {
            if (this.b != null) {
                this.a.post(new e(dVar));
            }
        }

        public void a(int i) {
            if (this.b != null) {
                this.a.post(new f(i));
            }
        }
    }

    void a(int i);

    void a(int i, long j, long j2);

    void a(com.smartdigimkt.w3.m mVar);

    void a(com.smartdigimkt.z3.d dVar);

    void b(com.smartdigimkt.z3.d dVar);

    void b(String str, long j, long j2);
}
