package com.lzx.starrysky.intercept;

import com.lzx.starrysky.SongInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/lzx/starrysky/intercept/InterceptCallback;", "", "onNext", "", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "onInterrupt", "msg", "", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterceptCallback {
    void onInterrupt(@Nullable String msg);

    void onNext(@Nullable SongInfo songInfo);
}
