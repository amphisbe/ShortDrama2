package iI1ILI;

import com.vungle.ads.internal.protos.Sdk;
import freemarker.template.utility.UndeclaredThrowableException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Random;
import li1.L1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Serializable f29918I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f29919IL1Iii;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public ServerSocket f29921Ilil;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final iL.I1I f15177lLi1LL = iL.I1I.m10239il("freemarker.debug.server");

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Random f15176iILLL1 = new SecureRandom();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f15178IL = false;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f29920ILil = L1l.IL1Iii("freemarker.debug.port", 7011).intValue();

    /* JADX INFO: renamed from: iI1ILI.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class RunnableC1035IL1Iii implements Runnable {
        public RunnableC1035IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IL1Iii.this.m10061iILLL1();
        }
    }

    public class ILil implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Socket f15180ill;

        public ILil(Socket socket) {
            this.f15180ill = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(this.f15180ill.getOutputStream());
                ObjectInputStream objectInputStream = new ObjectInputStream(this.f15180ill.getInputStream());
                byte[] bArr = new byte[512];
                IL1Iii.f15176iILLL1.nextBytes(bArr);
                objectOutputStream.writeInt(Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);
                objectOutputStream.writeObject(bArr);
                MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                messageDigest.update(IL1Iii.this.f29919IL1Iii);
                messageDigest.update(bArr);
                if (Arrays.equals((byte[]) objectInputStream.readObject(), messageDigest.digest())) {
                    objectOutputStream.writeObject(IL1Iii.this.f29918I1I);
                } else {
                    objectOutputStream.writeObject(null);
                }
            } catch (Exception e) {
                IL1Iii.f15177lLi1LL.mo102491("Connection to " + this.f15180ill.getInetAddress().getHostAddress() + " abruply broke", e);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m10061iILLL1() {
        try {
            this.f29921Ilil = new ServerSocket(this.f29920ILil);
            while (!this.f15178IL) {
                new Thread(new ILil(this.f29921Ilil.accept())).start();
            }
        } catch (IOException e) {
            f15177lLi1LL.mo10243iILLL1("Debugger server shut down.", e);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m10062lLi1LL() {
        new Thread(new RunnableC1035IL1Iii(), "FreeMarker Debugger Server Acceptor").start();
    }

    public IL1Iii(Serializable serializable) {
        try {
            this.f29919IL1Iii = L1l.I1I("freemarker.debug.password", "").getBytes("UTF-8");
            this.f29918I1I = serializable;
        } catch (UnsupportedEncodingException e) {
            throw new UndeclaredThrowableException(e);
        }
    }
}
