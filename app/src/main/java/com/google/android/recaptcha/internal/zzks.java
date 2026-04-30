package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzkm;
import com.google.android.recaptcha.internal.zzks;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class zzks<MessageType extends zzks<MessageType, BuilderType>, BuilderType extends zzkm<MessageType, BuilderType>> extends zzig<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zznc zzc = zznc.zzc();

    public static final boolean zzH(zzks zzksVar, boolean z) {
        byte bByteValue = ((Byte) zzksVar.zzh(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzmg.zza().zzb(zzksVar.getClass()).zzl(zzksVar);
        if (z) {
            zzksVar.zzh(2, true != zZzl ? null : zzksVar, null);
        }
        return zZzl;
    }

    public static zzkq zzr(zzlx zzlxVar, Object obj, zzlx zzlxVar2, zzkv zzkvVar, int i, zznm zznmVar, Class cls) {
        return new zzkq(zzlxVar, "", null, new zzkp(null, i, zznmVar, false, false), cls);
    }

    public static zzks zzv(zzks zzksVar, byte[] bArr) throws zzlc {
        zzks zzksVarZzi = zzi(zzksVar, bArr, 0, bArr.length, zzkd.zza);
        zzg(zzksVarZzi);
        return zzksVarZzi;
    }

    public final void zzE() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void zzG(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean zzI() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final /* synthetic */ zzlw zzaa() {
        return (zzkm) zzh(5, null, null);
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final /* synthetic */ zzlw zzab() {
        zzkm zzkmVar = (zzkm) zzh(5, null, null);
        zzkmVar.zzg(this);
        return zzkmVar;
    }

    @Override // com.google.android.recaptcha.internal.zzly
    public final /* synthetic */ zzlx zzac() {
        return (zzks) zzh(6, null, null);
    }

    public abstract Object zzh(int i, Object obj, Object obj2);

    @Override // com.google.android.recaptcha.internal.zzly
    public final boolean zzo() {
        return zzH(this, true);
    }

    public final zzkm zzp() {
        return (zzkm) zzh(5, null, null);
    }

    public final zzkm zzq() {
        zzkm zzkmVar = (zzkm) zzh(5, null, null);
        zzkmVar.zzg(this);
        return zzkmVar;
    }

    public final zzks zzt() {
        return (zzks) zzh(4, null, null);
    }

    public static Object zzC(zzlx zzlxVar, String str, Object[] objArr) {
        return new zzmi(zzlxVar, str, objArr);
    }

    private static zzks zzg(zzks zzksVar) throws zzlc {
        if (zzksVar == null || zzksVar.zzo()) {
            return zzksVar;
        }
        throw new zzna(zzksVar).zza();
    }

    private static zzks zzi(zzks zzksVar, byte[] bArr, int i, int i2, zzkd zzkdVar) throws zzlc {
        if (i2 == 0) {
            return zzksVar;
        }
        zzks zzksVarZzt = zzksVar.zzt();
        try {
            zzmk zzmkVarZzb = zzmg.zza().zzb(zzksVarZzt.getClass());
            zzmkVarZzb.zzi(zzksVarZzt, bArr, 0, i2, new zzik(zzkdVar));
            zzmkVarZzb.zzf(zzksVarZzt);
            return zzksVarZzt;
        } catch (zzlc e) {
            if (e.zzk()) {
                throw new zzlc(e);
            }
            throw e;
        } catch (zzna e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzlc) {
                throw ((zzlc) e3.getCause());
            }
            throw new zzlc(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw zzlc.zzi();
        }
    }

    public static zzks zzs(Class cls) {
        Map map = zzb;
        zzks zzksVar = (zzks) map.get(cls);
        if (zzksVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzksVar = (zzks) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzksVar != null) {
            return zzksVar;
        }
        zzks zzksVar2 = (zzks) ((zzks) zzni.zze(cls)).zzh(6, null, null);
        if (zzksVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzksVar2);
        return zzksVar2;
    }

    public static zzks zzu(zzks zzksVar, InputStream inputStream) throws zzlc {
        zzjb zzizVar;
        int i = zzjb.zzd;
        if (inputStream == null) {
            byte[] bArr = zzla.zzb;
            int length = bArr.length;
            zzizVar = zzjb.zzH(bArr, 0, 0, false);
        } else {
            zzizVar = new zziz(inputStream, 4096, null);
        }
        zzkd zzkdVar = zzkd.zza;
        zzks zzksVarZzt = zzksVar.zzt();
        try {
            zzmk zzmkVarZzb = zzmg.zza().zzb(zzksVarZzt.getClass());
            zzmkVarZzb.zzh(zzksVarZzt, zzjc.zzq(zzizVar), zzkdVar);
            zzmkVarZzb.zzf(zzksVarZzt);
            zzg(zzksVarZzt);
            return zzksVarZzt;
        } catch (zzlc e) {
            if (e.zzk()) {
                throw new zzlc(e);
            }
            throw e;
        } catch (zzna e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzlc) {
                throw ((zzlc) e3.getCause());
            }
            throw new zzlc(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzlc) {
                throw ((zzlc) e4.getCause());
            }
            throw e4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzmg.zza().zzb(getClass()).zzk(this, (zzks) obj);
    }

    public static zzkz zzA(zzkz zzkzVar) {
        int i;
        int size = zzkzVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size + size;
        }
        return zzkzVar.zzd(i);
    }

    public static Object zzB(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void zzF(Class cls, zzks zzksVar) {
        zzksVar.zzE();
        zzb.put(cls, zzksVar);
    }

    private final int zzf(zzmk zzmkVar) {
        return zzmg.zza().zzb(getClass()).zza(this);
    }

    public static zzkx zzw() {
        return zzkt.zzf();
    }

    public static zzkx zzx(zzkx zzkxVar) {
        int i;
        int size = zzkxVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size + size;
        }
        return zzkxVar.zzd(i);
    }

    public static zzky zzy() {
        return zzlm.zzf();
    }

    public static zzkz zzz() {
        return zzmh.zze();
    }

    public final int hashCode() {
        if (!zzI()) {
            int i = this.zza;
            if (i == 0) {
                int iZzm = zzm();
                this.zza = iZzm;
                return iZzm;
            }
            return i;
        }
        return zzm();
    }

    public final String toString() {
        return zzlz.zza(this, super.toString());
    }

    public final void zzD() {
        zzmg.zza().zzb(getClass()).zzf(this);
        zzE();
    }

    @Override // com.google.android.recaptcha.internal.zzig
    public final int zza(zzmk zzmkVar) {
        if (zzI()) {
            int iZza = zzmkVar.zza(this);
            if (iZza >= 0) {
                return iZza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int iZza2 = zzmkVar.zza(this);
            if (iZza2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza2;
                return iZza2;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZza2);
        }
        return i;
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final void zze(zzjg zzjgVar) throws IOException {
        zzmg.zza().zzb(getClass()).zzj(this, zzjh.zza(zzjgVar));
    }

    public final int zzm() {
        return zzmg.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final int zzn() {
        if (zzI()) {
            int iZzf = zzf(null);
            if (iZzf >= 0) {
                return iZzf;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZzf);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZzf2 = zzf(null);
        if (iZzf2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZzf2;
            return iZzf2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZzf2);
    }
}
