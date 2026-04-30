package com.google.android.ump;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.consent_sdk.zzcm;
import com.google.android.gms.internal.consent_sdk.zzcu;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ConsentDebugSettings {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final boolean f26477IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f26478ILil;

    public static class Builder {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Context f26481ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f6446IL;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f26480IL1Iii = new ArrayList();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26479I1I = 0;

        @RecentlyNonNull
        public ConsentDebugSettings build() {
            boolean z = true;
            if (!zzcu.zza(true) && !this.f26480IL1Iii.contains(zzcm.zza(this.f26481ILil)) && !this.f6446IL) {
                z = false;
            }
            return new ConsentDebugSettings(z, this, null);
        }

        @RecentlyNonNull
        public Builder setDebugGeography(int i) {
            this.f26479I1I = i;
            return this;
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setForceTesting(boolean z) {
            this.f6446IL = z;
            return this;
        }

        @RecentlyNonNull
        public Builder addTestDeviceHashedId(@RecentlyNonNull String str) {
            this.f26480IL1Iii.add(str);
            return this;
        }

        public Builder(@RecentlyNonNull Context context) {
            this.f26481ILil = context.getApplicationContext();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DebugGeography {
        public static final int DEBUG_GEOGRAPHY_DISABLED = 0;
        public static final int DEBUG_GEOGRAPHY_EEA = 1;

        @Deprecated
        public static final int DEBUG_GEOGRAPHY_NOT_EEA = 2;
        public static final int DEBUG_GEOGRAPHY_OTHER = 4;
        public static final int DEBUG_GEOGRAPHY_REGULATED_US_STATE = 3;
    }

    public /* synthetic */ ConsentDebugSettings(boolean z, Builder builder, zza zzaVar) {
        this.f26477IL1Iii = z;
        this.f26478ILil = builder.f26479I1I;
    }

    public int getDebugGeography() {
        return this.f26478ILil;
    }

    public boolean isTestDevice() {
        return this.f26477IL1Iii;
    }
}
