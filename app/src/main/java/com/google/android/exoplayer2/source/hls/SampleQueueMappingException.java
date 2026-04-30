package com.google.android.exoplayer2.source.hls;

import androidx.annotation.Nullable;
import com.thinkup.core.common.n.mo;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(@Nullable String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 60);
        sb.append("Unable to bind a sample queue to TrackGroup with mime type ");
        sb.append(str);
        sb.append(mo.ono);
        super(sb.toString());
    }
}
