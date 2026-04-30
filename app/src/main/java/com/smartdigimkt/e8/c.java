package com.smartdigimkt.e8;

import com.smartdigimkt.d8.c;
import com.smartdigimkt.l7.d;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class c {
    private static final int g = 0;
    private static final int h = 7;
    private String b;
    private int c;
    protected Socket d;
    private final String a = getClass().getSimpleName();
    private byte[] e = null;
    private final byte[] f = new byte[1];

    public class a extends d {
        final /* synthetic */ com.smartdigimkt.d8.c j0;
        final /* synthetic */ c.a k0;

        public a(com.smartdigimkt.d8.c cVar, c.a aVar) {
            this.j0 = cVar;
            this.k0 = aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
        @Override // com.smartdigimkt.l7.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void d() {
            /*
                r6 = this;
                com.smartdigimkt.e8.c r0 = com.smartdigimkt.e8.c.this     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                com.smartdigimkt.d8.c r1 = r6.j0     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                com.smartdigimkt.e8.c.a(r0, r1)     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                com.smartdigimkt.e8.c r0 = com.smartdigimkt.e8.c.this     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                com.smartdigimkt.d8.c r1 = r6.j0     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                com.smartdigimkt.d8.c$a r2 = r6.k0     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                r0.a(r1, r2)     // Catch: java.lang.Throwable -> L11 java.net.SocketException -> L13
                return
            L11:
                r0 = move-exception
                goto L46
            L13:
                r0 = move-exception
                com.smartdigimkt.e8.c r1 = com.smartdigimkt.e8.c.this
                com.smartdigimkt.e8.c.a(r1)
                r0.getMessage()
                com.smartdigimkt.d8.c r1 = r6.j0
                r1.toString()
                com.smartdigimkt.e8.c r1 = com.smartdigimkt.e8.c.this
                com.smartdigimkt.e8.c.b(r1)
                com.smartdigimkt.e8.c r1 = com.smartdigimkt.e8.c.this     // Catch: java.lang.Throwable -> L37
                com.smartdigimkt.d8.c r2 = r6.j0     // Catch: java.lang.Throwable -> L37
                com.smartdigimkt.e8.c.a(r1, r2)     // Catch: java.lang.Throwable -> L37
                com.smartdigimkt.e8.c r1 = com.smartdigimkt.e8.c.this     // Catch: java.lang.Throwable -> L37
                com.smartdigimkt.d8.c r2 = r6.j0     // Catch: java.lang.Throwable -> L37
                com.smartdigimkt.d8.c$a r3 = r6.k0     // Catch: java.lang.Throwable -> L37
                r1.a(r2, r3)     // Catch: java.lang.Throwable -> L37
                goto L77
            L37:
                r1 = move-exception
                com.smartdigimkt.e8.c r2 = com.smartdigimkt.e8.c.this
                com.smartdigimkt.e8.c.a(r2)
                r0.getMessage()
                com.smartdigimkt.d8.c r0 = r6.j0
                r0.toString()
                r0 = r1
            L46:
                com.smartdigimkt.e8.c r1 = com.smartdigimkt.e8.c.this
                com.smartdigimkt.e8.c.a(r1)
                r0.toString()
                com.smartdigimkt.d8.c r1 = r6.j0
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r0)
                java.lang.String r3 = ""
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                com.smartdigimkt.e8.c r4 = com.smartdigimkt.e8.c.this
                java.lang.String r4 = com.smartdigimkt.e8.c.c(r4)
                com.smartdigimkt.e8.c r5 = com.smartdigimkt.e8.c.this
                int r5 = com.smartdigimkt.e8.c.d(r5)
                r1.a(r3, r2, r4, r5)
                com.smartdigimkt.d8.c$a r1 = r6.k0
                if (r1 == 0) goto L77
                r1.a(r0)
            L77:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.e8.c.a.d():void");
        }
    }

    public abstract void a(com.smartdigimkt.d8.c cVar, c.a aVar) throws Exception;

    private boolean b() {
        Socket socket = this.d;
        return (socket == null || !socket.isConnected() || this.d.isClosed()) ? false : true;
    }

    private void a(com.smartdigimkt.d8.c cVar) throws Exception {
        synchronized (this) {
            try {
                if (this.d == null) {
                    Socket socket = new Socket();
                    this.d = socket;
                    socket.setSoTimeout(60000);
                }
                com.smartdigimkt.f8.b bVarG = cVar.g();
                if (bVarG != null) {
                    this.b = bVarG.a();
                    this.c = bVarG.b();
                    this.d.connect(new InetSocketAddress(this.b, this.c), 30000);
                } else {
                    throw new IllegalArgumentException("The domain must not can be null or empty.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(com.smartdigimkt.d8.c cVar, c.a aVar) {
        a aVar2 = new a(cVar, aVar);
        if (cVar.a() == 6) {
            com.smartdigimkt.l7.b.a().a((d) aVar2, 2);
        } else {
            com.smartdigimkt.l7.b.a().a((d) aVar2, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(com.smartdigimkt.d8.c cVar) throws Exception {
        try {
            if (!b()) {
                a(cVar);
            }
            byte[] bArrC = cVar.c();
            if (bArrC != null) {
                int length = bArrC.length;
                if (bArrC.length == 0) {
                    return;
                }
                int i = length + 7;
                byte[] bArr = this.e;
                if (bArr == null || bArr.length < i) {
                    this.e = new byte[i];
                }
                byte[] bArr2 = this.e;
                bArr2[0] = 0;
                bArr2[1] = (byte) cVar.d();
                this.e[2] = (byte) cVar.a();
                byte[] bArr3 = this.e;
                bArr3[3] = (byte) ((length >>> 24) & 255);
                bArr3[4] = (byte) ((length >>> 16) & 255);
                bArr3[5] = (byte) ((length >>> 8) & 255);
                bArr3[6] = (byte) (length & 255);
                System.arraycopy(bArrC, 0, bArr3, 7, bArrC.length);
                OutputStream outputStream = this.d.getOutputStream();
                outputStream.write(this.e, 0, i);
                outputStream.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        synchronized (this) {
            try {
                Socket socket = this.d;
                if (socket != null) {
                    socket.close();
                    this.d = null;
                }
            } catch (Exception unused) {
            }
        }
    }

    public int a(InputStream inputStream) throws Exception {
        if (inputStream.read(this.f, 0, 1) != -1) {
            byte[] bArr = this.f;
            byte b = bArr[0];
            bArr[0] = 0;
            return b;
        }
        throw new SocketException("Socket.InputStream read length = -1!");
    }
}
