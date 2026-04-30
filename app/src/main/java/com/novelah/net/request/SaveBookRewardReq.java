package com.novelah.net.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/novelah/net/request/SaveBookRewardReq;", "", "integrals", "", "novelId", "", "<init>", "(ILjava/lang/String;)V", "Method", "getMethod", "()Ljava/lang/String;", "setMethod", "(Ljava/lang/String;)V", "getIntegrals", "()I", "setIntegrals", "(I)V", "getNovelId", "setNovelId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveBookRewardReq {

    @NotNull
    public static final String AllData = "frontPage";

    @NotNull
    public static final String LimitData = "other";

    @NotNull
    private String Method;
    private int integrals;
    public String novelId;

    public SaveBookRewardReq(int i, @NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        this.Method = "saveBookRewards";
        this.integrals = i;
        setNovelId(novelId);
    }

    public final int getIntegrals() {
        return this.integrals;
    }

    @NotNull
    public final String getMethod() {
        return this.Method;
    }

    @NotNull
    public final String getNovelId() {
        String str = this.novelId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("novelId");
        return null;
    }

    public final void setIntegrals(int i) {
        this.integrals = i;
    }

    public final void setMethod(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.Method = str;
    }

    public final void setNovelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelId = str;
    }
}
