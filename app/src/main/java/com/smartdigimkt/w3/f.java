package com.smartdigimkt.w3;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class f implements b0 {
    public static final long e = 5000;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    private static final String i = "DefaultRenderersFactory";
    protected static final int j = 50;
    private final Context a;

    @Nullable
    private final com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> b;
    private final int c;
    private final long d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public f(Context context) {
        this(context, 0);
    }

    public void a(Context context, Handler handler, int i2, ArrayList<y> arrayList) {
    }

    @Deprecated
    public f(Context context, @Nullable com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar) {
        this(context, gVar, 0);
    }

    @Override // com.smartdigimkt.w3.b0
    public y[] a(Handler handler, com.smartdigimkt.q4.h hVar, com.smartdigimkt.y3.g gVar, com.smartdigimkt.e4.f fVar, @Nullable com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar2) {
        if (gVar2 == null) {
            gVar2 = this.b;
        }
        com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar3 = gVar2;
        ArrayList<y> arrayList = new ArrayList<>();
        a(this.a, gVar3, this.d, handler, hVar, this.c, arrayList);
        a(this.a, gVar3, a(), handler, gVar, this.c, arrayList);
        a(this.a, fVar, handler.getLooper(), this.c, arrayList);
        a(this.a, handler, this.c, arrayList);
        return (y[]) arrayList.toArray(new y[arrayList.size()]);
    }

    public f(Context context, int i2) {
        this(context, null, i2, 5000L);
    }

    @Deprecated
    public f(Context context, @Nullable com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar, int i2) {
        this(context, gVar, i2, 5000L);
    }

    public f(Context context, int i2, long j2) {
        this(context, null, i2, j2);
    }

    @Deprecated
    public f(Context context, @Nullable com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar, int i2, long j2) {
        this.a = context;
        this.c = i2;
        this.d = j2;
        this.b = gVar;
    }

    public void a(Context context, @Nullable com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar, long j2, Handler handler, com.smartdigimkt.q4.h hVar, int i2, ArrayList<y> arrayList) {
        arrayList.add(new com.smartdigimkt.q4.e(context, com.smartdigimkt.d4.c.a, j2, gVar, false, handler, hVar, 50));
        if (i2 == 0) {
            return;
        }
        arrayList.size();
    }

    public void a(Context context, @Nullable com.smartdigimkt.a4.g<com.smartdigimkt.a4.k> gVar, com.smartdigimkt.y3.f[] fVarArr, Handler handler, com.smartdigimkt.y3.g gVar2, int i2, ArrayList<y> arrayList) {
        arrayList.add(new com.smartdigimkt.y3.o(context, com.smartdigimkt.d4.c.a, gVar, false, handler, gVar2, com.smartdigimkt.y3.c.a(context), fVarArr));
        if (i2 == 0) {
            return;
        }
        arrayList.size();
    }

    public void a(Context context, com.smartdigimkt.e4.f fVar, Looper looper, int i2, ArrayList<y> arrayList) {
        arrayList.add(new com.smartdigimkt.e4.g(fVar, looper));
    }

    public com.smartdigimkt.y3.f[] a() {
        return new com.smartdigimkt.y3.f[0];
    }
}
