package L1iI1;

import java.io.File;

/* JADX INFO: renamed from: L1iI1.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IiL extends lLi1LL {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f22162ILil;

    @Override // L1iI1.lLi1LL
    public boolean ILil(File file, long j, int i) {
        return j <= this.f22162ILil;
    }

    public IiL(long j) {
        if (j > 0) {
            this.f22162ILil = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }
}
