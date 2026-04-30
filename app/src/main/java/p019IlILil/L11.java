package p019IlILil;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: renamed from: IlIL丨il.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class L11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21755IL1Iii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m993lLi1LL(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                "Unable to format ".concat(String.valueOf(str2));
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return str + " : " + str2;
    }

    public final int I1I(Throwable th, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m993lLi1LL(this.f21755IL1Iii, str, objArr), th);
        }
        return 0;
    }

    public final int IL1Iii(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            return Log.d("PlayCore", m993lLi1LL(this.f21755IL1Iii, str, objArr));
        }
        return 0;
    }

    public final int ILil(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m993lLi1LL(this.f21755IL1Iii, str, objArr));
        }
        return 0;
    }

    public final int Ilil(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m993lLi1LL(this.f21755IL1Iii, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int m994IL(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m993lLi1LL(this.f21755IL1Iii, str, objArr));
        }
        return 0;
    }

    public L11(String str) {
        this.f21755IL1Iii = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }
}
