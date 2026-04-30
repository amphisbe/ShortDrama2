package com.novelah.page.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import com.example.mvvm.base.BaseActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.ActivityEmptyBinding;
import com.novelah.util.I11li1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0014J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0014J\b\u0010\r\u001a\u00020\bH\u0014J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0013"}, d2 = {"Lcom/novelah/page/common/HomeMoreActivity;", "Lcom/example/mvvm/base/BaseActivity;", "Lcom/novelah/storyon/databinding/ActivityEmptyBinding;", "<init>", "()V", "getLayoutRes", "", "initView", "", "findBaseView", "isAppearanceLightStatusBars", "", "isJustPaddingBottom", "initData", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeMoreActivity extends BaseActivity<ActivityEmptyBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ$\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ.\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\tJ,\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\rJ8\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tJ$\u0010\u0010\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t¨\u0006\u0011"}, d2 = {"Lcom/novelah/page/common/HomeMoreActivity$Companion;", "", "<init>", "()V", "getIntent", "Landroid/content/Intent;", AdminPermission.CONTEXT, "Landroid/content/Context;", "className", "", "type", "email", "phone", "", "qrcode", "nikeName", "getIntentByEmail", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent getIntent(@Nullable Context context, @Nullable String className) {
            Intent intent = new Intent(context, (Class<?>) HomeMoreActivity.class);
            intent.putExtra("className", className);
            return intent;
        }

        private Companion() {
        }

        @NotNull
        public final Intent getIntentByEmail(@Nullable Context context, @Nullable String className, @Nullable String email) {
            Intent intent = new Intent(context, (Class<?>) HomeMoreActivity.class);
            intent.putExtra("className", className);
            intent.putExtra("email", email);
            return intent;
        }

        @NotNull
        public final Intent getIntent(@Nullable Context context, @Nullable String className, @Nullable String type) {
            Intent intent = new Intent(context, (Class<?>) HomeMoreActivity.class);
            intent.putExtra("className", className);
            intent.putExtra("type", type);
            return intent;
        }

        @NotNull
        public final Intent getIntent(@Nullable Context context, @Nullable String className, @Nullable String email, @Nullable String phone) {
            Intent intent = new Intent(context, (Class<?>) HomeMoreActivity.class);
            intent.putExtra("className", className);
            intent.putExtra("email", email);
            intent.putExtra("phone", phone);
            return intent;
        }

        @NotNull
        public final Intent getIntent(@Nullable Context context, @Nullable String className, @Nullable String email, int type) {
            Intent intent = new Intent(context, (Class<?>) HomeMoreActivity.class);
            intent.putExtra("className", className);
            intent.putExtra("email", email);
            intent.putExtra("type", type);
            return intent;
        }

        @NotNull
        public final Intent getIntent(@Nullable Context context, @Nullable String className, @Nullable String qrcode, @Nullable String nikeName, @Nullable String email) {
            Intent intent = new Intent(context, (Class<?>) HomeMoreActivity.class);
            intent.putExtra("className", className);
            intent.putExtra("qrcode", qrcode);
            intent.putExtra("nikeName", nikeName);
            intent.putExtra("email", email);
            return intent;
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void findBaseView(boolean isAppearanceLightStatusBars, boolean isJustPaddingBottom) {
        super.findBaseView(false, isJustPaddingBottom);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_empty;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (keyCode != 4 || event.getAction() != 0 || I11li1.ILil(this, R$id.content_frame)) {
            return super.onKeyDown(keyCode, event);
        }
        finish();
        return true;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        Bundle extras = getIntent().getExtras();
        try {
            Fragment fragmentI1I = I11li1.I1I(this, getIntent().getStringExtra("className"));
            fragmentI1I.setArguments(extras);
            I11li1.IL1Iii(this, R$id.content_frame, fragmentI1I, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
