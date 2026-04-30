package com.smartdigimkt.y3;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.smartdigimkt.p4.f0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class i {
    private static final int g = 0;
    private static final int h = 1;
    private static final int i = 2;
    private static final int j = 3;
    private static final int k = 4;
    private static final int l = 5000;
    private static final int m = 10000000;
    private static final int n = 500000;
    private static final int o = 500000;

    @Nullable
    private final a a;
    private int b;
    private long c;
    private long d;
    private long e;
    private long f;

    public static final class a {
        private final AudioTrack a;
        private final AudioTimestamp b = new AudioTimestamp();
        private long c;
        private long d;
        private long e;

        public long a() {
            return this.e;
        }

        public long b() {
            return this.b.nanoTime / 1000;
        }

        public boolean c() {
            boolean timestamp = this.a.getTimestamp(this.b);
            if (timestamp) {
                long j = this.b.framePosition;
                if (this.d > j) {
                    this.c++;
                }
                this.d = j;
                this.e = j + (this.c << 32);
            }
            return timestamp;
        }

        public a(AudioTrack audioTrack) {
            this.a = audioTrack;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public boolean a(long j2) {
        a aVar = this.a;
        if (aVar == null || j2 - this.e < this.d) {
            return false;
        }
        this.e = j2;
        boolean zC = aVar.c();
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zC) {
                        g();
                        return zC;
                    }
                } else if (!zC) {
                    g();
                    return zC;
                }
            } else {
                if (!zC) {
                    g();
                    return zC;
                }
                if (this.a.a() > this.f) {
                    a(2);
                    return zC;
                }
            }
        } else {
            if (zC) {
                if (this.a.b() < this.c) {
                    return false;
                }
                this.f = this.a.a();
                a(1);
                return zC;
            }
            if (j2 - this.c > 500000) {
                a(3);
            }
        }
        return zC;
    }

    public void f() {
        a(4);
    }

    public long b() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.a();
        }
        return -1L;
    }

    public long c() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.b();
        }
        return -9223372036854775807L;
    }

    public boolean d() {
        int i2 = this.b;
        return i2 == 1 || i2 == 2;
    }

    public boolean e() {
        return this.b == 2;
    }

    public void g() {
        if (this.a != null) {
            a(0);
        }
    }

    public i(AudioTrack audioTrack) {
        if (f0.a >= 19) {
            this.a = new a(audioTrack);
            g();
        } else {
            this.a = null;
            a(3);
        }
    }

    public void a() {
        if (this.b == 4) {
            g();
        }
    }

    private void a(int i2) {
        this.b = i2;
        if (i2 == 0) {
            this.e = 0L;
            this.f = -1L;
            this.c = System.nanoTime() / 1000;
            this.d = 5000L;
            return;
        }
        if (i2 == 1) {
            this.d = 5000L;
            return;
        }
        if (i2 == 2 || i2 == 3) {
            this.d = 10000000L;
        } else {
            if (i2 == 4) {
                this.d = 500000L;
                return;
            }
            throw new IllegalStateException();
        }
    }
}
