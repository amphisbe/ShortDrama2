package com.permissionx.guolindev.request;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;
import com.permissionx.guolindev.request.InvisibleFragment;
import com.smartdigimkt.o1.b;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p053LLLlI11.IL1Iii;
import p231LlI1.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010\u001dJ\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b \u0010\u001dJ\u001d\u0010!\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b!\u0010\u001dJ\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0003R\u0016\u0010$\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R@\u0010+\u001a.\u0012*\u0012(\u0012\f\u0012\n **\u0004\u0018\u00010\u00050\u0005 **\u0014\u0012\u000e\b\u0001\u0012\n **\u0004\u0018\u00010\u00050\u0005\u0018\u00010)0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010-\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00050\u00050(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\"\u0010/\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010.0.0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\"\u00100\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010.0.0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,R\"\u00101\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010.0.0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010,R\"\u00102\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010.0.0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010,R\"\u00103\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010.0.0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010,¨\u00064"}, d2 = {"Lcom/permissionx/guolindev/request/InvisibleFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "", "", "grantResults", "", "onRequestNormalPermissionsResult", "(Ljava/util/Map;)V", "granted", "onRequestBackgroundLocationPermissionResult", "(Z)V", "onRequestSystemAlertWindowPermissionResult", "onRequestWriteSettingsPermissionResult", "onRequestManageExternalStoragePermissionResult", "onRequestInstallPackagesPermissionResult", "checkForGC", "()Z", "Lcom/permissionx/guolindev/request/PermissionBuilder;", "permissionBuilder", "", "permissions", "L丨LlI丨1/I1I;", "chainTask", "requestNow", "(Lcom/permissionx/guolindev/request/PermissionBuilder;Ljava/util/Set;L丨LlI丨1/I1I;)V", "requestAccessBackgroundLocationNow", "(Lcom/permissionx/guolindev/request/PermissionBuilder;L丨LlI丨1/I1I;)V", "requestSystemAlertWindowPermissionNow", "requestWriteSettingsPermissionNow", "requestManageExternalStoragePermissionNow", "requestInstallPackagesPermissionNow", "forwardToSettings", "onDestroy", b.v0, "Lcom/permissionx/guolindev/request/PermissionBuilder;", "task", "L丨LlI丨1/I1I;", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "requestNormalPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "requestBackgroundLocationLauncher", "Landroid/content/Intent;", "requestSystemAlertWindowLauncher", "requestWriteSettingsLauncher", "requestManageExternalStorageLauncher", "requestInstallPackagesLauncher", "forwardToSettingsLauncher", "permissionx_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InvisibleFragment extends Fragment {

    @NotNull
    private final ActivityResultLauncher<Intent> forwardToSettingsLauncher;
    private PermissionBuilder pb;

    @NotNull
    private final ActivityResultLauncher<String> requestBackgroundLocationLauncher;

    @NotNull
    private final ActivityResultLauncher<Intent> requestInstallPackagesLauncher;

    @NotNull
    private final ActivityResultLauncher<Intent> requestManageExternalStorageLauncher;

    @NotNull
    private final ActivityResultLauncher<String[]> requestNormalPermissionLauncher;

    @NotNull
    private final ActivityResultLauncher<Intent> requestSystemAlertWindowLauncher;

    @NotNull
    private final ActivityResultLauncher<Intent> requestWriteSettingsLauncher;
    private I1I task;

    private final boolean checkForGC() {
        return (this.pb == null || this.task == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: forwardToSettingsLauncher$lambda-6, reason: not valid java name */
    public static final void m8908forwardToSettingsLauncher$lambda6(InvisibleFragment this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.checkForGC()) {
            I1I i1i = this$0.task;
            PermissionBuilder permissionBuilder = null;
            if (i1i == null) {
                Intrinsics.throwUninitializedPropertyAccessException("task");
                i1i = null;
            }
            PermissionBuilder permissionBuilder2 = this$0.pb;
            if (permissionBuilder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
            } else {
                permissionBuilder = permissionBuilder2;
            }
            i1i.requestAgain(new ArrayList(permissionBuilder.forwardPermissions));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestBackgroundLocationLauncher$lambda-1, reason: not valid java name */
    public static final void m8911requestBackgroundLocationLauncher$lambda1(InvisibleFragment this$0, Boolean granted) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(granted, "granted");
        this$0.onRequestBackgroundLocationPermissionResult(granted.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestInstallPackagesLauncher$lambda-5, reason: not valid java name */
    public static final void m8912requestInstallPackagesLauncher$lambda5(InvisibleFragment this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onRequestInstallPackagesPermissionResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestManageExternalStorageLauncher$lambda-4, reason: not valid java name */
    public static final void m8913requestManageExternalStorageLauncher$lambda4(InvisibleFragment this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onRequestManageExternalStoragePermissionResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestNormalPermissionLauncher$lambda-0, reason: not valid java name */
    public static final void m8914requestNormalPermissionLauncher$lambda0(InvisibleFragment this$0, Map grantResults) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(grantResults, "grantResults");
        this$0.onRequestNormalPermissionsResult(grantResults);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestSystemAlertWindowLauncher$lambda-2, reason: not valid java name */
    public static final void m8915requestSystemAlertWindowLauncher$lambda2(InvisibleFragment this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onRequestSystemAlertWindowPermissionResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestWriteSettingsLauncher$lambda-3, reason: not valid java name */
    public static final void m8916requestWriteSettingsLauncher$lambda3(InvisibleFragment this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onRequestWriteSettingsPermissionResult();
    }

    public final void forwardToSettings() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", requireActivity().getPackageName(), null));
        this.forwardToSettingsLauncher.launch(intent);
    }

    public final void requestAccessBackgroundLocationNow(@NotNull PermissionBuilder permissionBuilder, @NotNull I1I chainTask) {
        Intrinsics.checkNotNullParameter(permissionBuilder, "permissionBuilder");
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        this.pb = permissionBuilder;
        this.task = chainTask;
        this.requestBackgroundLocationLauncher.launch(RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION);
    }

    public final void requestInstallPackagesPermissionNow(@NotNull PermissionBuilder permissionBuilder, @NotNull I1I chainTask) {
        Intrinsics.checkNotNullParameter(permissionBuilder, "permissionBuilder");
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        this.pb = permissionBuilder;
        this.task = chainTask;
        if (Build.VERSION.SDK_INT < 26) {
            onRequestInstallPackagesPermissionResult();
            return;
        }
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        intent.setData(Uri.parse(Intrinsics.stringPlus("package:", requireActivity().getPackageName())));
        this.requestInstallPackagesLauncher.launch(intent);
    }

    public final void requestManageExternalStoragePermissionNow(@NotNull PermissionBuilder permissionBuilder, @NotNull I1I chainTask) {
        Intrinsics.checkNotNullParameter(permissionBuilder, "permissionBuilder");
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        this.pb = permissionBuilder;
        this.task = chainTask;
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            onRequestManageExternalStoragePermissionResult();
        } else {
            this.requestManageExternalStorageLauncher.launch(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void requestNow(@NotNull PermissionBuilder permissionBuilder, @NotNull Set<String> permissions, @NotNull I1I chainTask) {
        Intrinsics.checkNotNullParameter(permissionBuilder, "permissionBuilder");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        this.pb = permissionBuilder;
        this.task = chainTask;
        ActivityResultLauncher<String[]> activityResultLauncher = this.requestNormalPermissionLauncher;
        Object[] array = permissions.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        activityResultLauncher.launch(array);
    }

    public final void requestSystemAlertWindowPermissionNow(@NotNull PermissionBuilder permissionBuilder, @NotNull I1I chainTask) {
        Intrinsics.checkNotNullParameter(permissionBuilder, "permissionBuilder");
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        this.pb = permissionBuilder;
        this.task = chainTask;
        if (Settings.canDrawOverlays(getContext())) {
            onRequestSystemAlertWindowPermissionResult();
            return;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse(Intrinsics.stringPlus("package:", requireActivity().getPackageName())));
        this.requestSystemAlertWindowLauncher.launch(intent);
    }

    public final void requestWriteSettingsPermissionNow(@NotNull PermissionBuilder permissionBuilder, @NotNull I1I chainTask) {
        Intrinsics.checkNotNullParameter(permissionBuilder, "permissionBuilder");
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        this.pb = permissionBuilder;
        this.task = chainTask;
        if (Settings.System.canWrite(getContext())) {
            onRequestWriteSettingsPermissionResult();
            return;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse(Intrinsics.stringPlus("package:", requireActivity().getPackageName())));
        this.requestWriteSettingsLauncher.launch(intent);
    }

    public InvisibleFragment() {
        ActivityResultLauncher<String[]> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: 丨LlI丨1.I丨L
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.m8914requestNormalPermissionLauncher$lambda0(this.f33432IL1Iii, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…esult(grantResults)\n    }");
        this.requestNormalPermissionLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: 丨LlI丨1.l丨Li1LL
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.m8911requestBackgroundLocationLauncher$lambda1(this.f33436IL1Iii, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResul…sionResult(granted)\n    }");
        this.requestBackgroundLocationLauncher = activityResultLauncherRegisterForActivityResult2;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: 丨LlI丨1.iI丨LLL1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.m8915requestSystemAlertWindowLauncher$lambda2(this.f33435IL1Iii, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult3, "registerForActivityResul…wPermissionResult()\n    }");
        this.requestSystemAlertWindowLauncher = activityResultLauncherRegisterForActivityResult3;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult4 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: 丨LlI丨1.I丨iL
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.m8916requestWriteSettingsLauncher$lambda3(this.f33433IL1Iii, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult4, "registerForActivityResul…sPermissionResult()\n    }");
        this.requestWriteSettingsLauncher = activityResultLauncherRegisterForActivityResult4;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult5 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: 丨LlI丨1.L丨1丨1丨I
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.m8913requestManageExternalStorageLauncher$lambda4(this.f33434IL1Iii, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult5, "registerForActivityResul…ePermissionResult()\n    }");
        this.requestManageExternalStorageLauncher = activityResultLauncherRegisterForActivityResult5;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult6 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: 丨LlI丨1.丨il
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.m8912requestInstallPackagesLauncher$lambda5(this.f33437IL1Iii, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult6, "registerForActivityResul…sPermissionResult()\n    }");
        this.requestInstallPackagesLauncher = activityResultLauncherRegisterForActivityResult6;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult7 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: 丨LlI丨1.ILL
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.m8908forwardToSettingsLauncher$lambda6(this.f33431IL1Iii, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult7, "registerForActivityResul…issions))\n        }\n    }");
        this.forwardToSettingsLauncher = activityResultLauncherRegisterForActivityResult7;
    }

    private final void onRequestBackgroundLocationPermissionResult(boolean granted) {
        if (checkForGC()) {
            I1I i1i = null;
            if (granted) {
                PermissionBuilder permissionBuilder = this.pb;
                if (permissionBuilder == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                    permissionBuilder = null;
                }
                permissionBuilder.grantedPermissions.add(RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION);
                PermissionBuilder permissionBuilder2 = this.pb;
                if (permissionBuilder2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                    permissionBuilder2 = null;
                }
                permissionBuilder2.deniedPermissions.remove(RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION);
                PermissionBuilder permissionBuilder3 = this.pb;
                if (permissionBuilder3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                    permissionBuilder3 = null;
                }
                permissionBuilder3.permanentDeniedPermissions.remove(RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION);
                I1I i1i2 = this.task;
                if (i1i2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("task");
                } else {
                    i1i = i1i2;
                }
                i1i.finish();
                return;
            }
            shouldShowRequestPermissionRationale(RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION);
            PermissionBuilder permissionBuilder4 = this.pb;
            if (permissionBuilder4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder4 = null;
            }
            permissionBuilder4.getClass();
            PermissionBuilder permissionBuilder5 = this.pb;
            if (permissionBuilder5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder5 = null;
            }
            permissionBuilder5.getClass();
            PermissionBuilder permissionBuilder6 = this.pb;
            if (permissionBuilder6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder6 = null;
            }
            permissionBuilder6.getClass();
            I1I i1i3 = this.task;
            if (i1i3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("task");
            } else {
                i1i = i1i3;
            }
            i1i.finish();
        }
    }

    private final void onRequestInstallPackagesPermissionResult() {
        if (checkForGC()) {
            I1I i1i = null;
            I1I i1i2 = null;
            PermissionBuilder permissionBuilder = null;
            if (Build.VERSION.SDK_INT >= 26) {
                if (requireActivity().getPackageManager().canRequestPackageInstalls()) {
                    I1I i1i3 = this.task;
                    if (i1i3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("task");
                    } else {
                        i1i2 = i1i3;
                    }
                    i1i2.finish();
                    return;
                }
                PermissionBuilder permissionBuilder2 = this.pb;
                if (permissionBuilder2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                    permissionBuilder2 = null;
                }
                permissionBuilder2.getClass();
                PermissionBuilder permissionBuilder3 = this.pb;
                if (permissionBuilder3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                } else {
                    permissionBuilder = permissionBuilder3;
                }
                permissionBuilder.getClass();
                return;
            }
            I1I i1i4 = this.task;
            if (i1i4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("task");
            } else {
                i1i = i1i4;
            }
            i1i.finish();
        }
    }

    private final void onRequestManageExternalStoragePermissionResult() {
        if (checkForGC()) {
            I1I i1i = null;
            I1I i1i2 = null;
            PermissionBuilder permissionBuilder = null;
            if (Build.VERSION.SDK_INT >= 30) {
                if (Environment.isExternalStorageManager()) {
                    I1I i1i3 = this.task;
                    if (i1i3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("task");
                    } else {
                        i1i2 = i1i3;
                    }
                    i1i2.finish();
                    return;
                }
                PermissionBuilder permissionBuilder2 = this.pb;
                if (permissionBuilder2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                    permissionBuilder2 = null;
                }
                permissionBuilder2.getClass();
                PermissionBuilder permissionBuilder3 = this.pb;
                if (permissionBuilder3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                } else {
                    permissionBuilder = permissionBuilder3;
                }
                permissionBuilder.getClass();
                return;
            }
            I1I i1i4 = this.task;
            if (i1i4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("task");
            } else {
                i1i = i1i4;
            }
            i1i.finish();
        }
    }

    private final void onRequestNormalPermissionsResult(Map<String, Boolean> grantResults) {
        if (checkForGC()) {
            PermissionBuilder permissionBuilder = this.pb;
            PermissionBuilder permissionBuilder2 = null;
            I1I i1i = null;
            if (permissionBuilder == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder = null;
            }
            permissionBuilder.grantedPermissions.clear();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry<String, Boolean> entry : grantResults.entrySet()) {
                String key = entry.getKey();
                if (entry.getValue().booleanValue()) {
                    PermissionBuilder permissionBuilder3 = this.pb;
                    if (permissionBuilder3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                        permissionBuilder3 = null;
                    }
                    permissionBuilder3.grantedPermissions.add(key);
                    PermissionBuilder permissionBuilder4 = this.pb;
                    if (permissionBuilder4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                        permissionBuilder4 = null;
                    }
                    permissionBuilder4.deniedPermissions.remove(key);
                    PermissionBuilder permissionBuilder5 = this.pb;
                    if (permissionBuilder5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                        permissionBuilder5 = null;
                    }
                    permissionBuilder5.permanentDeniedPermissions.remove(key);
                } else if (shouldShowRequestPermissionRationale(key)) {
                    arrayList.add(key);
                    PermissionBuilder permissionBuilder6 = this.pb;
                    if (permissionBuilder6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                        permissionBuilder6 = null;
                    }
                    permissionBuilder6.deniedPermissions.add(key);
                } else {
                    arrayList2.add(key);
                    PermissionBuilder permissionBuilder7 = this.pb;
                    if (permissionBuilder7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                        permissionBuilder7 = null;
                    }
                    permissionBuilder7.permanentDeniedPermissions.add(key);
                    PermissionBuilder permissionBuilder8 = this.pb;
                    if (permissionBuilder8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                        permissionBuilder8 = null;
                    }
                    permissionBuilder8.deniedPermissions.remove(key);
                }
            }
            ArrayList<String> arrayList3 = new ArrayList();
            PermissionBuilder permissionBuilder9 = this.pb;
            if (permissionBuilder9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder9 = null;
            }
            arrayList3.addAll(permissionBuilder9.deniedPermissions);
            PermissionBuilder permissionBuilder10 = this.pb;
            if (permissionBuilder10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder10 = null;
            }
            arrayList3.addAll(permissionBuilder10.permanentDeniedPermissions);
            for (String str : arrayList3) {
                if (IL1Iii.ILil(getContext(), str)) {
                    PermissionBuilder permissionBuilder11 = this.pb;
                    if (permissionBuilder11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                        permissionBuilder11 = null;
                    }
                    permissionBuilder11.deniedPermissions.remove(str);
                    PermissionBuilder permissionBuilder12 = this.pb;
                    if (permissionBuilder12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                        permissionBuilder12 = null;
                    }
                    permissionBuilder12.grantedPermissions.add(str);
                }
            }
            PermissionBuilder permissionBuilder13 = this.pb;
            if (permissionBuilder13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder13 = null;
            }
            int size = permissionBuilder13.grantedPermissions.size();
            PermissionBuilder permissionBuilder14 = this.pb;
            if (permissionBuilder14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder14 = null;
            }
            if (size == permissionBuilder14.normalPermissions.size()) {
                I1I i1i2 = this.task;
                if (i1i2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("task");
                } else {
                    i1i = i1i2;
                }
                i1i.finish();
                return;
            }
            PermissionBuilder permissionBuilder15 = this.pb;
            if (permissionBuilder15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder15 = null;
            }
            permissionBuilder15.getClass();
            PermissionBuilder permissionBuilder16 = this.pb;
            if (permissionBuilder16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder16 = null;
            }
            permissionBuilder16.getClass();
            PermissionBuilder permissionBuilder17 = this.pb;
            if (permissionBuilder17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder17 = null;
            }
            permissionBuilder17.getClass();
            I1I i1i3 = this.task;
            if (i1i3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("task");
                i1i3 = null;
            }
            i1i3.finish();
            PermissionBuilder permissionBuilder18 = this.pb;
            if (permissionBuilder18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
            } else {
                permissionBuilder2 = permissionBuilder18;
            }
            permissionBuilder2.showDialogCalled = false;
        }
    }

    private final void onRequestSystemAlertWindowPermissionResult() {
        if (checkForGC()) {
            PermissionBuilder permissionBuilder = null;
            I1I i1i = null;
            if (Settings.canDrawOverlays(getContext())) {
                I1I i1i2 = this.task;
                if (i1i2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("task");
                } else {
                    i1i = i1i2;
                }
                i1i.finish();
                return;
            }
            PermissionBuilder permissionBuilder2 = this.pb;
            if (permissionBuilder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder2 = null;
            }
            permissionBuilder2.getClass();
            PermissionBuilder permissionBuilder3 = this.pb;
            if (permissionBuilder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
            } else {
                permissionBuilder = permissionBuilder3;
            }
            permissionBuilder.getClass();
        }
    }

    private final void onRequestWriteSettingsPermissionResult() {
        if (checkForGC()) {
            PermissionBuilder permissionBuilder = null;
            I1I i1i = null;
            if (Settings.System.canWrite(getContext())) {
                I1I i1i2 = this.task;
                if (i1i2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("task");
                } else {
                    i1i = i1i2;
                }
                i1i.finish();
                return;
            }
            PermissionBuilder permissionBuilder2 = this.pb;
            if (permissionBuilder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder2 = null;
            }
            permissionBuilder2.getClass();
            PermissionBuilder permissionBuilder3 = this.pb;
            if (permissionBuilder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
            } else {
                permissionBuilder = permissionBuilder3;
            }
            permissionBuilder.getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (checkForGC()) {
            PermissionBuilder permissionBuilder = this.pb;
            if (permissionBuilder == null) {
                Intrinsics.throwUninitializedPropertyAccessException(b.v0);
                permissionBuilder = null;
            }
            Dialog dialog = permissionBuilder.currentDialog;
            if (dialog != null && dialog.isShowing()) {
                dialog.dismiss();
            }
        }
    }
}
