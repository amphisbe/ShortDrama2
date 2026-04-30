package org.greenrobot.eclipse.jdt.internal.compiler.env;

import java.util.Arrays;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.env.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[] f32389IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public char[] f32390ILil;

    public char[] IL1Iii() {
        return this.f32390ILil;
    }

    public char[] ILil() {
        return this.f32389IL1Iii;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        iILLL1 iilll1 = (iILLL1) obj;
        if (Arrays.equals(this.f32390ILil, iilll1.f32390ILil)) {
            return Arrays.equals(this.f32389IL1Iii, iilll1.f32389IL1Iii);
        }
        return false;
    }

    public int hashCode() {
        return ((p046LIIi.ILil.m1966lIII(this.f32390ILil) + 31) * 31) + p046LIIi.ILil.m1966lIII(this.f32389IL1Iii);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f32389IL1Iii);
        stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
        stringBuffer.append(this.f32390ILil);
        return stringBuffer.toString();
    }

    public iILLL1(char[] cArr, char[] cArr2) {
        this.f32389IL1Iii = cArr;
        this.f32390ILil = cArr2;
    }
}
