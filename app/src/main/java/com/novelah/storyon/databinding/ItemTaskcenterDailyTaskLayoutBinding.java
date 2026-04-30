package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.page.task.widget.ReadEarnPointView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.TaskReadBookOrVideoEarnPoinsView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ItemTaskcenterDailyTaskLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12275IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ReadEarnPointView f12276L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RecyclerView f28715LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TaskReadBookOrVideoEarnPoinsView f12277LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12278ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12279lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TaskReadBookOrVideoEarnPoinsView f12280;

    @NonNull
    public static ItemTaskcenterDailyTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemTaskcenterDailyTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_taskcenter_daily_task_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12278ill;
    }

    public ItemTaskcenterDailyTaskLayoutBinding(RelativeLayout relativeLayout, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, ReadEarnPointView readEarnPointView, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RecyclerView recyclerView) {
        this.f12278ill = relativeLayout;
        this.f12280 = taskReadBookOrVideoEarnPoinsView;
        this.f12276L11 = readEarnPointView;
        this.f12277LlIl = taskReadBookOrVideoEarnPoinsView2;
        this.f12275IIiI = relativeLayout2;
        this.f12279lliiI1 = relativeLayout3;
        this.f28715LLL = recyclerView;
    }

    @NonNull
    public static ItemTaskcenterDailyTaskLayoutBinding bind(@NonNull View view) {
        int i = R$id.readBookView;
        TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView = (TaskReadBookOrVideoEarnPoinsView) ViewBindings.findChildViewById(view, R$id.readBookView);
        if (taskReadBookOrVideoEarnPoinsView != null) {
            i = R$id.readEarnPointView;
            ReadEarnPointView readEarnPointView = (ReadEarnPointView) ViewBindings.findChildViewById(view, R$id.readEarnPointView);
            if (readEarnPointView != null) {
                i = R$id.readVideoView;
                TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView2 = (TaskReadBookOrVideoEarnPoinsView) ViewBindings.findChildViewById(view, R$id.readVideoView);
                if (taskReadBookOrVideoEarnPoinsView2 != null) {
                    i = R$id.rl_daily_task;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_daily_task);
                    if (relativeLayout != null) {
                        i = R$id.rl_task_item_top;
                        RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_task_item_top);
                        if (relativeLayout2 != null) {
                            i = R$id.rv_daily_task;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.rv_daily_task);
                            if (recyclerView != null) {
                                return new ItemTaskcenterDailyTaskLayoutBinding((RelativeLayout) view, taskReadBookOrVideoEarnPoinsView, readEarnPointView, taskReadBookOrVideoEarnPoinsView2, relativeLayout, relativeLayout2, recyclerView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
