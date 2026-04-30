package p237i11i;

import L1iI1.iILLL1;
import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import lL.Lil;
import lL.LlLI1;

/* JADX INFO: renamed from: 丨i1丨1i.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f33524I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f33525IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ExecutorService f33526ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f33527Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ServerSocket f19774IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Ll1 f19775IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final p237i11i.I1I f19776iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Thread f19777lLi1LL;

    /* JADX INFO: renamed from: 丨i1丨1i.I丨iL$I1I */
    public final class I1I implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Socket f19778ill;

        public I1I(Socket socket) {
            this.f19778ill = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            IiL.this.Lil(this.f19778ill);
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1i.I丨iL$ILil */
    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public File f33529IL1Iii;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final l1Lll.I1I f19780IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public TrustManager[] f19781iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public HostnameVerifier f19782lLi1LL;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public L1iI1.IL1Iii f33528I1I = new L1iI1.IiL(536870912);

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public L1iI1.I1I f33530ILil = new iILLL1();

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public LlLI1 f33531Ilil = new Lil();

        public final p237i11i.I1I ILil() {
            return new p237i11i.I1I(this.f33529IL1Iii, this.f33530ILil, this.f33528I1I, this.f19780IL, this.f33531Ilil, this.f19782lLi1LL, this.f19781iILLL1);
        }

        public ILil Ilil(long j) {
            this.f33528I1I = new L1iI1.IiL(j);
            return this;
        }

        public ILil(Context context) {
            this.f19780IL = l1Lll.IL.ILil(context);
            this.f33529IL1Iii = lIlii.I1I(context);
        }

        public ILil I1I(File file) {
            this.f33529IL1Iii = (File) lIiI.m16359IL(file);
            return this;
        }

        public IiL IL1Iii() {
            return new IiL(ILil());
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILil m16348IL(L1iI1.I1I i1i) {
            this.f33530ILil = (L1iI1.I1I) lIiI.m16359IL(i1i);
            return this;
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1i.I丨iL$I丨L, reason: invalid class name */
    public final class IL implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final CountDownLatch f19783ill;

        public IL(CountDownLatch countDownLatch) {
            this.f19783ill = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19783ill.countDown();
            IiL.this.m16344lIlii();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String m16347il(String str) {
        return ILL(str, true);
    }

    public IiL(p237i11i.I1I i1i) {
        this.f33525IL1Iii = new Object();
        this.f33526ILil = Executors.newFixedThreadPool(8);
        this.f33524I1I = new ConcurrentHashMap();
        this.f19776iILLL1 = (p237i11i.I1I) lIiI.m16359IL(i1i);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f19774IL = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f33527Ilil = localPort;
            ILL.IL1Iii("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new IL(countDownLatch));
            this.f19777lLi1LL = thread;
            thread.start();
            countDownLatch.await();
            this.f19775IiL = new Ll1("127.0.0.1", localPort);
            iILLL1.m16356IL("Proxy cache server started. Is it alive? " + m16340Ll1());
        } catch (IOException | InterruptedException e) {
            this.f33526ILil.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    public final String I1I(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f33527Ilil), Lil.m16351lLi1LL(str));
    }

    public String ILL(String str, boolean z) {
        if (!z || !m16343lIiI(str)) {
            return m16340Ll1() ? I1I(str) : str;
        }
        File fileM16342iILLL1 = m16342iILLL1(str);
        m16345llL1ii(fileM16342iILLL1);
        return Uri.fromFile(fileM16342iILLL1).toString();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m16337ILl(Throwable th) {
        iILLL1.I1I("HttpProxyCacheServer error", th.getMessage());
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final L11I m16339IiL(String str) {
        L11I l11i;
        synchronized (this.f33525IL1Iii) {
            try {
                l11i = (L11I) this.f33524I1I.get(str);
                if (l11i == null) {
                    l11i = new L11I(str, this.f19776iILLL1);
                    this.f33524I1I.put(str, l11i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l11i;
    }

    public final void Lil(Socket socket) {
        StringBuilder sb;
        try {
            try {
                p237i11i.IL ilI1I = p237i11i.IL.I1I(socket.getInputStream());
                String strIlil = Lil.Ilil(ilI1I.f33522IL1Iii);
                if (this.f19775IiL.m16352IL(strIlil)) {
                    this.f19775IiL.m16353iILLL1(socket);
                } else {
                    m16339IiL(strIlil).m16355IL(ilI1I, socket);
                }
                LlLI1(socket);
                iILLL1.m16356IL("Opened connections: " + m16341L11I());
            } catch (ProxyCacheException e) {
                e = e;
                m16337ILl(new ProxyCacheException("Error processing request", e));
                LlLI1(socket);
                sb = new StringBuilder();
                sb.append("Opened connections: ");
                sb.append(m16341L11I());
                iILLL1.m16356IL(sb.toString());
            } catch (SocketException unused) {
                LlLI1(socket);
                sb = new StringBuilder();
                sb.append("Opened connections: ");
                sb.append(m16341L11I());
                iILLL1.m16356IL(sb.toString());
            } catch (IOException e2) {
                e = e2;
                m16337ILl(new ProxyCacheException("Error processing request", e));
                LlLI1(socket);
                sb = new StringBuilder();
                sb.append("Opened connections: ");
                sb.append(m16341L11I());
                iILLL1.m16356IL(sb.toString());
            }
        } catch (Throwable th) {
            LlLI1(socket);
            iILLL1.m16356IL("Opened connections: " + m16341L11I());
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m16340Ll1() {
        return this.f19775IiL.Ilil(3, 70);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m16341L11I() {
        int iILil;
        synchronized (this.f33525IL1Iii) {
            try {
                Iterator it = this.f33524I1I.values().iterator();
                iILil = 0;
                while (it.hasNext()) {
                    iILil += ((L11I) it.next()).ILil();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iILil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final File m16342iILLL1(String str) {
        p237i11i.I1I i1i = this.f19776iILLL1;
        return new File(i1i.f33510IL1Iii, i1i.f33511ILil.IL1Iii(str));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m16343lIiI(String str) {
        lIiI.Ilil(str, "Url can't be null!");
        return m16342iILLL1(str).exists();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m16345llL1ii(File file) {
        try {
            this.f19776iILLL1.f33509I1I.IL1Iii(file);
        } catch (IOException e) {
            iILLL1.ILil("Error touching file " + file, e);
        }
    }

    public final void Ilil(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException | IOException unused) {
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m16338IL(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException unused) {
        }
    }

    public final void LlLI1(Socket socket) {
        Ilil(socket);
        m16346lLi1LL(socket);
        m16338IL(socket);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m16344lIlii() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f33526ILil.submit(new I1I(this.f19774IL.accept()));
            } catch (IOException e) {
                m16337ILl(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m16346lLi1LL(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e) {
            iILLL1.m16357iILLL1("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }
}
