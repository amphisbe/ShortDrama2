package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class MotionPhotoDescription {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f25667IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f25668ILil;

    public static final class ContainerItem {
        public final long length;
        public final String mime;
        public final long padding;
        public final String semantic;

        public ContainerItem(String str, String str2, long j, long j2) {
            this.mime = str;
            this.semantic = str2;
            this.length = j;
            this.padding = j2;
        }
    }

    public MotionPhotoMetadata IL1Iii(long j) {
        long j2;
        if (this.f25668ILil.size() < 2) {
            return null;
        }
        long j3 = j;
        long j4 = -1;
        long j5 = -1;
        long j6 = -1;
        long j7 = -1;
        boolean z = false;
        for (int size = this.f25668ILil.size() - 1; size >= 0; size--) {
            ContainerItem containerItem = (ContainerItem) this.f25668ILil.get(size);
            boolean zEquals = "video/mp4".equals(containerItem.mime) | z;
            if (size == 0) {
                j3 -= containerItem.padding;
                j2 = 0;
            } else {
                j2 = j3 - containerItem.length;
            }
            long j8 = j2;
            long j9 = j3;
            j3 = j8;
            if (!zEquals || j3 == j9) {
                z = zEquals;
            } else {
                j7 = j9 - j3;
                j6 = j3;
                z = false;
            }
            if (size == 0) {
                j4 = j3;
                j5 = j9;
            }
        }
        if (j6 == -1 || j7 == -1 || j4 == -1 || j5 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j4, j5, this.f25667IL1Iii, j6, j7);
    }

    public MotionPhotoDescription(long j, List list) {
        this.f25667IL1Iii = j;
        this.f25668ILil = list;
    }
}
