package iiiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class lI1I1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f30270IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f30271ILil = 0;

    public void I1I(int i) {
        this.f30270IL1Iii = 4;
        this.f30271ILil = i | this.f30271ILil;
    }

    public void ILil() {
        this.f30270IL1Iii = 1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m10483IL() {
        this.f30270IL1Iii = 2;
        this.f30271ILil = 0;
    }

    public void Ilil(StringBuffer stringBuffer) {
        stringBuffer.append("[");
        int kind = getKind();
        if (kind == 1) {
            stringBuffer.append('+');
        } else if (kind == 2) {
            stringBuffer.append('-');
        } else if (kind != 4) {
            stringBuffer.append('?');
        } else {
            stringBuffer.append('*');
        }
        stringBuffer.append("]: {");
        mo10484lLi1LL(stringBuffer, getFlags());
        stringBuffer.append("}");
    }

    public int getFlags() {
        return this.f30271ILil;
    }

    public int getKind() {
        return this.f30270IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean mo10484lLi1LL(StringBuffer stringBuffer, int i) {
        boolean z;
        if ((i & 2) != 0) {
            stringBuffer.append("MODIFIERS CHANGED");
            z = true;
        } else {
            z = false;
        }
        if ((i & 2048) == 0) {
            return z;
        }
        if (z) {
            stringBuffer.append(" | ");
        }
        stringBuffer.append("SUPER TYPES CHANGED");
        return true;
    }
}
