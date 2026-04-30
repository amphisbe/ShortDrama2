package androidx.media3.container;

import androidx.annotation.Nullable;
import androidx.media3.common.AbstractC1441lL;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@UnstableApi
public final class Mp4OrientationData implements Metadata.Entry {
    public final int orientation;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Mp4OrientationData) && this.orientation == ((Mp4OrientationData) obj).orientation;
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ byte[] getWrappedMetadataBytes() {
        return AbstractC1441lL.IL1Iii(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ Format getWrappedMetadataFormat() {
        return AbstractC1441lL.ILil(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ void populateMediaMetadata(MediaMetadata.Builder builder) {
        AbstractC1441lL.I1I(this, builder);
    }

    public int hashCode() {
        return 527 + this.orientation;
    }

    public String toString() {
        return "Orientation= " + this.orientation;
    }

    public Mp4OrientationData(int i) {
        boolean z;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        } else {
            z = true;
        }
        Assertions.checkArgument(z, "Unsupported orientation");
        this.orientation = i;
    }
}
