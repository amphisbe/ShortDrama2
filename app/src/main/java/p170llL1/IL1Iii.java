package p170llL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii implements IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil f31495I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f31496IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL[] f31497ILil;

    @Override // p170llL1.IL
    public StackTraceElement[] IL1Iii(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f31496IL1Iii) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrIL1Iii = stackTraceElementArr;
        for (IL il2 : this.f31497ILil) {
            if (stackTraceElementArrIL1Iii.length <= this.f31496IL1Iii) {
                break;
            }
            stackTraceElementArrIL1Iii = il2.IL1Iii(stackTraceElementArr);
        }
        return stackTraceElementArrIL1Iii.length > this.f31496IL1Iii ? this.f31495I1I.IL1Iii(stackTraceElementArrIL1Iii) : stackTraceElementArrIL1Iii;
    }

    public IL1Iii(int i, IL... ilArr) {
        this.f31496IL1Iii = i;
        this.f31497ILil = ilArr;
        this.f31495I1I = new ILil(i);
    }
}
