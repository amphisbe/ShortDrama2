package com.novelah.net.request;

import android.os.Build;
import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/novelah/net/request/CheckVersionReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "issueReward", "", "(Ljava/lang/String;)V", "getIssueReward", "()Ljava/lang/String;", "setIssueReward", "cpu", "getCpu", "setCpu", "mobileBrand", "getMobileBrand", "setMobileBrand", "mobileModel", "getMobileModel", "setMobileModel", "gaid", "getGaid", "setGaid", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckVersionReq extends BaseRequest {

    @NotNull
    private String cpu;

    @NotNull
    private String gaid;

    @NotNull
    private String issueReward;

    @NotNull
    private String mobileBrand;

    @NotNull
    private String mobileModel;

    public CheckVersionReq() {
        super("CheckVersion", "1.0");
        this.issueReward = "";
        this.cpu = Build.HARDWARE + ":" + Build.BOARD;
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        this.mobileBrand = BRAND;
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        this.mobileModel = MODEL;
        this.gaid = MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, "");
    }

    @NotNull
    public final String getCpu() {
        return this.cpu;
    }

    @NotNull
    public final String getGaid() {
        return this.gaid;
    }

    @NotNull
    public final String getIssueReward() {
        return this.issueReward;
    }

    @NotNull
    public final String getMobileBrand() {
        return this.mobileBrand;
    }

    @NotNull
    public final String getMobileModel() {
        return this.mobileModel;
    }

    public final void setCpu(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cpu = str;
    }

    public final void setGaid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gaid = str;
    }

    public final void setIssueReward(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.issueReward = str;
    }

    public final void setMobileBrand(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mobileBrand = str;
    }

    public final void setMobileModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mobileModel = str;
    }

    public /* synthetic */ CheckVersionReq(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "2" : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckVersionReq(@NotNull String issueReward) {
        this();
        Intrinsics.checkNotNullParameter(issueReward, "issueReward");
        this.issueReward = issueReward;
    }
}
