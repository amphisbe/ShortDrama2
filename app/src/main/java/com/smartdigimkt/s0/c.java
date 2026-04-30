package com.smartdigimkt.s0;

import android.content.Context;
import com.smartdigimkt.s0.a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class c {
    ThreadPoolExecutor a;
    HashMap<Long, com.smartdigimkt.s0.a> b;
    WeakReference<Context> c;

    public class a implements a.InterfaceC0847a {
        final /* synthetic */ com.smartdigimkt.s0.a a;
        final /* synthetic */ a.InterfaceC0847a b;

        public a(com.smartdigimkt.s0.a aVar, a.InterfaceC0847a interfaceC0847a) {
            this.a = aVar;
            this.b = interfaceC0847a;
        }

        @Override // com.smartdigimkt.s0.a.InterfaceC0847a
        public void a(a.b bVar) {
            if (bVar == a.b.CANCEL || bVar == a.b.FINISH) {
                c.this.b.remove(Long.valueOf(this.a.d()));
            } else if (bVar == a.b.RUNNING && c.this.c.get() == null) {
                c.this.b();
            }
            a.InterfaceC0847a interfaceC0847a = this.b;
            if (interfaceC0847a != null) {
                interfaceC0847a.a(bVar);
            }
        }
    }

    public c(Context context, int i) {
        if (i == 0) {
            this.a = new ThreadPoolExecutor(1, 5, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
        } else {
            this.a = new ThreadPoolExecutor(i, (i * 2) + 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
        }
        this.a.allowCoreThreadTimeOut(true);
        this.b = new HashMap<>();
        this.c = new WeakReference<>(context);
    }

    public synchronized void a(com.smartdigimkt.s0.a aVar) {
        if (aVar != null) {
            try {
                if (this.b.containsKey(Long.valueOf(aVar.d()))) {
                    com.smartdigimkt.s0.a aVar2 = this.b.get(Long.valueOf(aVar.d()));
                    if (aVar2 != null) {
                        aVar2.b();
                    }
                    this.b.remove(Long.valueOf(aVar.d()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void b() {
        try {
            Iterator<Map.Entry<Long, com.smartdigimkt.s0.a>> it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().b();
            }
            this.b.clear();
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    public c(Context context) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
        this.a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.b = new HashMap<>();
        this.c = new WeakReference<>(context);
    }

    private synchronized void a(com.smartdigimkt.s0.a aVar, a.InterfaceC0847a interfaceC0847a) {
        this.b.put(Long.valueOf(aVar.d()), aVar);
        aVar.a(new a(aVar, interfaceC0847a));
    }

    public void b(com.smartdigimkt.s0.a aVar) {
        a(aVar, null);
        this.a.execute(aVar);
    }

    public void b(com.smartdigimkt.s0.a aVar, a.InterfaceC0847a interfaceC0847a) {
        a(aVar, interfaceC0847a);
        this.a.execute(aVar);
    }

    public void a() {
        Iterator<Map.Entry<Long, com.smartdigimkt.s0.a>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            com.smartdigimkt.s0.a value = it.next().getValue();
            if (value.e() == a.b.PAUSE) {
                value.b(false);
            } else if (value.e() == a.b.READY) {
                this.a.execute(value);
            }
        }
    }

    public c(Context context, String str) {
        int iAvailableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
        this.a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.b = new HashMap<>();
        this.c = new WeakReference<>(context);
    }
}
