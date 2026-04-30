package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.data.lLi1LL;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ParcelFileDescriptorRewinder implements lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final InternalRewinder f24894IL1Iii;

    public static final class IL1Iii implements lLi1LL.IL1Iii {
        @Override // com.bumptech.glide.load.data.lLi1LL.IL1Iii
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public lLi1LL ILil(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.data.lLi1LL.IL1Iii
        public Class IL1Iii() {
            return ParcelFileDescriptor.class;
        }
    }

    @RequiresApi(21)
    public static final class InternalRewinder {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ParcelFileDescriptor f24895IL1Iii;

        public ParcelFileDescriptor rewind() throws IOException {
            try {
                Os.lseek(this.f24895IL1Iii.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f24895IL1Iii;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f24895IL1Iii = parcelFileDescriptor;
        }
    }

    @Override // com.bumptech.glide.load.data.lLi1LL
    public void ILil() {
    }

    public static boolean I1I() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.lLi1LL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ParcelFileDescriptor IL1Iii() {
        return this.f24894IL1Iii.rewind();
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f24894IL1Iii = new InternalRewinder(parcelFileDescriptor);
    }
}
