package com.tapjoy.internal;

import com.tapjoy.TJPrivacyPolicy;
import com.tapjoy.TJStatus;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class g1 {
    public final Boolean a;
    public final Boolean b;
    public final String c;
    public final String d;

    public g1() {
        Boolean bool;
        Boolean bool2;
        String str;
        Boolean bool3;
        String uSPrivacy = null;
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        TJPrivacyPolicy tJPrivacyPolicy = TJPrivacyPolicy.getInstance();
        TJStatus belowConsentAge = tJPrivacyPolicy.getBelowConsentAge();
        if (belowConsentAge != null) {
            bool = belowConsentAge.getBoolean();
        } else {
            bool = null;
        }
        this.a = bool;
        TJStatus subjectToGDPR = tJPrivacyPolicy.getSubjectToGDPR();
        if (subjectToGDPR != null) {
            bool2 = subjectToGDPR.getBoolean();
        } else {
            bool2 = null;
        }
        this.b = bool2;
        TJStatus userConsent = tJPrivacyPolicy.getUserConsent();
        if (userConsent != null && (bool3 = userConsent.getBoolean()) != null) {
            if (bool3.booleanValue()) {
                str = "1";
            } else {
                str = "0";
            }
        } else {
            str = null;
        }
        this.c = str;
        String uSPrivacy2 = tJPrivacyPolicy.getUSPrivacy();
        if (uSPrivacy2 != null && uSPrivacy2.length() != 0) {
            uSPrivacy = tJPrivacyPolicy.getUSPrivacy();
        }
        this.d = uSPrivacy;
    }
}
