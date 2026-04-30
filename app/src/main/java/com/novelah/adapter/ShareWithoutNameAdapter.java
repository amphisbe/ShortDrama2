package com.novelah.adapter;

import android.app.Activity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.net.response.GetTaskCardContentResp;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ShareWithoutNameAdapter extends BaseQuickAdapter<GetTaskCardContentResp.Origin, BaseViewHolder> {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f8468ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f8469;

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, GetTaskCardContentResp.Origin origin) {
        baseViewHolder.setText(R$id.tv_type, origin.originCode + "");
        baseViewHolder.setGone(R$id.tv_type, true);
        if (!this.f8469) {
            String str = origin.originCode;
            str.getClass();
            switch (str) {
                case "System":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.system_share);
                    break;
                case "Wechat":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.wechat_share);
                    break;
                case "articleCollectyes":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_article_collect_yes);
                    break;
                case "articlereisrecommendno":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_info_recommend_no);
                    break;
                case "Telegram":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.telegram_share);
                    break;
                case "articleCollectno":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_article_collect_no);
                    break;
                case "WechatMoments":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_wechatmoments);
                    break;
                case "Copy":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.copy_share);
                    break;
                case "Line":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.line_share);
                    break;
                case "Zalo":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.zalo_share);
                    break;
                case "Email":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.email_share);
                    break;
                case "articleReport":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_article_report);
                    break;
                case "articlereisrecommendyes":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_info_recommend_yes);
                    break;
                case "Facebook":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.facebook_share);
                    break;
                case "Messenger":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.messenger_share);
                    break;
                case "Twitter":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.twitter_share);
                    break;
                case "Whatsapp":
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.whatsapp_share);
                    break;
            }
        }
        String str2 = origin.originCode;
        str2.getClass();
        switch (str2) {
            case "System":
                if (!ReadSettingUtil.INSTANCE.isDay() && !(this.f8468ill instanceof NovelDetailActivity)) {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.system_share2);
                    break;
                } else {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.system_share);
                    break;
                }
                break;
            case "Wechat":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.wechat_share);
                break;
            case "articleCollectyes":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_article_collect_yes);
                break;
            case "articlereisrecommendno":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_info_recommend_no);
                break;
            case "Telegram":
                if (!ReadSettingUtil.INSTANCE.isDay() && !(this.f8468ill instanceof NovelDetailActivity)) {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.telegram_share2);
                    break;
                } else {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.telegram_share);
                    break;
                }
                break;
            case "articleCollectno":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_article_collect_no);
                break;
            case "WechatMoments":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_wechatmoments);
                break;
            case "Copy":
                if (!ReadSettingUtil.INSTANCE.isDay() && !(this.f8468ill instanceof NovelDetailActivity)) {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.copy_share2);
                    break;
                } else {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.copy_share);
                    break;
                }
                break;
            case "Line":
                if (!ReadSettingUtil.INSTANCE.isDay() && !(this.f8468ill instanceof NovelDetailActivity)) {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.line_share2);
                    break;
                } else {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.line_share);
                    break;
                }
                break;
            case "Zalo":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.zalo_share);
                break;
            case "Email":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.email_share);
                break;
            case "articleReport":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_article_report);
                break;
            case "articlereisrecommendyes":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.icon_info_recommend_yes);
                break;
            case "Facebook":
                if (!ReadSettingUtil.INSTANCE.isDay() && !(this.f8468ill instanceof NovelDetailActivity)) {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.facebook_share2);
                    break;
                } else {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.facebook_share);
                    break;
                }
                break;
            case "Messenger":
                baseViewHolder.setImageResource(R$id.iv_type, R$drawable.messenger_share);
                break;
            case "Twitter":
                if (!ReadSettingUtil.INSTANCE.isDay() && !(this.f8468ill instanceof NovelDetailActivity)) {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.twitter_share2);
                    break;
                } else {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.twitter_share);
                    break;
                }
                break;
            case "Whatsapp":
                if (!ReadSettingUtil.INSTANCE.isDay() && !(this.f8468ill instanceof NovelDetailActivity)) {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.whatsapp_share2);
                    break;
                } else {
                    baseViewHolder.setImageResource(R$id.iv_type, R$drawable.whatsapp_share);
                    break;
                }
                break;
        }
    }

    public ShareWithoutNameAdapter(List list, Activity activity, boolean z) {
        super(R$layout.item_share, list);
        this.f8468ill = activity;
        this.f8469 = z;
    }
}
