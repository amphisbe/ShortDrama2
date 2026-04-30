package LIIiL;

import android.content.Context;
import com.luck.picture.lib.R$string;
import com.smartdigimkt.n8.g;
import com.smartdigimkt.o1.b;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: LIIiL.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final SimpleDateFormat f22443IL1Iii = new SimpleDateFormat("yyyyMMddHHmmssSSS");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final SimpleDateFormat f22444ILil = new SimpleDateFormat("yyyy-MM");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final SimpleDateFormat f22442I1I = new SimpleDateFormat(g.a);

    public static String ILil(long j) {
        String str = j < 0 ? "-" : "";
        long jAbs = Math.abs(j) / 1000;
        long j2 = jAbs % 60;
        long j3 = (jAbs / 60) % 60;
        long j4 = jAbs / b.P;
        return j4 > 0 ? String.format(Locale.getDefault(), "%s%d:%02d:%02d", str, Long.valueOf(j4), Long.valueOf(j3), Long.valueOf(j2)) : String.format(Locale.getDefault(), "%s%02d:%02d", str, Long.valueOf(j3), Long.valueOf(j2));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static long m1908L11I(long j) {
        return (j / 1000) * 1000;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m1909iILLL1(long j) {
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = f22444ILil;
        return simpleDateFormat.format(date).equals(simpleDateFormat.format(new Date()));
    }

    public static String I1I(String str) {
        return str + f22443IL1Iii.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static int IL1Iii(long j) {
        try {
            return (int) Math.abs(m1906IL() - j);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static String Ilil(Context context, long j) {
        if (String.valueOf(j).length() <= 10) {
            j *= 1000;
        }
        if (m1907IiL(j)) {
            return context.getString(R$string.ps_current_week);
        }
        if (m1909iILLL1(j)) {
            return context.getString(R$string.ps_current_month);
        }
        return f22444ILil.format(Long.valueOf(j));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static long m1906IL() {
        String strM1923iILLL1 = iIlLiL.m1923iILLL1(Long.valueOf(System.currentTimeMillis()));
        if (strM1923iILLL1.length() > 10) {
            strM1923iILLL1 = strM1923iILLL1.substring(0, 10);
        }
        return iIlLiL.Ilil(strM1923iILLL1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m1907IiL(long j) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(3);
        calendar.setTime(new Date(j));
        if (calendar.get(3) == i) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m1910lLi1LL(long j) {
        if (String.valueOf(j).length() <= 10) {
            j *= 1000;
        }
        return f22442I1I.format(Long.valueOf(j));
    }
}
