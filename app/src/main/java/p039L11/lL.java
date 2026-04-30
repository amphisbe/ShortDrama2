package p039L11;

import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p048LIl.IL1Iii;
import p073L1l.ILil;

/* JADX INFO: renamed from: L11丨.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class lL implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int I1I(InputStream inputStream, ILil iLil) {
        int attributeInt = new ExifInterface(inputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        if (attributeInt == 0) {
            return -1;
        }
        return attributeInt;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType ILil(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ImageHeaderParser.ImageType mo1305IL(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int IL1Iii(ByteBuffer byteBuffer, ILil iLil) {
        return I1I(IL1Iii.m2052iILLL1(byteBuffer), iLil);
    }
}
