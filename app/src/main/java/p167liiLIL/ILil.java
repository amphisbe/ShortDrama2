package p167liiLIL;

import LlIII.C1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public C1 f31368I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[] f31369IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Object[] f31370ILil;

    public void ILil(Object obj) {
        Object[] objArr = this.f31370ILil;
        if (objArr == null) {
            this.f31370ILil = new Object[]{obj};
            return;
        }
        int length = objArr.length;
        Object[] objArr2 = new Object[1 + length];
        this.f31370ILil = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.f31370ILil[length] = obj;
    }

    public String[] I1I(IL il2) {
        Object[] objArr = this.f31370ILil;
        int i = 0;
        if (objArr != null) {
            int length = objArr.length;
            if (length == 1 && this.f31368I1I == null) {
                int[] iArrLlLI1 = il2.f17236IL.LlLI1(objArr[0]);
                String[] strArr = new String[iArrLlLI1.length];
                int length2 = iArrLlLI1.length;
                while (i < length2) {
                    strArr[i] = il2.f17236IL.Lil(iArrLlLI1[i]);
                    i++;
                }
                return strArr;
            }
            for (int i2 = 0; i2 < length; i2++) {
                for (int i3 : il2.f17236IL.LlLI1(this.f31370ILil[i2])) {
                    IL1Iii(il2.f17236IL.Lil(i3));
                }
            }
        }
        C1 c1 = this.f31368I1I;
        if (c1 == null) {
            return p046LIIi.ILil.f22450I1I;
        }
        String[] strArr2 = new String[c1.f2076];
        Object[] objArr2 = c1.f2075ill;
        int length3 = objArr2.length;
        int i4 = 0;
        while (i < length3) {
            Object obj = objArr2[i];
            if (obj != null) {
                strArr2[i4] = (String) obj;
                i4++;
            }
            i++;
        }
        return strArr2;
    }

    public void IL1Iii(String str) {
        if (this.f31368I1I == null) {
            this.f31368I1I = new C1(3);
        }
        this.f31368I1I.IL1Iii(str);
    }

    public boolean Ilil() {
        return this.f31370ILil == null && this.f31368I1I == null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char[] m13283IL() {
        return this.f31369IL1Iii;
    }

    public ILil(char[] cArr, Object obj) {
        this.f31369IL1Iii = cArr;
        if (obj != null) {
            this.f31370ILil = new Object[]{obj};
        }
    }
}
