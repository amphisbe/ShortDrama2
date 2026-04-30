package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.net.URLDecoder;
import p016IiL.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DataSchemeDataSource extends BaseDataSource {
    public static final String SCHEME_DATA = "data";
    private int bytesRemaining;

    @Nullable
    private byte[] data;

    @Nullable
    private DataSpec dataSpec;
    private int readPosition;

    public DataSchemeDataSource() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        if (this.data != null) {
            this.data = null;
            transferEnded();
        }
        this.dataSpec = null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        DataSpec dataSpec = this.dataSpec;
        if (dataSpec != null) {
            return dataSpec.uri;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.bytesRemaining;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(Util.castNonNull(this.data), this.readPosition, bArr, i, iMin);
        this.readPosition += iMin;
        this.bytesRemaining -= iMin;
        bytesTransferred(iMin);
        return iMin;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        String str;
        String str2;
        transferInitializing(dataSpec);
        this.dataSpec = dataSpec;
        Uri uri = dataSpec.uri;
        String scheme = uri.getScheme();
        boolean zEquals = "data".equals(scheme);
        String strValueOf = String.valueOf(scheme);
        if (strValueOf.length() != 0) {
            str = "Unsupported scheme: ".concat(strValueOf);
        } else {
            str = new String("Unsupported scheme: ");
        }
        Assertions.checkArgument(zEquals, str);
        String[] strArrSplit = Util.split(uri.getSchemeSpecificPart(), ",");
        if (strArrSplit.length == 2) {
            String str3 = strArrSplit[1];
            if (strArrSplit[0].contains(";base64")) {
                try {
                    this.data = Base64.decode(str3, 0);
                } catch (IllegalArgumentException e) {
                    String strValueOf2 = String.valueOf(str3);
                    if (strValueOf2.length() != 0) {
                        str2 = "Error while parsing Base64 encoded string: ".concat(strValueOf2);
                    } else {
                        str2 = new String("Error while parsing Base64 encoded string: ");
                    }
                    throw ParserException.createForMalformedDataOfUnknownType(str2, e);
                }
            } else {
                this.data = Util.getUtf8Bytes(URLDecoder.decode(str3, lLi1LL.f21441IL1Iii.name()));
            }
            long j = dataSpec.position;
            byte[] bArr = this.data;
            if (j <= bArr.length) {
                int i = (int) j;
                this.readPosition = i;
                int length = bArr.length - i;
                this.bytesRemaining = length;
                long j2 = dataSpec.length;
                if (j2 != -1) {
                    this.bytesRemaining = (int) Math.min(length, j2);
                }
                transferStarted(dataSpec);
                long j3 = dataSpec.length;
                if (j3 != -1) {
                    return j3;
                }
                return this.bytesRemaining;
            }
            this.data = null;
            throw new DataSourceException(2008);
        }
        String strValueOf3 = String.valueOf(uri);
        StringBuilder sb = new StringBuilder(strValueOf3.length() + 23);
        sb.append("Unexpected URI format: ");
        sb.append(strValueOf3);
        throw ParserException.createForMalformedDataOfUnknownType(sb.toString(), null);
    }
}
