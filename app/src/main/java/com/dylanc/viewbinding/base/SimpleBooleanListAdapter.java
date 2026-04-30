package com.dylanc.viewbinding.base;

import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/dylanc/viewbinding/base/SimpleBooleanListAdapter;", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/dylanc/viewbinding/base/SimpleListAdapter;", "", "()V", "viewbinding-base-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class SimpleBooleanListAdapter<VB extends ViewBinding> extends SimpleListAdapter<Boolean, VB> {
    public SimpleBooleanListAdapter() {
        super(new BooleanDiffCallback());
    }
}
