package io.adjoe.sdk.internal;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p034Il.AbstractC1212i;
import p034Il.AbstractC1215lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class iIlLiL extends AbstractC1212i {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f15934ill;

    public static class IL1Iii extends AbstractC1212i {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public boolean f15935I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public String f15936IIiI;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public boolean f15937ILLIi;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final long f15938L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public String f30609LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final String f15939LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public String f15940iI1iI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f15941ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public String f15942lliiI1;

        /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
        public String f15943li11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final String f15944;

        public final void I1I(String str, String str2) {
            this.f15936IIiI = str;
            this.f15942lliiI1 = str2;
            this.f30609LLL = "offerwall";
        }

        public final JSONObject IL1Iii() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("AppID", this.f15941ill);
            jSONObject.put("InstalledAt", this.f15944);
            jSONObject.put("InstalledAtInUnixTime", this.f15938L11);
            jSONObject.put("DeviceTimeZoneID", this.f15939LlIl);
            if (!AbstractC1215lL.I1I(this.f15936IIiI) || !AbstractC1215lL.I1I(this.f15942lliiI1)) {
                JSONObject jSONObject2 = new JSONObject();
                if (!AbstractC1215lL.I1I(this.f15936IIiI)) {
                    jSONObject2.put("ClickUUID", this.f15936IIiI);
                }
                if (!AbstractC1215lL.I1I(this.f15942lliiI1)) {
                    jSONObject2.put("ViewUUID", this.f15942lliiI1);
                }
                jSONObject2.put("AdFormat", this.f30609LLL);
                jSONObject.put("InstallSource", jSONObject2);
            }
            jSONObject.put("Installer", this.f15940iI1iI);
            if (this.f15935I1L11L) {
                jSONObject.put("HasLaunchIntent", true);
            }
            if (this.f15937ILLIi) {
                jSONObject.put("HasSystemFlag", true);
            }
            jSONObject.put("Signatures", this.f15943li11);
            return jSONObject;
        }

        public final void ILil(String str) {
            this.f15940iI1iI = str;
        }

        public final void Ilil(String str) {
            this.f15943li11 = str;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m10886IL(boolean z) {
            this.f15935I1L11L = z;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m10887lLi1LL(boolean z) {
            this.f15937ILLIi = z;
        }

        public IL1Iii(String str, String str2, long j, String str3) {
            this.f15941ill = str;
            this.f15944 = str2;
            this.f15938L11 = j;
            this.f15939LlIl = str3;
        }
    }

    public final JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Platform", "android");
        jSONObject.put("PartnerAppsOnly", false);
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f15934ill.iterator();
        while (it.hasNext()) {
            jSONArray.put(((IL1Iii) it.next()).IL1Iii());
        }
        jSONObject.put("UserApps", jSONArray);
        return jSONObject;
    }

    public iIlLiL(List list) {
        this.f15934ill = list;
    }
}
