package p116il1L;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.List;
import lILi1lLl.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f30329I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30330IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30331ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f30332Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f15697IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final lLi1LL f15698IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f15699iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f15700lLi1LL;

    public static String ILil(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }

    public IL1Iii(String str, String str2, List list, String str3, String str4, String str5, String str6, lLi1LL lli1ll) {
        this.f30330IL1Iii = str;
        this.f30331ILil = str2;
        this.f30329I1I = list;
        this.f15697IL = str3;
        this.f30332Ilil = str4;
        this.f15700lLi1LL = str5;
        this.f15699iILLL1 = str6;
        this.f15698IiL = lli1ll;
    }

    public static IL1Iii IL1Iii(Context context, iILLl iilll, String str, String str2, List list, lLi1LL lli1ll) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strM10649iILLL1 = iilll.m10649iILLL1();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strILil = ILil(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new IL1Iii(str, str2, list, strM10649iILLL1, packageName, strILil, str3, lli1ll);
    }
}
