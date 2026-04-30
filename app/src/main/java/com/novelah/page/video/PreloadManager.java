package com.novelah.page.video;

import android.content.Context;
import android.net.Uri;
import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.smartdigimkt.x.g;
import java.io.InterruptedIOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.greenrobot.osgi.service.application.ApplicationAdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0003R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/novelah/page/video/PreloadManager;", "", "<init>", "()V", "", "url", "Landroidx/media3/datasource/cache/CacheWriter$ProgressListener;", "defaultListener", "(Ljava/lang/String;)Landroidx/media3/datasource/cache/CacheWriter$ProgressListener;", "", "remove", "(Ljava/lang/String;)V", "Landroid/content/Context;", AdminPermission.CONTEXT, "", SessionDescription.ATTR_LENGTH, "", g.B, "listener", "startPreload", "(Landroid/content/Context;Ljava/lang/String;ILjava/util/Map;Landroidx/media3/datasource/cache/CacheWriter$ProgressListener;)V", "stopPreload", "stopAll", "", "Li1ii丨/IL1Iii;", "preloadMap", "Ljava/util/Map;", ApplicationAdminPermission.LOCK_ACTION, "Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreloadManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreloadManager.kt\ncom/novelah/page/video/PreloadManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1863#2,2:114\n*S KotlinDebug\n*F\n+ 1 PreloadManager.kt\ncom/novelah/page/video/PreloadManager\n*L\n88#1:114,2\n*E\n"})
public final class PreloadManager {

    @NotNull
    public static final PreloadManager INSTANCE = new PreloadManager();

    @NotNull
    private static final Map<String, p087i1ii.IL1Iii> preloadMap = new LinkedHashMap();

    @NotNull
    private static final Object lock = new Object();

    private final CacheWriter.ProgressListener defaultListener(final String url) {
        return new CacheWriter.ProgressListener() { // from class: com.novelah.page.video.丨il
            @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
            public final void onProgress(long j, long j2, long j3) {
                PreloadManager.defaultListener$lambda$5(url, j, j2, j3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void defaultListener$lambda$5(String str, long j, long j2, long j3) {
        p050LL111l.ILil.Ilil("PreloadManager", "[" + str + "] length=" + j + " cached=" + j2 + " (+" + j3 + ")");
        if (j2 >= j) {
            INSTANCE.stopPreload(str);
        }
    }

    private final void remove(String url) {
        synchronized (lock) {
            preloadMap.remove(url);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void startPreload$default(PreloadManager preloadManager, Context context, String str, int i, Map map, CacheWriter.ProgressListener progressListener, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 1048576;
        }
        preloadManager.startPreload(context, str, i, (i2 & 8) != 0 ? null : map, (i2 & 16) != 0 ? null : progressListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPreload$lambda$1$lambda$0(p087i1ii.IL1Iii iL1Iii, Context context, String str, Map map, int i, CacheWriter.ProgressListener progressListener) {
        try {
            iL1Iii.ILil(context.getApplicationContext(), Uri.parse(str), null, false, null, map, i, progressListener == null ? INSTANCE.defaultListener(str) : progressListener);
        } catch (InterruptedIOException unused) {
            p050LL111l.ILil.Ilil("PreloadManager", "缓存任务被取消：" + str);
            INSTANCE.remove(str);
        } catch (Exception e) {
            p050LL111l.ILil.I1I("PreloadManager", "缓存任务异常：" + str);
            e.printStackTrace();
            INSTANCE.remove(str);
        }
    }

    public final void startPreload(@NotNull final Context context, @NotNull final String url, final int length, @Nullable final Map<String, String> header, @Nullable final CacheWriter.ProgressListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.startsWith$default(url, "http", false, 2, (Object) null)) {
            synchronized (lock) {
                Map<String, p087i1ii.IL1Iii> map = preloadMap;
                if (map.containsKey(url)) {
                    return;
                }
                final p087i1ii.IL1Iii iL1Iii = new p087i1ii.IL1Iii();
                map.put(url, iL1Iii);
                new Thread(new Runnable() { // from class: com.novelah.page.video.L丨1丨1丨I
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreloadManager.startPreload$lambda$1$lambda$0(iL1Iii, context, url, header, length, listener);
                    }
                }).start();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void stopAll() {
        synchronized (lock) {
            try {
                Iterator<T> it = preloadMap.values().iterator();
                while (it.hasNext()) {
                    ((p087i1ii.IL1Iii) it.next()).IL1Iii();
                }
                preloadMap.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void stopPreload(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        synchronized (lock) {
            p087i1ii.IL1Iii iL1IiiRemove = preloadMap.remove(url);
            if (iL1IiiRemove != null) {
                iL1IiiRemove.IL1Iii();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private PreloadManager() {
    }
}
