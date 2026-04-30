package com.smartdigimkt.n4;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class e implements h {
    private final ContentResolver b;
    private final a0<? super e> c;
    private Uri d;
    private AssetFileDescriptor e;
    private FileInputStream f;
    private long g;
    private boolean h;

    public e(Context context) {
        this(context, null);
    }

    @Override // com.smartdigimkt.n4.h
    public long a(k kVar) throws a {
        try {
            Uri uri = kVar.a;
            this.d = uri;
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.b.openAssetFileDescriptor(uri, "r");
            this.e = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: " + this.d);
            }
            this.f = new FileInputStream(this.e.getFileDescriptor());
            long startOffset = this.e.getStartOffset();
            long jSkip = this.f.skip(kVar.d + startOffset) - startOffset;
            if (jSkip != kVar.d) {
                throw new EOFException();
            }
            long j = kVar.e;
            long jPosition = -1;
            if (j != -1) {
                this.g = j;
            } else {
                long length = this.e.getLength();
                if (length == -1) {
                    FileChannel channel = this.f.getChannel();
                    long size = channel.size();
                    if (size != 0) {
                        jPosition = size - channel.position();
                    }
                    this.g = jPosition;
                } else {
                    this.g = length - jSkip;
                }
            }
            this.h = true;
            a0<? super e> a0Var = this.c;
            if (a0Var != null) {
                a0Var.a(this, kVar);
            }
            return this.g;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.smartdigimkt.n4.h
    public void close() throws a {
        this.d = null;
        try {
            try {
                FileInputStream fileInputStream = this.f;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.e;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new a(e);
                    }
                } finally {
                    this.e = null;
                    if (this.h) {
                        this.h = false;
                        a0<? super e> a0Var = this.c;
                        if (a0Var != null) {
                            a0Var.a(this);
                        }
                    }
                }
            } catch (IOException e2) {
                throw new a(e2);
            }
        } catch (Throwable th) {
            this.f = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.e;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.e = null;
                    if (this.h) {
                        this.h = false;
                        a0<? super e> a0Var2 = this.c;
                        if (a0Var2 != null) {
                            a0Var2.a(this);
                        }
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new a(e3);
                }
            } finally {
                this.e = null;
                if (this.h) {
                    this.h = false;
                    a0<? super e> a0Var3 = this.c;
                    if (a0Var3 != null) {
                        a0Var3.a(this);
                    }
                }
            }
        }
    }

    public static class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public e(Context context, a0<? super e> a0Var) {
        this.b = context.getContentResolver();
        this.c = a0Var;
    }

    @Override // com.smartdigimkt.n4.h
    public Uri c() {
        return this.d;
    }

    @Override // com.smartdigimkt.n4.h
    public int a(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.g;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new a(e);
            }
        }
        int i3 = this.f.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.g == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j2 = this.g;
        if (j2 != -1) {
            this.g = j2 - ((long) i3);
        }
        a0<? super e> a0Var = this.c;
        if (a0Var != null) {
            a0Var.a(this, i3);
        }
        return i3;
    }
}
