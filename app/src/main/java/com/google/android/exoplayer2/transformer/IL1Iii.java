package com.google.android.exoplayer2.transformer;

import android.util.SparseIntArray;
import android.util.SparseLongArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.transformer.Muxer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final long f26235ILL = Util.msToUs(500);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Muxer f26237IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Muxer.Factory f26238ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f26239Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f6006IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f6008iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f6009lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long f6010il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final SparseIntArray f26236I1I = new SparseIntArray();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final SparseLongArray f6005IL = new SparseLongArray();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f6007L11I = -2;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m5390lLi1LL(boolean z) {
        this.f6006IiL = false;
        this.f26237IL1Iii.IL1Iii(z);
    }

    public void I1I(int i) {
        this.f26236I1I.delete(i);
        this.f6005IL.delete(i);
    }

    public void IL1Iii(Format format) {
        Assertions.checkState(this.f6009lLi1LL > 0, "All tracks should be registered before the formats are added.");
        Assertions.checkState(this.f6008iILLL1 < this.f6009lLi1LL, "All track formats have already been added.");
        String str = format.sampleMimeType;
        boolean z = MimeTypes.isAudio(str) || MimeTypes.isVideo(str);
        String strValueOf = String.valueOf(str);
        Assertions.checkState(z, strValueOf.length() != 0 ? "Unsupported track format: ".concat(strValueOf) : new String("Unsupported track format: "));
        int trackType = MimeTypes.getTrackType(str);
        boolean z2 = this.f26236I1I.get(trackType, -1) == -1;
        StringBuilder sb = new StringBuilder(44);
        sb.append("There is already a track of type ");
        sb.append(trackType);
        Assertions.checkState(z2, sb.toString());
        this.f26236I1I.put(trackType, this.f26237IL1Iii.I1I(format));
        this.f6005IL.put(trackType, 0L);
        int i = this.f6008iILLL1 + 1;
        this.f6008iILLL1 = i;
        if (i == this.f6009lLi1LL) {
            this.f6006IiL = true;
        }
    }

    public final boolean ILil(int i) {
        long j = this.f6005IL.get(i, -9223372036854775807L);
        Assertions.checkState(j != -9223372036854775807L);
        if (!this.f6006IiL) {
            return false;
        }
        if (this.f6005IL.size() == 1) {
            return true;
        }
        if (i != this.f6007L11I) {
            this.f6010il = Util.minValue(this.f6005IL);
        }
        return j - this.f6010il <= f26235ILL;
    }

    public void Ilil() {
        Assertions.checkState(this.f6008iILLL1 == 0, "Tracks cannot be registered after track formats have been added.");
        this.f6009lLi1LL++;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m5387IL() {
        return this.f6009lLi1LL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m5388IiL(int i, ByteBuffer byteBuffer, boolean z, long j) {
        int i2 = this.f26236I1I.get(i, -1);
        boolean z2 = i2 != -1;
        StringBuilder sb = new StringBuilder(68);
        sb.append("Could not write sample because there is no track of type ");
        sb.append(i);
        Assertions.checkState(z2, sb.toString());
        if (!ILil(i)) {
            return false;
        }
        if (byteBuffer == null) {
            return true;
        }
        this.f26237IL1Iii.ILil(i2, byteBuffer, z, j);
        this.f6005IL.put(i, j);
        this.f6007L11I = i;
        return true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m5389iILLL1(String str) {
        return this.f26238ILil.supportsSampleMimeType(str, this.f26239Ilil);
    }

    public IL1Iii(Muxer muxer, Muxer.Factory factory, String str) {
        this.f26237IL1Iii = muxer;
        this.f26238ILil = factory;
        this.f26239Ilil = str;
    }
}
