package com.google.android.ump;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ConsentRequestParameters {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ConsentDebugSettings f26482I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final boolean f26483IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26484ILil;

    public static final class Builder {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public ConsentDebugSettings f26485I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f26486IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26487ILil;

        public ConsentRequestParameters build() {
            return new ConsentRequestParameters(this, null);
        }

        public Builder setAdMobAppId(String str) {
            this.f26487ILil = str;
            return this;
        }

        public Builder setConsentDebugSettings(ConsentDebugSettings consentDebugSettings) {
            this.f26485I1I = consentDebugSettings;
            return this;
        }

        public Builder setTagForUnderAgeOfConsent(boolean z) {
            this.f26486IL1Iii = z;
            return this;
        }
    }

    public /* synthetic */ ConsentRequestParameters(Builder builder, zzb zzbVar) {
        this.f26483IL1Iii = builder.f26486IL1Iii;
        this.f26484ILil = builder.f26487ILil;
        this.f26482I1I = builder.f26485I1I;
    }

    public ConsentDebugSettings getConsentDebugSettings() {
        return this.f26482I1I;
    }

    public boolean isTagForUnderAgeOfConsent() {
        return this.f26483IL1Iii;
    }

    public final String zza() {
        return this.f26484ILil;
    }
}
