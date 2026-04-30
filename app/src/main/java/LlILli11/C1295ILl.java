package LlILli11;

import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;

/* JADX INFO: renamed from: LlILli11.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C1295ILl extends lIiI {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public IL1Iii[] f2101ili11;

    public C1295ILl(lIiI liii, IL1Iii[] iL1IiiArr) {
        super(liii.f2149ill, liii.f2150, liii.f2148L11, liii.f23212i1);
        this.f2156LlIl = liii.f2156LlIl;
        this.f2154IIiI = liii.f2154IIiI;
        this.f2158lliiI1 = liii.f2158lliiI1;
        this.f2150 = liii.f2150;
        this.f23211LLL = liii.f23211LLL;
        this.f2157iI1iI = liii.f2157iI1iI;
        this.f2153I1L11L = liii.f2153I1L11L;
        this.f2155ILLIi = liii.f2155ILLIi;
        this.f2159li11 = liii.f2159li11;
        this.f23213iIilII1 = liii.f23213iIilII1;
        this.f2101ili11 = iL1IiiArr;
    }

    @Override // LlILli11.L11I
    /* JADX INFO: renamed from: I丨Ii */
    public void mo2557IIi() {
        IL1Iii[] iL1IiiArr = this.f2101ili11;
        if (iL1IiiArr != null) {
            int length = iL1IiiArr.length;
            for (int i = 0; i < length; i++) {
                this.f2101ili11[i].mo2557IIi();
            }
        }
        super.mo2557IIi();
    }

    @Override // LlILli11.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.env.ILL
    public L11I[] getAnnotations() {
        return this.f2101ili11;
    }

    @Override // LlILli11.lIiI
    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void mo2577li11() {
        IL1Iii[] iL1IiiArr = this.f2101ili11;
        if (iL1IiiArr != null) {
            int length = iL1IiiArr.length;
            for (int i = 0; i < length; i++) {
                this.f2101ili11[i].m2560ILLIi();
            }
        }
        super.mo2577li11();
    }

    @Override // LlILli11.lIiI
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(getClass().getName());
        if (this.f2101ili11 != null) {
            stringBuffer.append('\n');
            int i = 0;
            while (true) {
                IL1Iii[] iL1IiiArr = this.f2101ili11;
                if (i >= iL1IiiArr.length) {
                    break;
                }
                stringBuffer.append(iL1IiiArr[i]);
                stringBuffer.append('\n');
                i++;
            }
        }
        m2609LlLiLL(stringBuffer);
        return stringBuffer.toString();
    }
}
