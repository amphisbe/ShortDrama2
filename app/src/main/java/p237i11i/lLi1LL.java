package p237i11i;

import L1iI1.ILil;
import android.text.TextUtils;
import com.danikula.videocache.ProxyCacheException;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: 丨i1丨1i.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class lLi1LL extends AbstractC3800ILl {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public ILil f33543ILL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final C3801il f19790L11I;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final ILil f19791il;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final String m16360lIlii(IL il2) {
        String strM16363IL = this.f19790L11I.m16363IL();
        boolean zIsEmpty = TextUtils.isEmpty(strM16363IL);
        long jAvailable = this.f19791il.isCompleted() ? this.f19791il.available() : this.f19790L11I.length();
        boolean z = jAvailable >= 0;
        boolean z2 = il2.f33521I1I;
        long j = z2 ? jAvailable - il2.f33523ILil : jAvailable;
        boolean z3 = z && z2;
        StringBuilder sb = new StringBuilder();
        sb.append(il2.f33521I1I ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z ? LlLI1("Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z3 ? LlLI1("Content-Range: bytes %d-%d/%d\n", Long.valueOf(il2.f33523ILil), Long.valueOf(jAvailable - 1), Long.valueOf(jAvailable)) : "");
        sb.append(zIsEmpty ? "" : LlLI1("Content-Type: %s\n", strM16363IL));
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        return sb.toString();
    }

    public final void I11li1(OutputStream outputStream, long j) throws IOException, ProxyCacheException {
        byte[] bArr = new byte[8192];
        while (true) {
            int iM16336il = m16336il(bArr, j, 8192);
            if (iM16336il == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, iM16336il);
                j += (long) iM16336il;
            }
        }
    }

    public final String LlLI1(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public void iIi1(IL il2, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m16360lIlii(il2).getBytes(StandardCharsets.UTF_8));
        long j = il2.f33523ILil;
        if (m16361llL1ii(il2)) {
            I11li1(bufferedOutputStream, j);
        } else {
            m16362lL(bufferedOutputStream, j);
        }
    }

    public void iIlLiL(ILil iLil) {
        this.f33543ILL = iLil;
    }

    @Override // p237i11i.AbstractC3800ILl
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo16333iILLL1(int i) {
        ILil iLil = this.f33543ILL;
        if (iLil != null) {
            iLil.ILil(this.f19791il.f22161ILil, this.f19790L11I.Ilil(), i);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m16361llL1ii(IL il2) {
        long length = this.f19790L11I.length();
        return (((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) && il2.f33521I1I && ((float) il2.f33523ILil) > ((float) this.f19791il.available()) + (((float) length) * 0.2f)) ? false : true;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m16362lL(OutputStream outputStream, long j) {
        C3801il c3801il = new C3801il(this.f19790L11I);
        try {
            c3801il.IL1Iii(j);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = c3801il.read(bArr);
                if (i == -1) {
                    outputStream.flush();
                    c3801il.close();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            c3801il.close();
            throw th;
        }
    }

    public lLi1LL(C3801il c3801il, ILil iLil) {
        super(c3801il, iLil);
        this.f19791il = iLil;
        this.f19790L11I = c3801il;
    }
}
