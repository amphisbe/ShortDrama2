package com.smartdigimkt.f0;

import android.content.Context;
import android.graphics.Bitmap;
import com.smartdigimkt.f0.d;
import com.smartdigimkt.v0.u;
import com.smartdigimkt.v0.v;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class b {
    private static final String d = "ImageLoader";
    private static final int e = 1;
    private static final int f = 2;
    private static final String g = "message_key";
    private static final String h = "message_bitmap";
    private static final String i = "message_message";
    private static b j;
    private com.smartdigimkt.s0.c a;
    private final LinkedHashMap<String, List<com.smartdigimkt.f0.c>> c = new LinkedHashMap<>();
    private com.smartdigimkt.c0.e<String, Bitmap> b = new com.smartdigimkt.c0.c(((int) Runtime.getRuntime().maxMemory()) / 5);

    public class a implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ String Z;
        final /* synthetic */ com.smartdigimkt.f0.c e0;
        final /* synthetic */ boolean f0;

        public a(String str, String str2, String str3, com.smartdigimkt.f0.c cVar, boolean z) {
            this.X = str;
            this.Y = str2;
            this.Z = str3;
            this.e0 = cVar;
            this.f0 = z;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            File file = new File(this.X);
            Bitmap bitmapB = b.this.b(this.Y);
            if (bitmapB != null && !bitmapB.isRecycled()) {
                b.this.a(this.Z, bitmapB, this.e0);
                return;
            }
            if (file.length() <= 0) {
                b.this.a(this.Z, this.Y, this.X, false, this.f0, this.e0);
                return;
            }
            Bitmap bitmapA = com.smartdigimkt.f0.a.a(this.X);
            if (bitmapA == null || bitmapA.isRecycled()) {
                b.this.a(this.Z, this.Y, this.X, true, this.f0, this.e0);
            } else {
                b.this.a(this.Y, bitmapA);
                b.this.a(this.Z, bitmapA, this.e0);
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.f0.b$b, reason: collision with other inner class name */
    public class C0746b implements d.b {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: com.smartdigimkt.f0.b$b$a */
        public class a extends com.smartdigimkt.l7.d {
            final /* synthetic */ String j0;
            final /* synthetic */ String k0;

            public a(String str, String str2) {
                this.j0 = str;
                this.k0 = str2;
            }

            @Override // com.smartdigimkt.l7.d
            public void d() {
                synchronized (b.this.c) {
                    try {
                        Bitmap bitmapA = com.smartdigimkt.f0.a.a(this.j0);
                        b.this.a(this.k0, bitmapA);
                        LinkedList<com.smartdigimkt.f0.c> linkedList = (LinkedList) b.this.c.remove(this.k0);
                        if (linkedList != null) {
                            for (com.smartdigimkt.f0.c cVar : linkedList) {
                                C0746b c0746b = C0746b.this;
                                b.this.a(c0746b.a, bitmapA, cVar);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.smartdigimkt.f0.b$b$b, reason: collision with other inner class name */
        public class C0747b extends com.smartdigimkt.l7.d {
            final /* synthetic */ String j0;
            final /* synthetic */ String k0;

            public C0747b(String str, String str2) {
                this.j0 = str;
                this.k0 = str2;
            }

            @Override // com.smartdigimkt.l7.d
            public void d() {
                synchronized (b.this.c) {
                    try {
                        LinkedList<com.smartdigimkt.f0.c> linkedList = (LinkedList) b.this.c.remove(this.j0);
                        if (linkedList != null) {
                            for (com.smartdigimkt.f0.c cVar : linkedList) {
                                C0746b c0746b = C0746b.this;
                                b.this.a(c0746b.a, this.k0, cVar);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public C0746b(String str) {
            this.a = str;
        }

        @Override // com.smartdigimkt.f0.d.b
        public void a(String str, String str2) {
            com.smartdigimkt.l7.b.a().g(new a(str2, str));
        }

        @Override // com.smartdigimkt.f0.d.b
        public void b(String str, String str2) {
            com.smartdigimkt.l7.b.a().g(new C0747b(str, str2));
        }
    }

    public class c implements Runnable {
        final /* synthetic */ com.smartdigimkt.f0.c X;
        final /* synthetic */ Bitmap Y;
        final /* synthetic */ String Z;

        public c(com.smartdigimkt.f0.c cVar, Bitmap bitmap, String str) {
            this.X = cVar;
            this.Y = bitmap;
            this.Z = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.X != null) {
                Bitmap bitmap = this.Y;
                if (bitmap == null || bitmap.isRecycled()) {
                    this.X.a("bitmap no available", this.Z);
                } else {
                    this.X.a(this.Y, this.Z);
                }
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ com.smartdigimkt.f0.c X;
        final /* synthetic */ String Y;
        final /* synthetic */ String Z;

        public d(com.smartdigimkt.f0.c cVar, String str, String str2) {
            this.X = cVar;
            this.Y = str;
            this.Z = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.f0.c cVar = this.X;
            if (cVar != null) {
                cVar.a(this.Y, this.Z);
            }
        }
    }

    public Bitmap b(String str) {
        return this.b.get(str);
    }

    public Bitmap c(String str) {
        Bitmap bitmapA;
        if (v.g(str)) {
            return null;
        }
        String strA = u.a(str);
        File file = new File(strA);
        if (b(str) != null) {
            return b(str);
        }
        if (!file.exists() || (bitmapA = com.smartdigimkt.f0.a.a(strA)) == null) {
            return null;
        }
        a(str, bitmapA);
        return bitmapA;
    }

    public static void b() {
        j.c();
    }

    public b(Context context) {
        this.a = new com.smartdigimkt.s0.c(context);
    }

    public boolean d(String str) {
        if (v.g(str)) {
            return false;
        }
        File file = new File(u.a(str));
        if (b(str) == null && !file.exists()) {
            return false;
        }
        return true;
    }

    public void a(String str, Bitmap bitmap) {
        if (b(str) != null || bitmap == null) {
            return;
        }
        this.b.put(str, bitmap);
    }

    public static b a(Context context) {
        if (j == null) {
            j = new b(context);
        }
        return j;
    }

    public void c() {
        com.smartdigimkt.c0.e<String, Bitmap> eVar = this.b;
        if (eVar != null) {
            eVar.clear();
        }
    }

    public void a() {
        this.b.clear();
        LinkedHashMap<String, List<com.smartdigimkt.f0.c>> linkedHashMap = this.c;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
    }

    public void a(String str, com.smartdigimkt.f0.c cVar) {
        a(str, str, u.a(str), false, cVar);
    }

    public void a(String str, String str2, String str3, boolean z, com.smartdigimkt.f0.c cVar) {
        if (v.g(str) || v.g(str2) || v.g(str3)) {
            return;
        }
        com.smartdigimkt.l7.b.a().g(new a(str3, str2, str, cVar, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3, boolean z, boolean z2, com.smartdigimkt.f0.c cVar) throws Throwable {
        Throwable th;
        synchronized (this.c) {
            try {
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (!this.c.containsKey(str2)) {
                    if (cVar != null) {
                        try {
                            LinkedList linkedList = new LinkedList();
                            linkedList.add(cVar);
                            this.c.put(str2, linkedList);
                        } catch (Throwable th3) {
                            th = th3;
                            throw th;
                        }
                    }
                    this.a.b(a(str, str2, str3, z, z2));
                } else {
                    LinkedList linkedList2 = (LinkedList) this.c.get(str2);
                    if (linkedList2 != null && cVar != null && !linkedList2.contains(cVar)) {
                        linkedList2.add(cVar);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public com.smartdigimkt.f0.d a(String str, String str2, String str3, boolean z, boolean z2) {
        C0746b c0746b = new C0746b(str);
        com.smartdigimkt.f0.d dVar = new com.smartdigimkt.f0.d(str, str2, str3);
        dVar.c(z);
        dVar.a(c0746b);
        return dVar;
    }

    public void a(String str) {
        try {
            com.smartdigimkt.c0.e<String, Bitmap> eVar = this.b;
            if (eVar == null || !eVar.a().contains(str)) {
                return;
            }
            this.b.remove(str);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Bitmap bitmap, com.smartdigimkt.f0.c cVar) {
        com.smartdigimkt.l7.b.a().e(new c(cVar, bitmap, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, com.smartdigimkt.f0.c cVar) {
        com.smartdigimkt.l7.b.a().e(new d(cVar, str2, str));
    }
}
