package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LinkedHashMap f26012IL1Iii;

    public class IL1Iii extends LinkedHashMap {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f5714ill;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(ILil iLil, int i, float f, boolean z, int i2) {
            super(i, f, z);
            this.f5714ill = i2;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            if (size() > this.f5714ill) {
                return true;
            }
            return false;
        }
    }

    public byte[] I1I(Uri uri) {
        return (byte[]) this.f26012IL1Iii.remove(Assertions.checkNotNull(uri));
    }

    public byte[] IL1Iii(Uri uri) {
        if (uri == null) {
            return null;
        }
        return (byte[]) this.f26012IL1Iii.get(uri);
    }

    public byte[] ILil(Uri uri, byte[] bArr) {
        return (byte[]) this.f26012IL1Iii.put((Uri) Assertions.checkNotNull(uri), (byte[]) Assertions.checkNotNull(bArr));
    }

    public ILil(int i) {
        this.f26012IL1Iii = new IL1Iii(this, i + 1, 1.0f, false, i);
    }
}
