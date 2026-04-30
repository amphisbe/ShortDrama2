package com.smartdigimkt.n4;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface h {

    public interface a {
        h a();
    }

    int a(byte[] bArr, int i, int i2) throws IOException;

    long a(k kVar) throws IOException;

    @Nullable
    Uri c();

    void close() throws IOException;
}
