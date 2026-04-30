package com.thinkup.core.common.no.n;

import android.os.Build;
import com.thinkup.core.common.no.n.o.AnonymousClass1;
import com.thinkup.core.common.no.n.o.AnonymousClass2;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class nm {
    static final Logger o = Logger.getLogger(nm.class.getName());

    /* JADX INFO: renamed from: com.thinkup.core.common.no.n.nm$1, reason: invalid class name */
    public class AnonymousClass1 implements oom, AutoCloseable {
        final /* synthetic */ OutputStream m;
        final /* synthetic */ om0 o;

        @Override // com.thinkup.core.common.no.n.oom
        public final void o(n nVar, long j) throws IOException {
            omo.o(nVar.n, 0L, j);
            while (j > 0) {
                this.o.on();
                o0n o0nVar = nVar.m;
                int iMin = (int) Math.min(j, o0nVar.oo - o0nVar.o0);
                this.m.write(o0nVar.n, o0nVar.o0, iMin);
                int i = o0nVar.o0 + iMin;
                o0nVar.o0 = i;
                long j2 = iMin;
                j -= j2;
                nVar.n -= j2;
                if (i == o0nVar.oo) {
                    nVar.m = o0nVar.n();
                    oo0.o(o0nVar);
                }
            }
        }

        public AnonymousClass1(om0 om0Var, OutputStream outputStream) {
            this.o = om0Var;
            this.m = outputStream;
        }

        @Override // com.thinkup.core.common.no.n.oom, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.m.close();
        }

        @Override // com.thinkup.core.common.no.n.oom, java.io.Flushable
        public final void flush() throws IOException {
            this.m.flush();
        }

        public final String toString() {
            return "sink(" + this.m + ")";
        }

        @Override // com.thinkup.core.common.no.n.oom
        public final om0 o() {
            return this.o;
        }
    }

    /* JADX INFO: renamed from: com.thinkup.core.common.no.n.nm$2, reason: invalid class name */
    public class AnonymousClass2 implements oon, AutoCloseable {
        final /* synthetic */ InputStream m;
        final /* synthetic */ om0 o;

        public AnonymousClass2(om0 om0Var, InputStream inputStream) {
            this.o = om0Var;
            this.m = inputStream;
        }

        @Override // com.thinkup.core.common.no.n.oon
        public final long a_(n nVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.o.on();
                o0n o0nVarOn = nVar.on(1);
                int i = this.m.read(o0nVarOn.n, o0nVarOn.oo, (int) Math.min(j, 8192 - o0nVarOn.oo));
                if (i == -1) {
                    return -1L;
                }
                o0nVarOn.oo += i;
                long j2 = i;
                nVar.n += j2;
                return j2;
            } catch (AssertionError e) {
                if (nm.o(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // com.thinkup.core.common.no.n.oon, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.m.close();
        }

        @Override // com.thinkup.core.common.no.n.oon
        public final om0 o() {
            return this.o;
        }

        public final String toString() {
            return "source(" + this.m + ")";
        }
    }

    /* JADX INFO: renamed from: com.thinkup.core.common.no.n.nm$3, reason: invalid class name */
    public class AnonymousClass3 implements oom, AutoCloseable {
        @Override // com.thinkup.core.common.no.n.oom, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // com.thinkup.core.common.no.n.oom, java.io.Flushable
        public final void flush() {
        }

        @Override // com.thinkup.core.common.no.n.oom
        public final void o(n nVar, long j) throws EOFException {
            nVar.mo(j);
        }

        @Override // com.thinkup.core.common.no.n.oom
        public final om0 o() {
            return om0.n;
        }
    }

    public static oom m(File file) {
        if (file != null) {
            return o(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static oom n(File file) {
        if (file != null) {
            return o(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static oo o(oon oonVar) {
        return new o0m(oonVar);
    }

    public static o0 o(oom oomVar) {
        return new o0o(oomVar);
    }

    private nm() {
    }

    private static oom m(Path path, OpenOption... openOptionArr) {
        if (path != null) {
            return o(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    private static o n(final Socket socket) {
        return new o() { // from class: com.thinkup.core.common.no.n.nm.4
            @Override // com.thinkup.core.common.no.n.o
            public final IOException o(IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // com.thinkup.core.common.no.n.o
            public final void o() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (nm.o(e)) {
                        nm.o.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e2) {
                    nm.o.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    private static oom o(OutputStream outputStream) {
        return o(outputStream, new om0());
    }

    private static oom o(OutputStream outputStream, om0 om0Var) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (om0Var != null) {
            return new AnonymousClass1(om0Var, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static oon m(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getInputStream() != null) {
                o oVarN = n(socket);
                return oVarN.new AnonymousClass2(o(socket.getInputStream(), oVarN));
            }
            throw new IOException("socket's input stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static oom o(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getOutputStream() != null) {
                o oVarN = n(socket);
                return oVarN.new AnonymousClass1(o(socket.getOutputStream(), oVarN));
            }
            throw new IOException("socket's output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static oon o(InputStream inputStream) {
        return o(inputStream, new om0());
    }

    private static oon o(InputStream inputStream, om0 om0Var) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (om0Var != null) {
            return new AnonymousClass2(om0Var, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static oon o(File file) {
        if (file != null) {
            return o(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    private static oon o(Path path, OpenOption... openOptionArr) {
        if (path != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                return o(Files.newInputStream(path, openOptionArr));
            }
            return o(new FileInputStream(path.toFile()));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static oom o() {
        return new AnonymousClass3();
    }

    public static boolean o(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
