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
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ArticleTag;
import com.novelah.net.response.PlayletTag;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.ruite.ad.utils.ScreenUtils;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class TagView extends RelativeLayout {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TagFlowLayout f13302L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f13303ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f13304;

    public class I1I extends com.zhy.view.flowlayout.IL1Iii {
        public I1I(List list) {
            super(list);
        }

        @Override // com.zhy.view.flowlayout.IL1Iii
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public View getView(FlowLayout flowLayout, int i, PlayletTag playletTag) {
            if (1 == playletTag.getTagType()) {
                TextView textView = (TextView) LayoutInflater.from(TagView.this.getContext()).inflate(R$layout.view_tag_home_rank, (ViewGroup) TagView.this.f13302L11, false).findViewById(R$id.tv_tag);
                textView.setText(playletTag.getTagName() + " >");
                return textView;
            }
            TextView textView2 = (TextView) LayoutInflater.from(TagView.this.getContext()).inflate(R$layout.view_tag_home, (ViewGroup) TagView.this.f13302L11, false).findViewById(R$id.tv_tag);
            textView2.setText(playletTag.getTagName());
            try {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(ScreenUtils.dip2px(TagView.this.getContext(), 2.0f));
                if (playletTag.getFrameStyle() == 1) {
                    gradientDrawable.setStroke(1, Color.parseColor(playletTag.getFontStyle()));
                    gradientDrawable.setColor(Color.parseColor(playletTag.getFontStyle()));
                    textView2.setTextColor(TagView.this.getContext().getResources().getColor(2131101285));
                } else {
                    textView2.setTextColor(Color.parseColor(playletTag.getFontStyle()));
                }
                textView2.setBackgroundDrawable(gradientDrawable);
                return textView2;
            } catch (Exception e) {
                e.printStackTrace();
                return textView2;
            }
        }
    }

    public class IL1Iii extends com.zhy.view.flowlayout.IL1Iii {
        public IL1Iii(List list) {
            super(list);
        }

        @Override // com.zhy.view.flowlayout.IL1Iii
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public View getView(FlowLayout flowLayout, int i, ArticleTag articleTag) {
            TextView textView = (TextView) LayoutInflater.from(TagView.this.getContext()).inflate(R$layout.view_tv2, (ViewGroup) TagView.this.f13302L11, false).findViewById(R$id.tv_tag);
            textView.setText(articleTag.getLabelName());
            try {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(ScreenUtils.dip2px(TagView.this.getContext(), 2.0f));
                if (articleTag.getDisplayStyle() == 1) {
                    gradientDrawable.setStroke(1, Color.parseColor(articleTag.getLabalColor()));
                    gradientDrawable.setColor(Color.parseColor(articleTag.getLabalColor()));
                    textView.setTextColor(TagView.this.getContext().getResources().getColor(2131101285));
                } else {
                    gradientDrawable.setStroke(1, Color.parseColor(articleTag.getLabalColor()));
                    textView.setTextColor(Color.parseColor(articleTag.getLabalColor()));
                }
                textView.setBackgroundDrawable(gradientDrawable);
                return textView;
            } catch (Exception e) {
                e.printStackTrace();
                return textView;
            }
        }
    }

    public class ILil implements TagFlowLayout.I1I {
        public ILil() {
        }

        @Override // com.zhy.view.flowlayout.TagFlowLayout.I1I
        public boolean onTagClick(View view, int i, FlowLayout flowLayout) {
            if (TagView.this.f13304.size() > i && i >= 0 && 1 == ((PlayletTag) TagView.this.f13304.get(i)).getTagType()) {
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.SHOW_RANK).I1I("");
            }
            return true;
        }
    }

    public TagView(Context context) {
        super(context);
        this.f13303ill = new ArrayList();
        this.f13304 = new ArrayList();
        I1I();
    }

    public final void I1I() {
        this.f13302L11 = (TagFlowLayout) LayoutInflater.from(getContext()).inflate(R$layout.view_tag, this).findViewById(R$id.tag_flowLayout);
    }

    public void setData(List<ArticleTag> list) {
        try {
            if (CollectionUtils.isEmpty(list)) {
                list = new ArrayList<>();
            }
            this.f13303ill.clear();
            this.f13303ill.addAll(list);
            this.f13302L11.setAdapter(new IL1Iii(list));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setPlayletTagData(List<PlayletTag> list) {
        try {
            if (CollectionUtils.isEmpty(list)) {
                list = new ArrayList<>();
            }
            this.f13304.clear();
            this.f13304.addAll(list);
            this.f13302L11.setOnTagClickListener(new ILil());
            this.f13302L11.setAdapter(new I1I(list));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13303ill = new ArrayList();
        this.f13304 = new ArrayList();
        I1I();
    }

    public TagView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13303ill = new ArrayList();
        this.f13304 = new ArrayList();
        I1I();
    }
}
