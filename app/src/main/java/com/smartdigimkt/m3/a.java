package com.smartdigimkt.m3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class a {
    public static final String b = "1";
    private static volatile a c;
    ConcurrentHashMap<String, List<d>> a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.smartdigimkt.m3.a$a, reason: collision with other inner class name */
    public class RunnableC0804a implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ d Y;

        public RunnableC0804a(String str, d dVar) {
            this.X = str;
            this.Y = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (a.this) {
                try {
                    List<d> arrayList = a.this.a.get(this.X);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        a.this.a.put(this.X, arrayList);
                    }
                    arrayList.add(this.Y);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ d Y;

        public b(String str, d dVar) {
            this.X = str;
            this.Y = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (a.this) {
                try {
                    List<d> list = a.this.a.get(this.X);
                    if (list != null) {
                        list.remove(this.Y);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ Object Y;

        public c(String str, Object obj) {
            this.X = str;
            this.Y = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (a.this) {
                try {
                    List<d> list = a.this.a.get(this.X);
                    if (list == null) {
                        return;
                    }
                    for (d dVar : list) {
                        if (dVar != null) {
                            dVar.a(this.X, this.Y);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface d {
        void a(String str, Object obj);
    }

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public synchronized void b(String str, d dVar) {
        if (!TextUtils.isEmpty(str) && dVar != null) {
            com.smartdigimkt.l7.b.a().g(new b(str, dVar));
        }
    }

    private a() {
    }

    public synchronized void a(String str, d dVar) {
        if (!TextUtils.isEmpty(str) && dVar != null) {
            com.smartdigimkt.l7.b.a().g(new RunnableC0804a(str, dVar));
        }
    }

    public synchronized void a(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.smartdigimkt.l7.b.a().g(new c(str, obj));
    }
}
