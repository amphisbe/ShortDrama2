package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/novelah/net/request/EditUserinfoDetailedReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "sex", "", "birthday", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSex", "()Ljava/lang/String;", "setSex", "(Ljava/lang/String;)V", "getBirthday", "setBirthday", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EditUserinfoDetailedReq extends BaseRequest {

    @Nullable
    private String birthday;

    @Nullable
    private String sex;

    public EditUserinfoDetailedReq(@Nullable String str, @Nullable String str2) {
        super("EditUserinfoDetailed", "1.0");
        this.sex = str;
        this.birthday = str2;
    }

    @Nullable
    public final String getBirthday() {
        return this.birthday;
    }

    @Nullable
    public final String getSex() {
        return this.sex;
    }

    public final void setBirthday(@Nullable String str) {
        this.birthday = str;
    }

    public final void setSex(@Nullable String str) {
        this.sex = str;
    }
}
