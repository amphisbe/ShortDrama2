package p243iILLl;

import java.io.File;
import p243iILLl.IL1Iii;

/* JADX INFO: renamed from: 丨iI丨丨LLl.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL implements IL1Iii.InterfaceC1139IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f33562IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f33563ILil;

    /* JADX INFO: renamed from: 丨iI丨丨LLl.I丨L$IL1Iii */
    public interface IL1Iii {
        File IL1Iii();
    }

    @Override // p243iILLl.IL1Iii.InterfaceC1139IL1Iii
    public p243iILLl.IL1Iii build() {
        File fileIL1Iii = this.f33563ILil.IL1Iii();
        if (fileIL1Iii == null) {
            return null;
        }
        if (fileIL1Iii.isDirectory() || fileIL1Iii.mkdirs()) {
            return lLi1LL.I1I(fileIL1Iii, this.f33562IL1Iii);
        }
        return null;
    }

    public IL(IL1Iii iL1Iii, long j) {
        this.f33562IL1Iii = j;
        this.f33563ILil = iL1Iii;
    }
}
