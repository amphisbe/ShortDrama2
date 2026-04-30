package com.smartdigimkt.expressad.atsignalcommon.bridge;

import android.content.Context;
import com.smartdigimkt.expressad.atsignalcommon.windvane.AbsFeedBackForH5;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class BannerJSPlugin extends AbsFeedBackForH5 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final /* synthetic */ int f29278IL1Iii = 0;
    private final String m = "BannerJSBridge";
    private IBannerJSBridge n;

    public void cai(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.cai(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void click(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.click(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void getFileInfo(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.getFileInfo(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void getNetstat(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.getNetstat(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void gial(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.gial(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void handlerH5Exception(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.handlerH5Exception(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void increaseOfferFrequence(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.increaseOfferFrequence(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void init(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.init(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void install(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.install(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void onJSBridgeConnect(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.onJSBridgeConnect(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void openURL(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.openURL(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void readyStatus(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.readyStatus(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void reportUrls(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.reportUrls(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void resetCountdown(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.resetCountdown(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void sendImpressions(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.sendImpressions(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.toggleCloseBtn(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        try {
            IBannerJSBridge iBannerJSBridge = this.n;
            if (iBannerJSBridge != null) {
                iBannerJSBridge.triggerCloseBtn(obj, str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.smartdigimkt.n.j
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (context instanceof IBannerJSBridge) {
                this.n = (IBannerJSBridge) context;
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof IBannerJSBridge)) {
                this.n = (IBannerJSBridge) windVaneWebView.getObject();
            }
        } catch (Throwable unused) {
        }
    }
}
