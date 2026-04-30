package iiiL;

/* JADX INFO: renamed from: iiiL.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class lLi1LL implements p165lil.llI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ThreadLocal f30278IL1Iii = new ThreadLocal();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f30279ILil = "";

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f30277I1I = 0;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final p165lil.llI m10490lLi1LL() {
        return (p165lil.llI) this.f30278IL1Iii.get();
    }

    @Override // p165lil.llI
    public void I1I(boolean z) {
        p165lil.llI lliM10490lLi1LL = m10490lLi1LL();
        if (lliM10490lLi1LL != null) {
            lliM10490lLi1LL.I1I(z);
        }
    }

    @Override // p165lil.llI
    public void IL1Iii(String str) {
        p165lil.llI lliM10490lLi1LL = m10490lLi1LL();
        if (lliM10490lLi1LL != null) {
            lliM10490lLi1LL.IL1Iii(str);
        }
        this.f30279ILil = str;
    }

    @Override // p165lil.llI
    public void ILil(int i) {
        p165lil.llI lliM10490lLi1LL = m10490lLi1LL();
        if (lliM10490lLi1LL != null) {
            lliM10490lLi1LL.ILil(i);
        }
        synchronized (this) {
            this.f30277I1I += i;
        }
    }

    @Override // p165lil.llI
    public void Ilil(String str) {
        p165lil.llI lliM10490lLi1LL = m10490lLi1LL();
        if (lliM10490lLi1LL != null) {
            lliM10490lLi1LL.Ilil(str);
        }
    }

    @Override // p165lil.llI
    /* JADX INFO: renamed from: I丨L */
    public void mo10372IL(String str, int i) {
        p165lil.llI lliM10490lLi1LL = m10490lLi1LL();
        if (lliM10490lLi1LL != null) {
            lliM10490lLi1LL.mo10372IL(str, i);
        }
    }

    @Override // p165lil.llI
    public void done() {
        p165lil.llI lliM10490lLi1LL = m10490lLi1LL();
        if (lliM10490lLi1LL != null) {
            lliM10490lLi1LL.done();
        }
        this.f30277I1I = 0;
        this.f30279ILil = "";
    }

    @Override // p165lil.llI
    public boolean isCanceled() {
        p165lil.llI lliM10490lLi1LL = m10490lLi1LL();
        if (lliM10490lLi1LL != null) {
            return lliM10490lLi1LL.isCanceled();
        }
        return false;
    }
}
