package com.permissionx.guolindev.request;

import com.permissionx.guolindev.dialog.RationaleDialogFragment;
import com.smartdigimkt.o1.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p006IIL.IL1Iii;
import p231LlI1.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u000f\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u000f\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/permissionx/guolindev/request/ForwardScope;", "", "Lcom/permissionx/guolindev/request/PermissionBuilder;", b.v0, "L丨LlI丨1/I1I;", "chainTask", "<init>", "(Lcom/permissionx/guolindev/request/PermissionBuilder;L丨LlI丨1/I1I;)V", "", "", "permissions", "message", "positiveText", "negativeText", "", "showForwardToSettingsDialog", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "LII丨L/IL1Iii;", "dialog", "(LII丨L/IL1Iii;)V", "Lcom/permissionx/guolindev/dialog/RationaleDialogFragment;", "dialogFragment", "(Lcom/permissionx/guolindev/dialog/RationaleDialogFragment;)V", "Lcom/permissionx/guolindev/request/PermissionBuilder;", "L丨LlI丨1/I1I;", "permissionx_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ForwardScope {

    @NotNull
    private final I1I chainTask;

    @NotNull
    private final PermissionBuilder pb;

    @JvmOverloads
    public final void showForwardToSettingsDialog(@NotNull List<String> permissions, @NotNull String message, @NotNull String positiveText) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        showForwardToSettingsDialog$default(this, permissions, message, positiveText, null, 8, null);
    }

    public ForwardScope(@NotNull PermissionBuilder pb, @NotNull I1I chainTask) {
        Intrinsics.checkNotNullParameter(pb, "pb");
        Intrinsics.checkNotNullParameter(chainTask, "chainTask");
        this.pb = pb;
        this.chainTask = chainTask;
    }

    public static /* synthetic */ void showForwardToSettingsDialog$default(ForwardScope forwardScope, List list, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        forwardScope.showForwardToSettingsDialog(list, str, str2, str3);
    }

    @JvmOverloads
    public final void showForwardToSettingsDialog(@NotNull List<String> permissions, @NotNull String message, @NotNull String positiveText, @Nullable String negativeText) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        this.pb.showHandlePermissionDialog(this.chainTask, false, permissions, message, positiveText, negativeText);
    }

    public final void showForwardToSettingsDialog(@NotNull IL1Iii dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.pb.showHandlePermissionDialog(this.chainTask, false, dialog);
    }

    public final void showForwardToSettingsDialog(@NotNull RationaleDialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.pb.showHandlePermissionDialog(this.chainTask, false, dialogFragment);
    }
}
