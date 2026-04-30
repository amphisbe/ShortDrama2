package com.tapjoy;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.WebView;
import com.applovin.sdk.AppLovinEventTypes;
import com.tapjoy.TapjoyLog;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Lcom/tapjoy/TapjoyLog;", "", "", "enable", "", "setDebugEnabled", "(Z)V", "Lcom/tapjoy/TJLogLevel;", AppLovinEventTypes.USER_COMPLETED_LEVEL, "isOverwrite", "setLoggingLevel", "(Lcom/tapjoy/TJLogLevel;Z)V", "getLoggingLevel", "()Lcom/tapjoy/TJLogLevel;", "", "msg", "i", "(Ljava/lang/String;)V", "error", "e", "w", "d", "a", "Z", "isLoggingEnabled", "()Z", "setLoggingEnabled", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TapjoyLog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static boolean isLoggingEnabled;

    @NotNull
    public static final TapjoyLog INSTANCE = new TapjoyLog();
    public static TJLogLevel b = TJLogLevel.ERROR;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TJLogLevel.values().length];
            try {
                iArr[TJLogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TJLogLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TJLogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TJLogLevel.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void a() {
        d("Enabling WebView debugging");
        WebView.setWebContentsDebuggingEnabled(true);
    }

    @JvmStatic
    public static final void d(@Nullable String msg) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.DEBUG;
        if (msg == null) {
            msg = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, msg);
    }

    @JvmStatic
    public static final void e(@Nullable String error) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.ERROR;
        if (error == null) {
            error = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, error);
    }

    @JvmStatic
    @NotNull
    public static final TJLogLevel getLoggingLevel() {
        return b;
    }

    @JvmStatic
    public static final void i(@Nullable String msg) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.INFO;
        if (msg == null) {
            msg = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, msg);
    }

    @JvmStatic
    public static final void setDebugEnabled(boolean enable) {
        isLoggingEnabled = enable;
        if (TapjoyAppSettings.INSTANCE.getLoggingLevel() != null) {
            d("setLoggingLevel -- log setting already persisted");
        } else {
            b = isLoggingEnabled ? TJLogLevel.DEBUG : TJLogLevel.INFO;
        }
    }

    @JvmStatic
    public static final void setLoggingLevel(@NotNull TJLogLevel level, boolean isOverwrite) {
        Intrinsics.checkNotNullParameter(level, "level");
        if (!isOverwrite && TapjoyAppSettings.INSTANCE.getLoggingLevel() != null) {
            d("setLoggingLevel -- log setting already persisted");
            return;
        }
        b = level;
        if (level == TJLogLevel.DEBUG) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: iLLI丨I.LI丨丨l丨l
                @Override // java.lang.Runnable
                public final void run() {
                    TapjoyLog.a();
                }
            });
        }
        d("logThreshold=" + b);
    }

    @JvmStatic
    public static final void w(@Nullable String msg) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.WARNING;
        if (msg == null) {
            msg = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, msg);
    }

    public final boolean isLoggingEnabled() {
        return isLoggingEnabled;
    }

    public final void setLoggingEnabled(boolean z) {
        isLoggingEnabled = z;
    }

    public static void a(TJLogLevel tJLogLevel, String str) {
        int i;
        if (b.ordinal() > tJLogLevel.ordinal()) {
            return;
        }
        int i2 = 6;
        if (str.length() > 4096) {
            int length = str.length() / 4096;
            if (length < 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 * 4096;
                int i5 = i3 + 1;
                int length2 = i5 * 4096;
                if (length2 > str.length()) {
                    length2 = str.length();
                }
                int i6 = WhenMappings.$EnumSwitchMapping$0[tJLogLevel.ordinal()];
                if (i6 == 1) {
                    i = 6;
                } else if (i6 == 2) {
                    i = 5;
                } else if (i6 == 3) {
                    i = 4;
                } else {
                    if (i6 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = 3;
                }
                String strSubstring = str.substring(i4, length2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Log.println(i, "TapjoyLog", strSubstring);
                if (i3 == length) {
                    return;
                } else {
                    i3 = i5;
                }
            }
        } else {
            int i7 = WhenMappings.$EnumSwitchMapping$0[tJLogLevel.ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    i2 = 5;
                } else if (i7 == 3) {
                    i2 = 4;
                } else {
                    if (i7 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i2 = 3;
                }
            }
            Log.println(i2, "TapjoyLog", str);
        }
    }
}
