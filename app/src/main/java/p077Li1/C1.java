package p077Li1;

import LlIII.llI;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;

/* JADX INFO: renamed from: L丨i1.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1 extends C1307ILl {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public String f23477iIilII1;

    @Override // p077Li1.C1307ILl, p077Li1.I11li1
    /* JADX INFO: renamed from: iI丨LLL1 */
    public int mo2783iILLL1() {
        return 1;
    }

    public C1(File file, boolean z, I1I i1i, String str, String str2) {
        super(file, z, i1i, str2);
        this.f23477iIilII1 = str;
    }

    @Override // p077Li1.C1307ILl, p077Li1.l1IIi1.IL1Iii
    public LIll LLL(char[] cArr, String str, String str2, String str3, boolean z) throws Throwable {
        InputStream inputStream;
        char[] cArrName;
        if (!mo2790LLlI1(str, str2)) {
            return null;
        }
        ZipEntry entry = this.f23440LLL.getEntry(String.valueOf(str3.substring(0, str3.length() - 6)) + ".java");
        try {
            if (entry != null) {
                try {
                    inputStream = this.f23440LLL.getInputStream(entry);
                } catch (Throwable th) {
                    th = th;
                    inputStream = null;
                }
                try {
                    char[] cArrM2514lIiI = llI.m2514lIiI(inputStream, -1, this.f23477iIilII1);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    LlLLL llLLL = new LlLLL(cArrM2514lIiI, String.valueOf(str3.substring(0, str3.length() - 6)) + ".java", this.f23477iIilII1, this.f2359IIiI);
                    l lVar = this.f2361LlIl;
                    if (lVar == null) {
                        cArrName = null;
                    } else {
                        cArrName = lVar.name();
                    }
                    llLLL.f2397lliiI1 = cArrName;
                    return new LIll(llLLL, m2788lLi1LL(str3));
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            }
        } catch (IOException unused) {
        }
        return null;
    }
}
