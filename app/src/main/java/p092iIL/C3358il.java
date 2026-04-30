package p092iIL;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: iIL丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class C3358il implements lIiI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f29974I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ lL f29975IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ Set f29976ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ LlLI1 f15213IL;

    public C3358il(LlLI1 llLI1, lL lLVar, Set set, AtomicBoolean atomicBoolean) {
        this.f15213IL = llLI1;
        this.f29975IL1Iii = lLVar;
        this.f29976ILil = set;
        this.f29974I1I = atomicBoolean;
    }

    @Override // p092iIL.lIiI
    public final void IL1Iii(ZipFile zipFile, Set set) throws IOException {
        this.f15213IL.m10098lLi1LL(this.f29975IL1Iii, set, new L11I(this));
    }
}
