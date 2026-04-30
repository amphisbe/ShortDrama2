package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.InMobiFilesBridge;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class Dd implements InterfaceC2349p0 {
    public final byte[] a;
    public final String b;

    public Dd(String location, byte[] imageBytes) {
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        Intrinsics.checkNotNullParameter(location, "location");
        this.a = imageBytes;
        this.b = location;
    }

    @Override // com.inmobi.media.InterfaceC2349p0
    public final Object a() {
        byte[] bArr = this.a;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        Intrinsics.checkNotNull(bitmapDecodeByteArray);
        StringBuilder sb = new StringBuilder();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append(BrandSafetyUtils.a);
        String string2 = sb.toString();
        File file = new File(this.b);
        if (!file.exists()) {
            file.mkdirs();
        }
        bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, InMobiFilesBridge.fileOutputStreamCtor(new File(this.b + IOUtils.DIR_SEPARATOR_UNIX + string2)));
        Intrinsics.checkNotNullParameter("StoreProcess", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("screenshot file saved", "message");
        return this.b + IOUtils.DIR_SEPARATOR_UNIX + string2;
    }
}
