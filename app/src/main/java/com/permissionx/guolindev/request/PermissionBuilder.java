package com.permissionx.guolindev.request;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.permissionx.guolindev.dialog.DefaultDialog;
import com.permissionx.guolindev.dialog.RationaleDialogFragment;
import com.permissionx.guolindev.request.PermissionBuilder;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.BundlePermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p271ILI.I1I;
import p271ILI.IL;
import p271ILI.IL1Iii;
import p271ILI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 p2\u00020\u0001:\u0001pB7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0015\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%JE\u0010-\u001a\u00020\f2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b-\u0010.J%\u0010-\u001a\u00020\f2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b-\u00101J%\u0010-\u001a\u00020\f2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u00103\u001a\u000202¢\u0006\u0004\b-\u00104J#\u00106\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u0007052\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b:\u00109J\u0015\u0010;\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b;\u00109J\u0015\u0010<\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b<\u00109J\u0015\u0010=\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b=\u00109J\r\u0010>\u001a\u00020(¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020(¢\u0006\u0004\b@\u0010?J\r\u0010A\u001a\u00020(¢\u0006\u0004\bA\u0010?J\r\u0010B\u001a\u00020(¢\u0006\u0004\bB\u0010?J\r\u0010C\u001a\u00020(¢\u0006\u0004\bC\u0010?J\u000f\u0010E\u001a\u00020\fH\u0000¢\u0006\u0004\bD\u0010\u000eJ\u000f\u0010G\u001a\u00020\fH\u0000¢\u0006\u0004\bF\u0010\u000eR\"\u0010H\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010NR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010OR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010OR\u0016\u0010P\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010TR\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010TR\u0016\u0010\u001c\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010UR\u0016\u0010V\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bV\u0010UR\u001c\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bW\u0010TR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bX\u0010TR\u001c\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bY\u0010TR\u001c\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bZ\u0010TR\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b[\u0010TR\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\\\u0010TR\u0018\u0010]\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010a\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010h\u001a\u00020e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0014\u0010l\u001a\u00020i8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0011\u0010o\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006q"}, d2 = {"Lcom/permissionx/guolindev/request/PermissionBuilder;", "", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "Landroidx/fragment/app/Fragment;", BundlePermission.FRAGMENT, "", "", "normalPermissions", "specialPermissions", "<init>", "(Landroidx/fragment/app/FragmentActivity;Landroidx/fragment/app/Fragment;Ljava/util/Set;Ljava/util/Set;)V", "", "lockOrientation", "()V", "", "permissions", "forwardToSettings", "(Ljava/util/List;)V", "L丨丨ILI/IL1Iii;", "callback", "onExplainRequestReason", "(L丨丨ILI/IL1Iii;)Lcom/permissionx/guolindev/request/PermissionBuilder;", "L丨丨ILI/ILil;", "(L丨丨ILI/ILil;)Lcom/permissionx/guolindev/request/PermissionBuilder;", "L丨丨ILI/I1I;", "onForwardToSettings", "(L丨丨ILI/I1I;)Lcom/permissionx/guolindev/request/PermissionBuilder;", "explainReasonBeforeRequest", "()Lcom/permissionx/guolindev/request/PermissionBuilder;", "", "lightColor", "darkColor", "setDialogTintColor", "(II)Lcom/permissionx/guolindev/request/PermissionBuilder;", "L丨丨ILI/I丨L;", "request", "(L丨丨ILI/I丨L;)V", "L丨LlI丨1/I1I;", "chainTask", "", "showReasonOrGoSettings", "message", "positiveText", "negativeText", "showHandlePermissionDialog", "(L丨LlI丨1/I1I;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "LII丨L/IL1Iii;", "dialog", "(L丨LlI丨1/I1I;ZLII丨L/IL1Iii;)V", "Lcom/permissionx/guolindev/dialog/RationaleDialogFragment;", "dialogFragment", "(L丨LlI丨1/I1I;ZLcom/permissionx/guolindev/dialog/RationaleDialogFragment;)V", "", "requestNow", "(Ljava/util/Set;L丨LlI丨1/I1I;)V", "requestAccessBackgroundLocationNow", "(L丨LlI丨1/I1I;)V", "requestSystemAlertWindowPermissionNow", "requestWriteSettingsPermissionNow", "requestManageExternalStoragePermissionNow", "requestInstallPackagePermissionNow", "shouldRequestBackgroundLocationPermission", "()Z", "shouldRequestSystemAlertWindowPermission", "shouldRequestWriteSettingsPermission", "shouldRequestManageExternalStoragePermission", "shouldRequestInstallPackagesPermission", "removeInvisibleFragment$permissionx_release", "removeInvisibleFragment", "restoreOrientation$permissionx_release", "restoreOrientation", "activity", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "setActivity", "(Landroidx/fragment/app/FragmentActivity;)V", "Landroidx/fragment/app/Fragment;", "I", "originRequestOrientation", "Landroid/app/Dialog;", "currentDialog", "Landroid/app/Dialog;", "Ljava/util/Set;", "Z", "showDialogCalled", "permissionsWontRequest", "grantedPermissions", "deniedPermissions", "permanentDeniedPermissions", "tempPermanentDeniedPermissions", "forwardPermissions", "requestCallback", "L丨丨ILI/I丨L;", "explainReasonCallback", "L丨丨ILI/IL1Iii;", "explainReasonCallbackWithBeforeParam", "L丨丨ILI/ILil;", "forwardToSettingsCallback", "L丨丨ILI/I1I;", "Landroidx/fragment/app/FragmentManager;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/permissionx/guolindev/request/InvisibleFragment;", "getInvisibleFragment", "()Lcom/permissionx/guolindev/request/InvisibleFragment;", "invisibleFragment", "getTargetSdkVersion", "()I", "targetSdkVersion", "Companion", "permissionx_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PermissionBuilder {

    @NotNull
    private static final String FRAGMENT_TAG = "InvisibleFragment";
    public FragmentActivity activity;

    @JvmField
    @Nullable
    public Dialog currentDialog;
    private int darkColor;

    @JvmField
    @NotNull
    public Set<String> deniedPermissions;

    @JvmField
    public boolean explainReasonBeforeRequest;

    @JvmField
    @Nullable
    public IL1Iii explainReasonCallback;

    @JvmField
    @Nullable
    public ILil explainReasonCallbackWithBeforeParam;

    @JvmField
    @NotNull
    public Set<String> forwardPermissions;

    @JvmField
    @Nullable
    public I1I forwardToSettingsCallback;

    @Nullable
    private Fragment fragment;

    @JvmField
    @NotNull
    public Set<String> grantedPermissions;
    private int lightColor;

    @JvmField
    @NotNull
    public Set<String> normalPermissions;
    private int originRequestOrientation;

    @JvmField
    @NotNull
    public Set<String> permanentDeniedPermissions;

    @JvmField
    @NotNull
    public Set<String> permissionsWontRequest;

    @JvmField
    @Nullable
    public IL requestCallback;

    @JvmField
    public boolean showDialogCalled;

    @JvmField
    @NotNull
    public Set<String> specialPermissions;

    @JvmField
    @NotNull
    public Set<String> tempPermanentDeniedPermissions;

    @NotNull
    public final PermissionBuilder explainReasonBeforeRequest() {
        this.explainReasonBeforeRequest = true;
        return this;
    }

    @NotNull
    public final PermissionBuilder onExplainRequestReason(@Nullable IL1Iii callback) {
        return this;
    }

    @NotNull
    public final PermissionBuilder onForwardToSettings(@Nullable I1I callback) {
        return this;
    }

    public final void showHandlePermissionDialog(@NotNull p231LlI1.I1I chainTask, boolean showReasonOrGoSettings, @NotNull List<String> permissions, @NotNull String message, @NotNull String positiveText, @Nullable String negativeText) {
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        showHandlePermissionDialog(chainTask, showReasonOrGoSettings, new DefaultDialog(getActivity(), permissions, message, positiveText, negativeText, this.lightColor, this.darkColor));
    }

    public PermissionBuilder(@Nullable FragmentActivity fragmentActivity, @Nullable Fragment fragment, @NotNull Set<String> normalPermissions, @NotNull Set<String> specialPermissions) {
        Intrinsics.checkNotNullParameter(normalPermissions, "normalPermissions");
        Intrinsics.checkNotNullParameter(specialPermissions, "specialPermissions");
        this.lightColor = -1;
        this.darkColor = -1;
        this.originRequestOrientation = -1;
        this.permissionsWontRequest = new LinkedHashSet();
        this.grantedPermissions = new LinkedHashSet();
        this.deniedPermissions = new LinkedHashSet();
        this.permanentDeniedPermissions = new LinkedHashSet();
        this.tempPermanentDeniedPermissions = new LinkedHashSet();
        this.forwardPermissions = new LinkedHashSet();
        if (fragmentActivity != null) {
            setActivity(fragmentActivity);
        }
        if (fragmentActivity == null && fragment != null) {
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "fragment.requireActivity()");
            setActivity(fragmentActivityRequireActivity);
        }
        this.fragment = fragment;
        this.normalPermissions = normalPermissions;
        this.specialPermissions = specialPermissions;
    }

    private final void forwardToSettings(List<String> permissions) {
        this.forwardPermissions.clear();
        this.forwardPermissions.addAll(permissions);
        getInvisibleFragment().forwardToSettings();
    }

    private final FragmentManager getFragmentManager() {
        Fragment fragment = this.fragment;
        FragmentManager childFragmentManager = fragment == null ? null : fragment.getChildFragmentManager();
        if (childFragmentManager != null) {
            return childFragmentManager;
        }
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "activity.supportFragmentManager");
        return supportFragmentManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showHandlePermissionDialog$lambda-0, reason: not valid java name */
    public static final void m8918showHandlePermissionDialog$lambda0(p006IIL.IL1Iii dialog, boolean z, p231LlI1.I1I chainTask, List permissions, PermissionBuilder this$0, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        Intrinsics.checkNotNullParameter(chainTask, "$chainTask");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        dialog.dismiss();
        if (z) {
            chainTask.requestAgain(permissions);
        } else {
            this$0.forwardToSettings(permissions);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showHandlePermissionDialog$lambda-1, reason: not valid java name */
    public static final void m8919showHandlePermissionDialog$lambda1(p006IIL.IL1Iii dialog, p231LlI1.I1I chainTask, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        Intrinsics.checkNotNullParameter(chainTask, "$chainTask");
        dialog.dismiss();
        chainTask.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showHandlePermissionDialog$lambda-2, reason: not valid java name */
    public static final void m8920showHandlePermissionDialog$lambda2(PermissionBuilder this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.currentDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showHandlePermissionDialog$lambda-3, reason: not valid java name */
    public static final void m8921showHandlePermissionDialog$lambda3(RationaleDialogFragment dialogFragment, boolean z, p231LlI1.I1I chainTask, List permissions, PermissionBuilder this$0, View view) {
        Intrinsics.checkNotNullParameter(dialogFragment, "$dialogFragment");
        Intrinsics.checkNotNullParameter(chainTask, "$chainTask");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        dialogFragment.dismiss();
        if (z) {
            chainTask.requestAgain(permissions);
        } else {
            this$0.forwardToSettings(permissions);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showHandlePermissionDialog$lambda-4, reason: not valid java name */
    public static final void m8922showHandlePermissionDialog$lambda4(RationaleDialogFragment dialogFragment, p231LlI1.I1I chainTask, View view) {
        Intrinsics.checkNotNullParameter(dialogFragment, "$dialogFragment");
        Intrinsics.checkNotNullParameter(chainTask, "$chainTask");
        dialogFragment.dismiss();
        chainTask.finish();
    }

    @NotNull
    public final FragmentActivity getActivity() {
        FragmentActivity fragmentActivity = this.activity;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    @NotNull
    public final PermissionBuilder onExplainRequestReason(@Nullable ILil callback) {
        return this;
    }

    public final void request(@Nullable IL callback) {
        this.requestCallback = callback;
        lockOrientation();
        RequestChain requestChain = new RequestChain();
        requestChain.addTaskToChain$permissionx_release(new RequestNormalPermissions(this));
        requestChain.addTaskToChain$permissionx_release(new RequestBackgroundLocationPermission(this));
        requestChain.addTaskToChain$permissionx_release(new RequestSystemAlertWindowPermission(this));
        requestChain.addTaskToChain$permissionx_release(new RequestWriteSettingsPermission(this));
        requestChain.addTaskToChain$permissionx_release(new RequestManageExternalStoragePermission(this));
        requestChain.addTaskToChain$permissionx_release(new RequestInstallPackagesPermission(this));
        requestChain.runTask$permissionx_release();
    }

    public final void requestAccessBackgroundLocationNow(@NotNull p231LlI1.I1I chainTask) {
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        getInvisibleFragment().requestAccessBackgroundLocationNow(this, chainTask);
    }

    public final void requestInstallPackagePermissionNow(@NotNull p231LlI1.I1I chainTask) {
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        getInvisibleFragment().requestInstallPackagesPermissionNow(this, chainTask);
    }

    public final void requestManageExternalStoragePermissionNow(@NotNull p231LlI1.I1I chainTask) {
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        getInvisibleFragment().requestManageExternalStoragePermissionNow(this, chainTask);
    }

    public final void requestNow(@NotNull Set<String> permissions, @NotNull p231LlI1.I1I chainTask) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        getInvisibleFragment().requestNow(this, permissions, chainTask);
    }

    public final void requestSystemAlertWindowPermissionNow(@NotNull p231LlI1.I1I chainTask) {
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        getInvisibleFragment().requestSystemAlertWindowPermissionNow(this, chainTask);
    }

    public final void requestWriteSettingsPermissionNow(@NotNull p231LlI1.I1I chainTask) {
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        getInvisibleFragment().requestWriteSettingsPermissionNow(this, chainTask);
    }

    public final void setActivity(@NotNull FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
        this.activity = fragmentActivity;
    }

    @NotNull
    public final PermissionBuilder setDialogTintColor(int lightColor, int darkColor) {
        this.lightColor = lightColor;
        this.darkColor = darkColor;
        return this;
    }

    public final boolean shouldRequestBackgroundLocationPermission() {
        return this.specialPermissions.contains(RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION);
    }

    public final boolean shouldRequestInstallPackagesPermission() {
        return this.specialPermissions.contains(RequestInstallPackagesPermission.REQUEST_INSTALL_PACKAGES);
    }

    public final boolean shouldRequestManageExternalStoragePermission() {
        return this.specialPermissions.contains(RequestManageExternalStoragePermission.MANAGE_EXTERNAL_STORAGE);
    }

    public final boolean shouldRequestSystemAlertWindowPermission() {
        return this.specialPermissions.contains("android.permission.SYSTEM_ALERT_WINDOW");
    }

    public final boolean shouldRequestWriteSettingsPermission() {
        return this.specialPermissions.contains("android.permission.WRITE_SETTINGS");
    }

    private final InvisibleFragment getInvisibleFragment() {
        Fragment fragmentFindFragmentByTag = getFragmentManager().findFragmentByTag(FRAGMENT_TAG);
        if (fragmentFindFragmentByTag != null) {
            return (InvisibleFragment) fragmentFindFragmentByTag;
        }
        InvisibleFragment invisibleFragment = new InvisibleFragment();
        getFragmentManager().beginTransaction().add(invisibleFragment, FRAGMENT_TAG).commitNowAllowingStateLoss();
        return invisibleFragment;
    }

    private final void lockOrientation() {
        this.originRequestOrientation = getActivity().getRequestedOrientation();
        int i = getActivity().getResources().getConfiguration().orientation;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            getActivity().setRequestedOrientation(6);
            return;
        }
        getActivity().setRequestedOrientation(7);
    }

    public final int getTargetSdkVersion() {
        return getActivity().getApplicationInfo().targetSdkVersion;
    }

    public final void removeInvisibleFragment$permissionx_release() {
        Fragment fragmentFindFragmentByTag = getFragmentManager().findFragmentByTag(FRAGMENT_TAG);
        if (fragmentFindFragmentByTag != null) {
            getFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
    }

    public final void restoreOrientation$permissionx_release() {
        getActivity().setRequestedOrientation(this.originRequestOrientation);
    }

    public final void showHandlePermissionDialog(@NotNull final p231LlI1.I1I chainTask, final boolean showReasonOrGoSettings, @NotNull final p006IIL.IL1Iii dialog) {
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.showDialogCalled = true;
        final List permissionsToRequest = dialog.getPermissionsToRequest();
        Intrinsics.checkNotNullExpressionValue(permissionsToRequest, "dialog.permissionsToRequest");
        if (permissionsToRequest.isEmpty()) {
            chainTask.finish();
            return;
        }
        this.currentDialog = dialog;
        dialog.show();
        if ((dialog instanceof DefaultDialog) && ((DefaultDialog) dialog).isPermissionLayoutEmpty$permissionx_release()) {
            dialog.dismiss();
            chainTask.finish();
        }
        View positiveButton = dialog.getPositiveButton();
        Intrinsics.checkNotNullExpressionValue(positiveButton, "dialog.positiveButton");
        View negativeButton = dialog.getNegativeButton();
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        positiveButton.setClickable(true);
        positiveButton.setOnClickListener(new View.OnClickListener() { // from class: 丨LlI丨1.Ll丨1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PermissionBuilder.m8918showHandlePermissionDialog$lambda0(dialog, showReasonOrGoSettings, chainTask, permissionsToRequest, this, view);
            }
        });
        if (negativeButton != null) {
            negativeButton.setClickable(true);
            negativeButton.setOnClickListener(new View.OnClickListener() { // from class: 丨LlI丨1.lIi丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PermissionBuilder.m8919showHandlePermissionDialog$lambda1(dialog, chainTask, view);
                }
            });
        }
        Dialog dialog2 = this.currentDialog;
        if (dialog2 == null) {
            return;
        }
        dialog2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: 丨LlI丨1.IL丨丨l
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                PermissionBuilder.m8920showHandlePermissionDialog$lambda2(this.f19692ill, dialogInterface);
            }
        });
    }

    public final void showHandlePermissionDialog(@NotNull final p231LlI1.I1I chainTask, final boolean showReasonOrGoSettings, @NotNull final RationaleDialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.showDialogCalled = true;
        final List listI1I = dialogFragment.I1I();
        Intrinsics.checkNotNullExpressionValue(listI1I, "dialogFragment.permissionsToRequest");
        if (listI1I.isEmpty()) {
            chainTask.finish();
            return;
        }
        dialogFragment.showNow(getFragmentManager(), "PermissionXRationaleDialogFragment");
        View viewM8905IL = dialogFragment.m8905IL();
        Intrinsics.checkNotNullExpressionValue(viewM8905IL, "dialogFragment.positiveButton");
        View viewILil = dialogFragment.ILil();
        dialogFragment.setCancelable(false);
        viewM8905IL.setClickable(true);
        viewM8905IL.setOnClickListener(new View.OnClickListener() { // from class: 丨LlI丨1.Lil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PermissionBuilder.m8921showHandlePermissionDialog$lambda3(dialogFragment, showReasonOrGoSettings, chainTask, listI1I, this, view);
            }
        });
        if (viewILil != null) {
            viewILil.setClickable(true);
            viewILil.setOnClickListener(new View.OnClickListener() { // from class: 丨LlI丨1.LlLI1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PermissionBuilder.m8922showHandlePermissionDialog$lambda4(dialogFragment, chainTask, view);
                }
            });
        }
    }
}
