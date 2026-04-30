package com.smartdigimkt.s0;

import android.content.Context;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class b {
    private static final String c = "b";
    private static WeakHashMap<Context, c> d = new WeakHashMap<>();
    private c a;
    private Context b;

    public void a(a aVar) {
        this.a.b(aVar);
    }

    public b(Context context) {
        this.b = context;
        if (d.get(context) != null) {
            this.a = d.get(this.b);
            return;
        }
        c cVar = new c(this.b, 5);
        this.a = cVar;
        d.put(this.b, cVar);
    }
}
