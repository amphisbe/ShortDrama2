package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzel {

    @NotNull
    private final Map zza = new LinkedHashMap();

    @NotNull
    private final Set zzb = new LinkedHashSet();

    private final List zzh(List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zza((zzrr) it.next()));
        }
        return arrayList;
    }

    @Nullable
    public final Object zzb(int i) {
        return this.zza.remove(Integer.valueOf(i));
    }

    public final void zzc() {
        this.zza.clear();
    }

    public final void zzd(int i, @Nullable Object obj) {
        zze(173, obj);
        this.zzb.add(173);
    }

    public final void zze(int i, @Nullable Object obj) {
        this.zza.put(Integer.valueOf(i), obj);
    }

    @Nullable
    public final Object zza(@NotNull zzrr zzrrVar) throws zzby {
        int iZzQ = zzrrVar.zzQ();
        int i = iZzQ - 1;
        if (iZzQ != 0) {
            switch (i) {
                case 0:
                    return this.zza.get(Integer.valueOf(zzrrVar.zzi()));
                case 1:
                    return Boolean.valueOf(zzrrVar.zzO());
                case 2:
                    byte[] bArrZzl = zzrrVar.zzK().zzl();
                    if (bArrZzl.length == 1) {
                        return Byte.valueOf(bArrZzl[0]);
                    }
                    throw new zzby(4, 6, null);
                case 3:
                    String strZzM = zzrrVar.zzM();
                    if (strZzM.length() == 1) {
                        return Character.valueOf(strZzM.charAt(0));
                    }
                    throw new zzby(4, 6, null);
                case 4:
                    int iZzj = zzrrVar.zzj();
                    if (iZzj >= -32768 && iZzj <= 32767) {
                        return Short.valueOf((short) iZzj);
                    }
                    throw new zzby(4, 6, null);
                case 5:
                    return Integer.valueOf(zzrrVar.zzk());
                case 6:
                case 8:
                    throw new zzby(4, 6, null);
                case 7:
                    return Long.valueOf(zzrrVar.zzJ());
                case 9:
                    return Float.valueOf(zzrrVar.zzg());
                case 10:
                    return Double.valueOf(zzrrVar.zzf());
                case 11:
                    return zzrrVar.zzN();
                case 12:
                    return null;
                default:
                    throw new zzby(4, 5, null);
            }
        }
        throw null;
    }

    @NotNull
    public final Class[] zzf(@NotNull List list) {
        List listZzh = zzh(list);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzh, 10));
        Iterator it = listZzh.iterator();
        while (it.hasNext()) {
            arrayList.add(zzej.zza(it.next()));
        }
        return (Class[]) arrayList.toArray(new Class[0]);
    }

    @NotNull
    public final Object[] zzg(@NotNull List list) {
        return zzh(list).toArray(new Object[0]);
    }
}
