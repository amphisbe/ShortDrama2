package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p086firebaseauthapi.zzag;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.internal.zzao;
import p017IiLi.i1;

/* JADX INFO: renamed from: com.google.firebase.auth.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class lLi1LL implements OnCompleteListener {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f26800I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ ILil f26801IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ String f26802ILil;

    public lLi1LL(FirebaseAuth firebaseAuth, ILil iLil, String str) {
        this.f26801IL1Iii = iLil;
        this.f26802ILil = str;
        this.f26800I1I = firebaseAuth;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        String strMo461IL;
        String strILil;
        String strI1I;
        if (task.isSuccessful()) {
            strMo461IL = ((i1) task.getResult()).mo461IL();
            strILil = ((i1) task.getResult()).ILil();
            strI1I = ((i1) task.getResult()).I1I();
        } else {
            Exception exception = task.getException();
            if (exception != null) {
                exception.getMessage();
            }
            if (exception != null && p017IiLi.I1I.m441L11I(exception)) {
                FirebaseAuth.m64551((FirebaseException) exception, this.f26801IL1Iii, this.f26802ILil);
                return;
            } else {
                strI1I = null;
                strMo461IL = null;
                strILil = null;
            }
        }
        long jLongValue = this.f26801IL1Iii.m6495il().longValue();
        PhoneAuthProvider.IL1Iii iL1IiiLlliI = this.f26800I1I.llliI(this.f26801IL1Iii.ILL(), this.f26801IL1Iii.m6489IiL());
        if (TextUtils.isEmpty(strMo461IL)) {
            iL1IiiLlliI = this.f26800I1I.I11L(this.f26801IL1Iii, iL1IiiLlliI, (i1) task.getResult());
        }
        PhoneAuthProvider.IL1Iii iL1Iii = iL1IiiLlliI;
        zzao zzaoVar = (zzao) Preconditions.checkNotNull(this.f26801IL1Iii.m6494lLi1LL());
        if (zzag.zzc(strI1I) && this.f26800I1I.llI() != null && this.f26800I1I.llI().m447IL("PHONE_PROVIDER")) {
            strI1I = "NO_RECAPTCHA";
        }
        String str = strI1I;
        if (zzaoVar.zzd()) {
            this.f26800I1I.f26758Ilil.zza(zzaoVar, (String) Preconditions.checkNotNull(this.f26801IL1Iii.ILL()), this.f26800I1I.f7220L11I, jLongValue, this.f26801IL1Iii.m6492iILLL1() != null, this.f26801IL1Iii.m6487ILl(), strMo461IL, strILil, str, this.f26800I1I.m6472li11(), iL1Iii, this.f26801IL1Iii.m6490Ll1(), this.f26801IL1Iii.ILil());
        } else {
            this.f26800I1I.f26758Ilil.zza(zzaoVar, (PhoneMultiFactorInfo) Preconditions.checkNotNull(this.f26801IL1Iii.m6491L11I()), this.f26800I1I.f7220L11I, jLongValue, this.f26801IL1Iii.m6492iILLL1() != null, this.f26801IL1Iii.m6487ILl(), strMo461IL, strILil, str, this.f26800I1I.m6472li11(), iL1Iii, this.f26801IL1Iii.m6490Ll1(), this.f26801IL1Iii.ILil());
        }
    }
}
