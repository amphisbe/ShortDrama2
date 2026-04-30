package com.dylanc.viewbinding.base;

import android.app.Activity;
import android.view.LayoutInflater;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\f\u0010\n\u001a\u00020\u000b*\u00020\fH\u0016R\u0010\u0010\u0005\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\u0006R\u0014\u0010\u0007\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/dylanc/viewbinding/base/ActivityBindingDelegate;", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/dylanc/viewbinding/base/ActivityBinding;", "()V", "_binding", "Landroidx/viewbinding/ViewBinding;", "binding", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "setContentViewWithBinding", "", "Landroid/app/Activity;", "viewbinding-base-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ActivityBindingDelegate<VB extends ViewBinding> implements ActivityBinding<VB> {
    private VB _binding;

    @Override // com.dylanc.viewbinding.base.ActivityBinding
    public VB getBinding() {
        VB vb = this._binding;
        if (vb != null) {
            return vb;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_binding");
        return null;
    }

    @Override // com.dylanc.viewbinding.base.ActivityBinding
    public void setContentViewWithBinding(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        LayoutInflater layoutInflater = activity.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "layoutInflater");
        this._binding = (VB) ViewBindingUtil.inflateWithGeneric(activity, layoutInflater);
        activity.setContentView(getBinding().getRoot());
    }
}
