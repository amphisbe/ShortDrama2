package com.novelah.util;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.example.mvvm.baseNet.NetHelper;
import java.io.File;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002\u001a\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u000e"}, d2 = {"getCacheSize", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "getFormateSize", "cacheSize", "", "getFolderSize", "file", "Ljava/io/File;", "clearCache", "", "deleteDir", "", "app_StoryMorphOnlineRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCacheUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheUtil.kt\ncom/novelah/util/CacheUtilKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,88:1\n13402#2,2:89\n13402#2,2:91\n*S KotlinDebug\n*F\n+ 1 CacheUtil.kt\ncom/novelah/util/CacheUtilKt\n*L\n50#1:89,2\n81#1:91,2\n*E\n"})
public final class CacheUtilKt {
    private static final boolean deleteDir(File file) {
        String[] list;
        if (file == null) {
            return false;
        }
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!deleteDir(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    @NotNull
    public static final String getFormateSize(long j) {
        double d = j / 1024.0d;
        if (d < 1.0d) {
            return new BigDecimal(j).setScale(2, 4).toPlainString() + "B";
        }
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return new BigDecimal(d).setScale(2, 4).toPlainString() + "KB";
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return new BigDecimal(d2).setScale(2, 4).toPlainString() + "MB";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            return new BigDecimal(d3).setScale(2, 4).toPlainString() + "GB";
        }
        return new BigDecimal(d4).setScale(2, 4).toPlainString() + "TB";
    }

    public static final void clearCache(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        deleteDir(context.getCacheDir());
        if (Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted")) {
            deleteDir(context.getExternalCacheDir());
        }
        if (Build.VERSION.SDK_INT < 24) {
            File dir = NetHelper.INSTANCE.getmContext().getApplicationContext().getDir("webview", 0);
            Intrinsics.checkNotNullExpressionValue(dir, "getDir(...)");
            com.example.mvvm.utils.I1I.IL1Iii(dir.getAbsolutePath());
            return;
        }
        File dataDir = NetHelper.INSTANCE.getmContext().getApplicationContext().getDataDir();
        Intrinsics.checkNotNullExpressionValue(dataDir, "getDataDir(...)");
        com.example.mvvm.utils.I1I.IL1Iii(dataDir.getAbsolutePath() + "/app_webview");
    }

    @NotNull
    public static final String getCacheSize(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long folderSize = getFolderSize(context.getCacheDir());
        if (Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted")) {
            folderSize += getFolderSize(context.getExternalCacheDir());
        }
        return getFormateSize(folderSize);
    }

    private static final long getFolderSize(File file) {
        File[] fileArrListFiles;
        long folderSize = 0;
        if (file != null && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                folderSize += file2.isDirectory() ? getFolderSize(file2) : file2.length();
            }
        }
        return folderSize;
    }
}
