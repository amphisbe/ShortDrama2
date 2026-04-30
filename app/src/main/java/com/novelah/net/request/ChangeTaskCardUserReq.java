package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/novelah/net/request/ChangeTaskCardUserReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "taskId", "", "taskCardId", "targetGgc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "getTaskCardId", "setTaskCardId", "getTargetGgc", "setTargetGgc", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChangeTaskCardUserReq extends BaseRequest {

    @NotNull
    private String targetGgc;

    @NotNull
    private String taskCardId;

    @NotNull
    private String taskId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeTaskCardUserReq(@NotNull String taskId, @NotNull String taskCardId, @NotNull String targetGgc) {
        super("changeTaskCardUser", "1.0");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskCardId, "taskCardId");
        Intrinsics.checkNotNullParameter(targetGgc, "targetGgc");
        this.taskId = taskId;
        this.taskCardId = taskCardId;
        this.targetGgc = targetGgc;
    }

    @NotNull
    public final String getTargetGgc() {
        return this.targetGgc;
    }

    @NotNull
    public final String getTaskCardId() {
        return this.taskCardId;
    }

    @NotNull
    public final String getTaskId() {
        return this.taskId;
    }

    public final void setTargetGgc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetGgc = str;
    }

    public final void setTaskCardId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskCardId = str;
    }

    public final void setTaskId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }
}
