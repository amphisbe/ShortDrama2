package com.novelah.page.task.item;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.ILil;
import com.bumptech.glide.IiL;
import com.novelah.page.task.net.QueryShiWanListResponse;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.llliI;
import com.novelah.widget.RoundImageView;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class TaskShiWanDelegate implements p072L1ILII.IL1Iii, LifecycleEventObserver {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public PropertyValuesHolder f9924IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public PropertyValuesHolder f9925L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public PropertyValuesHolder f9926LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f9927ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f9928lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f9929;

    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ObjectAnimator f9930ill;

        public IL1Iii(ObjectAnimator objectAnimator) {
            this.f9930ill = objectAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (valueAnimator.isRunning() && TaskShiWanDelegate.this.f9928lliiI1) {
                this.f9930ill.cancel();
            }
        }
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_taskcenter_shiwan_item_layout;
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean IL1Iii(QueryShiWanListResponse.ShiWanTaskItem shiWanTaskItem, int i) {
        return true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    private void m8285iILLL1() {
        this.f9925L11 = PropertyValuesHolder.ofKeyframe("rotation", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -5.0f), Keyframe.ofFloat(0.2f, 5.0f), Keyframe.ofFloat(0.3f, -5.0f), Keyframe.ofFloat(0.4f, 5.0f), Keyframe.ofFloat(0.5f, -5.0f), Keyframe.ofFloat(0.6f, 5.0f), Keyframe.ofFloat(0.7f, -5.0f), Keyframe.ofFloat(0.8f, 5.0f), Keyframe.ofFloat(0.9f, -5.0f), Keyframe.ofFloat(1.0f, 0.0f));
        this.f9926LlIl = PropertyValuesHolder.ofKeyframe("ScaleX", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.1f, 1.1f), Keyframe.ofFloat(0.2f, 1.1f), Keyframe.ofFloat(0.3f, 1.1f), Keyframe.ofFloat(0.4f, 1.1f), Keyframe.ofFloat(0.5f, 1.1f), Keyframe.ofFloat(0.6f, 1.1f), Keyframe.ofFloat(0.7f, 1.1f), Keyframe.ofFloat(0.8f, 1.1f), Keyframe.ofFloat(0.9f, 1.1f), Keyframe.ofFloat(1.0f, 1.0f));
        this.f9924IIiI = PropertyValuesHolder.ofKeyframe("ScaleY", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.1f, 1.1f), Keyframe.ofFloat(0.2f, 1.1f), Keyframe.ofFloat(0.3f, 1.1f), Keyframe.ofFloat(0.4f, 1.1f), Keyframe.ofFloat(0.5f, 1.1f), Keyframe.ofFloat(0.6f, 1.1f), Keyframe.ofFloat(0.7f, 1.1f), Keyframe.ofFloat(0.8f, 1.1f), Keyframe.ofFloat(0.9f, 1.1f), Keyframe.ofFloat(1.0f, 1.0f));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m8289il(View view, ViewHolder viewHolder) {
        PropertyValuesHolder propertyValuesHolder;
        PropertyValuesHolder propertyValuesHolder2;
        PropertyValuesHolder propertyValuesHolder3 = this.f9925L11;
        if (propertyValuesHolder3 == null || (propertyValuesHolder = this.f9926LlIl) == null || (propertyValuesHolder2 = this.f9924IIiI) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolder3, propertyValuesHolder, propertyValuesHolder2);
        objectAnimatorOfPropertyValuesHolder.setDuration(2000L);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.addUpdateListener(new IL1Iii(objectAnimatorOfPropertyValuesHolder));
        objectAnimatorOfPropertyValuesHolder.start();
        viewHolder.getConvertView().setTag(objectAnimatorOfPropertyValuesHolder);
    }

    public TaskShiWanDelegate(Context context, LifecycleOwner lifecycleOwner, List list) {
        this.f9927ill = context;
        this.f9929 = list;
        lifecycleOwner.getLifecycle().addObserver(this);
        m8285iILLL1();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final /* synthetic */ void m8287L11I(QueryShiWanListResponse.ShiWanTaskItem shiWanTaskItem, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        llliI.m8553L11I(this.f9927ill, shiWanTaskItem.jumpTo, shiWanTaskItem.url, shiWanTaskItem.extra);
        EventUtils.INSTANCE.postJumpEvent(shiWanTaskItem.jumpTo, shiWanTaskItem.taskId + "", "Shiwan_task");
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void ILil(ViewHolder viewHolder, final QueryShiWanListResponse.ShiWanTaskItem shiWanTaskItem, int i) {
        RelativeLayout relativeLayout = (RelativeLayout) viewHolder.getView(R$id.rl_shiwan);
        TextView textView = (TextView) viewHolder.getView(R$id.tv_task_item_tag);
        RoundImageView roundImageView = (RoundImageView) viewHolder.getView(R$id.riv_task_photo);
        TextView textView2 = (TextView) viewHolder.getView(R$id.tv_task_name);
        if (!TextUtils.isEmpty(shiWanTaskItem.taskTag)) {
            textView.setVisibility(0);
            textView.setText(shiWanTaskItem.taskTag);
        } else {
            textView.setVisibility(4);
        }
        if (!TextUtils.isEmpty(shiWanTaskItem.taskTitle)) {
            textView2.setVisibility(0);
            textView2.setText(shiWanTaskItem.taskTitle);
        } else {
            textView2.setVisibility(4);
        }
        ((IiL) ((IiL) ((IiL) ILil.I11li1(this.f9927ill).m4203ILl(shiWanTaskItem.photo).m14001il()).Lil(2131231472)).m139951(2131231472)).m4194iLI(roundImageView);
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: LLl.LlLiL丨L丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f1597ill.m8287L11I(shiWanTaskItem, view);
            }
        });
        if (viewHolder.getConvertView().getTag() == null) {
            m8289il(textView, viewHolder);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.getTargetState() == Lifecycle.State.DESTROYED) {
            this.f9928lliiI1 = true;
        }
    }
}
