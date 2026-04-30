package p116il1L;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: renamed from: il1L丨.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class L111 {
    public abstract File I1I();

    public abstract CrashlyticsReport ILil();

    /* JADX INFO: renamed from: I丨L */
    public abstract String mo10555IL();

    public static L111 IL1Iii(CrashlyticsReport crashlyticsReport, String str, File file) {
        return new ILil(crashlyticsReport, str, file);
    }
}
