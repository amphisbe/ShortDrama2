package p050LL111l;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: LL11丨1l.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f22660I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public WeakReference f22661IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f22662ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f22663Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f1483IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f1484IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1485L11I = 0;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f1486iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1487lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final IL1Iii f1488il;

    /* JADX INFO: renamed from: LL11丨1l.l丨Li1LL$IL1Iii */
    public interface IL1Iii {
        int getCurrentVideoHeight();

        int getCurrentVideoWidth();

        int getVideoSarDen();

        int getVideoSarNum();
    }

    public int I1I() {
        return this.f1486iILLL1;
    }

    public int ILil() {
        return this.f1484IiL;
    }

    public void Ilil(int i) {
        this.f1487lLi1LL = i;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2130IL(int i, int i2, int i3) {
        IL1Iii iL1Iii = this.f1488il;
        if (iL1Iii != null) {
            try {
                int currentVideoWidth = iL1Iii.getCurrentVideoWidth();
                int currentVideoHeight = this.f1488il.getCurrentVideoHeight();
                ILil.m2120IL("videoWidth: " + currentVideoWidth + " videoHeight: " + currentVideoHeight);
                int videoSarNum = this.f1488il.getVideoSarNum();
                int videoSarDen = this.f1488il.getVideoSarDen();
                if (currentVideoWidth > 0 && currentVideoHeight > 0) {
                    m2132lLi1LL(videoSarNum, videoSarDen);
                    m2131iILLL1(currentVideoWidth, currentVideoHeight);
                }
                Ilil(i3);
                IL1Iii(i, i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2131iILLL1(int i, int i2) {
        this.f22662ILil = i;
        this.f22660I1I = i2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2132lLi1LL(int i, int i2) {
        this.f1483IL = i;
        this.f22663Ilil = i2;
    }

    public lLi1LL(View view, IL1Iii iL1Iii) {
        this.f1488il = iL1Iii;
        this.f22661IL1Iii = new WeakReference(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void IL1Iii(int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p050LL111l.lLi1LL.IL1Iii(int, int):void");
    }
}
