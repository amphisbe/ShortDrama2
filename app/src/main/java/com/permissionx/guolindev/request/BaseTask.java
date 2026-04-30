package com.permissionx.guolindev.request;

import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import com.smartdigimkt.o1.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p053LLLlI11.IL1Iii;
import p231LlI1.I1I;
import p271ILI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/permissionx/guolindev/request/BaseTask;", "L丨LlI丨1/I1I;", "Lcom/permissionx/guolindev/request/PermissionBuilder;", b.v0, "<init>", "(Lcom/permissionx/guolindev/request/PermissionBuilder;)V", "Lcom/permissionx/guolindev/request/ExplainScope;", "getExplainScope", "()Lcom/permissionx/guolindev/request/ExplainScope;", "Lcom/permissionx/guolindev/request/ForwardScope;", "getForwardScope", "()Lcom/permissionx/guolindev/request/ForwardScope;", "", "finish", "()V", "Lcom/permissionx/guolindev/request/PermissionBuilder;", "next", "L丨LlI丨1/I1I;", "explainReasonScope", "Lcom/permissionx/guolindev/request/ExplainScope;", "forwardToSettingsScope", "Lcom/permissionx/guolindev/request/ForwardScope;", "permissionx_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseTask implements I1I {

    @NotNull
    private ExplainScope explainReasonScope;

    @NotNull
    private ForwardScope forwardToSettingsScope;

    @JvmField
    @Nullable
    public I1I next;

    @JvmField
    @NotNull
    public PermissionBuilder pb;

    @Override // p231LlI1.I1I
    public abstract /* synthetic */ void request();

    @Override // p231LlI1.I1I
    public abstract /* synthetic */ void requestAgain(List list);

    public BaseTask(@NotNull PermissionBuilder pb) {
        Intrinsics.checkNotNullParameter(pb, "pb");
        this.pb = pb;
        this.explainReasonScope = new ExplainScope(pb, this);
        this.forwardToSettingsScope = new ForwardScope(this.pb, this);
        this.explainReasonScope = new ExplainScope(this.pb, this);
        this.forwardToSettingsScope = new ForwardScope(this.pb, this);
    }

    @Override // p231LlI1.I1I
    public void finish() {
        Unit unit;
        I1I i1i = this.next;
        if (i1i == null) {
            unit = null;
        } else {
            i1i.request();
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.pb.deniedPermissions);
            arrayList.addAll(this.pb.permanentDeniedPermissions);
            arrayList.addAll(this.pb.permissionsWontRequest);
            if (this.pb.shouldRequestBackgroundLocationPermission()) {
                if (IL1Iii.ILil(this.pb.getActivity(), RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION)) {
                    this.pb.grantedPermissions.add(RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION);
                } else {
                    arrayList.add(RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION);
                }
            }
            if (this.pb.shouldRequestSystemAlertWindowPermission() && this.pb.getTargetSdkVersion() >= 23) {
                if (Settings.canDrawOverlays(this.pb.getActivity())) {
                    this.pb.grantedPermissions.add("android.permission.SYSTEM_ALERT_WINDOW");
                } else {
                    arrayList.add("android.permission.SYSTEM_ALERT_WINDOW");
                }
            }
            if (this.pb.shouldRequestWriteSettingsPermission() && this.pb.getTargetSdkVersion() >= 23) {
                if (Settings.System.canWrite(this.pb.getActivity())) {
                    this.pb.grantedPermissions.add("android.permission.WRITE_SETTINGS");
                } else {
                    arrayList.add("android.permission.WRITE_SETTINGS");
                }
            }
            if (this.pb.shouldRequestManageExternalStoragePermission()) {
                if (Build.VERSION.SDK_INT < 30 || !Environment.isExternalStorageManager()) {
                    arrayList.add(RequestManageExternalStoragePermission.MANAGE_EXTERNAL_STORAGE);
                } else {
                    this.pb.grantedPermissions.add(RequestManageExternalStoragePermission.MANAGE_EXTERNAL_STORAGE);
                }
            }
            if (this.pb.shouldRequestInstallPackagesPermission()) {
                if (Build.VERSION.SDK_INT < 26 || this.pb.getTargetSdkVersion() < 26 || !this.pb.getActivity().getPackageManager().canRequestPackageInstalls()) {
                    arrayList.add(RequestInstallPackagesPermission.REQUEST_INSTALL_PACKAGES);
                } else {
                    this.pb.grantedPermissions.add(RequestInstallPackagesPermission.REQUEST_INSTALL_PACKAGES);
                }
            }
            IL il2 = this.pb.requestCallback;
            if (il2 != null) {
                Intrinsics.checkNotNull(il2);
                il2.IL1Iii(arrayList.isEmpty(), new ArrayList(this.pb.grantedPermissions), arrayList);
            }
            this.pb.removeInvisibleFragment$permissionx_release();
            this.pb.restoreOrientation$permissionx_release();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getExplainScope, reason: from getter */
    public ExplainScope getExplainReasonScope() {
        return this.explainReasonScope;
    }

    @NotNull
    /* JADX INFO: renamed from: getForwardScope, reason: from getter */
    public ForwardScope getForwardToSettingsScope() {
        return this.forwardToSettingsScope;
    }
}
