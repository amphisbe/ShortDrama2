package com.lzx.starrysky.cache;

import android.content.Context;
import com.lzx.starrysky.SongInfo;
import java.io.File;
import kotlin.Metadata;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u000f"}, d2 = {"Lcom/lzx/starrysky/cache/ICache;", "", "getProxyUrl", "", "url", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "isOpenCache", "", "getCacheDirectory", "Ljava/io/File;", AdminPermission.CONTEXT, "Landroid/content/Context;", "destFileDir", "isCache", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ICache {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean isOpenCache(@NotNull ICache iCache) {
            return false;
        }
    }

    @Nullable
    File getCacheDirectory(@NotNull Context context, @Nullable String destFileDir);

    @Nullable
    String getProxyUrl(@NotNull String url, @NotNull SongInfo songInfo);

    boolean isCache(@NotNull String url);

    boolean isOpenCache();
}
