package com.smartdigimkt.n2;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.smartdigimkt.c2.c;
import com.smartdigimkt.k2.a;
import com.smartdigimkt.v0.h;
import com.smartdigimkt.v0.s;
import com.smartdigimkt.x.d;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class a {
    private static volatile a e;
    private final String a = "ChoiceOneDrawBitBg";
    private View b;
    private Bitmap c;
    private Bitmap d;

    /* JADX INFO: renamed from: com.smartdigimkt.n2.a$a, reason: collision with other inner class name */
    public class RunnableC0817a implements Runnable {
        final /* synthetic */ Bitmap X;
        final /* synthetic */ int Y;
        final /* synthetic */ float Z;
        final /* synthetic */ float e0;

        /* JADX INFO: renamed from: com.smartdigimkt.n2.a$a$a, reason: collision with other inner class name */
        public class RunnableC0818a implements Runnable {
            final /* synthetic */ a.b X;

            public RunnableC0818a(a.b bVar) {
                this.X = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.b == null || this.X.a() == null) {
                    return;
                }
                a.this.b.setBackgroundDrawable(this.X.a());
            }
        }

        public RunnableC0817a(Bitmap bitmap, int i, float f, float f2) {
            this.X = bitmap;
            this.Y = i;
            this.Z = f;
            this.e0 = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Bitmap bitmapA = h.a(this.X, 10);
                Bitmap bitmapA2 = h.a(this.X, 10);
                a.b bVarA = com.smartdigimkt.k2.a.a();
                bVarA.a(this.Y).b(bitmapA).a(bitmapA2);
                if (this.Y == 2) {
                    float f = this.Z;
                    float f2 = this.e0;
                    if (f > f2) {
                        bVarA.b(f).a(this.e0);
                    } else {
                        bVarA.b(f2).a(this.Z);
                    }
                } else {
                    bVarA.b(this.Z).a(this.e0);
                }
                if (a.this.b != null) {
                    a.this.b.post(new RunnableC0818a(bVarA));
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public static a a() {
        a aVar;
        if (e != null) {
            return e;
        }
        synchronized (a.class) {
            try {
                if (e == null) {
                    e = new a();
                }
                aVar = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public void b() {
        if (this.b != null) {
            this.b = null;
        }
        Bitmap bitmap = this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.c.recycle();
            this.c = null;
        }
        Bitmap bitmap2 = this.d;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.d.recycle();
        this.d = null;
    }

    private a() {
    }

    public void a(Map<String, Bitmap> map, c cVar, View view) {
        if (view == null || cVar == null || map == null || map.size() == 0 || map.size() < 2 || cVar.b() == null || cVar.b().size() < 2) {
            return;
        }
        this.b = view;
        int i = cVar.i();
        float fN = cVar.n();
        float fL = cVar.l();
        try {
            List<d> listB = cVar.b();
            String strA = listB.get(0) != null ? s.a(listB.get(0).k()) : "";
            String strA2 = listB.get(1) != null ? s.a(listB.get(1).k()) : "";
            Bitmap bitmap = null;
            Bitmap bitmap2 = (TextUtils.isEmpty(strA) || !map.containsKey(strA)) ? null : map.get(strA);
            if (!TextUtils.isEmpty(strA2) && map.containsKey(strA2)) {
                bitmap = map.get(strA2);
            }
            Bitmap bitmap3 = bitmap;
            if (bitmap2 == null || bitmap2.isRecycled() || bitmap3 == null || bitmap3.isRecycled()) {
                return;
            }
            a(i, fN, fL, bitmap2, bitmap3);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private synchronized void a(int i, float f, float f2, Bitmap bitmap, Bitmap bitmap2) throws Throwable {
        try {
            try {
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
            try {
                com.smartdigimkt.t0.a.b().execute(new RunnableC0817a(bitmap, i, f, f2));
            } catch (Exception e3) {
                e = e3;
                e.getMessage();
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }
}
