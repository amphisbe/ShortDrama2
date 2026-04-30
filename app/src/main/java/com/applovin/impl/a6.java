package com.applovin.impl;

import android.app.Activity;
import androidx.exifinterface.media.ExifInterface;
import com.applovin.impl.b6;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.facebook.internal.AnalyticsEvents;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a6 extends g5 {
    private final com.applovin.impl.sdk.k g;

    public a6(com.applovin.impl.sdk.k kVar) {
        super("TaskInitializeSdk", kVar, true);
        this.g = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.g.S().a(this.g.e().b());
    }

    private void f() {
        if (this.g.S().c()) {
            return;
        }
        Activity activityV0 = this.g.v0();
        if (activityV0 != null) {
            this.g.S().a(activityV0);
            return;
        }
        this.g.E().a(c2.p0, this.b + ":maybeInitializeAdapters()");
        this.g.r0().a(new p6(this.g, true, "initializeAdapters", new Runnable() { // from class: com.applovin.impl.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                this.f3811ill.e();
            }
        }), b6.b.CORE, TimeUnit.SECONDS.toMillis(1L));
    }

    private void g() {
        String str;
        boolean zC = this.g.p0().c();
        Map mapO = this.g.B().o();
        Map mapK = this.g.B().K();
        String strA = zC ? this.g.B().f().a() : "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (zC) {
            str = mapO.get("idfv") + " (use this for test devices)";
        } else {
            str = "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        }
        s2 s2Var = new s2();
        s2Var.a().a("=====AppLovin SDK=====");
        s2Var.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.g.a(v4.I3)).a("Ad Review Version", j.b()).a("OM SDK Version", this.g.e0().c());
        s2Var.a("===Device Info===").a("OS", k7.d()).a("GAID", strA).a("App Set ID", str).a(ExifInterface.TAG_MODEL, mapO.get("model")).a("Locale", mapO.get("locale")).a("Emulator", mapO.get("sim")).a("Tablet", mapO.get("is_tablet"));
        s2Var.a("===App Info===").a("Application ID", mapK.get("package_name")).a("Target SDK", mapK.get("target_sdk"));
        s2Var.a("===SDK Settings===").a("SDK Key", this.g.j0()).a("Mediation Provider", this.g.V()).a("TG", j7.a(this.g)).a("MD", this.g.a(v4.t)).a("Test Mode On", Boolean.valueOf(this.g.t0().c())).a("Verbose Logging On", Boolean.valueOf(zC));
        s2Var.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(p0.a(a()));
        s2Var.a("===MAX Terms and Privcay Policy Flow===");
        t0 t0VarY = this.g.y();
        boolean zJ = t0VarY.j();
        s2Var.a("Enabled", Boolean.valueOf(zJ));
        if (zJ) {
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.g.w().getConsentFlowUserGeography();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyD = t0VarY.d();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography2 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            String str2 = "Other";
            s2Var.a("Consent Flow Geography", consentFlowUserGeography == consentFlowUserGeography2 ? "GDPR" : consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN);
            if (k7.c(this.g)) {
                if (consentFlowUserGeographyD == consentFlowUserGeography2) {
                    str2 = "GDPR";
                } else if (consentFlowUserGeography != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) {
                    str2 = "None";
                }
                s2Var.a("Debug User Geography", str2);
            }
        }
        s2Var.a("Privacy Policy URI", t0VarY.f()).a("Terms of Service URI", t0VarY.h());
        s2Var.a("===CMP (CONSENT MANAGEMENT PLATFORM)===").a(this.g.s0().i());
        s2Var.a();
        com.applovin.impl.sdk.o.g("AppLovinSdk", s2Var.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0224 A[PHI: r8 r9 r10
  0x0224: PHI (r8v23 com.applovin.impl.sdk.o) = (r8v16 com.applovin.impl.sdk.o), (r8v75 com.applovin.impl.sdk.o) binds: [B:51:0x0222, B:35:0x0199] A[DONT_GENERATE, DONT_INLINE]
  0x0224: PHI (r9v17 java.lang.String) = (r9v13 java.lang.String), (r9v26 java.lang.String) binds: [B:51:0x0222, B:35:0x0199] A[DONT_GENERATE, DONT_INLINE]
  0x0224: PHI (r10v7 java.lang.StringBuilder) = (r10v6 java.lang.StringBuilder), (r10v11 java.lang.StringBuilder) binds: [B:51:0x0222, B:35:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.a6.run():void");
    }
}
