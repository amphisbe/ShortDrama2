package LI1;

import android.app.PendingIntent;
import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class I1I {
    public abstract long IL1Iii();

    public abstract List ILL();

    public abstract int ILil();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public abstract int mo1808IiL();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public abstract List mo1809Ll1();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public abstract long mo1810L11I();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract int mo1811iILLL1();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract PendingIntent mo1812lLi1LL();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public abstract List mo1813il();

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static I1I m1806lIiI(Bundle bundle) {
        return new lLi1LL(bundle.getInt("session_id"), bundle.getInt("status"), bundle.getInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE), bundle.getLong("bytes_downloaded"), bundle.getLong("total_bytes_to_download"), bundle.getStringArrayList("module_names"), bundle.getStringArrayList("languages"), (PendingIntent) bundle.getParcelable("user_confirmation_intent"), bundle.getParcelableArrayList("split_file_intents"));
    }

    public boolean I1I() {
        int iMo1808IiL = mo1808IiL();
        if (iMo1808IiL != 0 && iMo1808IiL != 5 && iMo1808IiL != 6 && iMo1808IiL != 7) {
            return false;
        }
        return true;
    }

    public List Ilil() {
        if (ILL() != null) {
            return new ArrayList(ILL());
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List m1807IL() {
        if (mo1813il() != null) {
            return new ArrayList(mo1813il());
        }
        return new ArrayList();
    }
}
