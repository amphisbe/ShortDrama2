package com.novelah.page.read;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class EmptyView extends RelativeLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public LinearLayout f9233I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ProgressBar f9234IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public LinearLayout f9235ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f9236L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public TextView f27963LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ImageView f9237LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public LinearLayout f9238iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f9239ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public LinearLayout f9240lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public View f9241;

    public enum State {
        Null,
        Err,
        Loading,
        Success,
        Placeholder,
        TopicNullState
    }

    public EmptyView(Context context, View.OnClickListener onClickListener) {
        super(context);
        this.f9239ill = context;
        IL1Iii(false);
        this.f9241.setOnClickListener(onClickListener);
    }

    public void I1I() {
        setVisible(true);
        this.f9238iI1iI.setVisibility(8);
        this.f9233I1L11L.setVisibility(8);
        this.f9237LlIl.setVisibility(0);
        this.f9234IIiI.setVisibility(8);
        this.f9241.setEnabled(true);
        setMessage(this.f9239ill.getResources().getString(R$string.clik_to_reload));
    }

    public void Ilil() {
        setVisible(true);
        this.f9238iI1iI.setVisibility(8);
        this.f9233I1L11L.setVisibility(8);
        this.f9237LlIl.setVisibility(0);
        this.f9234IIiI.setVisibility(8);
        setMessage(this.f9239ill.getResources().getString(R$string.no_data));
        this.f9241.setEnabled(true);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m7890IL() {
        setVisible(true);
        this.f9238iI1iI.setVisibility(8);
        this.f9233I1L11L.setVisibility(8);
        this.f9237LlIl.setVisibility(8);
        this.f9234IIiI.setVisibility(0);
        this.f9241.setEnabled(false);
        setMessage(this.f9239ill.getResources().getString(2131952574));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7891iILLL1() {
        setVisible(true);
        this.f9238iI1iI.setVisibility(8);
        this.f9233I1L11L.setVisibility(0);
        this.f9237LlIl.setVisibility(8);
        this.f9234IIiI.setVisibility(8);
        this.f9241.setEnabled(false);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m7892lLi1LL() {
        setVisible(true);
        this.f9238iI1iI.setVisibility(0);
        this.f9233I1L11L.setVisibility(8);
        this.f9237LlIl.setVisibility(8);
        this.f9234IIiI.setVisibility(8);
        this.f9241.setEnabled(false);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public void setNullState(String str) {
        setVisible(true);
        this.f9238iI1iI.setVisibility(8);
        this.f9233I1L11L.setVisibility(8);
        this.f9237LlIl.setVisibility(0);
        this.f9234IIiI.setVisibility(8);
        this.f9241.setEnabled(true);
        setMessage(str);
    }

    public final void IL1Iii(boolean z) {
        View viewInflate = LayoutInflater.from(this.f9239ill).inflate(R$layout.old_empty_view, (ViewGroup) null);
        this.f9241 = viewInflate;
        this.f9235ILLIi = (LinearLayout) viewInflate.findViewById(R$id.ll_empty_bg);
        this.f9236L11 = (TextView) this.f9241.findViewById(R$id.tv_null);
        this.f9237LlIl = (ImageView) this.f9241.findViewById(R$id.iv_null);
        this.f9234IIiI = (ProgressBar) this.f9241.findViewById(R$id.pb_loading);
        this.f9240lliiI1 = (LinearLayout) this.f9241.findViewById(R$id.ll_null_data_info);
        this.f27963LLL = (TextView) this.f9241.findViewById(R$id.tv_null_info);
        this.f9238iI1iI = (LinearLayout) this.f9241.findViewById(R$id.ll_placeholder);
        this.f9233I1L11L = (LinearLayout) this.f9241.findViewById(R$id.ll_topic_null);
        if (z) {
            this.f9235ILLIi.setBackgroundColor(ContextCompat.getColor(this.f9239ill, 2131099963));
            this.f9237LlIl.setImageResource(R$drawable.iconfont_sy_normal_night);
            this.f9236L11.setTextColor(ContextCompat.getColor(this.f9239ill, 2131100238));
        }
    }

    public void ILil() {
        this.f9241.setEnabled(true);
        setVisible(false);
    }

    public View getView() {
        return this.f9241;
    }

    public void setBg(boolean z) {
        if (z) {
            this.f9235ILLIi.setBackgroundColor(Color.parseColor("#222222"));
            this.f9237LlIl.setImageResource(R$drawable.iconfont_sy_normal_night);
            this.f9236L11.setTextColor(ContextCompat.getColor(this.f9239ill, 2131100238));
        } else {
            this.f9235ILLIi.setBackgroundColor(Color.parseColor("#f6f6f6"));
            this.f9237LlIl.setImageResource(R$drawable.iconfont_sy_normal);
            this.f9236L11.setTextColor(ContextCompat.getColor(this.f9239ill, 2131100168));
        }
    }

    public void setMessage(String str) {
        TextView textView = this.f9236L11;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setMsgIcon(int i) {
        ImageView imageView = this.f9237LlIl;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f9241.setOnClickListener(onClickListener);
    }

    public void setState(State state) {
        if (state == State.Null) {
            Ilil();
            return;
        }
        if (state == State.Err) {
            I1I();
            return;
        }
        if (state == State.Loading) {
            m7890IL();
            return;
        }
        if (state == State.Success) {
            setVisible(false);
        } else if (state == State.Placeholder) {
            m7892lLi1LL();
        } else if (state == State.TopicNullState) {
            m7891iILLL1();
        }
    }

    public void setVisible(boolean z) {
        View view = this.f9241;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public EmptyView(Context context, boolean z, View.OnClickListener onClickListener) {
        super(context);
        this.f9239ill = context;
        IL1Iii(z);
        this.f9241.setOnClickListener(onClickListener);
    }

    public EmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9239ill = context;
        IL1Iii(false);
    }

    public EmptyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9239ill = context;
        IL1Iii(false);
    }

    public EmptyView(Context context) {
        super(context);
        this.f9239ill = context;
        IL1Iii(false);
    }
}
