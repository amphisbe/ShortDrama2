package com.google.android.gms.internal.p086firebaseauthapi;

import LLlIiil.ILL;
import LLlIiil.IiL;
import LLlIiil.Ll1;
import android.app.Activity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.auth.internal.zzad;
import com.google.firebase.auth.internal.zzaf;
import com.google.firebase.auth.internal.zzao;
import com.google.firebase.auth.internal.zzz;
import com.google.firebase.lLi1LL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p017IiLi.C1;
import p017IiLi.I11li1;
import p017IiLi.LIl;
import p017IiLi.LLL;
import p017IiLi.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class zzabj extends zzaei {
    public final Task<Void> zza(lLi1LL lli1ll, String str, String str2) {
        return zza((zzabi) new zzabi(str, str2).zza(lli1ll));
    }

    public final Task<Object> zzb(lLi1LL lli1ll, String str, String str2) {
        return zza((zzabl) new zzabl(str, str2).zza(lli1ll));
    }

    public final Task<Object> zzc(lLi1LL lli1ll, String str, String str2) {
        return zza((zzabp) new zzabp(str, str2).zza(lli1ll));
    }

    public final Task<Void> zzd(lLi1LL lli1ll, FirebaseUser firebaseUser, String str, LLL lll2) {
        return zza((zzacz) new zzacz(str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public zzabj(lLi1LL lli1ll, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = new zzadh(lli1ll, scheduledExecutorService);
        this.zzb = executor;
    }

    public final Task<Void> zza(lLi1LL lli1ll, String str, String str2, String str3) {
        return zza((zzabk) new zzabk(str, str2, str3).zza(lli1ll));
    }

    public final Task<Void> zzb(lLi1LL lli1ll, FirebaseUser firebaseUser, AuthCredential authCredential, String str, LLL lll2) {
        return zza((zzabz) new zzabz(authCredential, str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<AuthResult> zzc(lLi1LL lli1ll, FirebaseUser firebaseUser, AuthCredential authCredential, String str, LLL lll2) {
        return zza((zzaby) new zzaby(authCredential, str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<AuthResult> zza(lLi1LL lli1ll, String str, String str2, String str3, String str4, LIl lIl) {
        return zza((zzabn) new zzabn(str, str2, str3, str4).zza(lli1ll).zza(lIl));
    }

    public final Task<String> zzd(lLi1LL lli1ll, String str, String str2) {
        return zza((zzadd) new zzadd(str, str2).zza(lli1ll));
    }

    public final Task<AuthResult> zzb(lLi1LL lli1ll, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, String str, LLL lll2) {
        return zza((zzaca) new zzaca(emailAuthCredential, str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zzc(lLi1LL lli1ll, FirebaseUser firebaseUser, String str, LLL lll2) {
        return zza((zzacw) new zzacw(str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(FirebaseUser firebaseUser, lIlii lilii) {
        return zza((zzabm) new zzabm().zza(firebaseUser).zza(lilii).zza((I11li1) lilii));
    }

    public final Task<Void> zza(lLi1LL lli1ll, ILL ill, FirebaseUser firebaseUser, String str, LIl lIl) {
        zzaer.zza();
        zzabo zzaboVar = new zzabo(ill, firebaseUser.zze(), str, null);
        zzaboVar.zza(lli1ll).zza(lIl);
        return zza(zzaboVar);
    }

    public final Task<AuthResult> zzb(lLi1LL lli1ll, FirebaseUser firebaseUser, String str, String str2, String str3, String str4, LLL lll2) {
        return zza((zzacc) new zzacc(str, str2, str3, str4).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(lLi1LL lli1ll, Ll1 ll1, FirebaseUser firebaseUser, String str, String str2, LIl lIl) {
        zzabo zzaboVar = new zzabo(ll1, firebaseUser.zze(), str, str2);
        zzaboVar.zza(lli1ll).zza(lIl);
        return zza(zzaboVar);
    }

    public final Task<AuthResult> zzb(lLi1LL lli1ll, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, String str, LLL lll2) {
        zzaer.zza();
        return zza((zzace) new zzace(phoneAuthCredential, str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<AuthResult> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, ILL ill, String str, LIl lIl) {
        zzaer.zza();
        zzabr zzabrVar = new zzabr(ill, str, null);
        zzabrVar.zza(lli1ll).zza(lIl);
        if (firebaseUser != null) {
            zzabrVar.zza(firebaseUser);
        }
        return zza(zzabrVar);
    }

    public final Task<Void> zzb(lLi1LL lli1ll, String str, ActionCodeSettings actionCodeSettings, String str2, String str3) {
        actionCodeSettings.zza(6);
        return zza((zzaci) new zzaci(str, actionCodeSettings, str2, str3, "sendSignInLinkToEmail").zza(lli1ll));
    }

    public final Task<AuthResult> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, Ll1 ll1, String str, String str2, LIl lIl) {
        zzabr zzabrVar = new zzabr(ll1, str, str2);
        zzabrVar.zza(lli1ll).zza(lIl);
        if (firebaseUser != null) {
            zzabrVar.zza(firebaseUser);
        }
        return zza(zzabrVar);
    }

    public final Task<AuthResult> zzb(lLi1LL lli1ll, String str, String str2, String str3, String str4, LIl lIl) {
        return zza((zzacp) new zzacp(str, str2, str3, str4).zza(lli1ll).zza(lIl));
    }

    public final Task<IiL> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, String str, LLL lll2) {
        return zza((zzabq) new zzabq(str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<AuthResult> zzb(lLi1LL lli1ll, FirebaseUser firebaseUser, String str, LLL lll2) {
        Preconditions.checkNotNull(lli1ll);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(lll2);
        List listZzg = firebaseUser.zzg();
        if ((listZzg != null && !listZzg.contains(str)) || firebaseUser.I1()) {
            return Tasks.forException(zzadg.zza(new Status(17016, str)));
        }
        str.getClass();
        if (!str.equals("password")) {
            return zza((zzacx) new zzacx(str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
        }
        return zza((zzacu) new zzacu().zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<zzagh> zza() {
        return zza(new zzabt());
    }

    public final Task<zzagm> zza(String str, String str2) {
        return zza(new zzabs(str, str2));
    }

    public final Task<AuthResult> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, AuthCredential authCredential, String str, LLL lll2) {
        Preconditions.checkNotNull(lli1ll);
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(lll2);
        List listZzg = firebaseUser.zzg();
        if (listZzg != null && listZzg.contains(authCredential.mo6440ili11())) {
            return Tasks.forException(zzadg.zza(new Status(17015)));
        }
        if (authCredential instanceof EmailAuthCredential) {
            EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredential;
            if (!emailAuthCredential.zzf()) {
                return zza((zzabv) new zzabv(emailAuthCredential, str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
            }
            return zza((zzabw) new zzabw(emailAuthCredential).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
        }
        if (authCredential instanceof PhoneAuthCredential) {
            zzaer.zza();
            return zza((zzabx) new zzabx((PhoneAuthCredential) authCredential).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
        }
        Preconditions.checkNotNull(lli1ll);
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(lll2);
        return zza((zzabu) new zzabu(authCredential).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, String str, LLL lll2) {
        return zza((zzacb) new zzacb(emailAuthCredential, str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, String str, String str2, String str3, String str4, LLL lll2) {
        return zza((zzacd) new zzacd(str, str2, str3, str4).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, String str, LLL lll2) {
        zzaer.zza();
        return zza((zzacf) new zzacf(phoneAuthCredential, str).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, LLL lll2) {
        return zza((zzach) new zzach().zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(String str, String str2, String str3, String str4) {
        return zza(new zzacg(str, str2, str3, str4));
    }

    public final Task<Void> zza(lLi1LL lli1ll, ActionCodeSettings actionCodeSettings, String str) {
        return zza((zzacj) new zzacj(str, actionCodeSettings).zza(lli1ll));
    }

    public final Task<Void> zza(lLi1LL lli1ll, String str, ActionCodeSettings actionCodeSettings, String str2, String str3) {
        actionCodeSettings.zza(1);
        return zza((zzaci) new zzaci(str, actionCodeSettings, str2, str3, "sendPasswordResetEmail").zza(lli1ll));
    }

    public final Task<Void> zza(String str) {
        return zza(new zzacl(str));
    }

    public final Task<AuthResult> zza(lLi1LL lli1ll, LIl lIl, String str) {
        return zza((zzack) new zzack(str).zza(lli1ll).zza(lIl));
    }

    public final Task<AuthResult> zza(lLi1LL lli1ll, AuthCredential authCredential, String str, LIl lIl) {
        return zza((zzacn) new zzacn(authCredential, str).zza(lli1ll).zza(lIl));
    }

    public final Task<AuthResult> zza(lLi1LL lli1ll, String str, String str2, LIl lIl) {
        return zza((zzacm) new zzacm(str, str2).zza(lli1ll).zza(lIl));
    }

    public final Task<AuthResult> zza(lLi1LL lli1ll, EmailAuthCredential emailAuthCredential, String str, LIl lIl) {
        return zza((zzaco) new zzaco(emailAuthCredential, str).zza(lli1ll).zza(lIl));
    }

    public final Task<AuthResult> zza(lLi1LL lli1ll, PhoneAuthCredential phoneAuthCredential, String str, LIl lIl) {
        zzaer.zza();
        return zza((zzacr) new zzacr(phoneAuthCredential, str).zza(lli1ll).zza(lIl));
    }

    public final Task<Void> zza(zzao zzaoVar, String str, String str2, long j, boolean z, boolean z2, String str3, String str4, String str5, boolean z3, PhoneAuthProvider.IL1Iii iL1Iii, Executor executor, Activity activity) {
        zzacq zzacqVar = new zzacq(zzaoVar, str, str2, j, z, z2, str3, str4, str5, z3);
        zzacqVar.zza(iL1Iii, activity, executor, str);
        return zza(zzacqVar);
    }

    public final Task<zzahh> zza(zzao zzaoVar, String str) {
        return zza(new zzact(zzaoVar, str));
    }

    public final Task<Void> zza(zzao zzaoVar, PhoneMultiFactorInfo phoneMultiFactorInfo, String str, long j, boolean z, boolean z2, String str2, String str3, String str4, boolean z3, PhoneAuthProvider.IL1Iii iL1Iii, Executor executor, Activity activity) {
        zzacs zzacsVar = new zzacs(phoneMultiFactorInfo, Preconditions.checkNotEmpty(zzaoVar.zzc()), str, j, z, z2, str2, str3, str4, z3);
        zzacsVar.zza(iL1Iii, activity, executor, phoneMultiFactorInfo.mo6497LlLiLL());
        return zza(zzacsVar);
    }

    public final Task<Void> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, String str, String str2, LLL lll2) {
        return zza((zzacv) new zzacv(firebaseUser.zze(), str, str2).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, LLL lll2) {
        zzaer.zza();
        return zza((zzacy) new zzacy(phoneAuthCredential).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(lLi1LL lli1ll, FirebaseUser firebaseUser, UserProfileChangeRequest userProfileChangeRequest, LLL lll2) {
        return zza((zzadb) new zzadb(userProfileChangeRequest).zza(lli1ll).zza(firebaseUser).zza(lll2).zza((I11li1) lll2));
    }

    public final Task<Void> zza(String str, String str2, ActionCodeSettings actionCodeSettings) {
        actionCodeSettings.zza(7);
        return zza(new zzada(str, str2, actionCodeSettings));
    }

    public static zzad zza(lLi1LL lli1ll, zzage zzageVar) {
        Preconditions.checkNotNull(lli1ll);
        Preconditions.checkNotNull(zzageVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzz(zzageVar, "firebase"));
        List<zzagr> listZzl = zzageVar.zzl();
        if (listZzl != null && !listZzl.isEmpty()) {
            for (int i = 0; i < listZzl.size(); i++) {
                arrayList.add(new zzz(listZzl.get(i)));
            }
        }
        zzad zzadVar = new zzad(lli1ll, arrayList);
        zzadVar.LL(new zzaf(zzageVar.zzb(), zzageVar.zza()));
        zzadVar.zza(zzageVar.zzn());
        zzadVar.m6518i1I1I1l(zzageVar.zze());
        zzadVar.LI11(C1.ILil(zzageVar.zzk()));
        zzadVar.mo6484i11LL(zzageVar.zzd());
        return zzadVar;
    }

    public final void zza(lLi1LL lli1ll, zzagz zzagzVar, PhoneAuthProvider.IL1Iii iL1Iii, Activity activity, Executor executor) {
        zza((zzadc) new zzadc(zzagzVar).zza(lli1ll).zza(iL1Iii, activity, executor, zzagzVar.zzd()));
    }
}
