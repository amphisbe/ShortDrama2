package com.google.ads.mediation.inmobi;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.ads.mediation.inmobi.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lIiI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f25191IL1Iii = Collections.synchronizedMap(new LinkedHashMap(10, 1.5f, true));

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public long f25192ILil = 0;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f25190I1I = 1000000;

    public Drawable ILil(String str) {
        try {
            if (this.f25191IL1Iii.containsKey(str)) {
                return (Drawable) this.f25191IL1Iii.get(str);
            }
            return null;
        } catch (NullPointerException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final long I1I(Bitmap bitmap) {
        if (bitmap == null) {
            return 0L;
        }
        return bitmap.getRowBytes() * bitmap.getHeight();
    }

    public final void IL1Iii() {
        this.f25191IL1Iii.size();
        if (this.f25192ILil > this.f25190I1I) {
            Iterator it = this.f25191IL1Iii.entrySet().iterator();
            while (it.hasNext()) {
                this.f25192ILil -= I1I(((BitmapDrawable) ((Map.Entry) it.next()).getValue()).getBitmap());
                it.remove();
                if (this.f25192ILil <= this.f25190I1I) {
                    break;
                }
            }
            this.f25191IL1Iii.size();
        }
    }

    public final void Ilil(long j) {
        this.f25190I1I = j;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m4509IL(String str, Drawable drawable) {
        try {
            if (this.f25191IL1Iii.containsKey(str)) {
                this.f25192ILil -= I1I(((BitmapDrawable) this.f25191IL1Iii.get(str)).getBitmap());
            }
            this.f25191IL1Iii.put(str, drawable);
            this.f25192ILil += I1I(((BitmapDrawable) drawable).getBitmap());
            IL1Iii();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public lIiI() {
        Ilil(Runtime.getRuntime().maxMemory() / 4);
    }
}
