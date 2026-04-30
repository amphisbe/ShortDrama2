package LLl;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.activity.Ll1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bumptech.glide.IiL;
import com.example.mvvm.base.BaseFragment;
import com.novelah.App;
import com.novelah.adapter.BannerImageAdapter;
import com.novelah.adapter.BannerImageHolder;
import com.novelah.key.LiveDataConst;
import com.novelah.net.response.Banner;
import com.novelah.page.task.TaskCenterItem;
import com.novelah.page.task.net.FindBannerListResponse;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.lIlii;
import com.novelah.widget.IExposureCallback;
import com.youth.banner.indicator.CircleIndicator;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.ArrayList;
import java.util.List;
import p039L11.L111;

/* JADX INFO: renamed from: LLl.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lIiI implements p072L1ILII.IL1Iii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public List f1622IIiI = new ArrayList();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public BaseFragment f1623L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public BannerImageAdapter f1624LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f1625ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public FindBannerListResponse f1626lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LifecycleOwner f1627;

    /* JADX INFO: renamed from: LLl.lIi丨I$IL1Iii */
    public class IL1Iii extends BannerImageAdapter {

        /* JADX INFO: renamed from: LLl.lIi丨I$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class ViewOnClickListenerC0056IL1Iii implements View.OnClickListener {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Banner f1629ill;

            public ViewOnClickListenerC0056IL1Iii(Banner banner) {
                this.f1629ill = banner;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AbstractC3169il.I1I(view.getId())) {
                    return;
                }
                try {
                    if (lIiI.this.f1625ill != null) {
                        com.novelah.util.llliI.m8553L11I(lIiI.this.f1625ill, this.f1629ill.getType(), this.f1629ill.getJumpurl(), this.f1629ill.getExtra());
                        EventUtils.INSTANCE.postJumpEvent(this.f1629ill.getType(), this.f1629ill.getBannerId() + "", "Task_banner");
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("bannerId", this.f1629ill.getBannerId() + "");
                    App.fireBaseInstance.IL1Iii("Task_banner_click_" + this.f1629ill.getBannerId(), bundle);
                    EventUtils.INSTANCE.sendEvent("click", "Task_banner_click_" + this.f1629ill.getBannerId(), this.f1629ill.getBannerId() + "", "banner");
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: LLl.lIi丨I$IL1Iii$ILil */
        public class ILil implements IExposureCallback {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ BannerImageHolder f22810IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ Banner f22811ILil;

            public ILil(BannerImageHolder bannerImageHolder, Banner banner) {
                this.f22810IL1Iii = bannerImageHolder;
                this.f22811ILil = banner;
            }

            @Override // com.novelah.widget.IExposureCallback
            public void show() {
                if (AbstractC3169il.m8567IL(this.f22810IL1Iii.getExposureLayout().getId(), 1000L)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("bannerId", this.f22811ILil.getBannerId() + "");
                App.fireBaseInstance.IL1Iii("Task_banner_show_" + this.f22811ILil.getBannerId(), bundle);
                EventUtils.INSTANCE.sendEvent("show", "Task_banner_show_" + this.f22811ILil.getBannerId(), this.f22811ILil.getBannerId() + "", "banner");
            }
        }

        public IL1Iii(List list) {
            super(list);
        }

        @Override // com.youth.banner.holder.IViewHolder
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public void onBindView(BannerImageHolder bannerImageHolder, Banner banner, int i, int i2) {
            if (lIiI.this.f1625ill == null) {
                return;
            }
            if (Ll1.IL1Iii(lIiI.this.f1625ill)) {
                Activity activity = lIiI.this.f1625ill;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
            }
            try {
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.iIlLiL(lIiI.this.f1625ill).m4203ILl(banner.getImageUrl()).m14002ili(new p039L11.Ll1(), new L111(lIlii.m8547IL(lIiI.this.f1625ill, lIiI.this.f1625ill.getResources().getDimensionPixelOffset(2131165706))))).m139951(R$drawable.bg_banner_default)).Lil(R$drawable.bg_banner_default)).m4194iLI(bannerImageHolder.getImageView());
            } catch (Exception unused) {
            }
            bannerImageHolder.getImageView().setOnClickListener(new ViewOnClickListenerC0056IL1Iii(banner));
            bannerImageHolder.getExposureLayout().setShowRatio(0.8f);
            bannerImageHolder.getExposureLayout().setExposureCallback(new ILil(bannerImageHolder, banner));
        }
    }

    public static /* synthetic */ void Ilil(com.youth.banner.Banner banner, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY && banner != null) {
            banner.destroy();
        }
        if (event == Lifecycle.Event.ON_START && banner != null) {
            banner.start();
        }
        if (event != Lifecycle.Event.ON_STOP || banner == null) {
            return;
        }
        banner.stop();
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean IL1Iii(TaskCenterItem taskCenterItem, int i) {
        return taskCenterItem.taskItemType == 2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final /* synthetic */ void m2279L11I(com.youth.banner.Banner banner, RelativeLayout relativeLayout, Object obj) {
        if (obj != null && (obj instanceof FindBannerListResponse)) {
            FindBannerListResponse findBannerListResponse = (FindBannerListResponse) obj;
            this.f1626lliiI1 = findBannerListResponse;
            if (findBannerListResponse.getBannerItem() == null || this.f1626lliiI1.getBannerItem().size() <= 0) {
                this.f1622IIiI.clear();
                BannerImageAdapter bannerImageAdapter = this.f1624LlIl;
                if (bannerImageAdapter != null) {
                    bannerImageAdapter.notifyDataSetChanged();
                }
                banner.setVisibility(8);
            } else {
                this.f1622IIiI.clear();
                this.f1622IIiI.addAll(this.f1626lliiI1.getBannerItem());
                BannerImageAdapter bannerImageAdapter2 = this.f1624LlIl;
                if (bannerImageAdapter2 != null) {
                    bannerImageAdapter2.notifyDataSetChanged();
                }
                banner.setVisibility(0);
            }
        }
        if (this.f1622IIiI.size() > 0) {
            relativeLayout.setVisibility(0);
        } else {
            relativeLayout.setVisibility(8);
        }
    }

    public lIiI(Activity activity, LifecycleOwner lifecycleOwner, BaseFragment baseFragment) {
        this.f1625ill = activity;
        this.f1627 = lifecycleOwner;
        this.f1623L11 = baseFragment;
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_taskcenter_banner_layout;
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void ILil(ViewHolder viewHolder, TaskCenterItem taskCenterItem, int i) {
        final RelativeLayout relativeLayout = (RelativeLayout) viewHolder.getView(R$id.rl_banner_task);
        relativeLayout.setVisibility(8);
        final com.youth.banner.Banner banner = (com.youth.banner.Banner) viewHolder.getView(R$id.bannerView);
        IL1Iii iL1Iii = new IL1Iii(this.f1622IIiI);
        this.f1624LlIl = iL1Iii;
        banner.setAdapter(iL1Iii);
        banner.setIndicator(new CircleIndicator(this.f1625ill));
        LifecycleOwner lifecycleOwner = this.f1627;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: LLl.ILL
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    lIiI.Ilil(banner, lifecycleOwner2, event);
                }
            });
        }
        if (this.f1622IIiI.size() > 0) {
            relativeLayout.setVisibility(0);
        } else {
            relativeLayout.setVisibility(8);
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterBannerDate.name()).mo15763IL(this.f1627, new Observer() { // from class: LLl.Ll丨1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22803IL1Iii.m2279L11I(banner, relativeLayout, obj);
            }
        });
    }
}
