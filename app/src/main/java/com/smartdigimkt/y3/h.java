package com.smartdigimkt.y3;

import androidx.annotation.Nullable;
import com.smartdigimkt.w3.v;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface h {
    public static final long a = Long.MIN_VALUE;

    public static final class a extends Exception {
        public a(Throwable th) {
            super(th);
        }

        public a(String str) {
            super(str);
        }
    }

    public static final class b extends Exception {
        public final int a;

        public b(int i, int i2, int i3, int i4) {
            super("AudioTrack init failed: " + i + ", Config(" + i2 + ", " + i3 + ", " + i4 + ")");
            this.a = i;
        }
    }

    public interface c {
        void a();

        void a(int i);

        void a(int i, long j, long j2);
    }

    public static final class d extends Exception {
        public final int a;

        public d(int i) {
            super("AudioTrack write failed: " + i);
            this.a = i;
        }
    }

    long a(boolean z);

    v a(v vVar);

    void a(float f);

    void a(int i);

    void a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6) throws a;

    void a(com.smartdigimkt.y3.b bVar);

    void a(c cVar);

    boolean a();

    boolean a(ByteBuffer byteBuffer, long j) throws b, d;

    v b();

    boolean b(int i);

    void c();

    void c(int i);

    void d() throws d;

    boolean e();

    void f();

    void g();

    void h();

    void pause();

    void release();
}
