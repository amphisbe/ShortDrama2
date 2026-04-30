package p116il1L;

import com.google.firebase.crashlytics.internal.common.FirebaseInstallationId;

/* JADX INFO: renamed from: il1L丨.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public interface IIi {

    /* JADX INFO: renamed from: il1L丨.I丨Ii$IL1Iii */
    public static abstract class IL1Iii {
        public abstract String I1I();

        public abstract String Ilil();

        /* JADX INFO: renamed from: I丨L */
        public abstract String mo10554IL();

        public static IL1Iii IL1Iii(String str, FirebaseInstallationId firebaseInstallationId) {
            return new I1I(str, firebaseInstallationId.getFid(), firebaseInstallationId.getAuthToken());
        }

        public static IL1Iii ILil(String str) {
            return new I1I(str, null, null);
        }
    }

    IL1Iii IL1Iii();
}
