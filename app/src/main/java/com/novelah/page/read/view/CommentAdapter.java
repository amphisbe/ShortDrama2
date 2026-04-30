package com.novelah.page.read.view;

import android.view.View;
import android.widget.RelativeLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.net.response.AnswerItem;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class CommentAdapter extends BaseQuickAdapter<AnswerItem, BaseViewHolder> {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILil f9563ill;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ AnswerItem f9564ill;

        public IL1Iii(AnswerItem answerItem) {
            this.f9564ill = answerItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!AbstractC3169il.I1I(view.getId()) && this.f9564ill.click && CommentAdapter.this.f9563ill != null) {
                CommentAdapter.this.f9563ill.IL1Iii(this.f9564ill);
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
        if (MainConstant.zh_CN.equals(AppUtils.INSTANCE.getAppLanguage())) {
            baseViewHolder.setText(R$id.tv_content, answerItem.score + "分");
        } else {
            baseViewHolder.setText(R$id.tv_content, answerItem.score + "");
        }
        baseViewHolder.itemView.setOnClickListener(new IL1Iii(answerItem));
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R$id.rl_item);
        if (answerItem.select) {
            ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
            if (readSettingUtil.isDay()) {
                relativeLayout.setBackgroundResource(2131230938);
            } else {
                relativeLayout.setBackgroundResource(2131230939);
            }
            if (readSettingUtil.isDay()) {
                baseViewHolder.setTextColor(R$id.tv_content, baseViewHolder.itemView.getResources().getColor(2131101285));
                return;
            } else {
                baseViewHolder.setTextColor(R$id.tv_content, baseViewHolder.itemView.getResources().getColor(2131099912));
                return;
            }
        }
        ReadSettingUtil readSettingUtil2 = ReadSettingUtil.INSTANCE;
        if (readSettingUtil2.isDay()) {
            relativeLayout.setBackgroundResource(2131230934);
        } else {
            relativeLayout.setBackgroundResource(2131230937);
        }
        if (readSettingUtil2.isDay()) {
            baseViewHolder.setTextColor(R$id.tv_content, baseViewHolder.itemView.getResources().getColor(2131099727));
        } else {
            baseViewHolder.setTextColor(R$id.tv_content, baseViewHolder.itemView.getResources().getColor(2131099899));
        }
    }

    public CommentAdapter(List list, ILil iLil) {
        super(R$layout.view_comment_inner, list);
        this.f9563ill = iLil;
    }
}
