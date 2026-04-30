package p058LL;

import L1ii1.InterfaceC1231il;
import L1ii1.Ll1;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import p176lIli1lL.IL1Iii;

/* JADX INFO: renamed from: LL丨.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IiL implements InterfaceC1231il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f22864IL1Iii;

    public static IiL ILil(IL1Iii iL1Iii) {
        return new IiL(iL1Iii);
    }

    @Override // p176lIli1lL.IL1Iii
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public SchedulerConfig get() {
        return IL1Iii((p133iLI.IL1Iii) this.f22864IL1Iii.get());
    }

    public IiL(IL1Iii iL1Iii) {
        this.f22864IL1Iii = iL1Iii;
    }

    public static SchedulerConfig IL1Iii(p133iLI.IL1Iii iL1Iii) {
        return (SchedulerConfig) Ll1.m1645IL(iILLL1.IL1Iii(iL1Iii));
    }
}
