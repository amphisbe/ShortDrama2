package p092iIL;

import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILL implements lIiI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ LlLI1 f29957I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ Set f29958IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ lL f29959ILil;

    public ILL(LlLI1 llLI1, Set set, lL lLVar) {
        this.f29957I1I = llLI1;
        this.f29958IL1Iii = set;
        this.f29959ILil = lLVar;
    }

    @Override // p092iIL.lIiI
    public final void IL1Iii(ZipFile zipFile, Set set) {
        this.f29958IL1Iii.addAll(LlLI1.IL1Iii(this.f29957I1I, set, this.f29959ILil, zipFile));
    }
}
