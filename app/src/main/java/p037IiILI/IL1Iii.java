package p037IiILI;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IL1Iii implements iIlLiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ByteBuffer f21988IL1Iii;

    @Override // p037IiILI.iIlLiL
    public final long zza() {
        return this.f21988IL1Iii.capacity();
    }

    @Override // p037IiILI.iIlLiL
    public final void zzb(MessageDigest[] messageDigestArr, long j, int i) {
        ByteBuffer byteBufferSlice;
        synchronized (this.f21988IL1Iii) {
            int i2 = (int) j;
            this.f21988IL1Iii.position(i2);
            this.f21988IL1Iii.limit(i2 + i);
            byteBufferSlice = this.f21988IL1Iii.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    public IL1Iii(ByteBuffer byteBuffer) {
        this.f21988IL1Iii = byteBuffer.slice();
    }
}
