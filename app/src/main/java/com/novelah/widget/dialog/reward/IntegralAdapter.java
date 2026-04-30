package com.novelah.widget.dialog.reward;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.net.response.PointsConfiguration;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.widget.dialog.reward.GiveRewardDialog;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IntegralAdapter extends BaseQuickAdapter<PointsConfiguration.Integral, BaseViewHolder> {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public List f13660L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f13661ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public GiveRewardDialog.I1I f13662;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ PointsConfiguration.Integral f13663ill;

        public IL1Iii(PointsConfiguration.Integral integral) {
            this.f13663ill = integral;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.f13663ill.canSelect || IntegralAdapter.this.f13662 == null) {
                return;
            }
            Iterator it = IntegralAdapter.this.f13660L11.iterator();
            while (it.hasNext()) {
                ((PointsConfiguration.Integral) it.next()).hasSelect = false;
            }
            PointsConfiguration.Integral integral = this.f13663ill;
            boolean z = integral.hasSelect;
            integral.hasSelect = !z;
            if (z) {
                IntegralAdapter.this.f13662.select(0);
            } else {
                IntegralAdapter.this.f13662.select(this.f13663ill.integrals);
            }
            IntegralAdapter.this.notifyDataSetChanged();
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PointsConfiguration.Integral integral) {
        if (integral == null) {
            return;
        }
        if (ReadSettingUtil.INSTANCE.isDay()) {
            if (integral.hasSelect) {
                baseViewHolder.setBackgroundResource(R$id.rl_container, 2131231187);
                baseViewHolder.setTextColor(R$id.tv_integral, baseViewHolder.itemView.getResources().getColor(2131099874));
                baseViewHolder.setTextColor(R$id.tv_tips, baseViewHolder.itemView.getResources().getColor(2131099874));
            } else if (integral.canSelect) {
                baseViewHolder.setBackgroundResource(R$id.rl_container, 2131231190);
                baseViewHolder.setTextColor(R$id.tv_integral, baseViewHolder.itemView.getResources().getColor(R$color.color333333));
                baseViewHolder.setTextColor(R$id.tv_tips, baseViewHolder.itemView.getResources().getColor(R$color.color333333));
            } else {
                baseViewHolder.setBackgroundResource(R$id.rl_container, 2131231190);
                baseViewHolder.setTextColor(R$id.tv_integral, baseViewHolder.itemView.getResources().getColor(R$color.colorC2C2C2));
                baseViewHolder.setTextColor(R$id.tv_tips, baseViewHolder.itemView.getResources().getColor(R$color.colorC2C2C2));
            }
        } else if (integral.hasSelect) {
            baseViewHolder.setBackgroundResource(R$id.rl_container, 2131231187);
            baseViewHolder.setTextColor(R$id.tv_integral, baseViewHolder.itemView.getResources().getColor(2131099874));
            baseViewHolder.setTextColor(R$id.tv_tips, baseViewHolder.itemView.getResources().getColor(2131099874));
        } else if (integral.canSelect) {
            baseViewHolder.setBackgroundResource(R$id.rl_container, 2131231192);
            baseViewHolder.setTextColor(R$id.tv_integral, baseViewHolder.itemView.getResources().getColor(R$color.color8F8F8F));
            baseViewHolder.setTextColor(R$id.tv_tips, baseViewHolder.itemView.getResources().getColor(R$color.color8F8F8F));
        } else {
            baseViewHolder.setBackgroundResource(R$id.rl_container, 2131231191);
            baseViewHolder.setTextColor(R$id.tv_integral, baseViewHolder.itemView.getResources().getColor(R$color.color333333));
            baseViewHolder.setTextColor(R$id.tv_tips, baseViewHolder.itemView.getResources().getColor(R$color.color333333));
        }
        baseViewHolder.setText(R$id.tv_integral, integral.integrals + "");
        if (integral.canSelect) {
            baseViewHolder.setText(R$id.tv_tips, R$string.points);
        } else {
            baseViewHolder.setText(R$id.tv_tips, R$string.points_not_enough);
        }
        baseViewHolder.itemView.setOnClickListener(new IL1Iii(integral));
    }

    public IntegralAdapter(Context context, List list, GiveRewardDialog.I1I i1i) {
        super(R$layout.view_show_integral, list);
        this.f13661ill = context;
        this.f13662 = i1i;
        this.f13660L11 = list;
    }
}
