package com.smartdigimkt.k7;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.smartdigimkt.k7.f;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class c {
    public static final int f = 1;
    public static final int g = 2;
    private final f a;
    private final Map<View, b> b;
    private final Map<View, d<b>> c;
    private final f.c d;
    private f.e e;

    public class a implements f.e {
        public a() {
        }

        @Override // com.smartdigimkt.k7.f.e
        public void a(List<View> list, List<View> list2) {
            for (View view : list) {
                b bVar = (b) c.this.b.get(view);
                if (bVar == null) {
                    c.this.b(view);
                } else {
                    bVar.recordImpression(view);
                    bVar.setImpressionRecorded();
                }
            }
        }
    }

    public c(int i, Context context) {
        this(new WeakHashMap(), new WeakHashMap(), new f.c(i), new f(context, i), new Handler(Looper.getMainLooper()));
    }

    public void b(View view) {
        this.b.remove(view);
        a(view);
        this.a.a(view);
    }

    public void a(View view, b bVar) {
        if (this.b.get(view) == bVar) {
            return;
        }
        b(view);
        if (bVar.isImpressionRecorded()) {
            return;
        }
        this.b.put(view, bVar);
        this.a.a(view, bVar.getImpressionMinPercentageViewed(), bVar.getImpressionMinVisiblePx());
    }

    @Deprecated
    public f.e c() {
        return this.e;
    }

    public c(int i, Context context, int i2) {
        this(new WeakHashMap(), new WeakHashMap(), new f.c(i), new f(context, i2, i), new Handler(Looper.getMainLooper()));
    }

    public void b() {
        a();
        this.a.b();
        this.e = null;
    }

    public c(Map<View, b> map, Map<View, d<b>> map2, f.c cVar, f fVar, Handler handler) {
        this.b = map;
        this.c = map2;
        this.d = cVar;
        this.a = fVar;
        a aVar = new a();
        this.e = aVar;
        fVar.a(aVar);
    }

    public void a() {
        this.b.clear();
        this.c.clear();
        this.a.a();
    }

    private void a(View view) {
        this.c.remove(view);
    }
}
