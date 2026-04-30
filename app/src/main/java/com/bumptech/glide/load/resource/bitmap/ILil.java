package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.Ll1;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p048LIl.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface ILil {

    public static final class I1I implements ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final ParcelFileDescriptorRewinder f24917I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final p073L1l.ILil f24918IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final List f24919ILil;

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        public void IL1Iii() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        public Bitmap I1I(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f24917I1I.IL1Iii().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        public int ILil() {
            return com.bumptech.glide.load.IL1Iii.IL1Iii(this.f24919ILil, this.f24917I1I, this.f24918IL1Iii);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        /* JADX INFO: renamed from: I丨L */
        public ImageHeaderParser.ImageType mo4275IL() {
            return com.bumptech.glide.load.IL1Iii.Ilil(this.f24919ILil, this.f24917I1I, this.f24918IL1Iii);
        }

        public I1I(ParcelFileDescriptor parcelFileDescriptor, List list, p073L1l.ILil iLil) {
            this.f24918IL1Iii = (p073L1l.ILil) ILL.m2054IL(iLil);
            this.f24919ILil = (List) ILL.m2054IL(list);
            this.f24917I1I = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public static final class IL1Iii implements ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final p073L1l.ILil f24920I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ByteBuffer f24921IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final List f24922ILil;

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        public void IL1Iii() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        public int ILil() {
            return com.bumptech.glide.load.IL1Iii.I1I(this.f24922ILil, p048LIl.IL1Iii.m2051IL(this.f24921IL1Iii), this.f24920I1I);
        }

        public final InputStream Ilil() {
            return p048LIl.IL1Iii.m2052iILLL1(p048LIl.IL1Iii.m2051IL(this.f24921IL1Iii));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        /* JADX INFO: renamed from: I丨L */
        public ImageHeaderParser.ImageType mo4275IL() {
            return com.bumptech.glide.load.IL1Iii.m4229iILLL1(this.f24922ILil, p048LIl.IL1Iii.m2051IL(this.f24921IL1Iii));
        }

        public IL1Iii(ByteBuffer byteBuffer, List list, p073L1l.ILil iLil) {
            this.f24921IL1Iii = byteBuffer;
            this.f24922ILil = list;
            this.f24920I1I = iLil;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        public Bitmap I1I(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(Ilil(), null, options);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.ILil$ILil, reason: collision with other inner class name */
    public static final class C0179ILil implements ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final List f24923I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Ll1 f24924IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final p073L1l.ILil f24925ILil;

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        public Bitmap I1I(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f24924IL1Iii.IL1Iii(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        public void IL1Iii() {
            this.f24924IL1Iii.I1I();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        public int ILil() {
            return com.bumptech.glide.load.IL1Iii.ILil(this.f24923I1I, this.f24924IL1Iii.IL1Iii(), this.f24925ILil);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ILil
        /* JADX INFO: renamed from: I丨L */
        public ImageHeaderParser.ImageType mo4275IL() {
            return com.bumptech.glide.load.IL1Iii.m4230lLi1LL(this.f24923I1I, this.f24924IL1Iii.IL1Iii(), this.f24925ILil);
        }

        public C0179ILil(InputStream inputStream, List list, p073L1l.ILil iLil) {
            this.f24925ILil = (p073L1l.ILil) ILL.m2054IL(iLil);
            this.f24923I1I = (List) ILL.m2054IL(list);
            this.f24924IL1Iii = new Ll1(inputStream, iLil);
        }
    }

    @Nullable
    Bitmap I1I(BitmapFactory.Options options) throws IOException;

    void IL1Iii();

    int ILil() throws IOException;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    ImageHeaderParser.ImageType mo4275IL() throws IOException;
}
