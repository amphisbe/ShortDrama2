package com.novelah.page.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.novelah.App;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.splash.SplashActivity;
import com.novelah.page.splash.SplashViewModel;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/novelah/page/deeplink/DeepLinkActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "mViewModel", "Lcom/novelah/page/splash/SplashViewModel;", "getMViewModel", "()Lcom/novelah/page/splash/SplashViewModel;", "setMViewModel", "(Lcom/novelah/page/splash/SplashViewModel;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "dispatchIntent", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepLinkActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private SplashViewModel mViewModel;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/page/deeplink/DeepLinkActivity$Companion;", "", "<init>", "()V", "start", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) DeepLinkActivity.class));
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @JvmStatic
    public static final void start(@NotNull Context context) {
        INSTANCE.start(context);
    }

    private final void dispatchIntent(Intent intent) {
        Uri data;
        if (intent == null || intent.getData() == null) {
            return;
        }
        App.Companion companion = App.INSTANCE;
        companion.setUri(intent.getData());
        if (companion.getCount() == 1) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, new Intent(this, (Class<?>) SplashActivity.class));
            return;
        }
        if (intent.getData() == null || (data = intent.getData()) == null) {
            return;
        }
        String string = data.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!StringsKt.contains$default((CharSequence) string, (CharSequence) "https://storymorph.pointsculture.com/privacy.html?", false, 2, (Object) null)) {
            String string2 = data.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            if (!StringsKt.contains$default((CharSequence) string2, (CharSequence) "https://storymorph.pointsculture.com/copyright.html?", false, 2, (Object) null)) {
                String string3 = data.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                if (!StringsKt.contains$default((CharSequence) string3, (CharSequence) StringsKt.replace$default("https://storymorph.pointsculture.com/privacy.html?", "?", "", false, 4, (Object) null), false, 2, (Object) null)) {
                    String string4 = data.toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                    if (!StringsKt.contains$default((CharSequence) string4, (CharSequence) StringsKt.replace$default("https://storymorph.pointsculture.com/copyright.html?", "?", "", false, 4, (Object) null), false, 2, (Object) null)) {
                        return;
                    }
                }
                H5Activity.INSTANCE.open(this, data.toString(), "", true);
                return;
            }
        }
        H5Activity.INSTANCE.open(this, data.toString());
    }

    @Nullable
    public final SplashViewModel getMViewModel() {
        return this.mViewModel;
    }

    public final void setMViewModel(@Nullable SplashViewModel splashViewModel) {
        this.mViewModel = splashViewModel;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mViewModel = (SplashViewModel) new ViewModelProvider(this).get(SplashViewModel.class);
        if (savedInstanceState == null) {
            dispatchIntent(getIntent());
        }
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        dispatchIntent(intent);
        finish();
    }
}
