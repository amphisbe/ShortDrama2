package com.smartdigimkt.h8;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class m {
    private final Map<String, a> a = new HashMap();
    private final ReferenceQueue<Object> b = new ReferenceQueue<>();

    public static class a extends WeakReference<Object> {
        private final String a;

        public a(String str, Object obj, ReferenceQueue<Object> referenceQueue) {
            super(obj, referenceQueue);
            this.a = str;
        }
    }

    public synchronized Object a(String str) {
        a aVar;
        a();
        aVar = this.a.get(str);
        return aVar != null ? aVar.get() : null;
    }

    public synchronized void b(String str) {
        this.a.remove(str);
    }

    public synchronized void b() {
        this.a.clear();
        a();
    }

    public synchronized void a(String str, Object obj) {
        a aVar;
        try {
            a();
            if (obj != null && ((aVar = this.a.get(str)) == null || aVar.get() != obj)) {
                this.a.put(str, new a(str, obj, this.b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a() {
        a aVar = (a) this.b.poll();
        while (aVar != null) {
            a aVar2 = this.a.get(aVar.a);
            if (aVar2 != null && aVar2.get() == null) {
                this.a.remove(aVar.a);
            }
            aVar = (a) this.b.poll();
        }
    }
}
