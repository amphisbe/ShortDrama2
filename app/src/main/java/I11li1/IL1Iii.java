package I11li1;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f20996IL1Iii;

    public String I1I() {
        return IL1Iii().getPackageName() + "_preferences";
    }

    public Context IL1Iii() {
        return this.f20996IL1Iii;
    }

    public IL1Iii(Context context) {
        this.f20996IL1Iii = context;
    }

    public final SharedPreferences ILil() {
        return PreferenceManager.getDefaultSharedPreferences(IL1Iii());
    }

    public String Ilil(String str, String str2) {
        SharedPreferences sharedPreferencesILil = ILil();
        if (sharedPreferencesILil != null) {
            return sharedPreferencesILil.getString(str, str2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m0IL(String str, boolean z) {
        SharedPreferences sharedPreferencesILil = ILil();
        if (sharedPreferencesILil != null) {
            return sharedPreferencesILil.getBoolean(str, z);
        }
        return z;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m1iILLL1(String str, String str2) {
        SharedPreferences sharedPreferencesILil = ILil();
        if (sharedPreferencesILil != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesILil.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m2lLi1LL(String str, Boolean bool) {
        SharedPreferences sharedPreferencesILil = ILil();
        if (sharedPreferencesILil != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesILil.edit();
            editorEdit.putBoolean(str, bool.booleanValue());
            editorEdit.commit();
            return true;
        }
        return false;
    }
}
