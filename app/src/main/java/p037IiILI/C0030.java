package p037IiILI;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: renamed from: I丨丨iILI.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C0030 implements iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f22011I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final FileChannel f22012IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f22013ILil;

    @Override // p037IiILI.iIlLiL
    public final long zza() {
        return this.f22011I1I;
    }

    @Override // p037IiILI.iIlLiL
    public final void zzb(MessageDigest[] messageDigestArr, long j, int i) throws IOException {
        MappedByteBuffer map = this.f22012IL1Iii.map(FileChannel.MapMode.READ_ONLY, this.f22013ILil + j, i);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    public C0030(FileChannel fileChannel, long j, long j2) {
        this.f22012IL1Iii = fileChannel;
        this.f22013ILil = j;
        this.f22011I1I = j2;
    }
}
