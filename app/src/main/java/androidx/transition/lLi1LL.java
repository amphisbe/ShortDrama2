package androidx.transition;

import androidx.transition.Transition;

/* JADX INFO: renamed from: androidx.transition.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract /* synthetic */ class lLi1LL {
    public static void IL1Iii(Transition.TransitionListener transitionListener, Transition transition, boolean z) {
        transitionListener.onTransitionEnd(transition);
    }

    public static void ILil(Transition.TransitionListener transitionListener, Transition transition, boolean z) {
        transitionListener.onTransitionStart(transition);
    }
}
