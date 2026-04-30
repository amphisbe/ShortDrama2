package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p039L11.C1225lIII;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class IL1Iii {

    public class I1I implements L11I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ParcelFileDescriptorRewinder f24880IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ p073L1l.ILil f24881ILil;

        @Override // com.bumptech.glide.load.IL1Iii.L11I
        public ImageHeaderParser.ImageType IL1Iii(ImageHeaderParser imageHeaderParser) throws Throwable {
            C1225lIII c1225lIII;
            C1225lIII c1225lIII2 = null;
            try {
                c1225lIII = new C1225lIII(new FileInputStream(this.f24880IL1Iii.IL1Iii().getFileDescriptor()), this.f24881ILil);
            } catch (Throwable th) {
                th = th;
            }
            try {
                ImageHeaderParser.ImageType imageTypeILil = imageHeaderParser.ILil(c1225lIII);
                c1225lIII.release();
                this.f24880IL1Iii.IL1Iii();
                return imageTypeILil;
            } catch (Throwable th2) {
                th = th2;
                c1225lIII2 = c1225lIII;
                if (c1225lIII2 != null) {
                    c1225lIII2.release();
                }
                this.f24880IL1Iii.IL1Iii();
                throw th;
            }
        }

        public I1I(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, p073L1l.ILil iLil) {
            this.f24880IL1Iii = parcelFileDescriptorRewinder;
            this.f24881ILil = iLil;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0177IL1Iii implements L11I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ InputStream f24882IL1Iii;

        public C0177IL1Iii(InputStream inputStream) {
            this.f24882IL1Iii = inputStream;
        }

        @Override // com.bumptech.glide.load.IL1Iii.L11I
        public ImageHeaderParser.ImageType IL1Iii(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.ILil(this.f24882IL1Iii);
            } finally {
                this.f24882IL1Iii.reset();
            }
        }
    }

    public class ILil implements L11I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ByteBuffer f24883IL1Iii;

        public ILil(ByteBuffer byteBuffer) {
            this.f24883IL1Iii = byteBuffer;
        }

        @Override // com.bumptech.glide.load.IL1Iii.L11I
        public ImageHeaderParser.ImageType IL1Iii(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo1305IL(this.f24883IL1Iii);
            } finally {
                p048LIl.IL1Iii.m2051IL(this.f24883IL1Iii);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.IL1Iii$I丨L, reason: invalid class name */
    public class IL implements IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ByteBuffer f24884IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ p073L1l.ILil f24885ILil;

        public IL(ByteBuffer byteBuffer, p073L1l.ILil iLil) {
            this.f24884IL1Iii = byteBuffer;
            this.f24885ILil = iLil;
        }

        @Override // com.bumptech.glide.load.IL1Iii.IiL
        public int IL1Iii(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.IL1Iii(this.f24884IL1Iii, this.f24885ILil);
            } finally {
                p048LIl.IL1Iii.m2051IL(this.f24884IL1Iii);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.IL1Iii$I丨iL, reason: invalid class name */
    public interface IiL {
        int IL1Iii(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public interface L11I {
        ImageHeaderParser.ImageType IL1Iii(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.IL1Iii$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ParcelFileDescriptorRewinder f24886IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ p073L1l.ILil f24887ILil;

        @Override // com.bumptech.glide.load.IL1Iii.IiL
        public int IL1Iii(ImageHeaderParser imageHeaderParser) throws Throwable {
            C1225lIII c1225lIII;
            C1225lIII c1225lIII2 = null;
            try {
                c1225lIII = new C1225lIII(new FileInputStream(this.f24886IL1Iii.IL1Iii().getFileDescriptor()), this.f24887ILil);
            } catch (Throwable th) {
                th = th;
            }
            try {
                int iI1I = imageHeaderParser.I1I(c1225lIII, this.f24887ILil);
                c1225lIII.release();
                this.f24886IL1Iii.IL1Iii();
                return iI1I;
            } catch (Throwable th2) {
                th = th2;
                c1225lIII2 = c1225lIII;
                if (c1225lIII2 != null) {
                    c1225lIII2.release();
                }
                this.f24886IL1Iii.IL1Iii();
                throw th;
            }
        }

        public iILLL1(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, p073L1l.ILil iLil) {
            this.f24886IL1Iii = parcelFileDescriptorRewinder;
            this.f24887ILil = iLil;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.IL1Iii$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ InputStream f24888IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ p073L1l.ILil f24889ILil;

        public lLi1LL(InputStream inputStream, p073L1l.ILil iLil) {
            this.f24888IL1Iii = inputStream;
            this.f24889ILil = iLil;
        }

        @Override // com.bumptech.glide.load.IL1Iii.IiL
        public int IL1Iii(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.I1I(this.f24888IL1Iii, this.f24889ILil);
            } finally {
                this.f24888IL1Iii.reset();
            }
        }
    }

    public static int I1I(List list, ByteBuffer byteBuffer, p073L1l.ILil iLil) {
        if (byteBuffer == null) {
            return -1;
        }
        return m4227IL(list, new IL(byteBuffer, iLil));
    }

    public static int IL1Iii(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, p073L1l.ILil iLil) {
        return m4227IL(list, new iILLL1(parcelFileDescriptorRewinder, iLil));
    }

    public static int ILil(List list, InputStream inputStream, p073L1l.ILil iLil) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C1225lIII(inputStream, iLil);
        }
        inputStream.mark(5242880);
        return m4227IL(list, new lLi1LL(inputStream, iLil));
    }

    public static ImageHeaderParser.ImageType Ilil(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, p073L1l.ILil iLil) {
        return m4228IiL(list, new I1I(parcelFileDescriptorRewinder, iLil));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static ImageHeaderParser.ImageType m4229iILLL1(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m4228IiL(list, new ILil(byteBuffer));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ImageHeaderParser.ImageType m4230lLi1LL(List list, InputStream inputStream, p073L1l.ILil iLil) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C1225lIII(inputStream, iLil);
        }
        inputStream.mark(5242880);
        return m4228IiL(list, new C0177IL1Iii(inputStream));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m4227IL(List list, IiL iiL) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iIL1Iii = iiL.IL1Iii((ImageHeaderParser) list.get(i));
            if (iIL1Iii != -1) {
                return iIL1Iii;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static ImageHeaderParser.ImageType m4228IiL(List list, L11I l11i) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType imageTypeIL1Iii = l11i.IL1Iii((ImageHeaderParser) list.get(i));
            if (imageTypeIL1Iii != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeIL1Iii;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
