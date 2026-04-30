package LIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class Lil implements Runnable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public volatile boolean f1394L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final I11li1 f1395ill = new I11li1();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LlLI1 f1396;

    @Override // java.lang.Runnable
    public void run() {
        iIlLiL iillilI1I;
        while (true) {
            try {
                try {
                    iillilI1I = this.f1395ill.I1I(1000);
                } catch (InterruptedException unused) {
                    Thread.currentThread().getName();
                    this.f1394L11 = false;
                    return;
                }
            } catch (Throwable th) {
                this.f1394L11 = false;
                throw th;
            }
            if (iillilI1I == null) {
                synchronized (this) {
                    iillilI1I = this.f1395ill.ILil();
                    if (iillilI1I == null) {
                        this.f1394L11 = false;
                        this.f1394L11 = false;
                        return;
                    }
                    this.f1394L11 = false;
                    throw th;
                }
            }
            this.f1396.Ilil(iillilI1I);
        }
    }

    public Lil(LlLI1 llLI1) {
        this.f1396 = llLI1;
    }

    public void IL1Iii(l lVar, Object obj) {
        iIlLiL iillilIL1Iii = iIlLiL.IL1Iii(lVar, obj);
        synchronized (this) {
            try {
                this.f1395ill.IL1Iii(iillilIL1Iii);
                if (!this.f1394L11) {
                    this.f1394L11 = true;
                    this.f1396.I1I().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
