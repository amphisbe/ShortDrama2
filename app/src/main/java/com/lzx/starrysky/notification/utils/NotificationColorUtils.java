package com.lzx.starrysky.notification.utils;

import android.app.Notification;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.lzx.starrysky.notification.utils.NotificationColorUtils;
import com.lzx.starrysky.utils.MainLooper;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u001a\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0015H\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\u0018\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lzx/starrysky/notification/utils/NotificationColorUtils;", "", "<init>", "()V", "titleView", "Landroid/widget/TextView;", "contentView", "colorModel", "Lcom/lzx/starrysky/notification/utils/NotificationColorUtils$NotificationColorModel;", "setTitleTextColor", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "remoteView", "Landroid/widget/RemoteViews;", "viewId", "", "notification", "Landroid/app/Notification;", "setContentTextColor", "isDarkNotificationBar", "", "getNotificationColor", "getTextView", "viewGroup", "Landroid/view/ViewGroup;", "isSetTextColor", "isDark", "notiTextColor", "isTextColorSimilar", "baseColor", "color", "NotificationColorModel", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationColorUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationColorUtils.kt\ncom/lzx/starrysky/notification/utils/NotificationColorUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"})
public final class NotificationColorUtils {
    private static final double COLOR_THRESHOLD = 180.0d;
    private static final int COLOR_UNDEF = 987654321;
    private static final int EVENTCONTENT_TITLE_COLOR = -1;

    @NotNull
    private static final String NOTIFICATION_CONTENT = "notification_music_content";

    @NotNull
    private static final String NOTIFICATION_TITLE = "notification_music_title";

    @Nullable
    private NotificationColorModel colorModel;

    @Nullable
    private TextView contentView;

    @Nullable
    private TextView titleView;
    private static int NOTIFICATION_TITLE_COLOR = Color.parseColor("#de000000");
    private static int NOTIFICATION_LINE2_COLOR = Color.parseColor("#8a000000");
    private static int EVENTCONTENT_COLOR = Color.parseColor("#b3ffffff");

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/lzx/starrysky/notification/utils/NotificationColorUtils$NotificationColorModel;", "", "<init>", "()V", "titleColor", "", "getTitleColor", "()I", "setTitleColor", "(I)V", "contentColor", "getContentColor", "setContentColor", "isDarkNotificationBg", "", "()Z", "setDarkNotificationBg", "(Z)V", "defaultConfig", "", "configTitleColor", "configContentColor", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NotificationColorModel {
        private int titleColor = NotificationColorUtils.COLOR_UNDEF;
        private int contentColor = NotificationColorUtils.COLOR_UNDEF;
        private boolean isDarkNotificationBg = true;

        public final void configContentColor() {
            if (this.contentColor == NotificationColorUtils.COLOR_UNDEF) {
                this.contentColor = this.isDarkNotificationBg ? NotificationColorUtils.EVENTCONTENT_COLOR : NotificationColorUtils.NOTIFICATION_LINE2_COLOR;
            }
        }

        public final void configTitleColor() {
            if (this.titleColor == NotificationColorUtils.COLOR_UNDEF) {
                this.titleColor = this.isDarkNotificationBg ? -1 : NotificationColorUtils.NOTIFICATION_TITLE_COLOR;
            }
        }

        public final int getContentColor() {
            return this.contentColor;
        }

        public final int getTitleColor() {
            return this.titleColor;
        }

        /* JADX INFO: renamed from: isDarkNotificationBg, reason: from getter */
        public final boolean getIsDarkNotificationBg() {
            return this.isDarkNotificationBg;
        }

        public final void setContentColor(int i) {
            this.contentColor = i;
        }

        public final void setDarkNotificationBg(boolean z) {
            this.isDarkNotificationBg = z;
        }

        public final void setTitleColor(int i) {
            this.titleColor = i;
        }

        public final void defaultConfig() {
            this.titleColor = NotificationColorUtils.COLOR_UNDEF;
            this.contentColor = NotificationColorUtils.COLOR_UNDEF;
            this.isDarkNotificationBg = true;
        }
    }

    private final TextView getTextView(ViewGroup viewGroup, boolean isSetTextColor) {
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof TextView) {
                if (isSetTextColor) {
                    TextView textView = (TextView) childAt;
                    if (Intrinsics.areEqual(textView.getText(), NOTIFICATION_TITLE)) {
                        this.titleView = textView;
                    }
                    if (Intrinsics.areEqual(textView.getText(), NOTIFICATION_CONTENT)) {
                        this.contentView = textView;
                    }
                } else {
                    TextView textView2 = (TextView) childAt;
                    this.titleView = textView2;
                    this.contentView = textView2;
                }
            } else if (childAt instanceof ViewGroup) {
                getTextView((ViewGroup) childAt, isSetTextColor);
            }
        }
        return null;
    }

    public final synchronized boolean isDarkNotificationBar(@NotNull final Context context, @Nullable final Notification notification) {
        NotificationColorModel notificationColorModel;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.colorModel == null) {
                this.colorModel = new NotificationColorModel();
                MainLooper.Companion companion = MainLooper.INSTANCE;
                boolean zIsInMainThread = companion.getInstance().isInMainThread();
                final CountDownLatch countDownLatch = !zIsInMainThread ? new CountDownLatch(1) : null;
                Runnable runnable = new Runnable() { // from class: 丨I1IlL.IL1Iii
                    @Override // java.lang.Runnable
                    public final void run() {
                        NotificationColorUtils.isDarkNotificationBar$lambda$2(this.f19220ill, context, notification, countDownLatch);
                    }
                };
                if (zIsInMainThread) {
                    runnable.run();
                } else {
                    companion.getInstance().runOnUiThread(runnable);
                    if (countDownLatch != null) {
                        try {
                            countDownLatch.await();
                            Unit unit = Unit.INSTANCE;
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                }
            }
            notificationColorModel = this.colorModel;
        } catch (Throwable th) {
            throw th;
        }
        return notificationColorModel != null ? notificationColorModel.getIsDarkNotificationBg() : false;
    }

    private final int getNotificationColor(Context context, Notification notification) {
        NotificationColorModel notificationColorModel;
        RemoteViews remoteViews;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        View viewApply = (notification == null || (remoteViews = notification.contentView) == null) ? null : remoteViews.apply(context, linearLayout);
        Intrinsics.checkNotNull(viewApply, "null cannot be cast to non-null type android.view.ViewGroup");
        getTextView((ViewGroup) viewApply, false);
        TextView textView = this.titleView;
        if (textView == null) {
            return COLOR_UNDEF;
        }
        int currentTextColor = textView.getCurrentTextColor();
        NotificationColorModel notificationColorModel2 = this.colorModel;
        if (notificationColorModel2 != null) {
            notificationColorModel2.setTitleColor(currentTextColor);
        }
        TextView textView2 = this.contentView;
        if (textView2 != null && (notificationColorModel = this.colorModel) != null) {
            notificationColorModel.setContentColor(textView2.getCurrentTextColor());
        }
        return currentTextColor;
    }

    private final boolean isTextColorSimilar(int baseColor, int color) {
        int i = baseColor | ViewCompat.MEASURED_STATE_MASK;
        int i2 = color | ViewCompat.MEASURED_STATE_MASK;
        int iRed = Color.red(i) - Color.red(i2);
        int iGreen = Color.green(i) - Color.green(i2);
        int iBlue = Color.blue(i) - Color.blue(i2);
        return Math.sqrt((double) (((iRed * iRed) + (iGreen * iGreen)) + (iBlue * iBlue))) < COLOR_THRESHOLD;
    }

    public final void setContentTextColor(@NotNull Context context, @NotNull RemoteViews remoteView, int viewId, @NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteView, "remoteView");
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (this.colorModel == null) {
            isDarkNotificationBar(context, notification);
        }
        NotificationColorModel notificationColorModel = this.colorModel;
        if (notificationColorModel != null) {
            notificationColorModel.configContentColor();
        }
        NotificationColorModel notificationColorModel2 = this.colorModel;
        if (notificationColorModel2 != null) {
            remoteView.setTextColor(viewId, notificationColorModel2.getContentColor());
        }
    }

    public final void setTitleTextColor(@NotNull Context context, @NotNull RemoteViews remoteView, int viewId, @NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteView, "remoteView");
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (this.colorModel == null) {
            isDarkNotificationBar(context, notification);
        }
        NotificationColorModel notificationColorModel = this.colorModel;
        if (notificationColorModel != null) {
            notificationColorModel.configTitleColor();
        }
        NotificationColorModel notificationColorModel2 = this.colorModel;
        if (notificationColorModel2 != null) {
            remoteView.setTextColor(viewId, notificationColorModel2.getTitleColor());
        }
    }

    private final boolean isDark(int notiTextColor) {
        if (ColorUtils.calculateLuminance(notiTextColor) < 0.5d) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isDarkNotificationBar$lambda$2(NotificationColorUtils notificationColorUtils, Context context, Notification notification, CountDownLatch countDownLatch) {
        boolean z;
        try {
            int notificationColor = notificationColorUtils.getNotificationColor(context, notification);
            if (notificationColor == COLOR_UNDEF) {
                NotificationColorModel notificationColorModel = notificationColorUtils.colorModel;
                if (notificationColorModel != null) {
                    notificationColorModel.defaultConfig();
                }
            } else {
                if (ColorUtils.calculateLuminance(notificationColor) > 0.5d) {
                    z = true;
                } else {
                    z = false;
                }
                NotificationColorModel notificationColorModel2 = notificationColorUtils.colorModel;
                if (notificationColorModel2 != null) {
                    notificationColorModel2.setDarkNotificationBg(z);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            NotificationColorModel notificationColorModel3 = notificationColorUtils.colorModel;
            if (notificationColorModel3 != null) {
                notificationColorModel3.defaultConfig();
            }
        }
        NotificationColorModel notificationColorModel4 = notificationColorUtils.colorModel;
        if (notificationColorModel4 != null) {
            notificationColorModel4.configTitleColor();
        }
        NotificationColorModel notificationColorModel5 = notificationColorUtils.colorModel;
        if (notificationColorModel5 != null) {
            notificationColorModel5.configContentColor();
        }
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }
}
