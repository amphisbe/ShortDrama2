package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzfxn {
    private final zzfzl zza;
    private final zzgam zzb;
    private final zzghy zzc;
    private final zzgjd zzd;
    private final long zze;
    private final zzifb zzf;
    private final long zzg;
    private final long zzh = System.currentTimeMillis();
    private final boolean zzi;
    private final long zzj;

    public final /* synthetic */ zzgam zzg() {
        return this.zzb;
    }

    public final com.google.common.util.concurrent.lL zza() {
        return this.zza.zza();
    }

    public final String zzb(Context context) {
        String string;
        boolean z = false;
        if (this.zzi) {
            if (System.currentTimeMillis() - this.zzh <= this.zzj) {
                z = true;
            }
        }
        zzgjb zzgjbVarZza = this.zzd.zza(3);
        try {
            try {
                try {
                    try {
                        zzgjbVarZza.zza();
                        string = (String) zzgui.zzj(this.zza.zzb(), new zzfxk(this, context), zzguz.zza()).get(z ? this.zzg : this.zze, TimeUnit.MILLISECONDS);
                    } catch (ExecutionException e) {
                        e = e;
                        Throwable cause = e.getCause();
                        if (cause != null) {
                            e = cause;
                        }
                        zzgjbVarZza.zzb(e);
                        string = Integer.toString(3);
                    } catch (Throwable th) {
                        zzgjbVarZza.zzb(th);
                        throw th;
                    }
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    zzgjbVarZza.zzb(e2);
                    string = "";
                }
            } catch (TimeoutException e3) {
                zzgjbVarZza.zzb(e3);
                string = z ? ((zzgdo) this.zzf.zzb()).zza(true, this.zzh) : Integer.toString(17);
            }
            zzgjbVarZza.zzc();
            return string;
        } catch (Throwable th2) {
            zzgjbVarZza.zzc();
            throw th2;
        }
    }

    public final String zzc(Context context, String str, View view, Activity activity) {
        String string;
        zzgjb zzgjbVarZza = this.zzd.zza(4);
        try {
            try {
                zzgjbVarZza.zza();
            } catch (InterruptedException e) {
                e = e;
            } catch (ExecutionException e2) {
                e = e2;
            } catch (TimeoutException e3) {
                e = e3;
            } catch (Throwable th) {
                th = th;
            }
            try {
                string = (String) zzgui.zzj(this.zza.zzb(), new zzfxl(this, context, null, view, activity), zzguz.zza()).get(this.zze, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e4) {
                e = e4;
                InterruptedException interruptedException = e;
                Thread.currentThread().interrupt();
                zzgjbVarZza.zzb(interruptedException);
                string = "";
            } catch (ExecutionException e5) {
                e = e5;
                Throwable th2 = e;
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                zzgjbVarZza.zzb(th2);
                string = Integer.toString(3);
            } catch (TimeoutException e6) {
                e = e6;
                zzgjbVarZza.zzb(e);
                string = Integer.toString(17);
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                zzgjbVarZza.zzb(th4);
                throw th4;
            }
            zzgjbVarZza.zzc();
            return string;
        } catch (Throwable th5) {
            zzgjbVarZza.zzc();
            throw th5;
        }
    }

    public final String zzd(Context context, String str, View view, Activity activity) {
        String string;
        zzgjb zzgjbVarZza = this.zzd.zza(5);
        try {
            try {
                zzgjbVarZza.zza();
            } catch (InterruptedException e) {
                e = e;
            } catch (ExecutionException e2) {
                e = e2;
            } catch (TimeoutException e3) {
                e = e3;
            } catch (Throwable th) {
                th = th;
            }
            try {
                string = (String) zzgui.zzj(this.zza.zzb(), new zzfxm(this, context, str, view, null), zzguz.zza()).get(this.zze, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e4) {
                e = e4;
                InterruptedException interruptedException = e;
                Thread.currentThread().interrupt();
                zzgjbVarZza.zzb(interruptedException);
                string = "";
            } catch (ExecutionException e5) {
                e = e5;
                Throwable th2 = e;
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                zzgjbVarZza.zzb(th2);
                string = Integer.toString(3);
            } catch (TimeoutException e6) {
                e = e6;
                zzgjbVarZza.zzb(e);
                string = Integer.toString(17);
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                zzgjbVarZza.zzb(th4);
                throw th4;
            }
            zzgjbVarZza.zzc();
            return string;
        } catch (Throwable th5) {
            zzgjbVarZza.zzc();
            throw th5;
        }
    }

    public final void zze(List list) {
        this.zzc.zza(list);
    }

    public final void zzf(InputEvent inputEvent) {
        this.zzb.zze(inputEvent);
    }

    public final int zzh() {
        return this.zzb.zzh();
    }

    public zzfxn(zzfzl zzfzlVar, zzgam zzgamVar, zzghy zzghyVar, zzgjd zzgjdVar, zzifb zzifbVar, zzfxt zzfxtVar) {
        this.zza = zzfzlVar;
        this.zzb = zzgamVar;
        this.zzc = zzghyVar;
        this.zzd = zzgjdVar;
        this.zze = zzfxtVar.zzh();
        this.zzf = zzifbVar;
        this.zzg = zzfxtVar.zzg();
        this.zzi = zzfxtVar.zzq();
        this.zzj = zzfxtVar.zzp();
    }
}
