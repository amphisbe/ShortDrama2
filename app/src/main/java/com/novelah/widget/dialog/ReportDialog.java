package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.IiL;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.response.NovelBean;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ReportDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f13556IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f13557L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public NovelBean f29016LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f13558LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f13559ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f13560lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f13561;

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_report;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    private void m8748ILl() {
        if (TextUtils.isEmpty(this.f13558LlIl)) {
            return;
        }
        Context context = this.f13559ill;
        if ((context instanceof Activity) && LoginUtil.INSTANCE.isLogin(context)) {
            dismiss();
            ReportAllDialog.INSTANCE.open((Activity) this.f13559ill, ReportAllDialog.READ_PAGE_REPORT_BOOK_OR_AUTHOR, this.f13561, this.f29016LLL.name, this.f29016LLL.authorId + "", this.f29016LLL.homePageName);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        RelativeLayout relativeLayout;
        super.onCreate();
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R$id.rl_report);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_container);
        TextView textView = (TextView) findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) findViewById(R$id.tv_report);
        ImageView imageView = (ImageView) findViewById(R$id.iv_report);
        View viewFindViewById = findViewById(R$id.view);
        ImageView imageView2 = (ImageView) findViewById(R$id.iv_img);
        TextView textView3 = (TextView) findViewById(R$id.tv_book_name2);
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(R$id.rl_read);
        TextView textView4 = (TextView) findViewById(R$id.tv_name2);
        TextView textView5 = (TextView) findViewById(R$id.tv_comment);
        TextView textView6 = (TextView) findViewById(R$id.tv_report2);
        View viewFindViewById2 = findViewById(R$id.view1);
        View viewFindViewById3 = findViewById(R$id.view2);
        if (ReadSettingUtil.INSTANCE.isDay() || TextUtils.isEmpty(this.f13556IIiI)) {
            relativeLayout = relativeLayout2;
            viewFindViewById.setVisibility(8);
        } else {
            relativeLayout = relativeLayout2;
            linearLayout.setBackgroundColor(this.f13559ill.getResources().getColor(2131099889));
            textView2.setTextColor(this.f13559ill.getResources().getColor(2131099913));
            imageView.setImageResource(R$drawable.ic_report_new2);
            viewFindViewById2.setBackgroundColor(Color.parseColor("#333333"));
            viewFindViewById3.setBackgroundColor(Color.parseColor("#333333"));
            textView3.setTextColor(Color.parseColor("#ACACAC"));
            textView2.setTextColor(Color.parseColor("#ACACAC"));
            textView4.setTextColor(Color.parseColor("#777777"));
            textView6.setTextColor(Color.parseColor("#777777"));
            textView5.setTextColor(Color.parseColor("#777777"));
            textView.setTextColor(Color.parseColor("#555555"));
            viewFindViewById.setVisibility(0);
        }
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(this.f13559ill).m4203ILl(this.f29016LLL.getPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI(imageView2);
        textView3.setText(this.f29016LLL.getName());
        textView4.setText(this.f29016LLL.getAuthor());
        textView5.setText(this.f13559ill.getString(R$string.book_review, Integer.valueOf(this.f13560lliiI1)));
        relativeLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.iLiLI丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13624ill.ILL(view);
            }
        });
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨ili丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13676ill.m8750Ll1(view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.Li1丨IL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13504ill.m8752lIiI(view);
            }
        });
        if (this.f13560lliiI1 == 0) {
            textView5.setVisibility(8);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Context context = this.f13559ill;
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return null;
            }
        }
        return super.show();
    }

    public ReportDialog(Context context, NovelBean novelBean, String str, String str2, String str3, int i) {
        super(context);
        this.f13558LlIl = "";
        this.f13559ill = context;
        this.f13561 = str;
        this.f13557L11 = str2;
        this.f13556IIiI = str3;
        this.f29016LLL = novelBean;
        this.f13560lliiI1 = i;
        this.f13558LlIl = AbstractC0675.ILil(MainConstant.APP_H5_REPORT_AN_INTERMEDIATE_PAGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ILL(View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        NovelDetailActivity.INSTANCE.open(this.f13559ill, this.f29016LLL.getNovelId() + "");
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public /* synthetic */ void m8750Ll1(View view) {
        m8748ILl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public /* synthetic */ void m8752lIiI(View view) {
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(getContext()) * 1.0f);
    }
}
