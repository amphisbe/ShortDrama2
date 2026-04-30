package androidx.mediarouter.media;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.media.MediaRouter;
import android.os.Handler;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.mediarouter.media.MediaRouterJellybean;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@RequiresApi(17)
final class MediaRouterJellybeanMr1 {
    private static final String TAG = "MediaRouterJellybeanMr1";

    public static final class ActiveScanWorkaround implements Runnable {
        private static final int WIFI_DISPLAY_SCAN_INTERVAL = 15000;
        private boolean mActivelyScanningWifiDisplays;
        private final DisplayManager mDisplayManager;
        private final Handler mHandler;
        private Method mScanWifiDisplaysMethod;

        @Override // java.lang.Runnable
        public void run() {
            if (this.mActivelyScanningWifiDisplays) {
                try {
                    this.mScanWifiDisplaysMethod.invoke(this.mDisplayManager, null);
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
                this.mHandler.postDelayed(this, 15000L);
            }
        }

        public void setActiveScanRouteTypes(int i) {
            if ((i & 2) == 0) {
                if (this.mActivelyScanningWifiDisplays) {
                    this.mActivelyScanningWifiDisplays = false;
                    this.mHandler.removeCallbacks(this);
                    return;
                }
                return;
            }
            if (this.mActivelyScanningWifiDisplays || this.mScanWifiDisplaysMethod == null) {
                return;
            }
            this.mActivelyScanningWifiDisplays = true;
            this.mHandler.post(this);
        }

        public ActiveScanWorkaround(@NonNull Context context, @NonNull Handler handler) {
            throw new UnsupportedOperationException();
        }
    }

    public interface Callback extends MediaRouterJellybean.Callback {
        void onRoutePresentationDisplayChanged(@NonNull MediaRouter.RouteInfo routeInfo);
    }

    public static class CallbackProxy<T extends Callback> extends MediaRouterJellybean.CallbackProxy<T> {
        @Override // android.media.MediaRouter.Callback
        public void onRoutePresentationDisplayChanged(android.media.MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            ((Callback) this.mCallback).onRoutePresentationDisplayChanged(routeInfo);
        }

        public CallbackProxy(T t) {
            super(t);
        }
    }

    public static final class IsConnectingWorkaround {
        private Method mGetStatusCodeMethod;
        private int mStatusConnecting;

        public boolean isConnecting(@NonNull MediaRouter.RouteInfo routeInfo) {
            Method method = this.mGetStatusCodeMethod;
            if (method != null) {
                try {
                    if (((Integer) method.invoke(routeInfo, null)).intValue() == this.mStatusConnecting) {
                        return true;
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return false;
        }

        public IsConnectingWorkaround() {
            throw new UnsupportedOperationException();
        }
    }

    public static final class RouteInfo {
        private RouteInfo() {
        }

        @Nullable
        public static Display getPresentationDisplay(@NonNull MediaRouter.RouteInfo routeInfo) {
            try {
                return routeInfo.getPresentationDisplay();
            } catch (NoSuchMethodError unused) {
                return null;
            }
        }

        public static boolean isEnabled(@NonNull MediaRouter.RouteInfo routeInfo) {
            return routeInfo.isEnabled();
        }
    }

    public static CallbackProxy<Callback> createCallback(Callback callback) {
        return new CallbackProxy<>(callback);
    }

    private MediaRouterJellybeanMr1() {
    }
}
