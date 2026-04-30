package com.novelah.page.read.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.novelah.key.BusKeyKt;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class AdVideoView extends RelativeLayout {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ImageView f9515IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public RelativeLayout f9516L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ImageView f9517LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f9518ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public RelativeLayout f9519lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f9520;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!AbstractC3169il.ILil()) {
                try {
                    if (AdVideoView.this.getContext() instanceof ReadActivity) {
                        ReadActivity.INSTANCE.setFlag(3);
                        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.RewardEvent).I1I(new p168lilIL.I1I(p168lilIL.I1I.f17240lLi1LL));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public AdVideoView(Context context) {
        super(context);
        IL1Iii();
    }

    public void setData(String str) {
        try {
            this.f9518ill.setText(str);
            ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
            if (readSettingUtil.isDay()) {
                this.f9519lliiI1.setBackgroundResource(R$drawable.bg_video_day);
                this.f9517LlIl.setImageResource(R$drawable.bg_get_card_video);
                this.f9520.setBackgroundResource(R$drawable.bg_watch_video);
                this.f9520.setTextColor(Color.parseColor("#ffffff"));
                this.f9515IIiI.setVisibility(8);
                this.f9518ill.setTextColor(Color.parseColor("#ff563605"));
            } else {
                this.f9519lliiI1.setBackgroundResource(R$drawable.bg_video_night);
                this.f9517LlIl.setBackgroundResource(R$drawable.bg_get_card_video);
                this.f9520.setBackgroundResource(R$drawable.bg_watch_video_night);
                this.f9520.setTextColor(Color.parseColor("#B0B0B0"));
                this.f9515IIiI.setVisibility(0);
                this.f9518ill.setTextColor(Color.parseColor("#999999"));
            }
            this.f9516L11.setBackgroundColor(readSettingUtil.bgColorId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public AdVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        IL1Iii();
    }

    public final void IL1Iii() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.view_ad_video, this);
        this.f9518ill = (TextView) viewInflate.findViewById(R$id.tv_info);
        this.f9515IIiI = (ImageView) viewInflate.findViewById(R$id.iv_cover2);
        this.f9516L11 = (RelativeLayout) viewInflate.findViewById(R$id.rl_ad);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_watch_ad_video);
        this.f9520 = textView;
        textView.setOnClickListener(new IL1Iii());
        this.f9517LlIl = (ImageView) viewInflate.findViewById(R$id.iv_cover);
        this.f9519lliiI1 = (RelativeLayout) viewInflate.findViewById(R$id.rl_container);
    }

    public AdVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        IL1Iii();
    }
}
