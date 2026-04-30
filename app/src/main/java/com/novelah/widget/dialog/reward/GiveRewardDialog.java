package com.novelah.widget.dialog.reward;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.util.CollectionUtils;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.App;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.PointsConfiguration;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.widget.dialog.BaseBottomPopupView;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class GiveRewardDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f13653IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f13654L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f13655LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f13656ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public PointsConfiguration f13657lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public I1I f13658;

    public interface I1I {
        void select(int i);

        void submit();
    }

    public class IL1Iii implements I1I {
        @Override // com.novelah.widget.dialog.reward.GiveRewardDialog.I1I
        public void submit() {
        }

        public IL1Iii() {
        }

        @Override // com.novelah.widget.dialog.reward.GiveRewardDialog.I1I
        public void select(int i) {
            GiveRewardDialog.this.f13655LlIl = i;
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!AbstractC3169il.I1I(view.getId())) {
                GiveRewardDialog.this.Lil();
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.reward.GiveRewardDialog$I丨L, reason: invalid class name */
    public static class IL implements I1I {
        @Override // com.novelah.widget.dialog.reward.GiveRewardDialog.I1I
        public void select(int i) {
        }
    }

    public GiveRewardDialog(@NonNull Context context) {
        super(context);
        this.f13655LlIl = 0;
        this.f13656ill = context;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    private void m8799Ll1() {
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_give_reward;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final /* synthetic */ void m8803ILl(Object obj) {
        if (obj == null) {
            return;
        }
        Context context = this.f13656ill;
        ILLIi.Ilil(context, context.getString(R$string.thank_your_support));
        I1I i1i = this.f13658;
        if (i1i != null) {
            i1i.submit();
        }
        dismiss();
    }

    public final void Lil() {
        if (this.f13655LlIl <= 0) {
            ILLIi.ILil(this.f13656ill, R$string.choose_gift);
        } else {
            if (TextUtils.isEmpty(this.f13654L11)) {
                return;
            }
            JavaToKotlinNet.INSTANCE.saveBookRewards(this.f13655LlIl, this.f13654L11, new J2KCallBack() { // from class: i1丨l丨il.ILil
                @Override // com.novelah.net.J2KCallBack
                public final void backT(Object obj) {
                    this.f29853IL1Iii.m8803ILl(obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public /* synthetic */ void m8801lIiI(View view) {
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        PointsConfiguration pointsConfiguration;
        boolean z;
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_submit);
        TextView textView2 = (TextView) findViewById(R$id.tv_author);
        TextView textView3 = (TextView) findViewById(R$id.tv_integral_tips);
        TextView textView4 = (TextView) findViewById(R$id.tv_thank_you);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_container);
        TextView textView5 = (TextView) findViewById(R$id.tv_integral);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this.f13656ill, 2));
        ArrayList arrayList = new ArrayList();
        IntegralAdapter integralAdapter = new IntegralAdapter(this.f13656ill, arrayList, new IL1Iii());
        recyclerView.setAdapter(integralAdapter);
        try {
            pointsConfiguration = this.f13657lliiI1;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (pointsConfiguration != null && !CollectionUtils.isEmpty(pointsConfiguration.integralsList)) {
            arrayList.clear();
            for (PointsConfiguration.Integral integral : this.f13657lliiI1.integralsList) {
                if (integral.integrals <= this.f13657lliiI1.balance) {
                    z = true;
                } else {
                    z = false;
                }
                integral.canSelect = z;
            }
            arrayList.addAll(this.f13657lliiI1.integralsList);
            integralAdapter.notifyDataSetChanged();
            textView5.setText(this.f13657lliiI1.balanceCustom + "");
            textView.setOnClickListener(new ILil());
            ((ImageView) findViewById(R$id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: i1丨l丨il.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f15151ill.m8801lIiI(view);
                }
            });
            if (!ReadSettingUtil.INSTANCE.isDay() && !TextUtils.isEmpty(this.f13653IIiI)) {
                App.Companion companion = App.INSTANCE;
                linearLayout.setBackgroundColor(companion.getInstance().getResources().getColor(2131099889));
                textView2.setTextColor(companion.getInstance().getResources().getColor(2131099913));
                textView3.setTextColor(companion.getInstance().getResources().getColor(2131099913));
                textView4.setTextColor(companion.getInstance().getResources().getColor(2131099913));
                textView.setTextColor(companion.getInstance().getResources().getColor(2131099875));
                textView5.setTextColor(companion.getInstance().getResources().getColor(2131099875));
            }
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        m8799Ll1();
        Context context = this.f13656ill;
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

    public GiveRewardDialog(Context context, String str, PointsConfiguration pointsConfiguration, I1I i1i) {
        super(context);
        this.f13655LlIl = 0;
        this.f13656ill = context;
        this.f13658 = i1i;
        this.f13654L11 = str;
        this.f13657lliiI1 = pointsConfiguration;
    }

    public GiveRewardDialog(Context context, String str, PointsConfiguration pointsConfiguration, I1I i1i, String str2) {
        super(context);
        this.f13655LlIl = 0;
        this.f13656ill = context;
        this.f13658 = i1i;
        this.f13654L11 = str;
        this.f13657lliiI1 = pointsConfiguration;
        this.f13653IIiI = str2;
    }
}
