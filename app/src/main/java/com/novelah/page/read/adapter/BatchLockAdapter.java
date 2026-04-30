package com.novelah.page.read.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.entity.BatchUnlockOptionResponse;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$string;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class BatchLockAdapter extends BaseQuickAdapter<BatchUnlockOptionResponse.Lock, BaseViewHolder> {

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ BatchUnlockOptionResponse.Lock f9348ill;

        public IL1Iii(BatchUnlockOptionResponse.Lock lock) {
            this.f9348ill = lock;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<BatchUnlockOptionResponse.Lock> it = BatchLockAdapter.this.getData().iterator();
            while (it.hasNext()) {
                it.next().checked = 0;
            }
            this.f9348ill.checked = 1;
            BatchLockAdapter.this.notifyDataSetChanged();
            BatchLockAdapter.ILil(BatchLockAdapter.this);
            throw null;
        }
    }

    public interface ILil {
    }

    public static /* bridge */ /* synthetic */ ILil ILil(BatchLockAdapter batchLockAdapter) {
        batchLockAdapter.getClass();
        return null;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BatchUnlockOptionResponse.Lock lock) {
        TextView textView = (TextView) baseViewHolder.getView(R$id.iv_hot2);
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_jiesheng);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.ll_jiesheng);
        if (TextUtils.isEmpty(lock.discount) || "0".equals(lock.discount)) {
            textView.setVisibility(8);
            baseViewHolder.setGone(R$id.ll_dis, true);
            linearLayout.setVisibility(8);
        } else {
            textView.setVisibility(0);
            baseViewHolder.setGone(R$id.ll_dis, false);
            linearLayout.setVisibility(0);
            textView2.setText(getContext().getString(R$string.save_x, lock.diamondDiscount));
            textView.setText(lock.discount + " ");
        }
        if ("0".equals(lock.diamondDiscount)) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
        if (lock.unlockChapterNum == 0) {
            baseViewHolder.setText(R$id.tv_chapter, R$string.remaining_locked_chapters);
        } else {
            baseViewHolder.setText(R$id.tv_chapter, getContext().getString(R$string.x_chapter, lock.unlockChapterNum + ""));
        }
        baseViewHolder.setText(R$id.tv_dia, lock.diamonds + "");
        baseViewHolder.itemView.setOnClickListener(new IL1Iii(lock));
        if (ReadSettingUtil.INSTANCE.isDay()) {
            if (lock.checked == 1) {
                baseViewHolder.setBackgroundResource(R$id.rl_container, R$drawable.bg_buy_point_container_select);
                baseViewHolder.setBackgroundResource(R$id.ll_container, R$drawable.bg_buy_point_bottom_select);
                baseViewHolder.setTextColor(R$id.tv_dia, Color.parseColor("#7C4C0A"));
                baseViewHolder.setTextColor(R$id.tv_tips2, Color.parseColor("#7C4C0A"));
                baseViewHolder.setTextColor(R$id.tv_jiesheng, Color.parseColor("#AD8248"));
            } else {
                baseViewHolder.setBackgroundResource(R$id.rl_container, R$drawable.bg_buy_point_container);
                baseViewHolder.setBackgroundResource(R$id.ll_container, R$drawable.bg_buy_point_bottom);
                baseViewHolder.setTextColor(R$id.tv_dia, Color.parseColor("#666666"));
                baseViewHolder.setTextColor(R$id.tv_tips2, Color.parseColor("#666666"));
                baseViewHolder.setTextColor(R$id.tv_jiesheng, Color.parseColor("#A7A7A7"));
            }
            baseViewHolder.setTextColor(R$id.tv_chapter, Color.parseColor("#333333"));
            baseViewHolder.setTextColor(R$id.tv_p, Color.parseColor("#333333"));
            baseViewHolder.setBackgroundResource(R$id.ll_dis, R$drawable.bg_buy_point_container_red_discount);
            baseViewHolder.setImageResource(R$id.iv_dia, R$drawable.ic_diamond);
            baseViewHolder.setTextColor(R$id.iv_hot2, Color.parseColor("#ffffff"));
            baseViewHolder.setTextColor(R$id.iv_hot3, Color.parseColor("#ffffff"));
            return;
        }
        if (lock.checked == 1) {
            baseViewHolder.setBackgroundResource(R$id.rl_container, R$drawable.bg_buy_point_container_select_night);
            baseViewHolder.setBackgroundResource(R$id.ll_container, R$drawable.bg_buy_point_bottom_select_night);
            baseViewHolder.setTextColor(R$id.tv_dia, Color.parseColor("#BD956E"));
            baseViewHolder.setTextColor(R$id.tv_tips2, Color.parseColor("#BD956E"));
            baseViewHolder.setTextColor(R$id.tv_jiesheng, Color.parseColor("#A17951"));
        } else {
            baseViewHolder.setBackgroundResource(R$id.rl_container, R$drawable.bg_buy_point_container2);
            baseViewHolder.setBackgroundResource(R$id.ll_container, R$drawable.bg_buy_point_bottom2);
            baseViewHolder.setTextColor(R$id.tv_dia, Color.parseColor("#888888"));
            baseViewHolder.setTextColor(R$id.tv_tips2, Color.parseColor("#888888"));
            baseViewHolder.setTextColor(R$id.tv_jiesheng, Color.parseColor("#666666"));
        }
        baseViewHolder.setTextColor(R$id.tv_chapter, Color.parseColor("#B2B2B2"));
        baseViewHolder.setTextColor(R$id.tv_p, Color.parseColor("#B2B2B2"));
        baseViewHolder.setBackgroundResource(R$id.ll_dis, R$drawable.bg_buy_point_container_red_discount_night);
        baseViewHolder.setImageResource(R$id.iv_dia, R$drawable.ic_diamond_night);
        baseViewHolder.setTextColor(R$id.iv_hot2, Color.parseColor("#C68D8D"));
        baseViewHolder.setTextColor(R$id.iv_hot3, Color.parseColor("#C68D8D"));
    }
}
