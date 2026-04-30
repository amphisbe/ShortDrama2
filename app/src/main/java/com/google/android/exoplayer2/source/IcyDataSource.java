package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IcyDataSource implements DataSource {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Listener f25898I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final DataSource f25899IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f25900ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f25901Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final byte[] f5551IL;

    public interface Listener {
        void onIcyMetadata(ParsableByteArray parsableByteArray);
    }

    public final boolean IL1Iii() throws IOException {
        if (this.f25899IL1Iii.read(this.f5551IL, 0, 1) == -1) {
            return false;
        }
        int i = (this.f5551IL[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int i4 = this.f25899IL1Iii.read(bArr, i3, i2);
            if (i4 == -1) {
                return false;
            }
            i3 += i4;
            i2 -= i4;
        }
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        if (i > 0) {
            this.f25898I1I.onIcyMetadata(new ParsableByteArray(bArr, i));
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        return this.f25899IL1Iii.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f25899IL1Iii.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f25901Ilil == 0) {
            if (!IL1Iii()) {
                return -1;
            }
            this.f25901Ilil = this.f25900ILil;
        }
        int i3 = this.f25899IL1Iii.read(bArr, i, Math.min(this.f25901Ilil, i2));
        if (i3 != -1) {
            this.f25901Ilil -= i3;
        }
        return i3;
    }

    public IcyDataSource(DataSource dataSource, int i, Listener listener) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        this.f25899IL1Iii = dataSource;
        this.f25900ILil = i;
        this.f25898I1I = listener;
        this.f5551IL = new byte[1];
        this.f25901Ilil = i;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(TransferListener transferListener) {
        Assertions.checkNotNull(transferListener);
        this.f25899IL1Iii.addTransferListener(transferListener);
    }
}
