package com.google.android.ump;

import androidx.annotation.RecentlyNonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class FormError {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f26488IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26489ILil;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int INTERNAL_ERROR = 1;
        public static final int INTERNET_ERROR = 2;
        public static final int INVALID_OPERATION = 3;
        public static final int TIME_OUT = 4;
    }

    public FormError(int i, @RecentlyNonNull String str) {
        this.f26488IL1Iii = i;
        this.f26489ILil = str;
    }

    public int getErrorCode() {
        return this.f26488IL1Iii;
    }

    @RecentlyNonNull
    public String getMessage() {
        return this.f26489ILil;
    }
}
