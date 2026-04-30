package p058LL;

import L1ii1.InterfaceC1231il;
import L1ii1.Ll1;
import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import p176lIli1lL.IL1Iii;
import p201IL1iLI.lL;
import p256li1Ii1i.IL;

/* JADX INFO: renamed from: LL丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C1273il implements InterfaceC1231il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f22865I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f22866IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f22867ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f1693IL;

    public static C1273il IL1Iii(IL1Iii iL1Iii, IL1Iii iL1Iii2, IL1Iii iL1Iii3, IL1Iii iL1Iii4) {
        return new C1273il(iL1Iii, iL1Iii2, iL1Iii3, iL1Iii4);
    }

    @Override // p176lIli1lL.IL1Iii
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public lL get() {
        return I1I((Context) this.f22866IL1Iii.get(), (IL) this.f22867ILil.get(), (SchedulerConfig) this.f22865I1I.get(), (p133iLI.IL1Iii) this.f1693IL.get());
    }

    public C1273il(IL1Iii iL1Iii, IL1Iii iL1Iii2, IL1Iii iL1Iii3, IL1Iii iL1Iii4) {
        this.f22866IL1Iii = iL1Iii;
        this.f22867ILil = iL1Iii2;
        this.f22865I1I = iL1Iii3;
        this.f1693IL = iL1Iii4;
    }

    public static lL I1I(Context context, IL il2, SchedulerConfig schedulerConfig, p133iLI.IL1Iii iL1Iii) {
        return (lL) Ll1.m1645IL(L11I.IL1Iii(context, il2, schedulerConfig, iL1Iii));
    }
}
