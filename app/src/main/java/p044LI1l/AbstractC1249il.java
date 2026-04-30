package p044LI1l;

import LiiLI.IL1Iii;
import LlLl111l.IL;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import org.json.JSONObject;

/* JADX INFO: renamed from: LI1丨l.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class AbstractC1249il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final IL1Iii f22419IL1Iii = new IL().m2653il(IL1Iii.f22378IL1Iii).m2651L11I();

    public abstract String I1I();

    public abstract String Ilil();

    /* JADX INFO: renamed from: I丨L */
    public abstract String mo1823IL();

    /* JADX INFO: renamed from: iI丨LLL1 */
    public abstract String mo1824iILLL1();

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract long mo1825lLi1LL();

    public static AbstractC1249il IL1Iii(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return ILil(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    public static AbstractC1249il ILil(String str, String str2, String str3, String str4, long j) {
        return new ILil(str, str2, m1870L11I(str3), str4, j);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m1870L11I(String str) {
        if (str.length() > 256) {
            return str.substring(0, 256);
        }
        return str;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL m1871IiL() {
        return CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii().mo6660IL(CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil.IL1Iii().I1I(mo1824iILLL1()).ILil(Ilil()).IL1Iii()).ILil(I1I()).I1I(mo1823IL()).Ilil(mo1825lLi1LL()).IL1Iii();
    }
}
