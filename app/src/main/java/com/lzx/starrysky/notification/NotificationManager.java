package com.lzx.starrysky.notification;

import android.content.Context;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\r"}, d2 = {"Lcom/lzx/starrysky/notification/NotificationManager;", "", "<init>", "()V", "getSystemNotification", "Lcom/lzx/starrysky/notification/INotification;", AdminPermission.CONTEXT, "Landroid/content/Context;", b.i0, "Lcom/lzx/starrysky/notification/NotificationConfig;", "getCustomNotification", "NotificationFactory", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final NotificationFactory SYSTEM_NOTIFICATION_FACTORY = new NotificationFactory() { // from class: com.lzx.starrysky.notification.NotificationManager$Companion$SYSTEM_NOTIFICATION_FACTORY$1
        @Override // com.lzx.starrysky.notification.NotificationManager.NotificationFactory
        public INotification build(Context context, NotificationConfig config) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (config != null) {
                return new SystemNotification(context, config);
            }
            return new SystemNotification(context, null, 2, 0 == true ? 1 : 0);
        }
    };

    @NotNull
    private static final NotificationFactory CUSTOM_NOTIFICATION_FACTORY = new NotificationFactory() { // from class: com.lzx.starrysky.notification.NotificationManager$Companion$CUSTOM_NOTIFICATION_FACTORY$1
        @Override // com.lzx.starrysky.notification.NotificationManager.NotificationFactory
        public INotification build(Context context, NotificationConfig config) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (config != null) {
                return new CustomNotification(context, config);
            }
            return new CustomNotification(context, null, 2, 0 == true ? 1 : 0);
        }
    };

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/lzx/starrysky/notification/NotificationManager$Companion;", "", "<init>", "()V", "SYSTEM_NOTIFICATION_FACTORY", "Lcom/lzx/starrysky/notification/NotificationManager$NotificationFactory;", "getSYSTEM_NOTIFICATION_FACTORY", "()Lcom/lzx/starrysky/notification/NotificationManager$NotificationFactory;", "CUSTOM_NOTIFICATION_FACTORY", "getCUSTOM_NOTIFICATION_FACTORY", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final NotificationFactory getCUSTOM_NOTIFICATION_FACTORY() {
            return NotificationManager.CUSTOM_NOTIFICATION_FACTORY;
        }

        @NotNull
        public final NotificationFactory getSYSTEM_NOTIFICATION_FACTORY() {
            return NotificationManager.SYSTEM_NOTIFICATION_FACTORY;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/lzx/starrysky/notification/NotificationManager$NotificationFactory;", "", InAppPurchaseConstants.METHOD_BUILD, "Lcom/lzx/starrysky/notification/INotification;", AdminPermission.CONTEXT, "Landroid/content/Context;", b.i0, "Lcom/lzx/starrysky/notification/NotificationConfig;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface NotificationFactory {
        @NotNull
        INotification build(@NotNull Context context, @Nullable NotificationConfig config);
    }

    @NotNull
    public final INotification getCustomNotification(@NotNull Context context, @Nullable NotificationConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CUSTOM_NOTIFICATION_FACTORY.build(context, config);
    }

    @NotNull
    public final INotification getSystemNotification(@NotNull Context context, @Nullable NotificationConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SYSTEM_NOTIFICATION_FACTORY.build(context, config);
    }
}
