package p050LL111l;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.view.OrientationEventListener;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: LL11丨1l.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C1261il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public OrientationEventListener f22664I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public WeakReference f22665IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public GSYBaseVideoPlayer f22667ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public L11I f1489IL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f1492L11I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f22668Ilil = 1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1495lLi1LL = 0;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f1493iILLL1 = false;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f1490IiL = false;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f1496il = true;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f22666ILL = true;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f1491Ll1 = false;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f1494lIiI = false;

    /* JADX INFO: renamed from: LL11丨1l.丨il$IL1Iii */
    public class IL1Iii extends OrientationEventListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f22669IL1Iii;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(Context context, Context context2) {
            super(context);
            this.f22669IL1Iii = context2;
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            if (Settings.System.getInt(this.f22669IL1Iii.getContentResolver(), "accelerometer_rotation", 0) != 1 && C1261il.this.f22666ILL && (!C1261il.this.f1494lIiI || C1261il.this.m2143llL1ii() == 0)) {
                return;
            }
            if ((C1261il.this.f22667ILil == null || !C1261il.this.f22667ILil.isVerticalFullByVideoSize()) && !C1261il.this.f1491Ll1) {
                if ((i >= 0 && i <= C1261il.this.f1489IL.m2124IL()) || i >= C1261il.this.f1489IL.I1I()) {
                    if (C1261il.this.f1493iILLL1) {
                        if (C1261il.this.f1495lLi1LL <= 0 || C1261il.this.f1490IiL) {
                            C1261il.this.f1492L11I = true;
                            C1261il.this.f1493iILLL1 = false;
                            C1261il.this.f1495lLi1LL = 0;
                            return;
                        }
                        return;
                    }
                    if (C1261il.this.f1495lLi1LL > 0) {
                        if (!C1261il.this.f1494lIiI) {
                            C1261il.this.f22668Ilil = 1;
                            C1261il.this.m2145l(1);
                            if (C1261il.this.f22667ILil.getFullscreenButton() != null) {
                                if (C1261il.this.f22667ILil.isIfCurrentIsFullscreen()) {
                                    C1261il.this.f22667ILil.getFullscreenButton().setImageResource(C1261il.this.f22667ILil.getShrinkImageRes());
                                } else {
                                    C1261il.this.f22667ILil.getFullscreenButton().setImageResource(C1261il.this.f22667ILil.getEnlargeImageRes());
                                }
                            }
                            C1261il.this.f1495lLi1LL = 0;
                        }
                        C1261il.this.f1493iILLL1 = false;
                        return;
                    }
                    return;
                }
                if (i >= C1261il.this.f1489IL.ILil() && i <= C1261il.this.f1489IL.IL1Iii()) {
                    if (C1261il.this.f1493iILLL1) {
                        if (C1261il.this.f1495lLi1LL == 1 || C1261il.this.f1492L11I) {
                            C1261il.this.f1490IiL = true;
                            C1261il.this.f1493iILLL1 = false;
                            C1261il.this.f1495lLi1LL = 1;
                            return;
                        }
                        return;
                    }
                    if (C1261il.this.f1495lLi1LL != 1) {
                        C1261il.this.f22668Ilil = 0;
                        C1261il.this.m2145l(0);
                        if (C1261il.this.f22667ILil.getFullscreenButton() != null) {
                            C1261il.this.f22667ILil.getFullscreenButton().setImageResource(C1261il.this.f22667ILil.getShrinkImageRes());
                        }
                        C1261il.this.f1495lLi1LL = 1;
                        C1261il.this.f1493iILLL1 = false;
                        return;
                    }
                    return;
                }
                if (i <= C1261il.this.f1489IL.m2125lLi1LL() || i >= C1261il.this.f1489IL.Ilil()) {
                    return;
                }
                if (C1261il.this.f1493iILLL1) {
                    if (C1261il.this.f1495lLi1LL == 2 || C1261il.this.f1492L11I) {
                        C1261il.this.f1490IiL = true;
                        C1261il.this.f1493iILLL1 = false;
                        C1261il.this.f1495lLi1LL = 2;
                        return;
                    }
                    return;
                }
                if (C1261il.this.f1495lLi1LL != 2) {
                    C1261il.this.f22668Ilil = 0;
                    C1261il.this.m2145l(8);
                    if (C1261il.this.f22667ILil.getFullscreenButton() != null) {
                        C1261il.this.f22667ILil.getFullscreenButton().setImageResource(C1261il.this.f22667ILil.getShrinkImageRes());
                    }
                    C1261il.this.f1495lLi1LL = 2;
                    C1261il.this.f1493iILLL1 = false;
                }
            }
        }
    }

    public void I11L(boolean z) {
        this.f1491Ll1 = z;
    }

    public void I11li1() {
        GSYBaseVideoPlayer gSYBaseVideoPlayer;
        if (this.f1495lLi1LL == 0 && (gSYBaseVideoPlayer = this.f22667ILil) != null && gSYBaseVideoPlayer.isVerticalFullByVideoSize()) {
            return;
        }
        this.f1493iILLL1 = true;
        Activity activity = (Activity) this.f22665IL1Iii.get();
        if (activity == null) {
            return;
        }
        if (this.f1495lLi1LL == 0) {
            if (activity.getRequestedOrientation() == 8) {
                this.f22668Ilil = 8;
            } else {
                this.f22668Ilil = 0;
            }
            m2145l(this.f22668Ilil);
            if (this.f22667ILil.getFullscreenButton() != null) {
                this.f22667ILil.getFullscreenButton().setImageResource(this.f22667ILil.getShrinkImageRes());
            }
            this.f1495lLi1LL = 1;
            this.f1490IiL = false;
            return;
        }
        this.f22668Ilil = 1;
        m2145l(1);
        if (this.f22667ILil.getFullscreenButton() != null) {
            if (this.f22667ILil.isIfCurrentIsFullscreen()) {
                this.f22667ILil.getFullscreenButton().setImageResource(this.f22667ILil.getShrinkImageRes());
            } else {
                this.f22667ILil.getFullscreenButton().setImageResource(this.f22667ILil.getEnlargeImageRes());
            }
        }
        this.f1495lLi1LL = 0;
        this.f1492L11I = false;
    }

    public int LlLI1() {
        if (this.f1495lLi1LL <= 0) {
            return 0;
        }
        this.f1493iILLL1 = true;
        m2145l(1);
        GSYBaseVideoPlayer gSYBaseVideoPlayer = this.f22667ILil;
        if (gSYBaseVideoPlayer != null && gSYBaseVideoPlayer.getFullscreenButton() != null) {
            this.f22667ILil.getFullscreenButton().setImageResource(this.f22667ILil.getEnlargeImageRes());
        }
        this.f1495lLi1LL = 0;
        this.f1492L11I = false;
        return 500;
    }

    public final void iIi1(Activity activity) {
        if (this.f1495lLi1LL == 0) {
            int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            if (rotation == 0) {
                this.f1495lLi1LL = 0;
                this.f22668Ilil = 1;
            } else if (rotation == 3) {
                this.f1495lLi1LL = 2;
                this.f22668Ilil = 8;
            } else {
                this.f1495lLi1LL = 1;
                this.f22668Ilil = 0;
            }
        }
    }

    public void iIlLiL() {
        OrientationEventListener orientationEventListener = this.f22664I1I;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m2142lIlii() {
        Activity activity = (Activity) this.f22665IL1Iii.get();
        if (activity == null) {
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        IL1Iii iL1Iii = new IL1Iii(applicationContext, applicationContext);
        this.f22664I1I = iL1Iii;
        iL1Iii.enable();
    }

    public void llliI(boolean z) {
        this.f1494lIiI = z;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int m2143llL1ii() {
        return this.f1495lLi1LL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m2144lL(boolean z) {
        this.f1496il = z;
        if (z) {
            this.f22664I1I.enable();
        } else {
            this.f22664I1I.disable();
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m2145l(int i) {
        Activity activity = (Activity) this.f22665IL1Iii.get();
        if (activity == null) {
            return;
        }
        try {
            activity.setRequestedOrientation(i);
        } catch (IllegalStateException e) {
            if (Build.VERSION.SDK_INT == 26 || Build.VERSION.SDK_INT == 27) {
                ILil.ILil("OrientationUtils", e);
            } else {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m21461(boolean z) {
        this.f22666ILL = z;
    }

    public C1261il(Activity activity, GSYBaseVideoPlayer gSYBaseVideoPlayer, L11I l11i) {
        this.f22665IL1Iii = new WeakReference(activity);
        this.f22667ILil = gSYBaseVideoPlayer;
        if (l11i == null) {
            this.f1489IL = new L11I();
        } else {
            this.f1489IL = l11i;
        }
        iIi1(activity);
        m2142lIlii();
    }
}
