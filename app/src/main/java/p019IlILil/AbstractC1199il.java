package p019IlILil;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: IlIL丨il.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class AbstractC1199il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final L11 f21770IL1Iii = new L11("PhoneskyVerificationUtils");

    public static boolean I1I(Signature[] signatureArr) {
        if (signatureArr == null || (signatureArr.length) == 0) {
            f21770IL1Iii.Ilil("Play Store package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            String strIL1Iii = L11I.IL1Iii(signature.toByteArray());
            arrayList.add(strIL1Iii);
            if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strIL1Iii)) {
                String str = Build.TAGS;
                if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strIL1Iii)) {
                }
            }
            return true;
        }
        L11 l112 = f21770IL1Iii;
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) ", ");
            }
        }
        l112.Ilil(String.format("Play Store package certs are not valid. Found these sha256 certs: [%s].", sb.toString()), new Object[0]);
        return false;
    }

    public static boolean ILil(Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                try {
                    if (I1I(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                        return true;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    f21770IL1Iii.Ilil("Play Store package is not found.", new Object[0]);
                }
            } else {
                f21770IL1Iii.Ilil("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            f21770IL1Iii.Ilil("Play Store package is not found.", new Object[0]);
        }
        return false;
    }

    public static int IL1Iii(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null && applicationInfo.enabled && I1I(packageInfo.signatures)) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }
}
