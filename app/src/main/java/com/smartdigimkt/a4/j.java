package com.smartdigimkt.a4;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.annotation.Nullable;
import com.smartdigimkt.a4.i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface j<T extends i> {
    public static final int a = 2;
    public static final int b = 3;
    public static final int c = 1;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;

    public static final class a implements d {
        private final byte[] a;
        private final String b;

        @Override // com.smartdigimkt.a4.j.d
        public String a() {
            return this.b;
        }

        @Override // com.smartdigimkt.a4.j.d
        public byte[] b() {
            return this.a;
        }

        public a(byte[] bArr, String str) {
            this.a = bArr;
            this.b = str;
        }
    }

    public static final class b implements e {
        private final int a;
        private final byte[] b;

        @Override // com.smartdigimkt.a4.j.e
        public byte[] a() {
            return this.b;
        }

        @Override // com.smartdigimkt.a4.j.e
        public int b() {
            return this.a;
        }

        public b(int i, byte[] bArr) {
            this.a = i;
            this.b = bArr;
        }
    }

    public static final class c implements h {
        private final byte[] a;
        private final String b;

        @Override // com.smartdigimkt.a4.j.h
        public String a() {
            return this.b;
        }

        @Override // com.smartdigimkt.a4.j.h
        public byte[] b() {
            return this.a;
        }

        public c(byte[] bArr, String str) {
            this.a = bArr;
            this.b = str;
        }
    }

    public interface d {
        String a();

        byte[] b();
    }

    public interface e {
        byte[] a();

        int b();
    }

    public interface f<T extends i> {
        void a(j<? extends T> jVar, byte[] bArr, int i, int i2, @Nullable byte[] bArr2);
    }

    public interface g<T extends i> {
        void a(j<? extends T> jVar, byte[] bArr, List<e> list, boolean z);
    }

    public interface h {
        String a();

        byte[] b();
    }

    d a(byte[] bArr, byte[] bArr2, String str, int i, HashMap<String, String> map) throws NotProvisionedException;

    h a();

    Map<String, String> a(byte[] bArr);

    void a(f<? super T> fVar);

    void a(g<? super T> gVar);

    void a(String str, String str2);

    void a(String str, byte[] bArr);

    void a(byte[] bArr, byte[] bArr2);

    byte[] a(String str);

    String b(String str);

    void b(byte[] bArr);

    byte[] b() throws MediaDrmException;

    byte[] b(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    T c(byte[] bArr) throws MediaCryptoException;

    void d(byte[] bArr) throws DeniedByServerException;

    void release();
}
