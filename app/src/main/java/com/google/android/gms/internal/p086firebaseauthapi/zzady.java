package com.google.android.gms.internal.p086firebaseauthapi;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.lLi1LL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p017IiLi.I11li1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class zzady<ResultT, CallbackT> implements zzaek<ResultT> {
    protected final int zza;
    protected lLi1LL zzc;
    protected FirebaseUser zzd;
    protected CallbackT zze;
    protected I11li1 zzf;
    protected zzadw<ResultT> zzg;
    protected Executor zzi;
    protected zzagl zzj;
    protected zzage zzk;
    protected zzafl zzl;
    protected zzagv zzm;
    protected AuthCredential zzn;
    protected String zzo;
    protected String zzp;
    protected zzzl zzq;
    protected zzagm zzr;
    protected zzagh zzs;
    protected zzahh zzt;
    private boolean zzu;
    protected final zzaea zzb = new zzaea(this);
    protected final List<PhoneAuthProvider.IL1Iii> zzh = new ArrayList();

    public static class zza extends LifecycleCallback {
        private final List<PhoneAuthProvider.IL1Iii> zza;

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        @MainThread
        public void onStop() {
            synchronized (this.zza) {
                this.zza.clear();
            }
        }

        private zza(LifecycleFragment lifecycleFragment, List<PhoneAuthProvider.IL1Iii> list) {
            super(lifecycleFragment);
            this.mLifecycleFragment.addCallback("PhoneAuthActivityStopCallback", this);
            this.zza = list;
        }

        public static void zza(Activity activity, List<PhoneAuthProvider.IL1Iii> list) {
            LifecycleFragment fragment = LifecycleCallback.getFragment(activity);
            if (((zza) fragment.getCallbackOrNull("PhoneAuthActivityStopCallback", zza.class)) == null) {
                new zza(fragment, list);
            }
        }
    }

    public abstract void zzb();

    public final void zzb(ResultT resultt) {
        this.zzu = true;
        this.zzg.zza(resultt, null);
    }

    public final zzady<ResultT, CallbackT> zza(CallbackT callbackt) {
        this.zze = (CallbackT) Preconditions.checkNotNull(callbackt, "external callback cannot be null");
        return this;
    }

    public zzady(int i) {
        this.zza = i;
    }

    public final zzady<ResultT, CallbackT> zza(I11li1 i11li1) {
        this.zzf = (I11li1) Preconditions.checkNotNull(i11li1, "external failure callback cannot be null");
        return this;
    }

    public final zzady<ResultT, CallbackT> zza(lLi1LL lli1ll) {
        this.zzc = (lLi1LL) Preconditions.checkNotNull(lli1ll, "firebaseApp cannot be null");
        return this;
    }

    public final zzady<ResultT, CallbackT> zza(FirebaseUser firebaseUser) {
        this.zzd = (FirebaseUser) Preconditions.checkNotNull(firebaseUser, "firebaseUser cannot be null");
        return this;
    }

    public final zzady<ResultT, CallbackT> zza(PhoneAuthProvider.IL1Iii iL1Iii, @Nullable Activity activity, Executor executor, String str) {
        PhoneAuthProvider.IL1Iii iL1IiiZza = zzaer.zza(str, iL1Iii, this);
        synchronized (this.zzh) {
            this.zzh.add((PhoneAuthProvider.IL1Iii) Preconditions.checkNotNull(iL1IiiZza));
        }
        if (activity != null) {
            zza.zza(activity, this.zzh);
        }
        this.zzi = (Executor) Preconditions.checkNotNull(executor);
        return this;
    }

    public static /* synthetic */ void zza(zzady zzadyVar) {
        zzadyVar.zzb();
        Preconditions.checkState(zzadyVar.zzu, "no success or failure set on method implementation");
    }

    public static /* synthetic */ void zza(zzady zzadyVar, Status status) {
        I11li1 i11li1 = zzadyVar.zzf;
        if (i11li1 != null) {
            i11li1.zza(status);
        }
    }

    public final void zza(Status status) {
        this.zzu = true;
        this.zzg.zza(null, status);
    }
}
