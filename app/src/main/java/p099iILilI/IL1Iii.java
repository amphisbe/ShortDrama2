package p099iILilI;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.contrarywind.view.WheelView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1Iii extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final WheelView f15324ill;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.f15324ill.m4328lIlii(f2);
        return true;
    }

    public IL1Iii(WheelView wheelView) {
        this.f15324ill = wheelView;
    }
}
