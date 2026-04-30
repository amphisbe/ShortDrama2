package com.google.firebase.auth;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.internal.zzao;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public PhoneAuthProvider.IL1Iii f26776I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final FirebaseAuth f26777IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f26778ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Long f26779ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f26780Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Executor f7237IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public MultiFactorSession f7238IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f7239Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public PhoneMultiFactorInfo f7240L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public PhoneAuthProvider.ForceResendingToken f7241iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Activity f7242lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f7243il;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Long f26781I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final FirebaseAuth f26782IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26783ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Executor f26784Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public PhoneAuthProvider.IL1Iii f7244IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public MultiFactorSession f7245IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public PhoneMultiFactorInfo f7246L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public PhoneAuthProvider.ForceResendingToken f7247iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public Activity f7248lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public boolean f7249il;

        public final IL1Iii I1I(PhoneAuthProvider.IL1Iii iL1Iii) {
            this.f7244IL = iL1Iii;
            return this;
        }

        public final ILil IL1Iii() {
            Preconditions.checkNotNull(this.f26782IL1Iii, "FirebaseAuth instance cannot be null");
            Preconditions.checkNotNull(this.f26781I1I, "You must specify an auto-retrieval timeout; please call #setTimeout()");
            Preconditions.checkNotNull(this.f7244IL, "You must specify callbacks on your PhoneAuthOptions. Please call #setCallbacks()");
            this.f26784Ilil = this.f26782IL1Iii.LLL();
            if (this.f26781I1I.longValue() < 0 || this.f26781I1I.longValue() > 120) {
                throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
            }
            MultiFactorSession multiFactorSession = this.f7245IiL;
            if (multiFactorSession == null) {
                Preconditions.checkNotEmpty(this.f26783ILil, "The given phoneNumber is empty. Please set a non-empty phone number with #setPhoneNumber()");
                Preconditions.checkArgument(!this.f7249il, "You cannot require sms validation without setting a multi-factor session.");
                Preconditions.checkArgument(this.f7246L11I == null, "A phoneMultiFactorInfo must be set for second factor sign-in.");
            } else if (multiFactorSession == null || !((zzao) multiFactorSession).zzd()) {
                Preconditions.checkArgument(this.f7246L11I != null, "A phoneMultiFactorInfo must be set for second factor sign-in.");
                Preconditions.checkArgument(this.f26783ILil == null, "A phone number must not be set for MFA sign-in. A PhoneMultiFactorInfo should be set instead.");
            } else {
                Preconditions.checkNotEmpty(this.f26783ILil);
                Preconditions.checkArgument(this.f7246L11I == null, "Invalid MultiFactorSession - use the getSession method in MultiFactorResolver to get a valid sign-in session.");
            }
            return new ILil(this.f26782IL1Iii, this.f26781I1I, this.f7244IL, this.f26784Ilil, this.f26783ILil, this.f7248lLi1LL, this.f7247iILLL1, this.f7245IiL, this.f7246L11I, this.f7249il);
        }

        public final IL1Iii ILil(Activity activity) {
            this.f7248lLi1LL = activity;
            return this;
        }

        public final IL1Iii Ilil(Long l, TimeUnit timeUnit) {
            this.f26781I1I = Long.valueOf(TimeUnit.SECONDS.convert(l.longValue(), timeUnit));
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final IL1Iii m6496IL(String str) {
            this.f26783ILil = str;
            return this;
        }

        public IL1Iii(FirebaseAuth firebaseAuth) {
            this.f26782IL1Iii = (FirebaseAuth) Preconditions.checkNotNull(firebaseAuth);
        }
    }

    public final void I1I(boolean z) {
        this.f26778ILL = true;
    }

    public final void Ilil(boolean z) {
        this.f7239Ll1 = true;
    }

    public ILil(FirebaseAuth firebaseAuth, Long l, PhoneAuthProvider.IL1Iii iL1Iii, Executor executor, String str, Activity activity, PhoneAuthProvider.ForceResendingToken forceResendingToken, MultiFactorSession multiFactorSession, PhoneMultiFactorInfo phoneMultiFactorInfo, boolean z) {
        this.f26777IL1Iii = firebaseAuth;
        this.f26780Ilil = str;
        this.f26779ILil = l;
        this.f26776I1I = iL1Iii;
        this.f7242lLi1LL = activity;
        this.f7237IL = executor;
        this.f7241iILLL1 = forceResendingToken;
        this.f7238IiL = multiFactorSession;
        this.f7240L11I = phoneMultiFactorInfo;
        this.f7243il = z;
    }

    public static IL1Iii IL1Iii(FirebaseAuth firebaseAuth) {
        return new IL1Iii(firebaseAuth);
    }

    public final String ILL() {
        return this.f26780Ilil;
    }

    public final Activity ILil() {
        return this.f7242lLi1LL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean m6487ILl() {
        return this.f7243il;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final FirebaseAuth m6488IL() {
        return this.f26777IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final PhoneAuthProvider.IL1Iii m6489IiL() {
        return this.f26776I1I;
    }

    public final boolean Lil() {
        return this.f7239Ll1;
    }

    public final boolean LlLI1() {
        return this.f7238IiL != null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Executor m6490Ll1() {
        return this.f7237IL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final PhoneMultiFactorInfo m6491L11I() {
        return this.f7240L11I;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final PhoneAuthProvider.ForceResendingToken m6492iILLL1() {
        return this.f7241iILLL1;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m6493lIiI() {
        return this.f26778ILL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final MultiFactorSession m6494lLi1LL() {
        return this.f7238IiL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Long m6495il() {
        return this.f26779ILil;
    }
}
