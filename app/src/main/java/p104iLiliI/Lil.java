package p104iLiliI;

import IL.IL1Iii;
import IL.ILil;
import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class Lil {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Lil f15457IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f30145IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final long f30144ILil = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Pattern f30143I1I = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Lil m10287IL(IL1Iii iL1Iii) {
        if (f15457IL == null) {
            f15457IL = new Lil(iL1Iii);
        }
        return f15457IL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m10288IiL(String str) {
        return str.contains(":");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m10289iILLL1(String str) {
        return f30143I1I.matcher(str).matches();
    }

    public long IL1Iii() {
        return this.f30145IL1Iii.currentTimeMillis();
    }

    public long ILil() {
        return TimeUnit.MILLISECONDS.toSeconds(IL1Iii());
    }

    public Lil(IL1Iii iL1Iii) {
        this.f30145IL1Iii = iL1Iii;
    }

    public static Lil I1I() {
        return m10287IL(ILil.IL1Iii());
    }

    public long Ilil() {
        return (long) (Math.random() * 1000.0d);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m10290lLi1LL(com.google.firebase.installations.local.ILil iLil) {
        if (TextUtils.isEmpty(iLil.ILil()) || iLil.mo6715IiL() + iLil.I1I() < ILil() + f30144ILil) {
            return true;
        }
        return false;
    }
}
