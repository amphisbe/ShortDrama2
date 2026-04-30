package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* JADX INFO: renamed from: com.google.firebase.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f26740I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f26741IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26742ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f26743Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f7194IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f7195iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f7196lLi1LL;

    public static Ll1 IL1Iii(Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new Ll1(string, stringResourceValueReader.getString("google_api_key"), stringResourceValueReader.getString("firebase_database_url"), stringResourceValueReader.getString("ga_trackingId"), stringResourceValueReader.getString("gcm_defaultSenderId"), stringResourceValueReader.getString("google_storage_bucket"), stringResourceValueReader.getString("project_id"));
    }

    public String I1I() {
        return this.f26742ILil;
    }

    public String ILil() {
        return this.f26741IL1Iii;
    }

    public String Ilil() {
        return this.f7195iILLL1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m6430IL() {
        return this.f26743Ilil;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Ll1)) {
            return false;
        }
        Ll1 ll1 = (Ll1) obj;
        return Objects.equal(this.f26742ILil, ll1.f26742ILil) && Objects.equal(this.f26741IL1Iii, ll1.f26741IL1Iii) && Objects.equal(this.f26740I1I, ll1.f26740I1I) && Objects.equal(this.f7194IL, ll1.f7194IL) && Objects.equal(this.f26743Ilil, ll1.f26743Ilil) && Objects.equal(this.f7196lLi1LL, ll1.f7196lLi1LL) && Objects.equal(this.f7195iILLL1, ll1.f7195iILLL1);
    }

    public int hashCode() {
        return Objects.hashCode(this.f26742ILil, this.f26741IL1Iii, this.f26740I1I, this.f7194IL, this.f26743Ilil, this.f7196lLi1LL, this.f7195iILLL1);
    }

    public Ll1(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.f26742ILil = str;
        this.f26741IL1Iii = str2;
        this.f26740I1I = str3;
        this.f7194IL = str4;
        this.f26743Ilil = str5;
        this.f7196lLi1LL = str6;
        this.f7195iILLL1 = str7;
    }

    public String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f26742ILil).add("apiKey", this.f26741IL1Iii).add("databaseUrl", this.f26740I1I).add("gcmSenderId", this.f26743Ilil).add("storageBucket", this.f7196lLi1LL).add("projectId", this.f7195iILLL1).toString();
    }
}
