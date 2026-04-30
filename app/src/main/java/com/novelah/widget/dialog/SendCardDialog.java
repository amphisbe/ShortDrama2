package com.novelah.widget.dialog;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.IiL;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.ChangeTaskCardUserReq;
import com.novelah.net.response.WordCard;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.ILLIi;
import com.novelah.util.KeyboardUtils;
import com.novelah.util.lIlii;
import p039L11.L111;
import p251l.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class SendCardDialog extends CenterPopupView {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public ImageView f13565I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public TextView f13566IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public EditText f13567ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f13568L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public TextView f29017LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f13569LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ImageView f13570iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13571ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f13572lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public WordCard f13573;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_card_send;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public /* synthetic */ void m8758L11I(View view) {
        if (this.f13567ILLIi.getText().toString().isEmpty()) {
            ILLIi.m8522lLi1LL(this.f13571ill, R$string.enter_invitation_code);
        } else {
            KeyboardUtils.IL1Iii(this.f13567ILLIi);
            ILL();
        }
    }

    public void ILL() {
        this.f13566IIiI.setClickable(false);
        WordCard wordCard = this.f13573;
        JavaToKotlinNet.INSTANCE.changeTaskCardUserReq(new ChangeTaskCardUserReq(wordCard.taskId, wordCard.taskCardId, this.f13567ILLIi.getText().toString()), new J2KCallBack() { // from class: com.novelah.widget.dialog.Li1l
            @Override // com.novelah.net.J2KCallBack
            public final void backT(Object obj) {
                this.f29008IL1Iii.m8761il(obj);
            }
        });
    }

    public void initData() {
        ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.iIlLiL(this.f13571ill).m4203ILl(this.f13573.itemImage).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m14002ili(new p039L11.Ll1(), new L111(lIlii.m8547IL(this.f13571ill, r3.getResources().getDimensionPixelOffset(2131165518))))).m4194iLI(this.f13570iI1iI);
        if (!TextUtils.isEmpty(this.f13573.cardMode)) {
            if (!this.f13573.cardMode.equals("gift")) {
                TextView textView = this.f13569LlIl;
                StringBuilder sb = new StringBuilder();
                Activity activity = this.f13571ill;
                sb.append(activity.getString(R$string.someone_present, activity.getString(2131951743)));
                sb.append(this.f13573.giftTime);
                textView.setText(sb.toString());
            } else if (TextUtils.isEmpty(this.f13573.giftUserName)) {
                this.f13569LlIl.setText(this.f13571ill.getString(R$string.someone_present, this.f13573.giftUserName) + this.f13573.giftTime);
            } else if (this.f13573.giftUserName.length() > 10) {
                TextView textView2 = this.f13569LlIl;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f13571ill.getString(R$string.someone_present, this.f13573.giftUserName.substring(0, 10) + "..."));
                sb2.append(this.f13573.giftTime);
                textView2.setText(sb2.toString());
            } else {
                this.f13569LlIl.setText(this.f13571ill.getString(R$string.someone_present, this.f13573.giftUserName) + this.f13573.giftTime);
            }
        }
        this.f13572lliiI1.setTypeface(Typeface.createFromAsset(this.f13571ill.getAssets(), "fonts/constanb.ttf"));
        this.f13572lliiI1.setText(this.f13573.cardName);
        this.f29017LLL.setText(this.f13573.cardCode);
    }

    public void initListener() {
        SpannableString spannableString = new SpannableString(this.f13571ill.getString(R$string.enter_invitation_code));
        spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, spannableString.length(), 33);
        this.f13567ILLIi.setHint(spannableString);
        lLi1LL lli1ll = new lLi1LL(-16262, -5189);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13571ill.getString(R$string.present_card));
        spannableStringBuilder.setSpan(lli1ll, 0, spannableStringBuilder.length(), 33);
        this.f13568L11.setText(spannableStringBuilder);
        this.f13565I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.L1li1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13492ill.m8757IiL(view);
            }
        });
        this.f13566IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.IL11L丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13452ill.m8758L11I(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        LlIILI.IL1Iii.m2535lLi1LL(Color.parseColor("#E6000000"));
        super.onCreate();
        initView();
        initListener();
        initData();
        if (this.f13573 == null) {
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        LlIILI.IL1Iii.m2535lLi1LL(Color.parseColor("#9F000000"));
        super.onDismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13571ill;
        if (activity == null || activity.isDestroyed() || this.f13571ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final /* synthetic */ void m8761il(Object obj) {
        if (obj == null) {
            this.f13566IIiI.setClickable(true);
            return;
        }
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.PRESENT_CARD).I1I(this.f13573);
        lLi1LL lli1ll = new lLi1LL(-16262, -5189);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13571ill.getString(R$string.successfully_presented));
        spannableStringBuilder.setSpan(lli1ll, 0, spannableStringBuilder.length(), 33);
        this.f13568L11.setText(spannableStringBuilder);
        this.f13567ILLIi.setVisibility(8);
        this.f13566IIiI.setVisibility(8);
    }

    public SendCardDialog(Activity activity, WordCard wordCard) {
        super(activity);
        this.f13571ill = activity;
        this.f13573 = wordCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8757IiL(View view) {
        dismiss();
    }

    public void initView() {
        this.f13568L11 = (TextView) findViewById(R$id.tv_title);
        this.f13569LlIl = (TextView) findViewById(R$id.tv_original_info);
        this.f13566IIiI = (TextView) findViewById(R$id.tv_send);
        this.f13570iI1iI = (ImageView) findViewById(R$id.iv_book_cover);
        this.f13565I1L11L = (ImageView) findViewById(R$id.redpacket_close);
        this.f13567ILLIi = (EditText) findViewById(R$id.et_invite_code);
        this.f13572lliiI1 = (TextView) findViewById(R$id.tv_word_name);
        this.f29017LLL = (TextView) findViewById(R$id.tv_card_id);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }
}
