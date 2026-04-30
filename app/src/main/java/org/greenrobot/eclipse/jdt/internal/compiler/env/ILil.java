package org.greenrobot.eclipse.jdt.internal.compiler.env;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[] f32378IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f32379ILil;

    public ILil(char[] cArr, int i) {
        this(cArr, i, false);
    }

    public ILil(char[] cArr, int i, boolean z) {
        this.f32378IL1Iii = cArr;
        this.f32379ILil = z ? i | 33554432 : i;
    }

    public int IL1Iii() {
        return this.f32379ILil & (-33554433);
    }

    public boolean ILil() {
        return (this.f32379ILil & 33554432) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ILil)) {
            return false;
        }
        ILil iLil = (ILil) obj;
        if (this.f32379ILil != iLil.f32379ILil) {
            return false;
        }
        return p046LIIi.ILil.I11li1(this.f32378IL1Iii, iLil.f32378IL1Iii);
    }

    public int hashCode() {
        return (this.f32379ILil * 17) + p046LIIi.ILil.m1966lIII(this.f32378IL1Iii);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("pattern=");
        stringBuffer.append(this.f32378IL1Iii);
        int iIL1Iii = IL1Iii();
        if (iIL1Iii == 16777496) {
            stringBuffer.append(" (DISCOURAGED");
        } else if (iIL1Iii != 16777523) {
            stringBuffer.append(" (ACCESSIBLE");
        } else {
            stringBuffer.append(" (NON ACCESSIBLE");
        }
        if (ILil()) {
            stringBuffer.append(" | IGNORE IF BETTER");
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }
}
