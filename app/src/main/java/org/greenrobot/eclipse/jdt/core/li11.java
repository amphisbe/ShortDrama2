package org.greenrobot.eclipse.jdt.core;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.core.l丨丨i11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class li11 implements L11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f32201IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f32202ILil;

    public boolean equals(Object obj) {
        if (!(obj instanceof L11)) {
            return false;
        }
        L11 l112 = (L11) obj;
        return l112.getOffset() == this.f32201IL1Iii && l112.getLength() == this.f32202ILil;
    }

    @Override // org.greenrobot.eclipse.jdt.core.L11
    public int getLength() {
        return this.f32202ILil;
    }

    @Override // org.greenrobot.eclipse.jdt.core.L11
    public int getOffset() {
        return this.f32201IL1Iii;
    }

    public int hashCode() {
        return this.f32202ILil ^ this.f32201IL1Iii;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[offset=");
        stringBuffer.append(this.f32201IL1Iii);
        stringBuffer.append(", length=");
        stringBuffer.append(this.f32202ILil);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public li11(int i, int i2) {
        this.f32201IL1Iii = i;
        this.f32202ILil = i2;
    }
}
