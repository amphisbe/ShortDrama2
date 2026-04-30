package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.e1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a1 {
    private final d1<b1> a;
    private e1 b;

    public static class b {
        private static final a1 a = new a1();
    }

    public static a1 a() {
        return b.a;
    }

    public e1 b() {
        if (this.b == null) {
            synchronized (a1.class) {
                try {
                    if (this.b == null) {
                        this.b = a("ssdk_net_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    private a1() {
        this.a = d1.a(2);
    }

    public e1 a(String str) {
        return b(null, str);
    }

    public e1 c() {
        if (this.b == null) {
            synchronized (a1.class) {
                try {
                    if (this.b == null) {
                        this.b = a("ssdk_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    private b1 a(e1.a aVar, String str) {
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            return new b1(handlerThread, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    public e1 b(e1.a aVar, String str) {
        b1 b1Var = (b1) this.a.a();
        if (b1Var != null) {
            b1Var.a(aVar);
            b1Var.a(str);
            return b1Var;
        }
        return a(aVar, str);
    }
}
