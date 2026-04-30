package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/novelah/net/request/AdVideoCallbackReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "chapterNo", "advertiseType", "", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "getChapterNo", "setChapterNo", "getAdvertiseType", "()I", "setAdvertiseType", "(I)V", "secretType", "getSecretType", "setSecretType", "getLocation", "setLocation", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdVideoCallbackReq extends BaseRequest {
    private int advertiseType;

    @NotNull
    private String chapterNo;

    @NotNull
    private String location;

    @NotNull
    private String novelId;
    private int secretType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdVideoCallbackReq(@NotNull String novelId, @NotNull String chapterNo, int i, @NotNull String location) {
        super("adVideoCallback", null, 2, null);
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(chapterNo, "chapterNo");
        Intrinsics.checkNotNullParameter(location, "location");
        this.novelId = novelId;
        this.chapterNo = chapterNo;
        this.advertiseType = i;
        this.secretType = 1;
        this.location = location;
    }

    public final int getAdvertiseType() {
        return this.advertiseType;
    }

    @NotNull
    public final String getChapterNo() {
        return this.chapterNo;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final String getNovelId() {
        return this.novelId;
    }

    public final int getSecretType() {
        return this.secretType;
    }

    public final void setAdvertiseType(int i) {
        this.advertiseType = i;
    }

    public final void setChapterNo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chapterNo = str;
    }

    public final void setLocation(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.location = str;
    }

    public final void setNovelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelId = str;
    }

    public final void setSecretType(int i) {
        this.secretType = i;
    }
}
