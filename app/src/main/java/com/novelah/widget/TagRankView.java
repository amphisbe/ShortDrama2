package com.novelah.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.common.util.CollectionUtils;
import com.novelah.net.response.PlayletTag;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.ruite.ad.utils.ScreenUtils;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class TagRankView extends RelativeLayout {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f13300ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TagFlowLayout f13301;

    public class IL1Iii extends com.zhy.view.flowlayout.IL1Iii {
        public IL1Iii(List list) {
            super(list);
        }

        @Override // com.zhy.view.flowlayout.IL1Iii
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public View getView(FlowLayout flowLayout, int i, PlayletTag playletTag) {
            TextView textView = (TextView) LayoutInflater.from(TagRankView.this.getContext()).inflate(R$layout.view_tv2, (ViewGroup) TagRankView.this.f13301, false).findViewById(R$id.tv_tag);
            textView.setText(playletTag.getTagName());
            try {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(ScreenUtils.dip2px(TagRankView.this.getContext(), 2.0f));
                if (playletTag.getFrameStyle() == 1) {
                    gradientDrawable.setStroke(1, Color.parseColor(playletTag.getFontStyle()));
                    gradientDrawable.setColor(Color.parseColor(playletTag.getFontStyle()));
                    textView.setTextColor(TagRankView.this.getContext().getResources().getColor(2131101285));
                } else {
                    gradientDrawable.setStroke(1, Color.parseColor(playletTag.getFontStyle()));
                    textView.setTextColor(Color.parseColor(playletTag.getFontStyle()));
                }
                textView.setBackgroundDrawable(gradientDrawable);
                return textView;
            } catch (Exception e) {
                e.printStackTrace();
                return textView;
            }
        }
    }

    public TagRankView(Context context) {
        super(context);
        this.f13300ill = new ArrayList();
        ILil();
    }

    public final void ILil() {
        this.f13301 = (TagFlowLayout) LayoutInflater.from(getContext()).inflate(R$layout.view_tag, this).findViewById(R$id.tag_flowLayout);
    }

    public void setData(List<PlayletTag> list) {
        try {
            if (CollectionUtils.isEmpty(list)) {
                list = new ArrayList<>();
            }
            this.f13300ill.clear();
            this.f13300ill.addAll(list);
            this.f13301.setAdapter(new IL1Iii(list));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TagRankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13300ill = new ArrayList();
        ILil();
    }

    public TagRankView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13300ill = new ArrayList();
        ILil();
    }
}
