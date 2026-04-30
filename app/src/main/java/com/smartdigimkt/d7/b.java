package com.smartdigimkt.d7;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.f7.a;
import com.smartdigimkt.n8.l;
import java.io.FileInputStream;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class b {
    private static final String f = "ImageLoader";
    private static volatile b g;
    private Map<String, Integer> a;
    Context d;
    private final Object c = new Object();
    private final ConcurrentHashMap<String, List<f>> e = new ConcurrentHashMap<>();
    private com.smartdigimkt.d7.c<String, SoftReference<Bitmap>> b = new c(((int) Runtime.getRuntime().maxMemory()) / 5);

    public class a implements Runnable {
        final /* synthetic */ Bitmap X;
        final /* synthetic */ f Y;
        final /* synthetic */ String Z;

        public a(Bitmap bitmap, f fVar, String str) {
            this.X = bitmap;
            this.Y = fVar;
            this.Z = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap = this.X;
            if (bitmap != null) {
                this.Y.a(this.Z, bitmap);
            } else {
                this.Y.a(this.Z, "Bitmap load fail");
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.d7.b$b, reason: collision with other inner class name */
    public class RunnableC0728b implements Runnable {
        final /* synthetic */ f X;
        final /* synthetic */ String Y;
        final /* synthetic */ String Z;

        public RunnableC0728b(f fVar, String str, String str2) {
            this.X = fVar;
            this.Y = str;
            this.Z = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.a(this.Y, this.Z);
        }
    }

    public class c extends com.smartdigimkt.d7.c<String, SoftReference<Bitmap>> {
        public c(int i) {
            super(i);
        }

        @Override // com.smartdigimkt.d7.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int c(String str, SoftReference<Bitmap> softReference) {
            Bitmap bitmap = softReference != null ? softReference.get() : null;
            if (b.this.a == null) {
                b.this.a = new HashMap(8);
            }
            if (bitmap != null) {
                int rowBytes = bitmap.getRowBytes() * bitmap.getHeight();
                b.this.a.put(str, Integer.valueOf(rowBytes));
                return rowBytes;
            }
            Integer num = (Integer) b.this.a.get(str);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.smartdigimkt.d7.c
        public void a(boolean z, String str, SoftReference<Bitmap> softReference, SoftReference<Bitmap> softReference2) {
            Bitmap bitmap;
            super.a(z, str, softReference, softReference2);
            if (softReference != null) {
                try {
                    bitmap = softReference.get();
                } catch (Exception unused) {
                    return;
                }
            } else {
                bitmap = null;
            }
            if (b.this.a != null) {
                b.this.a.remove(str);
            }
            if (softReference == null || softReference.equals(softReference2) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }
    }

    public class d implements Runnable {
        final /* synthetic */ com.smartdigimkt.d7.e X;
        final /* synthetic */ int Y;
        final /* synthetic */ int Z;
        final /* synthetic */ f e0;

        public d(com.smartdigimkt.d7.e eVar, int i, int i2, f fVar) {
            this.X = eVar;
            this.Y = i;
            this.Z = i2;
            this.e0 = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmapA = b.this.a(this.X, this.Y, this.Z);
            if (bitmapA == null || bitmapA.isRecycled()) {
                b.this.b(this.X, this.Y, this.Z, this.e0);
                return;
            }
            b.this.a(this.X.b, bitmapA);
            if (this.e0 != null) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(this.e0);
                b.this.e.put(this.X.b, linkedList);
            }
            b.this.b(this.X.b, bitmapA);
        }
    }

    public class e implements a.InterfaceC0751a {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ com.smartdigimkt.d7.e c;

        @Override // com.smartdigimkt.f7.a.InterfaceC0751a
        public void a(com.smartdigimkt.d7.e eVar) {
            String str = eVar.b;
            Bitmap bitmapA = b.this.a(eVar, this.a, this.b);
            if (bitmapA != null) {
                b.this.a(eVar.b, bitmapA);
            }
            b.this.b(this.c.b, bitmapA);
        }

        public e(int i, int i2, com.smartdigimkt.d7.e eVar) {
            this.a = i;
            this.b = i2;
            this.c = eVar;
        }

        @Override // com.smartdigimkt.f7.a.InterfaceC0751a
        public void a(com.smartdigimkt.d7.e eVar, String str) {
            b.this.a(eVar.b, str);
        }
    }

    public interface f {
        void a(String str, Bitmap bitmap);

        void a(String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, Bitmap bitmap) {
        LinkedList<f> linkedList;
        synchronized (this.e) {
            try {
                linkedList = (LinkedList) this.e.remove(str);
            } finally {
            }
            if (linkedList != null) {
                for (f fVar : linkedList) {
                    if (fVar != null) {
                        com.smartdigimkt.l7.b.a().e(new a(bitmap, fVar, str));
                    }
                }
            }
        }
    }

    private b(Context context) {
        this.d = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        LinkedList<f> linkedList;
        synchronized (this.e) {
            try {
                linkedList = (LinkedList) this.e.remove(str);
            } finally {
            }
            if (linkedList != null) {
                for (f fVar : linkedList) {
                    if (fVar != null) {
                        com.smartdigimkt.l7.b.a().e(new RunnableC0728b(fVar, str, str2));
                    }
                }
            }
        }
    }

    public Bitmap b(com.smartdigimkt.d7.e eVar, int i, int i2) {
        if (eVar != null && !TextUtils.isEmpty(eVar.b)) {
            Bitmap bitmapA = a(eVar.b);
            if (bitmapA != null && !bitmapA.isRecycled()) {
                return bitmapA;
            }
            Bitmap bitmapA2 = a(eVar, i, i2);
            if (bitmapA2 != null && !bitmapA2.isRecycled()) {
                a(eVar.b, bitmapA2);
                return bitmapA2;
            }
        }
        return null;
    }

    public void a(String str, Bitmap bitmap) {
        if (a(str) != null || bitmap == null) {
            return;
        }
        this.b.a(str, new SoftReference<>(bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.smartdigimkt.d7.e eVar, int i, int i2, f fVar) {
        synchronized (this.e) {
            try {
                if (!this.e.containsKey(eVar.b)) {
                    if (fVar != null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(fVar);
                        this.e.put(eVar.b, linkedList);
                    }
                    com.smartdigimkt.f7.a aVar = new com.smartdigimkt.f7.a(eVar);
                    aVar.a(new e(i, i2, eVar));
                    aVar.f();
                } else {
                    LinkedList linkedList2 = (LinkedList) this.e.get(eVar.b);
                    if (linkedList2 != null && fVar != null && !linkedList2.contains(fVar)) {
                        linkedList2.add(fVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bitmap a(String str) {
        SoftReference<Bitmap> softReferenceB = this.b.b(str);
        if (softReferenceB != null) {
            return softReferenceB.get();
        }
        return null;
    }

    public Bitmap a(com.smartdigimkt.d7.e eVar, int i, int i2) {
        Bitmap bitmapA = null;
        if (eVar == null || TextUtils.isEmpty(eVar.b)) {
            return null;
        }
        String strB = l.b(eVar.b);
        if (i <= 0) {
            try {
                i = this.d.getResources().getDisplayMetrics().widthPixels;
            } catch (Throwable unused) {
            }
        }
        if (i2 <= 0) {
            i2 = this.d.getResources().getDisplayMetrics().heightPixels;
        }
        synchronized (this.c) {
            FileInputStream fileInputStreamB = com.smartdigimkt.d7.d.c().b(eVar.a, strB);
            if (fileInputStreamB == null) {
                return null;
            }
            try {
                bitmapA = com.smartdigimkt.o8.b.a(fileInputStreamB.getFD(), i, i2);
            } catch (Throwable unused2) {
            }
            try {
                fileInputStreamB.close();
            } catch (Exception unused3) {
            }
            return bitmapA;
        }
    }

    public static b a(Context context) {
        if (g == null) {
            synchronized (b.class) {
                try {
                    if (g == null) {
                        g = new b(context);
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public void a(com.smartdigimkt.d7.e eVar, f fVar) {
        a(eVar, -1, -1, fVar);
    }

    public void a(com.smartdigimkt.d7.e eVar, int i, int i2, f fVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.b)) {
            if (fVar != null) {
                fVar.a("", "No url info.");
                return;
            }
            return;
        }
        Bitmap bitmapA = a(eVar.b);
        if (bitmapA == null || bitmapA.isRecycled() || (bitmapA.getWidth() < i && bitmapA.getHeight() < i2)) {
            com.smartdigimkt.l7.b.a().g(new d(eVar, i, i2, fVar));
        } else if (fVar != null) {
            fVar.a(eVar.b, bitmapA);
        }
    }

    public void a() {
        try {
            com.smartdigimkt.d7.c<String, SoftReference<Bitmap>> cVar = this.b;
            if (cVar != null) {
                cVar.c();
            }
            ConcurrentHashMap<String, List<f>> concurrentHashMap = this.e;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } catch (Exception unused) {
        }
    }
}
