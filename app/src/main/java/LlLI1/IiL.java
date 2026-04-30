package LlLI1;

import android.util.Pair;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.iILLl;
import com.airbnb.lottie.llL1ii;
import com.airbnb.lottie.network.FileExtension;
import iIi1.iILLL1;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: LlLI1.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f23229IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f23230ILil;

    public final L11I IL1Iii(String str, String str2) {
        Pair pairIL1Iii;
        if (str2 == null || (pairIL1Iii = this.f23229IL1Iii.IL1Iii(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) pairIL1Iii.first;
        InputStream inputStream = (InputStream) pairIL1Iii.second;
        iILLl iilllM3678l = fileExtension == FileExtension.ZIP ? llL1ii.m3678l(new ZipInputStream(inputStream), str) : llL1ii.Lil(inputStream, str);
        if (iilllM3678l.ILil() != null) {
            return (L11I) iilllM3678l.ILil();
        }
        return null;
    }

    public final iILLl ILil(String str, String str2) {
        iILLL1.IL1Iii("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                I1I i1iIL1Iii = this.f23230ILil.IL1Iii(str);
                if (!i1iIL1Iii.isSuccessful()) {
                    iILLl iilll = new iILLl((Throwable) new IllegalArgumentException(i1iIL1Iii.error()));
                    try {
                        i1iIL1Iii.close();
                        return iilll;
                    } catch (IOException e) {
                        iILLL1.m10138IL("LottieFetchResult close failed ", e);
                        return iilll;
                    }
                }
                iILLl iilllM2640IL = m2640IL(str, i1iIL1Iii.llliI(), i1iIL1Iii.I11L(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(iilllM2640IL.ILil() != null);
                iILLL1.IL1Iii(sb.toString());
                try {
                    i1iIL1Iii.close();
                    return iilllM2640IL;
                } catch (IOException e2) {
                    iILLL1.m10138IL("LottieFetchResult close failed ", e2);
                    return iilllM2640IL;
                }
            } catch (Exception e3) {
                iILLl iilll2 = new iILLl((Throwable) e3);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e4) {
                        iILLL1.m10138IL("LottieFetchResult close failed ", e4);
                    }
                }
                return iilll2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    iILLL1.m10138IL("LottieFetchResult close failed ", e5);
                }
            }
            throw th;
        }
    }

    public final iILLl Ilil(String str, InputStream inputStream, String str2) {
        return str2 == null ? llL1ii.Lil(inputStream, null) : llL1ii.Lil(new FileInputStream(this.f23229IL1Iii.m2643lLi1LL(str, inputStream, FileExtension.JSON).getAbsolutePath()), str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final iILLl m2640IL(String str, InputStream inputStream, String str2, String str3) {
        FileExtension fileExtension;
        iILLl iilllM2641lLi1LL;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            iILLL1.IL1Iii("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            iilllM2641lLi1LL = m2641lLi1LL(str, inputStream, str3);
        } else {
            iILLL1.IL1Iii("Received json response.");
            fileExtension = FileExtension.JSON;
            iilllM2641lLi1LL = Ilil(str, inputStream, str3);
        }
        if (str3 != null && iilllM2641lLi1LL.ILil() != null) {
            this.f23229IL1Iii.Ilil(str, fileExtension);
        }
        return iilllM2641lLi1LL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final iILLl m2641lLi1LL(String str, InputStream inputStream, String str2) {
        return str2 == null ? llL1ii.m3678l(new ZipInputStream(inputStream), null) : llL1ii.m3678l(new ZipInputStream(new FileInputStream(this.f23229IL1Iii.m2643lLi1LL(str, inputStream, FileExtension.ZIP))), str);
    }

    public IiL(iILLL1 iilll1, lLi1LL lli1ll) {
        this.f23229IL1Iii = iilll1;
        this.f23230ILil = lli1ll;
    }

    public iILLl I1I(String str, String str2) {
        L11I l11iIL1Iii = IL1Iii(str, str2);
        if (l11iIL1Iii != null) {
            return new iILLl(l11iIL1Iii);
        }
        iILLL1.IL1Iii("Animation for " + str + " not found in cache. Fetching from network.");
        return ILil(str, str2);
    }
}
