package iLiIi;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: iLiIi.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class lLi1LL implements iIi1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ScheduledExecutorService f30102I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ExecutorService f30103IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final ExecutorService f30104ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final iIlLiL f15413IL;

    public final ExecutorService I1I() {
        return f30103IL1Iii;
    }

    public final ExecutorService IL1Iii() {
        return f30104ILil;
    }

    public final ExecutorService ILil() {
        return f15413IL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ScheduledExecutorService m10263IL() {
        return f30102I1I;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f30103IL1Iii = Executors.newFixedThreadPool(iAvailableProcessors, new L11I("io"));
        f30104ILil = Executors.newSingleThreadExecutor(new L11I("diskIO"));
        f30102I1I = Executors.newScheduledThreadPool(iAvailableProcessors, new L11I("scheduled"));
        f15413IL = new iIlLiL();
    }
}
