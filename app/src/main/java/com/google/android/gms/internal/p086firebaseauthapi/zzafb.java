package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import com.google.firebase.lLi1LL;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzafb {
    private static final Map<String, zzafe> zza = new ArrayMap();
    private static final Map<String, List<WeakReference<zzafd>>> zzb = new ArrayMap();

    private static String zza(String str, int i, boolean z) {
        if (z) {
            return "http://[" + str + "]:" + i + "/";
        }
        return d.v + str + ":" + i + "/";
    }

    @NonNull
    public static String zzb(String str) {
        zzafe zzafeVar;
        String str2;
        Map<String, zzafe> map = zza;
        synchronized (map) {
            zzafeVar = map.get(str);
        }
        if (zzafeVar != null) {
            str2 = "" + zza(zzafeVar.zzb(), zzafeVar.zza(), zzafeVar.zzb().contains(":"));
        } else {
            str2 = "" + d.u;
        }
        return str2 + "www.googleapis.com/identitytoolkit/v3/relyingparty";
    }

    @NonNull
    public static String zzc(String str) {
        zzafe zzafeVar;
        String str2;
        Map<String, zzafe> map = zza;
        synchronized (map) {
            zzafeVar = map.get(str);
        }
        if (zzafeVar != null) {
            str2 = "" + zza(zzafeVar.zzb(), zzafeVar.zza(), zzafeVar.zzb().contains(":"));
        } else {
            str2 = "" + d.u;
        }
        return str2 + "identitytoolkit.googleapis.com/v2";
    }

    @NonNull
    public static String zzd(String str) {
        zzafe zzafeVar;
        String str2;
        Map<String, zzafe> map = zza;
        synchronized (map) {
            zzafeVar = map.get(str);
        }
        if (zzafeVar != null) {
            str2 = "" + zza(zzafeVar.zzb(), zzafeVar.zza(), zzafeVar.zzb().contains(":"));
        } else {
            str2 = "" + d.u;
        }
        return str2 + "securetoken.googleapis.com/v1";
    }

    @NonNull
    public static String zza(String str) {
        zzafe zzafeVar;
        Map<String, zzafe> map = zza;
        synchronized (map) {
            zzafeVar = map.get(str);
        }
        if (zzafeVar != null) {
            return zza(zzafeVar.zzb(), zzafeVar.zza(), zzafeVar.zzb().contains(":")) + "emulator/auth/handler";
        }
        throw new IllegalStateException("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
    }

    public static void zza(String str, zzafd zzafdVar) {
        Map<String, List<WeakReference<zzafd>>> map = zzb;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    map.get(str).add(new WeakReference<>(zzafdVar));
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new WeakReference<>(zzafdVar));
                    map.put(str, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void zza(@NonNull lLi1LL lli1ll, @NonNull String str, int i) {
        String strILil = lli1ll.LlLI1().ILil();
        Map<String, zzafe> map = zza;
        synchronized (map) {
            map.put(strILil, new zzafe(str, i));
        }
        Map<String, List<WeakReference<zzafd>>> map2 = zzb;
        synchronized (map2) {
            try {
                if (map2.containsKey(strILil)) {
                    Iterator<WeakReference<zzafd>> it = map2.get(strILil).iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        zzafd zzafdVar = it.next().get();
                        if (zzafdVar != null) {
                            zzafdVar.zza();
                            z = true;
                        }
                    }
                    if (!z) {
                        zza.remove(strILil);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean zza(@NonNull lLi1LL lli1ll) {
        return zza.containsKey(lli1ll.LlLI1().ILil());
    }
}
