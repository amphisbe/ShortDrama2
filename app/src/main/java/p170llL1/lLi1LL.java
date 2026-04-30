package p170llL1;

import java.util.Stack;

/* JADX INFO: renamed from: llL丨1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final StackTraceElement[] f31499I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f31500IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f31501ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lLi1LL f17337IL;

    public static lLi1LL IL1Iii(Throwable th, IL il2) {
        Stack stack = new Stack();
        while (th != null) {
            stack.push(th);
            th = th.getCause();
        }
        lLi1LL lli1ll = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            lli1ll = new lLi1LL(th2.getLocalizedMessage(), th2.getClass().getName(), il2.IL1Iii(th2.getStackTrace()), lli1ll);
        }
        return lli1ll;
    }

    public lLi1LL(String str, String str2, StackTraceElement[] stackTraceElementArr, lLi1LL lli1ll) {
        this.f31500IL1Iii = str;
        this.f31501ILil = str2;
        this.f31499I1I = stackTraceElementArr;
        this.f17337IL = lli1ll;
    }
}
