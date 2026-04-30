package com.smartdigimkt.r3;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.smartdigimkt.n8.l;
import java.io.File;
import java.io.FileDescriptor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class h {

    public class a implements Runnable {
        final /* synthetic */ com.smartdigimkt.w6.f X;

        /* JADX INFO: renamed from: com.smartdigimkt.r3.h$a$a, reason: collision with other inner class name */
        public class RunnableC0844a implements Runnable {
            final /* synthetic */ ExecutorService X;

            public RunnableC0844a(ExecutorService executorService) {
                this.X = executorService;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    b bVarA = h.a(com.smartdigimkt.d7.d.c().d(4, l.b(a.this.X.k0())));
                    if (bVarA != null) {
                        a.this.X.o(bVarA.a);
                        a.this.X.n(bVarA.b);
                    }
                } catch (Throwable unused) {
                }
                try {
                    synchronized (this.X) {
                        this.X.notifyAll();
                    }
                } catch (Throwable unused2) {
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
            executorServiceNewFixedThreadPool.submit(new RunnableC0844a(executorServiceNewFixedThreadPool));
            try {
                synchronized (executorServiceNewFixedThreadPool) {
                    executorServiceNewFixedThreadPool.wait(5000L);
                }
                executorServiceNewFixedThreadPool.shutdownNow();
            } catch (Throwable unused) {
            }
        }

        public a(com.smartdigimkt.w6.f fVar) {
            this.X = fVar;
        }
    }

    public static class b {
        public int a;
        public int b;
    }

    public static b a(String str) {
        b bVar = null;
        try {
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                return null;
            }
            b bVar2 = new b();
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(str);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                mediaMetadataRetriever.release();
                bVar2.a = Integer.parseInt(strExtractMetadata);
                bVar2.b = Integer.parseInt(strExtractMetadata2);
                return bVar2;
            } catch (Exception e) {
                e = e;
                bVar = bVar2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        e.printStackTrace();
        return bVar;
    }

    public static b a(FileDescriptor fileDescriptor) {
        b bVar = null;
        if (fileDescriptor == null) {
            return null;
        }
        try {
            b bVar2 = new b();
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(fileDescriptor);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                mediaMetadataRetriever.release();
                bVar2.a = Integer.parseInt(strExtractMetadata);
                bVar2.b = Integer.parseInt(strExtractMetadata2);
                return bVar2;
            } catch (Exception e) {
                e = e;
                bVar = bVar2;
                e.printStackTrace();
                return bVar;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static b a(int i, int i2, int i3, int i4) {
        if (i == 0 || i2 == 0) {
            return null;
        }
        b bVar = new b();
        float f = (i * 1.0f) / i2;
        float f2 = i3;
        float f3 = i4;
        if (f < (1.0f * f2) / f3) {
            bVar.b = i4;
            bVar.a = (int) (f3 * f);
            return bVar;
        }
        bVar.a = i3;
        bVar.b = (int) (f2 / f);
        return bVar;
    }

    public static b a(FileDescriptor fileDescriptor, int i, int i2) {
        b bVarA = a(fileDescriptor);
        if (bVarA == null) {
            return null;
        }
        if ((bVarA.a * 1.0f) / bVarA.b < (1.0f * i) / i2) {
            bVarA.b = i2;
            bVarA.a = (int) Math.ceil(r3 * r0);
            return bVarA;
        }
        bVarA.a = i;
        bVarA.b = (int) Math.ceil(r1 / r0);
        return bVarA;
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.w6.g gVar) {
        if (fVar == null) {
            return;
        }
        synchronized (fVar) {
            try {
                if (!fVar.u0() && !TextUtils.isEmpty(fVar.k0())) {
                    fVar.a(true);
                    if (fVar.l0() <= 0 && fVar.j0() <= 0) {
                        if (gVar != null && gVar.Z() == 3 && fVar.h0() == 1 && TextUtils.equals(gVar.q0(), "2")) {
                            com.smartdigimkt.l7.b.a().g(new a(fVar));
                        }
                    }
                }
            } finally {
            }
        }
    }
}
