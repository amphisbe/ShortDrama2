package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.inmobi.media.J4;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class J4 implements I4 {
    public final Movie a;
    public int b;
    public long c;
    public volatile boolean d;
    public K4 e;

    @Override // com.inmobi.media.I4
    public final void a(boolean z) {
        this.d = z;
        if (!this.d) {
            this.c = SystemClock.uptimeMillis() - ((long) this.b);
        }
        K4 k4 = this.e;
        if (k4 != null) {
            Intrinsics.checkNotNull(k4);
            k4.invalidate();
        }
    }

    @Override // com.inmobi.media.I4
    public final void start() {
    }

    public J4(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File file = new File(filePath);
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int i = fileInputStream.read(bArr);
            T9.a((Closeable) fileInputStream);
            Movie movieDecodeByteArray = Movie.decodeByteArray(bArr, 0, i);
            this.a = movieDecodeByteArray;
            if (movieDecodeByteArray == null) {
                throw new IllegalStateException("Cannot decode gif byte array");
            }
        } catch (Throwable th) {
            T9.a((Closeable) fileInputStream);
            throw th;
        }
    }

    @Override // com.inmobi.media.I4
    public final boolean b() {
        return !this.d;
    }

    @Override // com.inmobi.media.I4
    public final int c() {
        Movie movie = this.a;
        if (movie != null) {
            return movie.width();
        }
        return 0;
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: i丨l.I1i1LL1
            @Override // java.lang.Runnable
            public final void run() {
                J4.a(this.f16131ill);
            }
        });
    }

    @Override // com.inmobi.media.I4
    public final void d() {
        int iDuration;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.c == 0) {
            this.c = jUptimeMillis;
        }
        Movie movie = this.a;
        if (movie != null) {
            iDuration = movie.duration();
        } else {
            iDuration = 0;
        }
        if (iDuration == 0) {
            iDuration = 1000;
        }
        int i = (int) ((jUptimeMillis - this.c) % ((long) iDuration));
        this.b = i;
        Movie movie2 = this.a;
        if (movie2 != null) {
            movie2.setTime(i);
        }
    }

    @Override // com.inmobi.media.I4
    public final int a() {
        Movie movie = this.a;
        if (movie != null) {
            return movie.height();
        }
        return 0;
    }

    @Override // com.inmobi.media.I4
    public final void a(Canvas canvas, float f, float f2) {
        Movie movie = this.a;
        if (movie != null) {
            movie.draw(canvas, f, f2);
        }
        Movie movie2 = this.a;
        if (this.b + 20 >= (movie2 != null ? movie2.duration() : 0)) {
            e();
        }
    }

    public static final void a(J4 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b = 0;
        this$0.a(false);
    }

    @Override // com.inmobi.media.I4
    public final void a(K4 k4) {
        this.e = k4;
    }
}
