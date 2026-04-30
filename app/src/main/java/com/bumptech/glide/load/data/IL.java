package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface IL {

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.I丨L$IL1Iii */
    public interface IL1Iii {
        void Ilil(@Nullable Object obj);

        /* JADX INFO: renamed from: l丨Li1LL */
        void mo2105lLi1LL(@NonNull Exception exc);
    }

    @NonNull
    DataSource I1I();

    @NonNull
    Class<Object> IL1Iii();

    void ILil();

    /* JADX INFO: renamed from: I丨L */
    void mo2083IL(@NonNull Priority priority, @NonNull IL1Iii iL1Iii);

    void cancel();
}
