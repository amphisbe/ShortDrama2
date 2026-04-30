package com.smartdigimkt.c1;

import android.os.Handler;
import android.os.Looper;
import com.smartdigimkt.x.e;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class a {
    private static final String c = "a";
    private final Handler a = new Handler(Looper.getMainLooper());
    private boolean b;

    /* JADX INFO: renamed from: com.smartdigimkt.c1.a$a, reason: collision with other inner class name */
    public class RunnableC0715a implements Runnable {
        final /* synthetic */ com.smartdigimkt.a1.b X;
        final /* synthetic */ String Y;
        final /* synthetic */ e Z;

        public RunnableC0715a(com.smartdigimkt.a1.b bVar, String str, e eVar) {
            this.X = bVar;
            this.Y = str;
            this.Z = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.a1.b bVar = this.X;
            if (bVar != null) {
                bVar.a(this.Y, this.Z, a.this.b);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ com.smartdigimkt.a1.b X;
        final /* synthetic */ com.smartdigimkt.y.c Y;

        public b(com.smartdigimkt.a1.b bVar, com.smartdigimkt.y.c cVar) {
            this.X = bVar;
            this.Y = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.X != null) {
                this.Y.b(a.this.b);
                this.X.a(this.Y);
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ com.smartdigimkt.a1.b X;
        final /* synthetic */ String Y;

        public c(com.smartdigimkt.a1.b bVar, String str) {
            this.X = bVar;
            this.Y = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.a1.b bVar = this.X;
            if (bVar != null) {
                bVar.a(this.Y, a.this.b);
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ com.smartdigimkt.a1.b X;
        final /* synthetic */ com.smartdigimkt.y.c Y;

        public d(com.smartdigimkt.a1.b bVar, com.smartdigimkt.y.c cVar) {
            this.X = bVar;
            this.Y = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.X != null) {
                this.Y.b(a.this.b);
                this.X.b(this.Y);
            }
        }
    }

    public void a(boolean z) {
        this.b = z;
    }

    public boolean a() {
        return this.b;
    }

    public void b(com.smartdigimkt.a1.b bVar, com.smartdigimkt.y.c cVar) {
        Objects.toString(cVar);
        this.a.post(new d(bVar, cVar));
    }

    public void a(com.smartdigimkt.a1.b bVar, e eVar, String str) {
        this.a.post(new RunnableC0715a(bVar, str, eVar));
    }

    public void a(com.smartdigimkt.a1.b bVar, com.smartdigimkt.y.c cVar) {
        this.a.post(new b(bVar, cVar));
    }

    public void a(com.smartdigimkt.a1.b bVar, String str) {
        this.a.post(new c(bVar, str));
    }
}
