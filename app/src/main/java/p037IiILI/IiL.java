package p037IiILI;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p092iIL.ILil;
import p092iIL.iILLL1;

/* JADX INFO: renamed from: I丨丨iILI.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Context f21989I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f21990IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILil f21991ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public PackageInfo f21992Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final iILLL1 f930IL;

    public IiL(Context context, iILLL1 iilll1, ILil iLil) {
        iILLL1 iilll12 = new iILLL1(new ILil(iilll1));
        this.f21990IL1Iii = iilll1;
        this.f21991ILil = iLil;
        this.f21989I1I = context;
        this.f930IL = iilll12;
    }

    public static X509Certificate Ilil(Signature signature) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
        } catch (CertificateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final PackageInfo m1256IL() {
        if (this.f21992Ilil == null) {
            try {
                this.f21992Ilil = this.f21989I1I.getPackageManager().getPackageInfo(this.f21989I1I.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        return this.f21992Ilil;
    }

    public final boolean I1I(File[] fileArr) {
        PackageInfo packageInfoM1256IL = m1256IL();
        ArrayList<X509Certificate> arrayList = null;
        if (packageInfoM1256IL != null && packageInfoM1256IL.signatures != null) {
            arrayList = new ArrayList();
            for (Signature signature : packageInfoM1256IL.signatures) {
                X509Certificate x509CertificateIlil = Ilil(signature);
                if (x509CertificateIlil != null) {
                    arrayList.add(x509CertificateIlil);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int length = fileArr.length;
        loop1: while (true) {
            length--;
            if (length >= 0) {
                try {
                    X509Certificate[][] x509CertificateArrIL1Iii = IIi.IL1Iii(fileArr[length].getAbsolutePath());
                    if (x509CertificateArrIL1Iii == null || x509CertificateArrIL1Iii.length == 0 || x509CertificateArrIL1Iii[0].length == 0 || arrayList.isEmpty()) {
                        break;
                    }
                    for (X509Certificate x509Certificate : arrayList) {
                        for (X509Certificate[] x509CertificateArr : x509CertificateArrIL1Iii) {
                            if (!x509CertificateArr[0].equals(x509Certificate)) {
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public final boolean IL1Iii(File[] fileArr) {
        long longVersionCode;
        PackageInfo packageInfoM1256IL = m1256IL();
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfoM1256IL.getLongVersionCode();
        } else {
            longVersionCode = packageInfoM1256IL.versionCode;
        }
        AssetManager assetManager = (AssetManager) L111.I1I(AssetManager.class);
        int length = fileArr.length;
        do {
            length--;
            if (length >= 0) {
                this.f930IL.ILil(assetManager, fileArr[length]);
            } else {
                return true;
            }
        } while (longVersionCode == this.f930IL.IL1Iii());
        return false;
    }

    public final boolean ILil(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!this.f21990IL1Iii.m10106iILLL1(((Intent) it.next()).getStringExtra("split_id")).exists()) {
                return false;
            }
        }
        return true;
    }
}
