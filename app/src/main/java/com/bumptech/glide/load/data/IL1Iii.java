package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL1Iii extends lIiI {
    @Override // com.bumptech.glide.load.data.IL
    public Class IL1Iii() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.lIiI
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AssetFileDescriptor mo4233lLi1LL(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return assetFileDescriptorOpenAssetFileDescriptor;
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }

    public IL1Iii(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.bumptech.glide.load.data.lIiI
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void Ilil(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }
}
