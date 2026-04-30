package com.smartdigimkt.expressad.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.OrientationEventListener;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.core.view.InputDeviceCompat;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ATBaseActivity extends Activity {
    private static final String e0 = "ATBaseActivity";
    private OrientationEventListener X;
    private Display Y;
    private int Z = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int safeInsetRight;
            int safeInsetTop;
            int i;
            DisplayCutout displayCutout;
            try {
                int i2 = Build.VERSION.SDK_INT;
                WindowInsets rootWindowInsets = ATBaseActivity.this.getWindow().getDecorView().getRootWindowInsets();
                int i3 = -1;
                int i4 = 0;
                if (rootWindowInsets == null || i2 < 28 || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
                    safeInsetRight = 0;
                    safeInsetTop = 0;
                    i = 0;
                } else {
                    int safeInsetLeft = displayCutout.getSafeInsetLeft();
                    safeInsetRight = displayCutout.getSafeInsetRight();
                    safeInsetTop = displayCutout.getSafeInsetTop();
                    int safeInsetBottom = displayCutout.getSafeInsetBottom();
                    int iC = ATBaseActivity.this.c();
                    if (ATBaseActivity.this.Z == -1) {
                        ATBaseActivity.this.Z = iC == 0 ? 3 : iC == 1 ? 1 : iC == 2 ? 4 : iC == 3 ? 2 : -1;
                        int unused = ATBaseActivity.this.Z;
                    }
                    if (iC != 0) {
                        if (iC == 1) {
                            i3 = 90;
                        } else if (iC == 2) {
                            i3 = SubsamplingScaleImageView.ORIENTATION_180;
                        } else if (iC == 3) {
                            i3 = SubsamplingScaleImageView.ORIENTATION_270;
                        }
                        i = safeInsetBottom;
                    } else {
                        i = safeInsetBottom;
                        i3 = 0;
                    }
                    i4 = safeInsetLeft;
                }
                ATBaseActivity.this.a(i3, i4, safeInsetRight, safeInsetTop, i);
                if (ATBaseActivity.this.X == null) {
                    ATBaseActivity.this.e();
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public class b extends OrientationEventListener {
        public b(Context context, int i) {
            super(context, i);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            int iC = ATBaseActivity.this.c();
            if (iC < 0) {
                iC = 0;
            }
            if (iC == 1 && ATBaseActivity.this.Z != 1) {
                ATBaseActivity.this.Z = 1;
                ATBaseActivity.this.b();
                return;
            }
            if (iC == 3 && ATBaseActivity.this.Z != 2) {
                ATBaseActivity.this.Z = 2;
                ATBaseActivity.this.b();
            } else if (iC == 0 && ATBaseActivity.this.Z != 3) {
                ATBaseActivity.this.Z = 3;
                ATBaseActivity.this.b();
            } else {
                if (iC != 2 || ATBaseActivity.this.Z == 4) {
                    return;
                }
                ATBaseActivity.this.Z = 4;
                ATBaseActivity.this.b();
            }
        }
    }

    public abstract void a(int i, int i2, int i3, int i4, int i5);

    /* JADX INFO: Access modifiers changed from: private */
    public int c() {
        if (this.Y == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.Y = getDisplay();
            } else {
                this.Y = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            }
        }
        Display display = this.Y;
        if (display == null) {
            return -1;
        }
        try {
            return display.getRotation();
        } catch (Throwable unused) {
            return -1;
        }
    }

    private void d() {
        try {
            getWindow().addFlags(67108864);
            getWindow().getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        b bVar = new b(this, 1);
        this.X = bVar;
        if (bVar.canDetectOrientation()) {
            this.X.enable();
        } else {
            this.X.disable();
            this.X = null;
        }
    }

    public void b() {
        getWindow().getDecorView().postDelayed(new a(), 500L);
    }

    @Override // android.app.Activity
    public void onResume() {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                super.onResume();
            } catch (Throwable unused) {
                a();
            }
        } else {
            super.onResume();
        }
        if (com.smartdigimkt.z.b.f) {
            return;
        }
        b();
        d();
    }

    public void a() {
        try {
            finish();
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            getWindow().addFlags(512);
            d();
            c();
            Window window = getWindow();
            if (window != null && (i = Build.VERSION.SDK_INT) >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (i >= 30) {
                    attributes.layoutInDisplayCutoutMode = 3;
                } else {
                    attributes.layoutInDisplayCutoutMode = 1;
                }
                window.setAttributes(attributes);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        OrientationEventListener orientationEventListener = this.X;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.X = null;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        d();
    }
}
