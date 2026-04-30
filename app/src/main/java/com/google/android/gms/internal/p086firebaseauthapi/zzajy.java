package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.firebase-auth-api.zzajy.zza;
import com.google.android.gms.internal.p086firebaseauthapi.zzajy;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class zzajy<MessageType extends zzajy<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzaif<MessageType, BuilderType> {
    private static Map<Class<?>, zzajy<?, ?>> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzamn zzb = zzamn.zzc();

    public static abstract class zza<MessageType extends zzajy<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzaie<MessageType, BuilderType> {
        protected MessageType zza;
        private final MessageType zzb;

        public final BuilderType zza(MessageType messagetype) {
            if (this.zzb.equals(messagetype)) {
                return this;
            }
            if (!this.zza.zzu()) {
                zzi();
            }
            zza(this.zza, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaie
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zza zzaVar = (zza) this.zzb.zza(zzf.zze, null, null);
            zzaVar.zza = (MessageType) zzf();
            return zzaVar;
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzalf
        /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
        public MessageType zzf() {
            if (!this.zza.zzu()) {
                return this.zza;
            }
            this.zza.zzs();
            return this.zza;
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzale
        public final /* synthetic */ zzalc zzg() {
            return this.zzb;
        }

        public final void zzh() {
            if (this.zza.zzu()) {
                return;
            }
            zzi();
        }

        public void zzi() {
            MessageType messagetype = (MessageType) this.zzb.zzo();
            zza(messagetype, this.zza);
            this.zza = messagetype;
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzale
        public final boolean zzj() {
            return zzajy.zza(this.zza, false);
        }

        public zza(MessageType messagetype) {
            this.zzb = messagetype;
            if (!messagetype.zzu()) {
                this.zza = (MessageType) messagetype.zzo();
                return;
            }
            throw new IllegalArgumentException("Default instance must be immutable.");
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaie
        /* JADX INFO: renamed from: zzb */
        public final /* synthetic */ zzaie clone() {
            return (zza) clone();
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzalf
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public final MessageType zze() {
            MessageType messagetype = (MessageType) zzf();
            if (zzajy.zza(messagetype, true)) {
                return messagetype;
            }
            throw new zzaml(messagetype);
        }

        private static <MessageType> void zza(MessageType messagetype, MessageType messagetype2) {
            zzalr.zza().zza(messagetype).zza(messagetype, messagetype2);
        }
    }

    public static abstract class zzb<MessageType extends zzb<MessageType, BuilderType>, BuilderType> extends zzajy<MessageType, BuilderType> implements zzale {
        protected zzajr<zze> zzc = zzajr.zzb();

        public final zzajr<zze> zza() {
            if (this.zzc.zzf()) {
                this.zzc = (zzajr) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    public static class zzd<ContainingType extends zzalc, Type> extends zzajl<ContainingType, Type> {
    }

    public static final class zze implements zzajt<zze> {
        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajt
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajt
        public final zzalf zza(zzalf zzalfVar, zzalc zzalcVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajt
        public final zzamw zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajt
        public final zzand zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajt
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajt
        public final boolean zze() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajt
        public final zzall zza(zzall zzallVar, zzall zzallVar2) {
            throw new NoSuchMethodError();
        }
    }

    public enum zzf {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        private static final /* synthetic */ int[] zzh = {1, 2, 3, 4, 5, 6, 7};

        public static int[] zza() {
            return (int[]) zzh.clone();
        }
    }

    private final int zza() {
        return zzalr.zza().zza(this).zzb(this);
    }

    private final int zzb(zzalv<?> zzalvVar) {
        return zzalvVar == null ? zzalr.zza().zza(this).zza(this) : zzalvVar.zza(this);
    }

    public abstract Object zza(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzale
    public final boolean zzj() {
        return zza(this, true);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzalc
    public final int zzl() {
        return zza((zzalv) null);
    }

    public static class zzc<T extends zzajy<T, ?>> extends zzaig<T> {
        public zzc(T t) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzalr.zza().zza(this).zzb(this, (zzajy) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaif
    public final int zza(zzalv zzalvVar) {
        if (!zzu()) {
            if (zzi() != Integer.MAX_VALUE) {
                return zzi();
            }
            int iZzb = zzb((zzalv<?>) zzalvVar);
            zzb(iZzb);
            return iZzb;
        }
        int iZzb2 = zzb((zzalv<?>) zzalvVar);
        if (iZzb2 >= 0) {
            return iZzb2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZzb2);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzale
    public final /* synthetic */ zzalc zzg() {
        return (zzajy) zza(zzf.zzf, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaif
    public final int zzi() {
        return this.zzd & Integer.MAX_VALUE;
    }

    public final <MessageType extends zzajy<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> BuilderType zzm() {
        return (BuilderType) zza(zzf.zze, (Object) null, (Object) null);
    }

    public final BuilderType zzn() {
        return (BuilderType) ((zza) zza(zzf.zze, (Object) null, (Object) null)).zza(this);
    }

    public final MessageType zzo() {
        return (MessageType) zza(zzf.zzd, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzalc
    public final /* synthetic */ zzalf zzq() {
        return (zza) zza(zzf.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzalc
    public final /* synthetic */ zzalf zzr() {
        return ((zza) zza(zzf.zze, (Object) null, (Object) null)).zza(this);
    }

    public final void zzt() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean zzu() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    private static <T extends zzajy<T, ?>> T zzb(T t, zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        zzajb zzajbVarZzc = zzaipVar.zzc();
        T t2 = (T) zza(t, zzajbVarZzc, zzajkVar);
        zzajbVarZzc.zzb(0);
        return t2;
    }

    public static <E> zzakc<E> zzp() {
        return zzalq.zzd();
    }

    public int hashCode() {
        if (zzu()) {
            return zza();
        }
        if (this.zza == 0) {
            this.zza = zza();
        }
        return this.zza;
    }

    public String toString() {
        return zzalh.zza(this, super.toString());
    }

    public final void zzs() {
        zzalr.zza().zza(this).zzd(this);
        zzt();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaif
    public final void zzb(int i) {
        if (i >= 0) {
            this.zzd = (i & Integer.MAX_VALUE) | (this.zzd & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
    }

    private static <T extends zzajy<T, ?>> T zza(T t) throws zzakf {
        if (t == null || zza((zzajy) t, true)) {
            return t;
        }
        zzakf zzakfVarZza = new zzaml(t).zza();
        zzakfVarZza.getClass();
        throw zzakfVarZza;
    }

    public static <T extends zzajy<?, ?>> T zza(Class<T> cls) {
        T t = (T) zzc.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) zzc.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) ((zzajy) zzamp.zza(cls)).zza(zzf.zzf, (Object) null, (Object) null);
        if (t2 != null) {
            zzc.put((Class<?>) cls, t2);
            return t2;
        }
        throw new IllegalStateException();
    }

    public static <T extends zzajy<T, ?>> T zza(T t, zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (T) zza(zzb(t, zzaipVar, zzajkVar));
    }

    public static <T extends zzajy<T, ?>> T zza(T t, InputStream inputStream, zzajk zzajkVar) throws zzakf {
        zzajb zzajdVar;
        if (inputStream == null) {
            byte[] bArr = zzakb.zzb;
            zzajdVar = zzajb.zza(bArr, 0, bArr.length, false);
        } else {
            zzajdVar = new zzajd(inputStream);
        }
        return (T) zza(zza(t, zzajdVar, zzajkVar));
    }

    public static <T extends zzajy<T, ?>> T zza(T t, byte[] bArr, zzajk zzajkVar) throws zzakf {
        return (T) zza(zza(t, bArr, 0, bArr.length, zzajkVar));
    }

    private static <T extends zzajy<T, ?>> T zza(T t, zzajb zzajbVar, zzajk zzajkVar) throws zzakf {
        T t2 = (T) t.zzo();
        try {
            zzalv zzalvVarZza = zzalr.zza().zza(t2);
            zzalvVarZza.zza(t2, zzajf.zza(zzajbVar), zzajkVar);
            zzalvVarZza.zzd(t2);
            return t2;
        } catch (zzakf e) {
            if (e.zzl()) {
                throw new zzakf(e);
            }
            throw e;
        } catch (zzaml e2) {
            zzakf zzakfVarZza = e2.zza();
            zzakfVarZza.getClass();
            throw zzakfVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzakf) {
                throw ((zzakf) e3.getCause());
            }
            throw new zzakf(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzakf) {
                throw ((zzakf) e4.getCause());
            }
            throw e4;
        }
    }

    private static <T extends zzajy<T, ?>> T zza(T t, byte[] bArr, int i, int i2, zzajk zzajkVar) throws zzakf {
        if (i2 == 0) {
            return t;
        }
        T t2 = (T) t.zzo();
        try {
            zzalv zzalvVarZza = zzalr.zza().zza(t2);
            zzalvVarZza.zza(t2, bArr, 0, i2, new zzaik(zzajkVar));
            zzalvVarZza.zzd(t2);
            return t2;
        } catch (zzakf e) {
            if (e.zzl()) {
                throw new zzakf(e);
            }
            throw e;
        } catch (zzaml e2) {
            zzakf zzakfVarZza = e2.zza();
            zzakfVarZza.getClass();
            throw zzakfVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzakf) {
                throw ((zzakf) e3.getCause());
            }
            throw new zzakf(e3);
        } catch (IndexOutOfBoundsException unused) {
            zzakf zzakfVarZzj = zzakf.zzj();
            zzakfVarZzj.getClass();
            throw zzakfVarZzj;
        }
    }

    public static <E> zzakc<E> zza(zzakc<E> zzakcVar) {
        return zzakcVar.zza(zzakcVar.size() << 1);
    }

    public static Object zza(Method method, Object obj, Object... objArr) {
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

    public static Object zza(zzalc zzalcVar, String str, Object[] objArr) {
        return new zzalt(zzalcVar, str, objArr);
    }

    public static <T extends zzajy<?, ?>> void zza(Class<T> cls, T t) {
        t.zzt();
        zzc.put(cls, t);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzalc
    public final void zza(zzajg zzajgVar) throws IOException {
        zzalr.zza().zza(this).zza(this, zzajj.zza(zzajgVar));
    }

    public static final <T extends zzajy<T, ?>> boolean zza(T t, boolean z) {
        byte bByteValue = ((Byte) t.zza(zzf.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZze = zzalr.zza().zza(t).zze(t);
        if (z) {
            t.zza(zzf.zzb, zZze ? t : null, null);
        }
        return zZze;
    }
}
