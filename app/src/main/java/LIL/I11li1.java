package LIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I11li1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public iIlLiL f22496IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public iIlLiL f22497ILil;

    public synchronized iIlLiL I1I(int i) {
        try {
            if (this.f22496IL1Iii == null) {
                wait(i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return ILil();
    }

    public synchronized void IL1Iii(iIlLiL iillil) {
        try {
            if (iillil == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            iIlLiL iillil2 = this.f22497ILil;
            if (iillil2 != null) {
                iillil2.f22514I1I = iillil;
                this.f22497ILil = iillil;
            } else {
                if (this.f22496IL1Iii != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f22497ILil = iillil;
                this.f22496IL1Iii = iillil;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized iIlLiL ILil() {
        iIlLiL iillil;
        iillil = this.f22496IL1Iii;
        if (iillil != null) {
            iIlLiL iillil2 = iillil.f22514I1I;
            this.f22496IL1Iii = iillil2;
            if (iillil2 == null) {
                this.f22497ILil = null;
            }
        }
        return iillil;
    }
}
