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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class HorizontalAdVideoView extends RelativeLayout {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ImageView f9576IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public RelativeLayout f9577L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ImageView f9578LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f9579ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f9580;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!AbstractC3169il.ILil()) {
                try {
                    if (HorizontalAdVideoView.this.getContext() instanceof ReadActivity) {
                        ReadActivity.INSTANCE.setFlag(3);
                        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.RewardEvent).I1I(new p168lilIL.I1I(p168lilIL.I1I.f17240lLi1LL));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public HorizontalAdVideoView(Context context) {
        super(context);
        IL1Iii();
    }

    public void setData(String str) {
        try {
            this.f9579ill.setText(str);
            if (ReadSettingUtil.INSTANCE.isDay()) {
                this.f9577L11.setBackgroundResource(R$drawable.bg_view_ad_video_big);
                this.f9578LlIl.setVisibility(0);
                this.f9576IIiI.setVisibility(8);
                this.f9580.setBackgroundResource(R$drawable.bg_watch_video_big);
                this.f9580.setTextColor(Color.parseColor("#633F00"));
                this.f9579ill.setTextColor(Color.parseColor("#7E4309"));
                return;
            }
            this.f9577L11.setBackgroundResource(R$drawable.bg_view_ad_video_night);
            this.f9578LlIl.setVisibility(8);
            this.f9576IIiI.setVisibility(0);
            this.f9580.setBackgroundResource(R$drawable.bg_watch_video_big_night);
            this.f9580.setTextColor(Color.parseColor("#A3A3A3"));
            this.f9579ill.setTextColor(Color.parseColor("#D5B581"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public HorizontalAdVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        IL1Iii();
    }

    public final void IL1Iii() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.view_ad_video2, this);
        this.f9579ill = (TextView) viewInflate.findViewById(R$id.tv_info1);
        this.f9576IIiI = (ImageView) viewInflate.findViewById(R$id.iv_cover2);
        this.f9578LlIl = (ImageView) viewInflate.findViewById(R$id.iv_cover);
        this.f9577L11 = (RelativeLayout) viewInflate.findViewById(R$id.rl_ad);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_watch_ad_video);
        this.f9580 = textView;
        textView.setOnClickListener(new IL1Iii());
    }

    public HorizontalAdVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        IL1Iii();
    }
}
