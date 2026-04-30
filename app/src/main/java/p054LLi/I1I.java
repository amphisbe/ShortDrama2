package p054LLi;

import java.util.logging.Level;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class I1I implements ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil f22724IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f22725ILil = true;

    public void I1I(boolean z) {
        this.f22725ILil = z;
    }

    @Override // p054LLi.ILil
    public void IL1Iii(Level level, String str) {
        if (this.f22725ILil) {
            this.f22724IL1Iii.IL1Iii(level, str);
        }
    }

    @Override // p054LLi.ILil
    public void ILil(Level level, String str, Throwable th) {
        if (this.f22725ILil) {
            this.f22724IL1Iii.ILil(level, str, th);
        }
    }

    public I1I(ILil iLil) {
        this.f22724IL1Iii = iLil;
    }
}
