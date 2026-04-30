package com.novelah.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.IiL;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class GuideBookHistoryView extends RelativeLayout {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public TextView f13177IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f13178L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Context f28935LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f13179LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ImageView f13180ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public RelativeLayout f13181lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ImageView f13182;

    public GuideBookHistoryView(Context context) {
        super(context);
        this.f28935LLL = context;
        ILil(context);
    }

    public static /* synthetic */ void IL1Iii(View view) {
    }

    public void setBookPhoto(String str) {
        Context context = this.f28935LLL;
        if ((context instanceof Activity) && ((Activity) context).isDestroyed()) {
            return;
        }
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(this.f28935LLL).m4203ILl(str).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m4194iLI(this.f13182);
    }

    public void setLeftListener(View.OnClickListener onClickListener) {
        this.f13180ill.setOnClickListener(onClickListener);
    }

    public void setRootViewListener(View.OnClickListener onClickListener) {
        this.f13179LlIl.setOnClickListener(onClickListener);
        this.f13181lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.丨l丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuideBookHistoryView.IL1Iii(view);
            }
        });
    }

    public final void ILil(Context context) {
        LayoutInflater.from(context).inflate(R$layout.guide_book_histroy_view_layout, (ViewGroup) this, true);
        this.f13180ill = (ImageView) findViewById(R$id.iv_close_guide);
        this.f13182 = (ImageView) findViewById(R$id.iv_bookphoto);
        this.f13178L11 = (TextView) findViewById(R$id.tv_task_title);
        this.f13179LlIl = (TextView) findViewById(R$id.tv_go_task);
        this.f13177IIiI = (TextView) findViewById(R$id.tv_book_chapter_no);
        this.f13181lliiI1 = (RelativeLayout) findViewById(R$id.ll_guide_task);
    }

    public void setTitle(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f13178L11.setText(str);
        }
    }

    public void setVideoNo(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f13177IIiI.setText(this.f28935LLL.getString(R$string.key4_fd, str));
        }
        this.f13179LlIl.setText(this.f28935LLL.getString(R$string.reset_continue));
    }

    public void setchapterNo(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f13177IIiI.setText(this.f28935LLL.getString(R$string.last_read_chapter_no, str));
        }
    }

    public GuideBookHistoryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28935LLL = context;
        ILil(context);
    }

    public GuideBookHistoryView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28935LLL = context;
        ILil(context);
    }
}
