package p237i11i;

import com.danikula.videocache.ProxyCacheException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: 丨i1丨1i.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f33532I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ExecutorService f33533IL1Iii = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f33534ILil;

    /* JADX INFO: renamed from: 丨i1丨1i.Ll丨1$ILil */
    public class ILil implements Callable {
        public ILil() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(Ll1.this.m16354lLi1LL());
        }
    }

    public boolean Ilil(int i, int i2) {
        lIiI.ILil(i >= 1);
        lIiI.ILil(i2 > 0);
        int i3 = 0;
        while (i3 < i) {
            try {
            } catch (InterruptedException e) {
                e = e;
                iILLL1.ILil("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e2) {
                e = e2;
                iILLL1.ILil("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                iILLL1.m16358lLi1LL("Error pinging server (attempt: " + i3 + ", timeout: " + i2 + "). ");
            }
            if (((Boolean) this.f33533IL1Iii.submit(new ILil()).get(i2, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i3++;
            i2 *= 2;
        }
        String str = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i3), Integer.valueOf(i2 / 2), ILil());
        iILLL1.ILil(str, new ProxyCacheException(str));
        return false;
    }

    public final String I1I() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f33534ILil, Integer.valueOf(this.f33532I1I), "ping");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m16352IL(String str) {
        return "ping".equals(str);
    }

    public Ll1(String str, int i) {
        this.f33534ILil = (String) lIiI.m16359IL(str);
        this.f33532I1I = i;
    }

    public final List ILil() {
        try {
            return ProxySelector.getDefault().select(new URI(I1I()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m16353iILLL1(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m16354lLi1LL() {
        C3801il c3801il = new C3801il(I1I(), null, null);
        try {
            try {
                byte[] bytes = "ping ok".getBytes();
                c3801il.IL1Iii(0L);
                byte[] bArr = new byte[bytes.length];
                c3801il.read(bArr);
                boolean zEquals = Arrays.equals(bytes, bArr);
                iILLL1.m16356IL("Ping response: `" + new String(bArr) + "`, pinged? " + zEquals);
                return zEquals;
            } catch (ProxyCacheException e) {
                iILLL1.ILil("Error reading ping response", e);
                c3801il.close();
                return false;
            }
        } finally {
            c3801il.close();
        }
    }
}
