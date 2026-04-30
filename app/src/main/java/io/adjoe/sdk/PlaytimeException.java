package io.adjoe.sdk;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class PlaytimeException extends Exception {
    public PlaytimeException(@Nullable String str) {
        super(str);
    }

    public PlaytimeException(@Nullable Exception exc) {
        super(exc);
    }

    public PlaytimeException(@Nullable String str, @Nullable Throwable th) {
        super(str, th);
    }
}
