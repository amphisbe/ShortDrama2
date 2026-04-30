package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/novelah/net/request/AdListPosition;", "Lcom/example/mvvm/baseNet/BaseRequest;", "updateAdvertising", "", "<init>", "(Ljava/lang/String;)V", "getUpdateAdvertising", "()Ljava/lang/String;", "setUpdateAdvertising", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdListPosition extends BaseRequest {

    @NotNull
    private String updateAdvertising;

    public AdListPosition() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ AdListPosition(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "1" : str);
    }

    @NotNull
    public final String getUpdateAdvertising() {
        return this.updateAdvertising;
    }

    public final void setUpdateAdvertising(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.updateAdvertising = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdListPosition(@NotNull String updateAdvertising) {
        super("adListPosition", "1.0");
        Intrinsics.checkNotNullParameter(updateAdvertising, "updateAdvertising");
        this.updateAdvertising = updateAdvertising;
    }
}
