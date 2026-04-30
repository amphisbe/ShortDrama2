package com.smartdigimkt.b4;

import androidx.annotation.Nullable;
import com.smartdigimkt.p4.s;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface m {

    public static final class a {
        public final int a;
        public final byte[] b;
        public final int c;
        public final int d;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a == aVar.a && this.c == aVar.c && this.d == aVar.d && Arrays.equals(this.b, aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.c) * 31) + this.d;
        }

        public a(int i, byte[] bArr, int i2, int i3) {
            this.a = i;
            this.b = bArr;
            this.c = i2;
            this.d = i3;
        }
    }

    int a(f fVar, int i, boolean z) throws InterruptedException, IOException;

    void a(long j, int i, int i2, int i3, a aVar);

    void a(s sVar, int i);

    void a(com.smartdigimkt.w3.m mVar);
}
