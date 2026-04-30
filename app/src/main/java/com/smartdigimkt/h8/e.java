package com.smartdigimkt.h8;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
class e {
    private final Map<String, c> a = Collections.synchronizedMap(new HashMap());

    public class a extends c {
        public a(String str, b bVar) {
            super(str, bVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.Y.a(this.Z);
            } finally {
                e.this.a.remove(this.X);
            }
        }
    }

    public interface b {
        void a(AtomicBoolean atomicBoolean);
    }

    public static abstract class c implements Runnable {
        final String X;
        final b Y;
        AtomicBoolean Z = new AtomicBoolean();

        public c(String str, b bVar) {
            this.X = str;
            this.Y = bVar;
        }
    }

    private c b(String str, b bVar) {
        return new a(str, bVar);
    }

    public void a(String str, b bVar) {
        c cVarB = b(str, bVar);
        this.a.put(str, cVarB);
        h.a().execute(cVarB);
    }

    public boolean a() {
        return !this.a.isEmpty();
    }

    public boolean a(String str) {
        c cVar = this.a.get(str);
        if (cVar == null) {
            return false;
        }
        cVar.Z.set(true);
        return true;
    }
}
