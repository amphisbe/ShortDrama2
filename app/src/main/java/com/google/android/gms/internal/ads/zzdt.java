package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import java.net.UnknownHostException;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzdt {
    private static final Object zza = new Object();

    public static void zza(@Size(max = 23) String str, String str2) {
        synchronized (zza) {
            zzg(str2, null);
        }
    }

    public static void zzb(@Size(max = 23) String str, String str2) {
        synchronized (zza) {
            zzg(str2, null);
        }
    }

    public static void zzc(@Size(max = 23) String str, String str2) {
        synchronized (zza) {
            zzg(str2, null);
        }
    }

    public static void zzd(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        synchronized (zza) {
            zzg(str2, th);
        }
    }

    public static void zze(@Size(max = 23) String str, String str2) {
        synchronized (zza) {
            zzg(str2, null);
        }
    }

    public static void zzf(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        synchronized (zza) {
            zzg(str2, th);
        }
    }

    public static String zzg(String str, @Nullable Throwable th) {
        String strReplace;
        if (th != null) {
            synchronized (zza) {
                Throwable cause = th;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                        } else {
                            cause = cause.getCause();
                        }
                    } finally {
                    }
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        String strReplace2 = strReplace.replace(IOUtils.LINE_SEPARATOR_UNIX, "\n  ");
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(strReplace2).length() + 1);
        sb.append(str);
        sb.append("\n  ");
        sb.append(strReplace2);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        return sb.toString();
    }
}
