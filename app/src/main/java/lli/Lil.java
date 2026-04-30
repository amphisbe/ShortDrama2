package Lli;

import Lli.LlLI1;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Lil extends LlLI1 {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final byte[] f23242Lil = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f2208ILl;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final long m2664ILl(byte[] bArr) {
        int i;
        byte b = bArr[0];
        int i2 = b & 255;
        int i3 = b & 3;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1 && i3 != 2) {
                i = bArr[1] & 63;
            }
        } else {
            i = 1;
        }
        int i4 = i2 >> 3;
        int i5 = i4 & 3;
        return ((long) i) * ((long) (i4 >= 16 ? 2500 << i5 : i4 >= 12 ? 10000 << (i4 & 1) : i5 == 3 ? 60000 : 10000 << i5));
    }

    @Override // Lli.LlLI1
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean mo2666L11I(ParsableByteArray parsableByteArray, long j, LlLI1.ILil iLil) {
        if (this.f2208ILl) {
            Assertions.checkNotNull(iLil.f23248IL1Iii);
            boolean z = parsableByteArray.readInt() == 1332770163;
            parsableByteArray.setPosition(0);
            return z;
        }
        byte[] bArrCopyOf = Arrays.copyOf(parsableByteArray.getData(), parsableByteArray.limit());
        iLil.f23248IL1Iii = new Format.Builder().setSampleMimeType("audio/opus").setChannelCount(OpusUtil.getChannelCount(bArrCopyOf)).setSampleRate(48000).setInitializationData(OpusUtil.buildInitializationData(bArrCopyOf)).build();
        this.f2208ILl = true;
        return true;
    }

    public static boolean Lil(ParsableByteArray parsableByteArray) {
        int iBytesLeft = parsableByteArray.bytesLeft();
        byte[] bArr = f23242Lil;
        if (iBytesLeft < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        parsableByteArray.readBytes(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // Lli.LlLI1
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void mo2665Ll1(boolean z) {
        super.mo2665Ll1(z);
        if (z) {
            this.f2208ILl = false;
        }
    }

    @Override // Lli.LlLI1
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long mo2667lLi1LL(ParsableByteArray parsableByteArray) {
        return I1I(m2664ILl(parsableByteArray.getData()));
    }
}
