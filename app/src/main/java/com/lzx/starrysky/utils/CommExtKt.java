package com.lzx.starrysky.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Build;
import android.os.Process;
import android.widget.Toast;
import androidx.annotation.RequiresApi;
import com.tapjoy.TJAdUnitConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001a\u0010#\u001a\u00020$*\u00020%2\u0006\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u0001\u001a\u001a\u0010(\u001a\u00020)*\u00020%2\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\u0001\u001a\n\u0010,\u001a\u00020-*\u00020%\u001a\n\u0010.\u001a\u00020-*\u00020%\u001a\f\u0010/\u001a\u00020-*\u0004\u0018\u00010%\u001a \u00104\u001a\u00020-\"\u0004\b\u0000\u00105*\u00020$2\u000e\u00106\u001a\n\u0012\u0004\u0012\u0002H5\u0018\u000107\u001a\u0012\u00108\u001a\b\u0012\u0002\b\u0003\u0018\u000109*\u0004\u0018\u00010\u0001\u001a\n\u0010:\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010;\u001a\u00020-*\u00020\u0001\u001a\n\u0010<\u001a\u00020-*\u00020\u0001\u001a\u0012\u0010=\u001a\u00020-*\u00020>2\u0006\u0010?\u001a\u00020\u0001\u001a\u0006\u0010@\u001a\u00020-\u001a\u0014\u0010A\u001a\u00020-*\u00020>2\u0006\u0010?\u001a\u00020\u0001H\u0007\u001a\u001b\u0010B\u001a\u00020$*\u0004\u0018\u00010$2\b\b\u0002\u0010C\u001a\u00020$¢\u0006\u0002\u0010D\u001a\u001b\u0010B\u001a\u00020-*\u0004\u0018\u00010-2\b\b\u0002\u0010C\u001a\u00020-¢\u0006\u0002\u0010E\u001a\u001b\u0010B\u001a\u00020F*\u0004\u0018\u00010F2\b\b\u0002\u0010C\u001a\u00020F¢\u0006\u0002\u0010G\u001a\u001b\u0010B\u001a\u00020\u001a*\u0004\u0018\u00010\u001a2\b\b\u0002\u0010C\u001a\u00020\u001a¢\u0006\u0002\u0010H\u001a\f\u0010I\u001a\u0004\u0018\u00010J*\u00020K\u001a\u0012\u0010L\u001a\u00020\u0001*\u00020\u00012\u0006\u0010M\u001a\u00020%\u001a\f\u0010N\u001a\u0004\u0018\u00010\u0001*\u00020\u0001\u001a\u0014\u0010O\u001a\u00020P*\u00020%2\b\u0010Q\u001a\u0004\u0018\u00010\u0001\u001a\n\u0010R\u001a\u00020\u0001*\u00020$\u001a\n\u0010R\u001a\u00020\u0001*\u00020\u001a\"\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0016\u0010\u0005\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0016\u0010\u0007\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004\"\u0016\u0010\t\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004\"\u0016\u0010\u000b\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004\"\u0016\u0010\r\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004\"\u0016\u0010\u000f\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004\"\u0016\u0010\u0011\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004\"\u0016\u0010\u0013\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0004\"\u0016\u0010\u0015\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0004\"\u0016\u0010\u0017\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0004\"\u0016\u0010\u0019\u001a\u00020\u001a*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0016\u0010\u001d\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0004\"\u0016\u0010\u001f\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b \u0010\u0004\"\u0016\u0010!\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\"\u0010\u0004\"\u0013\u00100\u001a\u0004\u0018\u0001018F¢\u0006\u0006\u001a\u0004\b2\u00103¨\u0006S"}, d2 = {"albumId", "", "Landroid/database/Cursor;", "getAlbumId", "(Landroid/database/Cursor;)Ljava/lang/String;", "titleKey", "getTitleKey", "artistKey", "getArtistKey", "albumKey", "getAlbumKey", "artist", "getArtist", "album", "getAlbum", "data", "getData", "displayName", "getDisplayName", "title", "getTitle", "mimeType", "getMimeType", "year", "getYear", "duration", "", "getDuration", "(Landroid/database/Cursor;)J", "size", "getSize", "dateAdded", "getDateAdded", "dateModified", "getDateModified", "getResourceId", "", "Landroid/content/Context;", "name", "className", "getPendingIntent", "Landroid/app/PendingIntent;", "requestCode", "action", "isMainProcess", "", "isPatchProcess", "isActivityAvailable", "contextReflex", "Landroid/app/Application;", "getContextReflex", "()Landroid/app/Application;", "isIndexPlayable", "T", "queue", "", "getTargetClass", "Ljava/lang/Class;", "md5", "isRTMP", "isFLAC", "hasPermission", "Landroid/app/Activity;", TJAdUnitConstants.String.PERMISSION, "isMarshmallow", "isGranted", "orDef", "default", "(Ljava/lang/Integer;I)I", "(Ljava/lang/Boolean;Z)Z", "", "(Ljava/lang/Float;F)F", "(Ljava/lang/Long;J)J", "readAsBytes", "", "Ljava/io/InputStream;", "toSdcardPath", AdminPermission.CONTEXT, "getFileNameFromUrl", "showToast", "", "msg", "formatTime", "starrysky_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CommExtKt {
    @NotNull
    public static final String formatTime(int i) {
        int i2 = i / 60000;
        long jRoundToInt = MathKt.roundToInt((i % 60000) / 1000.0f);
        String str = "";
        if (i2 < 10) {
            str = "0";
        }
        String str2 = str + i2 + ":";
        if (jRoundToInt < 10) {
            str2 = str2 + "0";
        }
        return str2 + jRoundToInt;
    }

    @Nullable
    public static final Application getContextReflex() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.app.Application");
            return (Application) objInvoke;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static final boolean isActivityAvailable(@Nullable Context context) {
        if (context == null || !(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    public static final boolean isMarshmallow() {
        return true;
    }

    public static final int orDef(@Nullable Integer num, int i) {
        return num != null ? num.intValue() : i;
    }

    public static /* synthetic */ int orDef$default(Integer num, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return orDef(num, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showToast$lambda$1(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }

    @NotNull
    public static final String getAlbum(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("album"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final String getAlbumId(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("album_id"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final String getAlbumKey(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("album_key"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final String getArtist(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("artist"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final String getArtistKey(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("artist_key"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final String getData(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("_data"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final String getDateAdded(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        return String.valueOf(cursor.getLong(cursor.getColumnIndex("date_added")));
    }

    @NotNull
    public static final String getDateModified(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        return String.valueOf(cursor.getLong(cursor.getColumnIndex("date_modified")));
    }

    @NotNull
    public static final String getDisplayName(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("_display_name"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final long getDuration(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        return cursor.getLong(cursor.getColumnIndex("duration"));
    }

    @Nullable
    public static final String getFileNameFromUrl(@NotNull String str) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= 0) {
            return null;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '#', 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0) {
            String strSubstring2 = str.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            strSubstring = strSubstring2;
        } else {
            strSubstring = str;
        }
        int iLastIndexOf$default2 = StringsKt.lastIndexOf$default((CharSequence) strSubstring, '?', 0, false, 6, (Object) null);
        if (iLastIndexOf$default2 > 0) {
            strSubstring = strSubstring.substring(0, iLastIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        String strSubstring3 = strSubstring;
        int iLastIndexOf$default3 = StringsKt.lastIndexOf$default((CharSequence) strSubstring3, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
        if (iLastIndexOf$default3 >= 0) {
            strSubstring3 = strSubstring3.substring(iLastIndexOf$default3 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        }
        if (strSubstring3.length() <= 0 || !Pattern.matches("[a-zA-Z_0-9.\\-()%]+", strSubstring3)) {
            return null;
        }
        return strSubstring3;
    }

    @NotNull
    public static final String getMimeType(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("mime_type"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final PendingIntent getPendingIntent(@NotNull Context context, int i, @NotNull String action) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        String packageName = context.getApplicationContext().getPackageName();
        Intent intent = new Intent(action);
        intent.setPackage(packageName);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, intent, Build.VERSION.SDK_INT >= 31 ? 33554432 : 268435456);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public static final int getResourceId(@NotNull Context context, @NotNull String name, @NotNull String className) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(className, "className");
        return context.getApplicationContext().getResources().getIdentifier(name, className, context.getApplicationContext().getPackageName());
    }

    @NotNull
    public static final String getSize(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        return String.valueOf(cursor.getLong(cursor.getColumnIndex("_size")));
    }

    @Nullable
    public static final Class<?> getTargetClass(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            if (str.length() == 0) {
                return null;
            }
            return Class.forName(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @NotNull
    public static final String getTitle(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("title"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final String getTitleKey(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(cursor.getColumnIndex("title_key"));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final String getYear(@NotNull Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        return String.valueOf(cursor.getLong(cursor.getColumnIndex("year")));
    }

    public static final boolean hasPermission(@NotNull Activity activity, @NotNull String permission) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return !isMarshmallow() || isGranted(activity, permission);
    }

    public static final boolean isFLAC(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.endsWith$default(lowerCase, ".flac", false, 2, (Object) null);
    }

    @RequiresApi(23)
    public static final boolean isGranted(@NotNull Activity activity, @NotNull String permission) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return activity.checkSelfPermission(permission) == 0;
    }

    public static final <T> boolean isIndexPlayable(int i, @Nullable List<? extends T> list) {
        return list != null && i >= 0 && i < list.size();
    }

    public static final boolean isMainProcess(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            Intrinsics.checkNotNull(runningAppProcessInfo, "null cannot be cast to non-null type android.app.ActivityManager.RunningAppProcessInfo");
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = runningAppProcessInfo;
            if (runningAppProcessInfo2.pid == Process.myPid()) {
                return Intrinsics.areEqual(context.getPackageName(), runningAppProcessInfo2.processName);
            }
        }
        return false;
    }

    public static final boolean isPatchProcess(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            Intrinsics.checkNotNull(runningAppProcessInfo, "null cannot be cast to non-null type android.app.ActivityManager.RunningAppProcessInfo");
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = runningAppProcessInfo;
            if (runningAppProcessInfo2.pid == Process.myPid()) {
                String processName = runningAppProcessInfo2.processName;
                Intrinsics.checkNotNullExpressionValue(processName, "processName");
                return StringsKt.endsWith$default(processName, "patch", false, 2, (Object) null);
            }
        }
        return false;
    }

    public static final boolean isRTMP(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.startsWith$default(lowerCase, "rtmp://", false, 2, (Object) null);
    }

    @NotNull
    public static final String md5(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strIL1Iii = I1I.IL1Iii(str);
        Intrinsics.checkNotNullExpressionValue(strIL1Iii, "hexdigest(...)");
        return strIL1Iii;
    }

    public static final boolean orDef(@Nullable Boolean bool, boolean z) {
        return bool != null ? bool.booleanValue() : z;
    }

    public static /* synthetic */ boolean orDef$default(Boolean bool, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return orDef(bool, z);
    }

    @Nullable
    public static final byte[] readAsBytes(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int i = inputStream.read(bArr, 0, 2048);
                if (i <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } finally {
        }
    }

    public static final void showToast(@NotNull final Context context, @Nullable final String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        MainLooper.INSTANCE.getInstance().post(new Runnable() { // from class: com.lzx.starrysky.utils.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                CommExtKt.showToast$lambda$1(context, str);
            }
        });
    }

    @NotNull
    public static final String toSdcardPath(@NotNull String str, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        File externalCacheDir = context.getExternalCacheDir();
        return (externalCacheDir != null ? externalCacheDir.getAbsolutePath() : null) + "/" + str;
    }

    public static final float orDef(@Nullable Float f, float f2) {
        return f != null ? f.floatValue() : f2;
    }

    public static /* synthetic */ float orDef$default(Float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f2 = 0.0f;
        }
        return orDef(f, f2);
    }

    public static final long orDef(@Nullable Long l, long j) {
        return l != null ? l.longValue() : j;
    }

    public static /* synthetic */ long orDef$default(Long l, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        return orDef(l, j);
    }

    @NotNull
    public static final String formatTime(long j) {
        long j2 = j / 60000;
        long jRoundToInt = MathKt.roundToInt(((int) (j % r0)) / 1000.0f);
        String str = "";
        if (j2 < 10) {
            str = "0";
        }
        String str2 = str + j2 + ":";
        if (jRoundToInt < 10) {
            str2 = str2 + "0";
        }
        return str2 + jRoundToInt;
    }
}
