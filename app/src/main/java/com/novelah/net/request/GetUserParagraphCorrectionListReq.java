package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/novelah/net/request/GetUserParagraphCorrectionListReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "paragraphId", "", "isDealCorrection", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getParagraphId", "()Ljava/lang/String;", "setParagraphId", "(Ljava/lang/String;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetUserParagraphCorrectionListReq extends BaseRequest {

    @NotNull
    private String paragraphId;

    public /* synthetic */ GetUserParagraphCorrectionListReq(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "1" : str2);
    }

    @NotNull
    public final String getParagraphId() {
        return this.paragraphId;
    }

    public final void setParagraphId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paragraphId = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserParagraphCorrectionListReq(@NotNull String paragraphId, @NotNull String isDealCorrection) {
        super("getUserParagraphCorrectionList", null, 2, null);
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(isDealCorrection, "isDealCorrection");
        this.paragraphId = paragraphId;
    }
}
