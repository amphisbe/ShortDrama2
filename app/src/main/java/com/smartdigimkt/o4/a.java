package com.smartdigimkt.o4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.smartdigimkt.o4.a$a, reason: collision with other inner class name */
    public static class C0827a extends IOException {
        public C0827a(String str) {
            super(str);
        }

        public C0827a(Throwable th) {
            super(th);
        }
    }

    public interface b {
        void a(a aVar, e eVar);

        void a(a aVar, e eVar, e eVar2);

        void b(a aVar, e eVar);
    }

    long a();

    i a(String str);

    File a(String str, long j, long j2) throws C0827a;

    void a(e eVar) throws C0827a;

    void a(File file) throws C0827a;

    void a(String str, long j) throws C0827a;

    void a(String str, b bVar);

    void a(String str, k kVar) throws C0827a;

    long b(String str);

    e b(String str, long j) throws InterruptedException, C0827a;

    @NonNull
    NavigableSet<e> b(String str, b bVar);

    Set<String> b();

    void b(e eVar);

    boolean b(String str, long j, long j2);

    long c(String str, long j, long j2);

    @Nullable
    e c(String str, long j) throws C0827a;

    @NonNull
    NavigableSet<e> c(String str);

    void release() throws C0827a;
}
