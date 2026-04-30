package p116il1L;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILil extends L111 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final File f30334I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final CrashlyticsReport f30335IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30336ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof L111) {
            L111 l111 = (L111) obj;
            if (this.f30335IL1Iii.equals(l111.ILil()) && this.f30336ILil.equals(l111.mo10555IL()) && this.f30334I1I.equals(l111.I1I())) {
                return true;
            }
        }
        return false;
    }

    @Override // p116il1L.L111
    public File I1I() {
        return this.f30334I1I;
    }

    @Override // p116il1L.L111
    public CrashlyticsReport ILil() {
        return this.f30335IL1Iii;
    }

    @Override // p116il1L.L111
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String mo10555IL() {
        return this.f30336ILil;
    }

    public int hashCode() {
        return ((((this.f30335IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f30336ILil.hashCode()) * 1000003) ^ this.f30334I1I.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f30335IL1Iii + ", sessionId=" + this.f30336ILil + ", reportFile=" + this.f30334I1I + "}";
    }

    public ILil(CrashlyticsReport crashlyticsReport, String str, File file) {
        if (crashlyticsReport != null) {
            this.f30335IL1Iii = crashlyticsReport;
            if (str != null) {
                this.f30336ILil = str;
                if (file != null) {
                    this.f30334I1I = file;
                    return;
                }
                throw new NullPointerException("Null reportFile");
            }
            throw new NullPointerException("Null sessionId");
        }
        throw new NullPointerException("Null report");
    }
}
