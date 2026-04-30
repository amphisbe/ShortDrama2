package p005IIiI;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p048LIl.Ll1;
import p143l1IIi1.lL;
import p266.iILLL1;
import p266.lLi1LL;
import p286.ILL;

/* JADX INFO: renamed from: IIi丨丨I.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f21220IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p073L1l.ILil f21221ILil;

    /* JADX INFO: renamed from: IIi丨丨I.I丨iL$I1I */
    public static final class I1I implements iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IiL f21222IL1Iii;

        @Override // p266.iILLL1
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean ILil(InputStream inputStream, lLi1LL lli1ll) {
            return this.f21222IL1Iii.I1I(inputStream);
        }

        public I1I(IiL iiL) {
            this.f21222IL1Iii = iiL;
        }

        @Override // p266.iILLL1
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public lL IL1Iii(InputStream inputStream, int i, int i2, lLi1LL lli1ll) {
            return this.f21222IL1Iii.ILil(ImageDecoder.createSource(p048LIl.IL1Iii.ILil(inputStream)), i, i2, lli1ll);
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I.I丨iL$IL1Iii */
    public static final class IL1Iii implements lL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final AnimatedImageDrawable f176ill;

        @Override // p143l1IIi1.lL
        public Class IL1Iii() {
            return Drawable.class;
        }

        @Override // p143l1IIi1.lL
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f176ill;
        }

        @Override // p143l1IIi1.lL
        public int getSize() {
            return this.f176ill.getIntrinsicWidth() * this.f176ill.getIntrinsicHeight() * Ll1.m2066L11I(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // p143l1IIi1.lL
        public void recycle() {
            this.f176ill.stop();
            this.f176ill.clearAnimationCallbacks();
        }

        public IL1Iii(AnimatedImageDrawable animatedImageDrawable) {
            this.f176ill = animatedImageDrawable;
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I.I丨iL$ILil */
    public static final class ILil implements iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IiL f21223IL1Iii;

        @Override // p266.iILLL1
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean ILil(ByteBuffer byteBuffer, lLi1LL lli1ll) {
            return this.f21223IL1Iii.m240IL(byteBuffer);
        }

        public ILil(IiL iiL) {
            this.f21223IL1Iii = iiL;
        }

        @Override // p266.iILLL1
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public lL IL1Iii(ByteBuffer byteBuffer, int i, int i2, lLi1LL lli1ll) {
            return this.f21223IL1Iii.ILil(ImageDecoder.createSource(byteBuffer), i, i2, lli1ll);
        }
    }

    public static iILLL1 IL1Iii(List list, p073L1l.ILil iLil) {
        return new ILil(new IiL(list, iLil));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static iILLL1 m239lLi1LL(List list, p073L1l.ILil iLil) {
        return new I1I(new IiL(list, iLil));
    }

    public boolean I1I(InputStream inputStream) {
        return Ilil(com.bumptech.glide.load.IL1Iii.m4230lLi1LL(this.f21220IL1Iii, inputStream, this.f21221ILil));
    }

    public lL ILil(ImageDecoder.Source source, int i, int i2, lLi1LL lli1ll) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new ILL(i, i2, lli1ll));
        if (p005IIiI.IL1Iii.IL1Iii(drawableDecodeDrawable)) {
            return new IL1Iii(p005IIiI.ILil.IL1Iii(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    public final boolean Ilil(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m240IL(ByteBuffer byteBuffer) {
        return Ilil(com.bumptech.glide.load.IL1Iii.m4229iILLL1(this.f21220IL1Iii, byteBuffer));
    }

    public IiL(List list, p073L1l.ILil iLil) {
        this.f21220IL1Iii = list;
        this.f21221ILil = iLil;
    }
}
