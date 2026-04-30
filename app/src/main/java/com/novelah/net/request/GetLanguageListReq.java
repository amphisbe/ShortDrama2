package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.AppUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/novelah/net/request/GetLanguageListReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "sysLanguage", "", "getSysLanguage", "()Ljava/lang/String;", "setSysLanguage", "(Ljava/lang/String;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetLanguageListReq extends BaseRequest {

    @NotNull
    private String sysLanguage;

    public GetLanguageListReq() {
        super("getLanguageList", "1.0");
        this.sysLanguage = AppUtils.INSTANCE.getSystemRealLanguage();
    }

    @NotNull
    public final String getSysLanguage() {
        return this.sysLanguage;
    }

    public final void setSysLanguage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sysLanguage = str;
    }
}
