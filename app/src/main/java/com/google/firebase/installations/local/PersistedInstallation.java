package com.google.firebase.installations.local;

import com.google.firebase.lLi1LL;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class PersistedInstallation {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public File f27158IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f27159ILil;

    public enum RegistrationStatus {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public final JSONObject I1I() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(IL1Iii());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    public final File IL1Iii() {
        if (this.f27158IL1Iii == null) {
            synchronized (this) {
                try {
                    if (this.f27158IL1Iii == null) {
                        this.f27158IL1Iii = new File(this.f27159ILil.m6751Ll1().getFilesDir(), "PersistedInstallation." + this.f27159ILil.m6755llL1ii() + ".json");
                    }
                } finally {
                }
            }
        }
        return this.f27158IL1Iii;
    }

    public ILil ILil(ILil iLil) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", iLil.mo6714IL());
            jSONObject.put("Status", iLil.mo6716iILLL1().ordinal());
            jSONObject.put("AuthToken", iLil.ILil());
            jSONObject.put("RefreshToken", iLil.mo6717lLi1LL());
            jSONObject.put("TokenCreationEpochInSecs", iLil.mo6715IiL());
            jSONObject.put("ExpiresInSecs", iLil.I1I());
            jSONObject.put("FisError", iLil.Ilil());
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f27159ILil.m6751Ll1().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!fileCreateTempFile.renameTo(IL1Iii())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
        return iLil;
    }

    public PersistedInstallation(lLi1LL lli1ll) {
        this.f27159ILil = lli1ll;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ILil m6728IL() {
        JSONObject jSONObjectI1I = I1I();
        String strOptString = jSONObjectI1I.optString("Fid", null);
        int iOptInt = jSONObjectI1I.optInt("Status", RegistrationStatus.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectI1I.optString("AuthToken", null);
        String strOptString3 = jSONObjectI1I.optString("RefreshToken", null);
        long jOptLong = jSONObjectI1I.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectI1I.optLong("ExpiresInSecs", 0L);
        return ILil.IL1Iii().mo6718IL(strOptString).mo6720iILLL1(RegistrationStatus.values()[iOptInt]).ILil(strOptString2).mo6721lLi1LL(strOptString3).mo6719IiL(jOptLong).I1I(jOptLong2).Ilil(jSONObjectI1I.optString("FisError", null)).IL1Iii();
    }
}
