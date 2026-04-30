package p121ili11;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ConcurrentMap f30441IL1Iii = new ConcurrentHashMap();

    public static String ILil(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    public static p266.ILil I1I(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap concurrentMap = f30441IL1Iii;
        p266.ILil iLil = (p266.ILil) concurrentMap.get(packageName);
        if (iLil == null) {
            p266.ILil iLilM10705IL = m10705IL(context);
            p266.ILil iLil2 = (p266.ILil) concurrentMap.putIfAbsent(packageName, iLilM10705IL);
            if (iLil2 == null) {
                return iLilM10705IL;
            }
            return iLil2;
        }
        return iLil;
    }

    public static PackageInfo IL1Iii(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            context.getPackageName();
            return null;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static p266.ILil m10705IL(Context context) {
        return new IL(ILil(IL1Iii(context)));
    }
}
