package org.greenrobot.eclipse.jdt.internal.compiler.env;

import java.util.Arrays;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.env.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[] f32391IL1Iii;

    public char[] IL1Iii() {
        return this.f32391IL1Iii;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Arrays.equals(this.f32391IL1Iii, ((lLi1LL) obj).f32391IL1Iii);
        }
        return false;
    }

    public int hashCode() {
        return 31 + p046LIIi.ILil.m1966lIII(this.f32391IL1Iii);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f32391IL1Iii);
        stringBuffer.append(".class");
        return stringBuffer.toString();
    }

    public lLi1LL(char[] cArr) {
        this.f32391IL1Iii = cArr;
    }
}
