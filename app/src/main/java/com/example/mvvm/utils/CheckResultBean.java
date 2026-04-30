package com.example.mvvm.utils;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/example/mvvm/utils/CheckResultBean;", "", "isEmu", "", ViewHierarchyConstants.TAG_KEY, "", "<init>", "(ZLjava/lang/String;)V", "()Z", "setEmu", "(Z)V", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckResultBean {
    private boolean isEmu;

    @NotNull
    private String tag;

    public CheckResultBean(boolean z, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.isEmu = z;
        this.tag = tag;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: isEmu, reason: from getter */
    public final boolean getIsEmu() {
        return this.isEmu;
    }

    public final void setEmu(boolean z) {
        this.isEmu = z;
    }

    public final void setTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }
}
