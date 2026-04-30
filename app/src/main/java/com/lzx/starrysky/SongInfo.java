package com.lzx.starrysky;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.IL1Iii;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lzx.starrysky.utils.CommExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Parcelize
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GBw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012(\b\u0002\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010<\u001a\u00020+H\u0014J\u0013\u0010=\u001a\u00020\f2\b\u0010>\u001a\u0004\u0018\u00010+H\u0096\u0002J\b\u0010?\u001a\u00020@H\u0016J\u0006\u0010A\u001a\u00020@J\u0016\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020@R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R:\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R \u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b4\u0010-\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u00109\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010/\"\u0004\b;\u00101¨\u0006H"}, d2 = {"Lcom/lzx/starrysky/SongInfo;", "Landroid/os/Parcelable;", "", "songId", "", "songUrl", "songName", "artist", "songCover", "duration", "", "decode", "", "headData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLjava/util/HashMap;)V", "getSongId", "()Ljava/lang/String;", "setSongId", "(Ljava/lang/String;)V", "getSongUrl", "setSongUrl", "getSongName", "setSongName", "getArtist", "setArtist", "getSongCover", "setSongCover", "getDuration", "()J", "setDuration", "(J)V", "getDecode", "()Z", "setDecode", "(Z)V", "getHeadData", "()Ljava/util/HashMap;", "setHeadData", "(Ljava/util/HashMap;)V", "objectValue", "", "getObjectValue$annotations", "()V", "getObjectValue", "()Ljava/lang/Object;", "setObjectValue", "(Ljava/lang/Object;)V", "coverBitmap", "Landroid/graphics/Bitmap;", "getCoverBitmap$annotations", "getCoverBitmap", "()Landroid/graphics/Bitmap;", "setCoverBitmap", "(Landroid/graphics/Bitmap;)V", ViewHierarchyConstants.TAG_KEY, "getTag", "setTag", "clone", "equals", "other", "hashCode", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongInfo implements Parcelable, Cloneable {

    @NotNull
    private String artist;

    @Nullable
    private Bitmap coverBitmap;
    private boolean decode;
    private long duration;

    @Nullable
    private HashMap<String, String> headData;

    @NotNull
    private Object objectValue;

    @NotNull
    private String songCover;

    @NotNull
    private String songId;

    @NotNull
    private String songName;

    @NotNull
    private String songUrl;

    @Nullable
    private Object tag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<SongInfo> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lcom/lzx/starrysky/SongInfo$Companion;", "", "<init>", "()V", "create", "Lcom/lzx/starrysky/SongInfo;", "url", "", "id", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final SongInfo create(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            SongInfo songInfo = new SongInfo(null, null, null, null, null, 0L, false, null, 255, null);
            songInfo.setSongId(CommExtKt.md5(url));
            songInfo.setSongUrl(url);
            return songInfo;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final SongInfo create(@NotNull String id, @NotNull String url) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(url, "url");
            SongInfo songInfo = new SongInfo(null, null, null, null, null, 0L, false, null, 255, null);
            songInfo.setSongId(id);
            songInfo.setSongUrl(url);
            return songInfo;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SongInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SongInfo createFromParcel(Parcel parcel) {
            HashMap map;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            long j = parcel.readLong();
            boolean z = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                map = null;
            } else {
                int i = parcel.readInt();
                map = new HashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    map.put(parcel.readString(), parcel.readString());
                }
            }
            return new SongInfo(string, string2, string3, string4, string5, j, z, map);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SongInfo[] newArray(int i) {
            return new SongInfo[i];
        }
    }

    public SongInfo() {
        this(null, null, null, null, null, 0L, false, null, 255, null);
    }

    @JvmStatic
    @NotNull
    public static final SongInfo create(@NotNull String str) {
        return INSTANCE.create(str);
    }

    public static /* synthetic */ void getCoverBitmap$annotations() {
    }

    public static /* synthetic */ void getObjectValue$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(SongInfo.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.lzx.starrysky.SongInfo");
        SongInfo songInfo = (SongInfo) other;
        return Intrinsics.areEqual(this.songId, songInfo.songId) && Intrinsics.areEqual(this.songUrl, songInfo.songUrl) && Intrinsics.areEqual(this.songName, songInfo.songName) && Intrinsics.areEqual(this.artist, songInfo.artist) && Intrinsics.areEqual(this.songCover, songInfo.songCover) && this.duration == songInfo.duration && this.decode == songInfo.decode && Intrinsics.areEqual(this.headData, songInfo.headData) && Intrinsics.areEqual(this.objectValue, songInfo.objectValue);
    }

    public SongInfo(@NotNull String songId, @NotNull String songUrl, @NotNull String songName, @NotNull String artist, @NotNull String songCover, long j, boolean z, @Nullable HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(songId, "songId");
        Intrinsics.checkNotNullParameter(songUrl, "songUrl");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(songCover, "songCover");
        this.songId = songId;
        this.songUrl = songUrl;
        this.songName = songName;
        this.artist = artist;
        this.songCover = songCover;
        this.duration = j;
        this.decode = z;
        this.headData = map;
        this.objectValue = new Object();
    }

    @JvmStatic
    @NotNull
    public static final SongInfo create(@NotNull String str, @NotNull String str2) {
        return INSTANCE.create(str, str2);
    }

    @NotNull
    public final String getArtist() {
        return this.artist;
    }

    @Nullable
    public final Bitmap getCoverBitmap() {
        return this.coverBitmap;
    }

    public final boolean getDecode() {
        return this.decode;
    }

    public final long getDuration() {
        return this.duration;
    }

    @Nullable
    public final HashMap<String, String> getHeadData() {
        return this.headData;
    }

    @NotNull
    public final Object getObjectValue() {
        return this.objectValue;
    }

    @NotNull
    public final String getSongCover() {
        return this.songCover;
    }

    @NotNull
    public final String getSongId() {
        return this.songId;
    }

    @NotNull
    public final String getSongName() {
        return this.songName;
    }

    @NotNull
    public final String getSongUrl() {
        return this.songUrl;
    }

    @Nullable
    public final Object getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.songId.hashCode() * 31) + this.songUrl.hashCode()) * 31) + this.songName.hashCode()) * 31) + this.artist.hashCode()) * 31) + this.songCover.hashCode()) * 31) + IL1Iii.IL1Iii(this.duration)) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.decode)) * 31;
        HashMap<String, String> map = this.headData;
        return ((iHashCode + (map != null ? map.hashCode() : 0)) * 31) + this.objectValue.hashCode();
    }

    public final void setArtist(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.artist = str;
    }

    public final void setCoverBitmap(@Nullable Bitmap bitmap) {
        this.coverBitmap = bitmap;
    }

    public final void setDecode(boolean z) {
        this.decode = z;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setHeadData(@Nullable HashMap<String, String> map) {
        this.headData = map;
    }

    public final void setObjectValue(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.objectValue = obj;
    }

    public final void setSongCover(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.songCover = str;
    }

    public final void setSongId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.songId = str;
    }

    public final void setSongName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.songName = str;
    }

    public final void setSongUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.songUrl = str;
    }

    public final void setTag(@Nullable Object obj) {
        this.tag = obj;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.songId);
        dest.writeString(this.songUrl);
        dest.writeString(this.songName);
        dest.writeString(this.artist);
        dest.writeString(this.songCover);
        dest.writeLong(this.duration);
        dest.writeInt(this.decode ? 1 : 0);
        HashMap<String, String> map = this.headData;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    @NotNull
    public Object clone() {
        Object objClone;
        try {
            objClone = super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            objClone = null;
        }
        if (objClone == null) {
            return new SongInfo(null, null, null, null, null, 0L, false, null, 255, null);
        }
        return objClone;
    }

    public /* synthetic */ SongInfo(String str, String str2, String str3, String str4, String str5, long j, boolean z, HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? -1L : j, (i & 64) != 0 ? false : z, (i & 128) != 0 ? new HashMap() : map);
    }
}
