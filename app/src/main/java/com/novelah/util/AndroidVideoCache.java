package com.novelah.util;

import L1iI1.iILLL1;
import android.content.Context;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.cache.ICache;
import com.lzx.starrysky.utils.CommExtKt;
import com.lzx.starrysky.utils.StarrySkyConstant;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.osgi.framework.AdminPermission;
import p237i11i.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/novelah/util/AndroidVideoCache;", "Lcom/lzx/starrysky/cache/ICache;", "Landroid/content/Context;", AdminPermission.CONTEXT, "<init>", "(Landroid/content/Context;)V", "Lcom/lzx/starrysky/SongInfo;", "songInfo", "L丨i1丨1i/I丨iL;", "getProxy", "(Lcom/lzx/starrysky/SongInfo;)L丨i1丨1i/I丨iL;", "newProxy", "", "url", "getExtension", "(Ljava/lang/String;)Ljava/lang/String;", "getProxyUrl", "(Ljava/lang/String;Lcom/lzx/starrysky/SongInfo;)Ljava/lang/String;", "", "isOpenCache", "()Z", "destFileDir", "Ljava/io/File;", "getCacheDirectory", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "isCache", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "proxy", "L丨i1丨1i/I丨iL;", "cacheFile", "Ljava/io/File;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidVideoCache implements ICache {
    private File cacheFile;
    private final Context context;
    private IiL proxy;

    @Override // com.lzx.starrysky.cache.ICache
    public boolean isCache(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return true;
    }

    public AndroidVideoCache(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final String getExtension(String url) {
        if (url != null && url.length() != 0) {
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) url, FilenameUtils.EXTENSION_SEPARATOR, 0, false, 6, (Object) null);
            int iLastIndexOf$default2 = StringsKt.lastIndexOf$default((CharSequence) url, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
            if (iLastIndexOf$default != -1 && iLastIndexOf$default > iLastIndexOf$default2 && iLastIndexOf$default + 6 > url.length()) {
                String strSubstring = url.substring(iLastIndexOf$default + 1, url.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return "";
    }

    private final IiL getProxy(SongInfo songInfo) {
        IiL iiL = this.proxy;
        if (iiL != null) {
            return iiL;
        }
        IiL iiLNewProxy = newProxy(songInfo);
        this.proxy = iiLNewProxy;
        return iiLNewProxy;
    }

    private final IiL newProxy(SongInfo songInfo) {
        IiL.ILil iLilI1I = new IiL.ILil(this.context).Ilil(org.apache.commons.io.FileUtils.ONE_GB).I1I(getCacheDirectory(this.context, ""));
        iLilI1I.m16348IL(new iILLL1());
        return iLilI1I.IL1Iii();
    }

    @Override // com.lzx.starrysky.cache.ICache
    public File getCacheDirectory(Context context, String destFileDir) {
        File file;
        Intrinsics.checkNotNullParameter(context, "context");
        if (destFileDir == null || destFileDir.length() == 0) {
            destFileDir = CommExtKt.toSdcardPath("00StarrySkyCache/", context);
        }
        if (this.cacheFile == null && destFileDir.length() > 0) {
            File file2 = new File(destFileDir);
            this.cacheFile = file2;
            if (!file2.exists() && (file = this.cacheFile) != null) {
                file.mkdirs();
            }
        }
        if (this.cacheFile == null) {
            File cacheDir = context.getCacheDir();
            this.cacheFile = cacheDir;
            if (cacheDir == null) {
                this.cacheFile = context.getFilesDir();
            }
        }
        return this.cacheFile;
    }

    @Override // com.lzx.starrysky.cache.ICache
    public String getProxyUrl(String url, SongInfo songInfo) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(songInfo, "songInfo");
        if (!isOpenCache()) {
            return url;
        }
        IiL proxy = getProxy(songInfo);
        if (proxy != null) {
            return proxy.m16347il(url);
        }
        return null;
    }

    @Override // com.lzx.starrysky.cache.ICache
    public boolean isOpenCache() {
        return StarrySkyConstant.INSTANCE.getKEY_CACHE_SWITCH();
    }
}
