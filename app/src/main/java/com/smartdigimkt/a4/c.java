package com.smartdigimkt.a4;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface c {

    public static final class a {
        private final CopyOnWriteArrayList<e> a = new CopyOnWriteArrayList<>();

        /* JADX INFO: renamed from: com.smartdigimkt.a4.c$a$a, reason: collision with other inner class name */
        public class RunnableC0698a implements Runnable {
            final /* synthetic */ c X;

            public RunnableC0698a(c cVar) {
                this.X = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.X.c();
            }
        }

        public class b implements Runnable {
            final /* synthetic */ c X;
            final /* synthetic */ Exception Y;

            public b(c cVar, Exception exc) {
                this.X = cVar;
                this.Y = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.X.a(this.Y);
            }
        }

        /* JADX INFO: renamed from: com.smartdigimkt.a4.c$a$c, reason: collision with other inner class name */
        public class RunnableC0699c implements Runnable {
            final /* synthetic */ c X;

            public RunnableC0699c(c cVar) {
                this.X = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.X.a();
            }
        }

        public class d implements Runnable {
            final /* synthetic */ c X;

            public d(c cVar) {
                this.X = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.X.b();
            }
        }

        public void a(Handler handler, c cVar) {
            com.smartdigimkt.p4.a.a((handler == null || cVar == null) ? false : true);
            this.a.add(new e(handler, cVar));
        }

        public static final class e {
            public final Handler a;
            public final c b;

            public e(Handler handler, c cVar) {
                this.a = handler;
                this.b = cVar;
            }
        }

        public void b() {
            for (e eVar : this.a) {
                eVar.a.post(new d(eVar.b));
            }
        }

        public void c() {
            for (e eVar : this.a) {
                eVar.a.post(new RunnableC0699c(eVar.b));
            }
        }

        public void a(c cVar) {
            for (e eVar : this.a) {
                if (eVar.b == cVar) {
                    this.a.remove(eVar);
                }
            }
        }

        public void a() {
            for (e eVar : this.a) {
                eVar.a.post(new RunnableC0698a(eVar.b));
            }
        }

        public void a(Exception exc) {
            for (e eVar : this.a) {
                eVar.a.post(new b(eVar.b, exc));
            }
        }
    }

    void a();

    void a(Exception exc);

    void b();

    void c();
}
