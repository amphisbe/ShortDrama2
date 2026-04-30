package com.zhy.view.flowlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.zhy.view.flowlayout.IL1Iii;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class TagFlowLayout extends FlowLayout implements IL1Iii.InterfaceC1022IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public I1I f14465I1L11L;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29436LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Set f14466iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public com.zhy.view.flowlayout.IL1Iii f14467lliiI1;

    public interface I1I {
        boolean onTagClick(View view, int i, FlowLayout flowLayout);
    }

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ TagView f14469ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f14470;

        public IL1Iii(TagView tagView, int i) {
            this.f14469ill = tagView;
            this.f14470 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TagFlowLayout.this.m9290lLi1LL(this.f14469ill, this.f14470);
            if (TagFlowLayout.this.f14465I1L11L != null) {
                TagFlowLayout.this.f14465I1L11L.onTagClick(this.f14469ill, this.f14470, TagFlowLayout.this);
            }
        }
    }

    public interface ILil {
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29436LLL = -1;
        this.f14466iI1iI = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TagFlowLayout);
        this.f29436LLL = typedArrayObtainStyledAttributes.getInt(R$styleable.TagFlowLayout_max_select, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m9288IiL(int i, TagView tagView) {
        tagView.setChecked(false);
        this.f14467lliiI1.unSelected(i, tagView.getTagView());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m9289iILLL1(int i, TagView tagView) {
        tagView.setChecked(true);
        this.f14467lliiI1.onSelected(i, tagView.getTagView());
    }

    public void setOnSelectListener(ILil iLil) {
    }

    @Override // com.zhy.view.flowlayout.IL1Iii.InterfaceC1022IL1Iii
    public void IL1Iii() {
        this.f14466iI1iI.clear();
        m9287IL();
    }

    public com.zhy.view.flowlayout.IL1Iii getAdapter() {
        return this.f14467lliiI1;
    }

    public Set<Integer> getSelectedList() {
        return new HashSet(this.f14466iI1iI);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        String string = bundle.getString("key_choose_pos");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\\|")) {
                int i = Integer.parseInt(str);
                this.f14466iI1iI.add(Integer.valueOf(i));
                TagView tagView = (TagView) getChildAt(i);
                if (tagView != null) {
                    m9289iILLL1(i, tagView);
                }
            }
        }
        super.onRestoreInstanceState(bundle.getParcelable("key_default"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_default", super.onSaveInstanceState());
        String strSubstring = "";
        if (this.f14466iI1iI.size() > 0) {
            Iterator it = this.f14466iI1iI.iterator();
            while (it.hasNext()) {
                strSubstring = strSubstring + ((Integer) it.next()).intValue() + "|";
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        bundle.putString("key_choose_pos", strSubstring);
        return bundle;
    }

    public void setAdapter(com.zhy.view.flowlayout.IL1Iii iL1Iii) {
        this.f14467lliiI1 = iL1Iii;
        iL1Iii.setOnDataChangedListener(this);
        this.f14466iI1iI.clear();
        m9287IL();
    }

    public void setMaxSelectCount(int i) {
        if (this.f14466iI1iI.size() > i) {
            this.f14466iI1iI.clear();
        }
        this.f29436LLL = i;
    }

    public void setOnTagClickListener(I1I i1i) {
        this.f14465I1L11L = i1i;
    }

    public static int Ilil(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m9287IL() {
        removeAllViews();
        com.zhy.view.flowlayout.IL1Iii iL1Iii = this.f14467lliiI1;
        HashSet<Integer> preCheckedList = iL1Iii.getPreCheckedList();
        for (int i = 0; i < iL1Iii.getCount(); i++) {
            View view = iL1Iii.getView(this, i, iL1Iii.getItem(i));
            TagView tagView = new TagView(getContext());
            view.setDuplicateParentStateEnabled(true);
            if (view.getLayoutParams() != null) {
                tagView.setLayoutParams(view.getLayoutParams());
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.setMargins(Ilil(getContext(), 5.0f), Ilil(getContext(), 5.0f), Ilil(getContext(), 5.0f), Ilil(getContext(), 5.0f));
                tagView.setLayoutParams(marginLayoutParams);
            }
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            tagView.addView(view);
            addView(tagView);
            if (preCheckedList.contains(Integer.valueOf(i))) {
                m9289iILLL1(i, tagView);
            }
            if (this.f14467lliiI1.setSelected(i, iL1Iii.getItem(i))) {
                m9289iILLL1(i, tagView);
            }
            view.setClickable(false);
            tagView.setOnClickListener(new IL1Iii(tagView, i));
        }
        this.f14466iI1iI.addAll(preCheckedList);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m9290lLi1LL(TagView tagView, int i) {
        if (!tagView.isChecked()) {
            if (this.f29436LLL == 1 && this.f14466iI1iI.size() == 1) {
                Integer num = (Integer) this.f14466iI1iI.iterator().next();
                m9288IiL(num.intValue(), (TagView) getChildAt(num.intValue()));
                m9289iILLL1(i, tagView);
                this.f14466iI1iI.remove(num);
                this.f14466iI1iI.add(Integer.valueOf(i));
                return;
            }
            if (this.f29436LLL > 0 && this.f14466iI1iI.size() >= this.f29436LLL) {
                return;
            }
            m9289iILLL1(i, tagView);
            this.f14466iI1iI.add(Integer.valueOf(i));
            return;
        }
        m9288IiL(i, tagView);
        this.f14466iI1iI.remove(Integer.valueOf(i));
    }

    @Override // com.zhy.view.flowlayout.FlowLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            TagView tagView = (TagView) getChildAt(i3);
            if (tagView.getVisibility() != 8 && tagView.getTagView().getVisibility() == 8) {
                tagView.setVisibility(8);
            }
        }
        super.onMeasure(i, i2);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TagFlowLayout(Context context) {
        this(context, null);
    }
}
