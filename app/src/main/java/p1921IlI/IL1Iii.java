package p1921IlI;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1Iii implements View.OnTouchListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f19181IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f19182L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public GSYBaseVideoPlayer f33024LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f19183LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f19184ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f19185lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f19186;

    public IL1Iii(GSYBaseVideoPlayer gSYBaseVideoPlayer, int i, int i2) {
        this.f19182L11 = i;
        this.f19183LlIl = i2;
        this.f33024LLL = gSYBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f33024LLL.getLayoutParams();
                    int i = rawX - this.f19181IIiI;
                    layoutParams.leftMargin = i;
                    int i2 = rawY - this.f19185lliiI1;
                    layoutParams.topMargin = i2;
                    int i3 = this.f19182L11;
                    if (i >= i3) {
                        layoutParams.leftMargin = i3;
                    }
                    int i4 = this.f19183LlIl;
                    if (i2 >= i4) {
                        layoutParams.topMargin = i4;
                    }
                    if (layoutParams.leftMargin <= 0) {
                        layoutParams.leftMargin = 0;
                    }
                    if (layoutParams.topMargin <= 0) {
                        layoutParams.topMargin = 0;
                    }
                    this.f33024LLL.setLayoutParams(layoutParams);
                }
            } else {
                if (Math.abs(this.f19186 - rawY) < 5 && Math.abs(this.f19184ill - rawX) < 5) {
                    return false;
                }
                return true;
            }
        } else {
            this.f19184ill = rawX;
            this.f19186 = rawY;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f33024LLL.getLayoutParams();
            this.f19181IIiI = rawX - layoutParams2.leftMargin;
            this.f19185lliiI1 = rawY - layoutParams2.topMargin;
        }
        return false;
    }
}
