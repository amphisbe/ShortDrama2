package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/novelah/page/task/net/FindBannerListRequest;", "Lcom/example/mvvm/baseNet/BaseRequest;", "showPosition", "", "<init>", "(Ljava/lang/String;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FindBannerListRequest extends BaseRequest {

    @NotNull
    private final String showPosition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindBannerListRequest(@NotNull String showPosition) {
        super("bannerList", "1.0");
        Intrinsics.checkNotNullParameter(showPosition, "showPosition");
        this.showPosition = showPosition;
    }
}
