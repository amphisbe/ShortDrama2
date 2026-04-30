package com.novelah.net.response;

import com.example.mvvm.baseNet.ApiException;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.novelah.util.ILL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013ILi.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0007J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/novelah/net/response/ResponseForChapterBean;", "", "code", "", "msg", "", "data", "Lcom/novelah/net/response/ChapterBean;", "url", "<init>", "(ILjava/lang/String;Lcom/novelah/net/response/ChapterBean;Ljava/lang/String;)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "getData", "()Lcom/novelah/net/response/ChapterBean;", "getUrl", "getResponseData", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResponseForChapterBean {
    private final int code;

    @NotNull
    private final ChapterBean data;

    @NotNull
    private final String msg;

    @NotNull
    private final String url;

    public static /* synthetic */ ResponseForChapterBean copy$default(ResponseForChapterBean responseForChapterBean, int i, String str, ChapterBean chapterBean, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = responseForChapterBean.code;
        }
        if ((i2 & 2) != 0) {
            str = responseForChapterBean.msg;
        }
        if ((i2 & 4) != 0) {
            chapterBean = responseForChapterBean.data;
        }
        if ((i2 & 8) != 0) {
            str2 = responseForChapterBean.url;
        }
        return responseForChapterBean.copy(i, str, chapterBean, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChapterBean getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final ResponseForChapterBean copy(int code, @NotNull String msg, @NotNull ChapterBean data, @NotNull String url) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(url, "url");
        return new ResponseForChapterBean(code, msg, data, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseForChapterBean)) {
            return false;
        }
        ResponseForChapterBean responseForChapterBean = (ResponseForChapterBean) other;
        return this.code == responseForChapterBean.code && Intrinsics.areEqual(this.msg, responseForChapterBean.msg) && Intrinsics.areEqual(this.data, responseForChapterBean.data) && Intrinsics.areEqual(this.url, responseForChapterBean.url);
    }

    public int hashCode() {
        return (((((this.code * 31) + this.msg.hashCode()) * 31) + this.data.hashCode()) * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResponseForChapterBean(code=" + this.code + ", msg=" + this.msg + ", data=" + this.data + ", url=" + this.url + ")";
    }

    public ResponseForChapterBean(int i, @NotNull String msg, @NotNull ChapterBean data, @NotNull String url) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(url, "url");
        this.code = i;
        this.msg = msg;
        this.data = data;
        this.url = url;
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final ChapterBean getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    public final ChapterBean getResponseData() {
        if (this.code != 1000) {
            throw new ApiException(this.code, this.msg, this.url, null);
        }
        ChapterBean chapterBean = this.data;
        String paragraphContent = chapterBean.paragraphContent;
        if (paragraphContent != null) {
            Intrinsics.checkNotNullExpressionValue(paragraphContent, "paragraphContent");
            if (paragraphContent.length() > 0) {
                ChapterBean chapterBean2 = this.data;
                chapterBean2.setContent(ILL.IL1Iii(chapterBean2));
            }
        }
        String str = chapterBean.secret;
        if (str != null) {
            IL1Iii.I1I(str);
        }
        return this.data;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }
}
