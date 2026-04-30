package com.novelah.page.pay.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.busEvent.PayEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.dialog.JifenDialog;
import com.novelah.page.subscribe.SubscribeActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.AdJustUtil;
import com.novelah.util.LoginUtil;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.novelah.widget.dialog.reward.BuyPointAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class BuyPointDialog extends BaseBottomPopupView implements LifecycleOwner {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LifecycleRegistry f9148L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f9149ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public BuyPointResponse f9150;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractC3169il.I1I(view.getId())) {
                return;
            }
            if (LoginUtil.INSTANCE.isLogin(BuyPointDialog.this.f9149ill)) {
                SubscribeActivity.INSTANCE.open(BuyPointDialog.this.getContext());
                AdJustUtil.INSTANCE.postEvent(AdJustUtil.CHAPTER_UNLOCK_VIP, null);
            }
            BuyPointDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_buy_point;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f9148L11;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Context context = this.f9149ill;
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return null;
            }
        }
        return super.show();
    }

    public BuyPointDialog(@NonNull Context context) {
        super(context);
        this.f9148L11 = new LifecycleRegistry(this);
        this.f9149ill = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public /* synthetic */ void m7835Ll1(View view) {
        dismiss();
    }

    public final /* synthetic */ void ILL(PayEvent payEvent) {
        if (payEvent.getState() == 1) {
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Hide_System_Bar).I1I("");
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9148L11.setCurrentState(Lifecycle.State.RESUMED);
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).mo15763IL(this, new Observer() { // from class: l1LIiIl.IL1Iii
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f31006IL1Iii.ILL((PayEvent) obj);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        BuyPointResponse buyPointResponse;
        super.onCreate();
        ImageView imageView = (ImageView) findViewById(2131362385);
        TextView textView = (TextView) findViewById(R$id.tv_submit);
        TextView textView2 = (TextView) findViewById(R$id.tv_my_jifen);
        TextView textView3 = (TextView) findViewById(R$id.tv_my_jifen2);
        JifenDialog.m8005IiL(this.f9149ill, this.f9149ill.getString(R$string.my_points) + ": " + this.f9150.userGoldCustom, this.f9150.userGoldCustom + "", "#D69112", 0, 0);
        textView2.setText(" " + this.f9150.userGoldCustom);
        TextView textView4 = (TextView) findViewById(R$id.tv_author);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_container);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f9149ill));
        ArrayList arrayList = new ArrayList();
        recyclerView.setAdapter(new BuyPointAdapter(this.f9149ill, arrayList, this.f9150.userGold));
        try {
            buyPointResponse = this.f9150;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (buyPointResponse != null && !AbstractC3165ILl.IL1Iii(buyPointResponse.cardList)) {
            arrayList.clear();
            if (this.f9150.cardList.size() > 2) {
                arrayList.addAll(this.f9150.cardList.subList(0, 2));
            } else {
                arrayList.addAll(this.f9150.cardList);
            }
            textView.setOnClickListener(new IL1Iii());
            ((ImageView) findViewById(R$id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: l1LIiIl.ILil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f16859ill.m7835Ll1(view);
                }
            });
            if (!ReadSettingUtil.INSTANCE.isDay()) {
                linearLayout.setBackgroundColor(this.f9149ill.getResources().getColor(2131099889));
                textView4.setTextColor(Color.parseColor("#D4D4D4"));
                textView.setTextColor(this.f9149ill.getResources().getColor(2131100238));
                textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R$drawable.ic_green_more2, 0);
                textView2.setTextColor(Color.parseColor("#D69112"));
                imageView.setImageResource(R$drawable.icon_vote_integral_night);
                textView3.setTextColor(Color.parseColor("#ACACAC"));
                textView.setTextColor(Color.parseColor("#03AB6D"));
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(R$drawable.ic_free_ad_more_night), (Drawable) null);
            }
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f9148L11.setCurrentState(Lifecycle.State.DESTROYED);
    }
}
