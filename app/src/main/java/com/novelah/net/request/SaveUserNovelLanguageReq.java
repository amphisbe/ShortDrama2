package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.novelah.page.video.LandscapeVideoActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/novelah/net/request/SaveUserNovelLanguageReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", LandscapeVideoActivity.EXTRA_ITEM, "", "(Ljava/lang/String;)V", "getItem", "()Ljava/lang/String;", "setItem", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveUserNovelLanguageReq extends BaseRequest {
    public String item;

    public SaveUserNovelLanguageReq() {
        super("saveUserNovelLanguage", "1.0");
    }

    @NotNull
    public final String getItem() {
        String str = this.item;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(LandscapeVideoActivity.EXTRA_ITEM);
        return null;
    }

    public final void setItem(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.item = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SaveUserNovelLanguageReq(@NotNull String item) {
        this();
        Intrinsics.checkNotNullParameter(item, "item");
        setItem(item);
    }
}
