package p135ii1LI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f30736IL1Iii = 0;

    public synchronized void I1I() {
        int i = this.f30736IL1Iii - 1;
        this.f30736IL1Iii = i;
        if (i == 0) {
            notifyAll();
        }
    }

    public synchronized void IL1Iii() {
        while (true) {
            int i = this.f30736IL1Iii;
            if (i >= 0) {
                this.f30736IL1Iii = i + 1;
            } else {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public synchronized void ILil() {
        while (true) {
            int i = this.f30736IL1Iii;
            if (i == 0) {
                this.f30736IL1Iii = i - 1;
            } else {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public synchronized void Ilil() {
        int i = this.f30736IL1Iii + 1;
        this.f30736IL1Iii = i;
        if (i == 0) {
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized boolean m10999IL() {
        if (this.f30736IL1Iii != 1) {
            return false;
        }
        this.f30736IL1Iii = -1;
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized void m11000lLi1LL() {
        Ilil();
        IL1Iii();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int i = this.f30736IL1Iii;
        if (i == 0) {
            stringBuffer.append("Monitor idle ");
        } else if (i < 0) {
            stringBuffer.append("Monitor writing ");
        } else if (i > 0) {
            stringBuffer.append("Monitor reading ");
        }
        stringBuffer.append("(status = ");
        stringBuffer.append(this.f30736IL1Iii);
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
