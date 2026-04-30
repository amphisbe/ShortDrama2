package androidx.media3.extractor.metadata.flac;

import androidx.annotation.Nullable;
import androidx.media3.common.AbstractC1441lL;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.safedk.android.analytics.brandsafety.m;
import p016IiL.I1I;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@UnstableApi
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public final String key;
    public final String value;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.key.equals(vorbisComment.key) && this.value.equals(vorbisComment.value)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ byte[] getWrappedMetadataBytes() {
        return AbstractC1441lL.IL1Iii(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ Format getWrappedMetadataFormat() {
        return AbstractC1441lL.ILil(this);
    }

    public int hashCode() {
        return ((527 + this.key.hashCode()) * 31) + this.value.hashCode();
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void populateMediaMetadata(MediaMetadata.Builder builder) {
        String str = this.key;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numM17190lIlii = L11I.m17190lIlii(this.value);
                if (numM17190lIlii != null) {
                    builder.setTotalTrackCount(numM17190lIlii);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numM17190lIlii2 = L11I.m17190lIlii(this.value);
                if (numM17190lIlii2 != null) {
                    builder.setTotalDiscCount(numM17190lIlii2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numM17190lIlii3 = L11I.m17190lIlii(this.value);
                if (numM17190lIlii3 != null) {
                    builder.setTrackNumber(numM17190lIlii3);
                    break;
                }
                break;
            case "ALBUM":
                builder.setAlbumTitle(this.value);
                break;
            case "GENRE":
                builder.setGenre(this.value);
                break;
            case "TITLE":
                builder.setTitle(this.value);
                break;
            case "DESCRIPTION":
                builder.setDescription(this.value);
                break;
            case "DISCNUMBER":
                Integer numM17190lIlii4 = L11I.m17190lIlii(this.value);
                if (numM17190lIlii4 != null) {
                    builder.setDiscNumber(numM17190lIlii4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                builder.setAlbumArtist(this.value);
                break;
            case "ARTIST":
                builder.setArtist(this.value);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.key + m.ae + this.value;
    }

    public VorbisComment(String str, String str2) {
        this.key = I1I.m392iILLL1(str);
        this.value = str2;
    }
}
