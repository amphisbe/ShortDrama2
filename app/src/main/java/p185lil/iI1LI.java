package p185lil;

import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;

/* JADX INFO: renamed from: l丨丨il.iI丨1LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iI1LI extends l1Lll {

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public TypeReference f32060LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public TypeReference[] f32061ii1IlLLL;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List m14146LlLiLL() {
        ArrayList arrayList = new ArrayList();
        TypeReference[] typeReferenceArr = this.f32061ii1IlLLL;
        if (typeReferenceArr != null) {
            for (TypeReference typeReference : typeReferenceArr) {
                Lil lil = typeReference.f32223LlIILI;
                if (lil != null) {
                    arrayList.add(lil);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef A[PHI: r6
  0x00ef: PHI (r6v4 org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) = 
  (r6v18 org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil)
  (r6v19 org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil)
  (r6v20 org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil)
 binds: [B:66:0x010c, B:52:0x00ce, B:54:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011b  */
    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m14145I(Il1iLLi.C1187il r15) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.iI1LI.m14145I(Il1iLLi.丨il):boolean");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer);
        stringBuffer.append("provides ");
        this.f32060LlIILI.LLL(0, stringBuffer);
        stringBuffer.append(" with ");
        int i2 = 0;
        while (true) {
            TypeReference[] typeReferenceArr = this.f32061ii1IlLLL;
            if (i2 >= typeReferenceArr.length) {
                stringBuffer.append(";");
                return stringBuffer;
            }
            typeReferenceArr[i2].LLL(0, stringBuffer);
            if (i2 < this.f32061ii1IlLLL.length - 1) {
                stringBuffer.append(", ");
            }
            i2++;
        }
    }
}
