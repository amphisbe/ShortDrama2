package org.greenrobot.osgi.service.prefs;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface IL1Iii {
    void I1I(String str, String str2);

    IL1Iii IL1Iii(String str);

    double Ilil(String str, double d);

    /* JADX INFO: renamed from: I丨L */
    String[] mo10189IL() throws BackingStoreException;

    /* JADX INFO: renamed from: I丨iL */
    String mo10190IiL();

    void flush() throws BackingStoreException;

    String get(String str, String str2);

    String[] keys() throws BackingStoreException;

    /* JADX INFO: renamed from: l丨Li1LL */
    IL1Iii mo10203lLi1LL();

    String name();

    void remove(String str);
}
