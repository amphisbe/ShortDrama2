package com.novelah.page.read.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.net.response.AnswerItem;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;
import com.thinkup.core.common.n.mo;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class AnswerAdapter extends BaseQuickAdapter<AnswerItem, BaseViewHolder> {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILil f9522ill;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ AnswerItem f9523ill;

        public IL1Iii(AnswerItem answerItem) {
            this.f9523ill = answerItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!AbstractC3169il.I1I(view.getId()) && this.f9523ill.click && AnswerAdapter.this.f9522ill != null) {
                AnswerAdapter.this.f9522ill.IL1Iii(this.f9523ill);
            }
        }
    }

    public interface ILil {
        void IL1Iii(AnswerItem answerItem);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, AnswerItem answerItem) {
        if (answerItem == null) {
            return;
        }
        baseViewHolder.setText(R$id.tv_content, answerItem.answerContent + "");
        baseViewHolder.setText(R$id.tv_num, answerItem.answerNum + mo.ono);
        baseViewHolder.itemView.setOnClickListener(new IL1Iii(answerItem));
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R$id.rl_item);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_result);
        imageView.setVisibility(8);
        if (!answerItem.select) {
            ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
            if (readSettingUtil.isDay()) {
                relativeLayout.setBackgroundResource(2131230934);
            } else {
                relativeLayout.setBackgroundResource(2131230937);
            }
            if (readSettingUtil.isDay()) {
                baseViewHolder.setTextColor(R$id.tv_num, baseViewHolder.itemView.getResources().getColor(2131099727));
                baseViewHolder.setTextColor(R$id.tv_content, baseViewHolder.itemView.getResources().getColor(2131099727));
            } else {
                baseViewHolder.setTextColor(R$id.tv_num, baseViewHolder.itemView.getResources().getColor(2131099899));
                baseViewHolder.setTextColor(R$id.tv_content, baseViewHolder.itemView.getResources().getColor(2131099899));
            }
            imageView.setVisibility(8);
            return;
        }
        if (answerItem.rightAnswer == 1) {
            if (ReadSettingUtil.INSTANCE.isDay()) {
                relativeLayout.setBackgroundResource(2131230938);
                imageView.setImageResource(R$drawable.ic_answer_right);
            } else {
                relativeLayout.setBackgroundResource(2131230939);
                imageView.setImageResource(R$drawable.ic_answer_right_night);
            }
        } else if (ReadSettingUtil.INSTANCE.isDay()) {
            relativeLayout.setBackgroundResource(2131230935);
            imageView.setImageResource(R$drawable.ic_answer_error);
        } else {
            relativeLayout.setBackgroundResource(2131230936);
            imageView.setImageResource(R$drawable.ic_answer_error_night);
        }
        if (ReadSettingUtil.INSTANCE.isDay()) {
            baseViewHolder.setTextColor(R$id.tv_num, baseViewHolder.itemView.getResources().getColor(2131101285));
            baseViewHolder.setTextColor(R$id.tv_content, baseViewHolder.itemView.getResources().getColor(2131101285));
        } else {
            baseViewHolder.setTextColor(R$id.tv_num, baseViewHolder.itemView.getResources().getColor(2131099912));
            baseViewHolder.setTextColor(R$id.tv_content, baseViewHolder.itemView.getResources().getColor(2131099912));
        }
        imageView.setVisibility(0);
    }

    public AnswerAdapter(List list, ILil iLil) {
        super(R$layout.view_answer_inner, list);
        this.f9522ill = iLil;
    }
}
