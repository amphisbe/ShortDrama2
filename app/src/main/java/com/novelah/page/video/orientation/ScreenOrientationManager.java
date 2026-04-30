package com.novelah.page.video.orientation;

import android.app.Activity;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.OrientationEventListener;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\u0018\u0000 22\u00020\u0001:\u00012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0017\u001a\u00020\bH\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\bJ\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0012H\u0002J\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\bJ\u0010\u0010$\u001a\u00020\u00192\b\b\u0002\u0010%\u001a\u00020\bJ\u0010\u0010&\u001a\u00020\u00192\b\b\u0002\u0010%\u001a\u00020\bJ\u0006\u0010'\u001a\u00020\u0019J\u000e\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\bJ\u0006\u0010*\u001a\u00020\u0019J\u0006\u0010+\u001a\u00020\u0019J\u0006\u0010,\u001a\u00020\u0019J\u000e\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\bJ\u0006\u0010/\u001a\u00020\u0019J\u0006\u00100\u001a\u00020\u0019J\u0006\u00101\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/novelah/page/video/orientation/ScreenOrientationManager;", "", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "_isLandscape", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isLandscape", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_isOrientationLocked", "isOrientationLocked", "currentVideoSupportsLandscape", "isSensorEnabled", "isWaitingForLandscapeRotation", "lastOrientationType", "", "orientationEventListener", "Landroid/view/OrientationEventListener;", "settingsContentObserver", "Landroid/database/ContentObserver;", "isSystemAutoRotateEnabled", "init", "", "sensorEnabled", "initOrientationListener", "destroyOrientationListener", "registerSettingsObserver", "unregisterSettingsObserver", "handleSystemSettingChanged", "handleOrientationChanged", "orientation", "setVideoSupportsLandscape", "supports", "switchToLandscape", "auto", "switchToPortrait", "toggleOrientation", "setOrientationLocked", "locked", "toggleOrientationLock", "forceLandscape", "forcePortrait", "setSensorEnabled", TJAdUnitConstants.String.ENABLED, "pause", "resume", "release", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenOrientationManager {
    private static final int LANDSCAPE_LEFT_MAX = 290;
    private static final int LANDSCAPE_LEFT_MIN = 270;
    private static final int LANDSCAPE_RIGHT_MAX = 100;
    private static final int LANDSCAPE_RIGHT_MIN = 80;
    private static final int ORIENTATION_THRESHOLD = 15;
    private static final int PORTRAIT_MAX = 360;
    private static final int PORTRAIT_MAX_2 = 10;
    private static final int PORTRAIT_MIN = 350;
    private static final int PORTRAIT_MIN_2 = 0;

    @NotNull
    private static final String TAG = "ScreenOrientationManager";

    @NotNull
    private final MutableStateFlow<Boolean> _isLandscape;

    @NotNull
    private final MutableStateFlow<Boolean> _isOrientationLocked;

    @NotNull
    private final Activity activity;
    private boolean currentVideoSupportsLandscape;

    @NotNull
    private final StateFlow<Boolean> isLandscape;

    @NotNull
    private final StateFlow<Boolean> isOrientationLocked;
    private boolean isSensorEnabled;
    private boolean isWaitingForLandscapeRotation;
    private int lastOrientationType;

    @Nullable
    private OrientationEventListener orientationEventListener;

    @Nullable
    private ContentObserver settingsContentObserver;

    public static /* synthetic */ void init$default(ScreenOrientationManager screenOrientationManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        screenOrientationManager.init(z);
    }

    private final boolean isSystemAutoRotateEnabled() {
        return Settings.System.getInt(this.activity.getContentResolver(), "accelerometer_rotation") == 1;
    }

    public final void switchToPortrait(boolean auto) {
        this.isWaitingForLandscapeRotation = false;
        this.activity.setRequestedOrientation(auto ? 4 : 1);
        this._isLandscape.setValue(Boolean.FALSE);
    }

    public ScreenOrientationManager(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isLandscape = MutableStateFlow;
        this.isLandscape = MutableStateFlow;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isOrientationLocked = MutableStateFlow2;
        this.isOrientationLocked = MutableStateFlow2;
        this.isSensorEnabled = true;
        this.lastOrientationType = -1;
    }

    private final void destroyOrientationListener() {
        OrientationEventListener orientationEventListener = this.orientationEventListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.orientationEventListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleOrientationChanged(int orientation) {
        if (this.isSensorEnabled && isSystemAutoRotateEnabled() && !this._isOrientationLocked.getValue().booleanValue() && this.currentVideoSupportsLandscape && orientation != -1) {
            int i = 0;
            if (this.isWaitingForLandscapeRotation) {
                if ((255 > orientation || orientation >= 306) && (65 > orientation || orientation >= 116)) {
                    return;
                }
                this.isWaitingForLandscapeRotation = false;
                this.activity.setRequestedOrientation(6);
            }
            if ((255 <= orientation && orientation < 306) || (65 <= orientation && orientation < 116)) {
                i = 1;
            } else if ((PORTRAIT_MIN > orientation || orientation >= 361) && (orientation < 0 || orientation >= 11)) {
                i = -1;
            }
            if (i == -1 || i == this.lastOrientationType) {
                return;
            }
            this.lastOrientationType = i;
            if (i == 0) {
                if (this._isLandscape.getValue().booleanValue()) {
                    switchToPortrait(true);
                }
            } else if (i == 1 && !this._isLandscape.getValue().booleanValue()) {
                switchToLandscape(true);
            }
        }
    }

    private final void registerSettingsObserver() {
        if (this.settingsContentObserver != null) {
            return;
        }
        this.settingsContentObserver = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.novelah.page.video.orientation.ScreenOrientationManager.registerSettingsObserver.1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                ScreenOrientationManager.this.handleSystemSettingChanged();
            }
        };
        Uri uriFor = Settings.System.getUriFor("accelerometer_rotation");
        ContentResolver contentResolver = this.activity.getContentResolver();
        ContentObserver contentObserver = this.settingsContentObserver;
        Intrinsics.checkNotNull(contentObserver);
        contentResolver.registerContentObserver(uriFor, false, contentObserver);
    }

    public static /* synthetic */ void switchToLandscape$default(ScreenOrientationManager screenOrientationManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        screenOrientationManager.switchToLandscape(z);
    }

    public static /* synthetic */ void switchToPortrait$default(ScreenOrientationManager screenOrientationManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        screenOrientationManager.switchToPortrait(z);
    }

    private final void unregisterSettingsObserver() {
        ContentObserver contentObserver = this.settingsContentObserver;
        if (contentObserver != null) {
            this.activity.getContentResolver().unregisterContentObserver(contentObserver);
        }
        this.settingsContentObserver = null;
    }

    public final void forceLandscape() {
        this.activity.setRequestedOrientation(0);
        this._isLandscape.setValue(Boolean.TRUE);
    }

    public final void forcePortrait() {
        this.activity.setRequestedOrientation(1);
        this._isLandscape.setValue(Boolean.FALSE);
    }

    public final void init(boolean sensorEnabled) {
        this.isSensorEnabled = sensorEnabled;
        if (sensorEnabled && isSystemAutoRotateEnabled()) {
            initOrientationListener();
        }
        registerSettingsObserver();
    }

    @NotNull
    public final StateFlow<Boolean> isLandscape() {
        return this.isLandscape;
    }

    @NotNull
    public final StateFlow<Boolean> isOrientationLocked() {
        return this.isOrientationLocked;
    }

    public final void pause() {
        OrientationEventListener orientationEventListener = this.orientationEventListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    public final void setOrientationLocked(boolean locked) {
        this._isOrientationLocked.setValue(Boolean.valueOf(locked));
    }

    public final void setSensorEnabled(boolean enabled) {
        this.isSensorEnabled = enabled;
        if (enabled && isSystemAutoRotateEnabled()) {
            initOrientationListener();
        } else {
            destroyOrientationListener();
        }
    }

    public final void setVideoSupportsLandscape(boolean supports) {
        this.currentVideoSupportsLandscape = supports;
        if (supports || !this._isLandscape.getValue().booleanValue()) {
            return;
        }
        switchToPortrait$default(this, false, 1, null);
    }

    public final void switchToLandscape(boolean auto) {
        if (this.currentVideoSupportsLandscape) {
            this.activity.setRequestedOrientation(auto ? 6 : 0);
            this._isLandscape.setValue(Boolean.TRUE);
            if (auto) {
                return;
            }
            this.isWaitingForLandscapeRotation = true;
        }
    }

    public final void toggleOrientation() {
        if (this._isLandscape.getValue().booleanValue()) {
            switchToPortrait(false);
        } else {
            switchToLandscape(false);
        }
    }

    public final void toggleOrientationLock() {
        this._isOrientationLocked.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSystemSettingChanged() {
        boolean zIsSystemAutoRotateEnabled = isSystemAutoRotateEnabled();
        if (this.isSensorEnabled && zIsSystemAutoRotateEnabled) {
            initOrientationListener();
        } else {
            destroyOrientationListener();
            this.activity.setRequestedOrientation(!this._isLandscape.getValue().booleanValue() ? 1 : 0);
        }
    }

    private final void initOrientationListener() {
        destroyOrientationListener();
        OrientationEventListener orientationEventListener = new OrientationEventListener(this.activity) { // from class: com.novelah.page.video.orientation.ScreenOrientationManager.initOrientationListener.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int orientation) {
                ScreenOrientationManager.this.handleOrientationChanged(orientation);
            }
        };
        this.orientationEventListener = orientationEventListener;
        orientationEventListener.enable();
    }

    public final void release() {
        destroyOrientationListener();
        unregisterSettingsObserver();
    }

    public final void resume() {
        handleSystemSettingChanged();
    }
}
