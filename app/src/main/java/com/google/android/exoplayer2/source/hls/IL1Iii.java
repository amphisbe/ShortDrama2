package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IL1Iii implements DataSource {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final byte[] f26009I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final DataSource f26010IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final byte[] f26011ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public CipherInputStream f5713IL;

    public Cipher IL1Iii() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        if (this.f5713IL != null) {
            this.f5713IL = null;
            this.f26010IL1Iii.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final Map getResponseHeaders() {
        return this.f26010IL1Iii.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final Uri getUri() {
        return this.f26010IL1Iii.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        Assertions.checkNotNull(this.f5713IL);
        int i3 = this.f5713IL.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }

    public IL1Iii(DataSource dataSource, byte[] bArr, byte[] bArr2) {
        this.f26010IL1Iii = dataSource;
        this.f26011ILil = bArr;
        this.f26009I1I = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final void addTransferListener(TransferListener transferListener) {
        Assertions.checkNotNull(transferListener);
        this.f26010IL1Iii.addTransferListener(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final long open(DataSpec dataSpec) throws IOException {
        try {
            Cipher cipherIL1Iii = IL1Iii();
            try {
                cipherIL1Iii.init(2, new SecretKeySpec(this.f26011ILil, "AES"), new IvParameterSpec(this.f26009I1I));
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.f26010IL1Iii, dataSpec);
                this.f5713IL = new CipherInputStream(dataSourceInputStream, cipherIL1Iii);
                dataSourceInputStream.open();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }
}
