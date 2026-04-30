package org.greenrobot.eclipse.jdt.internal.compiler.env;

import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f32372I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil[] f32373IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public byte f32374ILil;

    public final int I1I(ILil[] iLilArr) {
        if (iLilArr == null) {
            return 0;
        }
        int length = iLilArr.length;
        int iHashCode = 1;
        for (int i = 0; i < length; i++) {
            int i2 = iHashCode * 31;
            ILil iLil = iLilArr[i];
            iHashCode = i2 + (iLil == null ? 0 : iLil.hashCode());
        }
        return iHashCode;
    }

    public boolean equals(Object obj) {
        String str;
        int length;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I1I)) {
            return false;
        }
        I1I i1i = (I1I) obj;
        if (this.f32374ILil != i1i.f32374ILil || (((str = this.f32372I1I) == null && i1i.f32372I1I != null) || !str.equals(i1i.f32372I1I) || (length = this.f32373IL1Iii.length) != i1i.f32373IL1Iii.length)) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (!this.f32373IL1Iii[i].equals(i1i.f32373IL1Iii[i])) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return m14691IL(true);
    }

    public ILil[] IL1Iii() {
        return this.f32373IL1Iii;
    }

    public IL1Iii ILil(char[] cArr) {
        int length = this.f32373IL1Iii.length;
        for (int i = 0; i < length; i++) {
            ILil iLil = this.f32373IL1Iii[i];
            if (p046LIIi.ILil.m1952LlIl(iLil.f32378IL1Iii, cArr, true, IOUtils.DIR_SEPARATOR_UNIX)) {
                int iIL1Iii = iLil.IL1Iii();
                if (iIL1Iii == 16777496 || iIL1Iii == 16777523) {
                    return new IL1Iii(iLil, this.f32374ILil, this.f32372I1I);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m14691IL(boolean z) {
        StringBuffer stringBuffer = new StringBuffer(200);
        stringBuffer.append("AccessRuleSet {");
        if (z) {
            stringBuffer.append('\n');
        }
        int length = this.f32373IL1Iii.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                stringBuffer.append('\t');
            }
            stringBuffer.append(this.f32373IL1Iii[i]);
            if (z) {
                stringBuffer.append('\n');
            } else if (i < length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("} [classpath entry: ");
        stringBuffer.append(this.f32372I1I);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public int hashCode() {
        int iI1I = (I1I(this.f32373IL1Iii) + 31) * 31;
        String str = this.f32372I1I;
        return ((iI1I + (str == null ? 0 : str.hashCode())) * 31) + this.f32374ILil;
    }

    public I1I(ILil[] iLilArr, byte b, String str) {
        this.f32373IL1Iii = iLilArr;
        this.f32374ILil = b;
        this.f32372I1I = str;
    }
}
