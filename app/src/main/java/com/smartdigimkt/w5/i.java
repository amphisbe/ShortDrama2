package com.smartdigimkt.w5;

import android.content.Context;
import com.smartdigimkt.sdk.basead.ui.ShakeNativeBorderThumbView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class i {
    private static volatile i o;
    private final String a = i.class.getSimpleName();
    Object b = new Object();
    private boolean d = true;
    private final int e = 148;
    private final int f = 50;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    private int j = 0;
    private float k = 0.0f;
    private float l = 0.0f;
    private float m = 0.0f;
    com.smartdigimkt.v3.d n = new a();
    List<c> c = new ArrayList();

    public class a extends com.smartdigimkt.v3.d {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
        @Override // com.smartdigimkt.v3.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean a(android.hardware.SensorEvent r12) {
            /*
                Method dump skipped, instruction units count: 234
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.w5.i.a.a(android.hardware.SensorEvent):boolean");
        }
    }

    public class b implements Comparable {
        public int a;
        public c b;

        public b(int i, c cVar) {
            this.a = i;
            this.b = cVar;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            if (obj instanceof b) {
                return this.a - ((b) obj).a;
            }
            return 0;
        }
    }

    public interface c {
        ShakeNativeBorderThumbView.d a();

        int b();
    }

    public void d() {
        synchronized (this.b) {
            this.d = true;
        }
    }

    public void b(c cVar) {
        synchronized (this.b) {
            try {
                this.c.remove(cVar);
                cVar.hashCode();
                this.c.size();
                if (this.c.size() == 0) {
                    com.smartdigimkt.t4.a.a().b(this.n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int c() {
        if (this.i == 0) {
            this.i = com.smartdigimkt.n8.c.j(com.smartdigimkt.m6.b.p().k());
        }
        return this.i;
    }

    public static i a() {
        if (o == null) {
            synchronized (i.class) {
                try {
                    if (o == null) {
                        o = new i();
                    }
                } finally {
                }
            }
        }
        return o;
    }

    public int b(Context context) {
        if (this.g == 0) {
            this.g = com.smartdigimkt.n8.h.a(context, 148.0f);
        }
        return this.g;
    }

    public void a(c cVar) {
        synchronized (this.b) {
            try {
                if (this.c.contains(cVar)) {
                    return;
                }
                this.c.add(cVar);
                cVar.hashCode();
                this.c.size();
                if (this.c.size() == 1) {
                    this.d = true;
                    com.smartdigimkt.t4.a.a().a(this.n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int b() {
        if (this.j == 0) {
            this.j = com.smartdigimkt.n8.c.i(com.smartdigimkt.m6.b.p().k());
        }
        return this.j;
    }

    public int a(Context context) {
        if (this.h == 0) {
            this.h = com.smartdigimkt.n8.h.a(context, 50.0f);
        }
        return this.h;
    }
}
