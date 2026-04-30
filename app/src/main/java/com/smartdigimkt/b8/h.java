package com.smartdigimkt.b8;

import com.smartdigimkt.sdk.api.AdError;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class h extends com.smartdigimkt.b8.a {
    private volatile Set<com.smartdigimkt.w7.c> t;
    private final Object u;

    public class a implements com.smartdigimkt.w7.c {
        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            synchronized (h.this.u) {
                if (h.this.t != null) {
                    try {
                        Iterator it = h.this.t.iterator();
                        while (it.hasNext()) {
                            ((com.smartdigimkt.w7.c) it.next()).a(i, obj);
                        }
                        h.this.t.clear();
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        public a() {
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
            synchronized (h.this.u) {
                if (h.this.t != null) {
                    try {
                        Iterator it = h.this.t.iterator();
                        while (it.hasNext()) {
                            ((com.smartdigimkt.w7.c) it.next()).b(i);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            synchronized (h.this.u) {
                if (h.this.t != null) {
                    try {
                        Iterator it = h.this.t.iterator();
                        while (it.hasNext()) {
                            ((com.smartdigimkt.w7.c) it.next()).a(i, str, adError);
                        }
                        h.this.t.clear();
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            synchronized (h.this.u) {
                if (h.this.t != null) {
                    try {
                        Iterator it = h.this.t.iterator();
                        while (it.hasNext()) {
                            ((com.smartdigimkt.w7.c) it.next()).a(i);
                        }
                        h.this.t.clear();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public void a(com.smartdigimkt.w7.c cVar) {
        if (cVar == null) {
            return;
        }
        synchronized (this.u) {
            try {
                if (this.t == null) {
                    this.t = new CopyOnWriteArraySet();
                }
                this.t.add(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(int i) {
        a(i, (com.smartdigimkt.w7.c) new a());
    }

    public h(com.smartdigimkt.c8.d dVar) {
        super(dVar);
        this.u = new Object();
    }
}
