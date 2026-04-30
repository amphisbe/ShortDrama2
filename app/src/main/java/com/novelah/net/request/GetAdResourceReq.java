package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/novelah/net/request/GetAdResourceReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "adType", "", "<init>", "(Ljava/lang/String;)V", "getAdType", "()Ljava/lang/String;", "setAdType", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetAdResourceReq extends BaseRequest {

    @Nullable
    private String adType;

    public GetAdResourceReq(@Nullable String str) {
        super("getAdResource", "2.0");
        this.adType = str;
    }

    @Nullable
    public final String getAdType() {
        return this.adType;
    }

    public final void setAdType(@Nullable String str) {
        this.adType = str;
    }
}
