package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/novelah/net/request/GetConfiguration;", "Lcom/example/mvvm/baseNet/BaseRequest;", "configclassid", "", "gaid", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfigclassid", "()Ljava/lang/String;", "setConfigclassid", "(Ljava/lang/String;)V", "getGaid", "setGaid", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetConfiguration extends BaseRequest {

    @NotNull
    private String configclassid;

    @NotNull
    private String gaid;

    public GetConfiguration() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ GetConfiguration(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "app_config" : str, (i & 2) != 0 ? MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, "") : str2);
    }

    @NotNull
    public final String getConfigclassid() {
        return this.configclassid;
    }

    @NotNull
    public final String getGaid() {
        return this.gaid;
    }

    public final void setConfigclassid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.configclassid = str;
    }

    public final void setGaid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gaid = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetConfiguration(@NotNull String configclassid, @NotNull String gaid) {
        super("GetConfignformation", "1.0");
        Intrinsics.checkNotNullParameter(configclassid, "configclassid");
        Intrinsics.checkNotNullParameter(gaid, "gaid");
        this.configclassid = configclassid;
        this.gaid = gaid;
    }
}
