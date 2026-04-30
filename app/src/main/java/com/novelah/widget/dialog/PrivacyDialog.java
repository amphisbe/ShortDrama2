package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.safedk.android.utils.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class PrivacyDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13536ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f13537;

    public class IL1Iii implements View.OnClickListener {
        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(PrivacyDialog.this.f13536ill, H5Activity.INSTANCE.getIntent(PrivacyDialog.this.f13536ill, "https://storymorph.pointsculture.com/copyright.html?"));
        }
    }

    public class ILil extends ClickableSpan {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public View.OnClickListener f13541LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f13542ill = -16776961;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f13543 = true;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Activity f13540L11 = this.f13540L11;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Activity f13540L11 = this.f13540L11;

        public ILil(View.OnClickListener onClickListener) {
            this.f13541LlIl = onClickListener;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            View.OnClickListener onClickListener = this.f13541LlIl;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(PrivacyDialog.this.getResources().getColor(2131099989));
            textPaint.setUnderlineText(this.f13543);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public /* synthetic */ void m8723Ll1(View view) {
        this.f13537 = true;
        dismiss();
        Activity activity = this.f13536ill;
        if (activity == null || activity.isDestroyed() || this.f13536ill.isFinishing()) {
            return;
        }
        this.f13536ill.finish();
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public void Lil(TextView textView, String str, String str2, String str3, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        textView.setClickable(true);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = new SpannableString(str);
        Pattern patternCompile = Pattern.compile(str2);
        Pattern patternCompile2 = Pattern.compile(str3);
        Matcher matcher = patternCompile.matcher(spannableString);
        Matcher matcher2 = patternCompile2.matcher(spannableString);
        if (matcher.find()) {
            spannableString.setSpan(new ILil(onClickListener), matcher.start(), matcher.end(), 33);
        }
        while (matcher2.find()) {
            spannableString.setSpan(new ILil(onClickListener2), matcher2.start(), matcher2.end(), 33);
        }
        textView.setText(spannableString);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_privacy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public /* synthetic */ void m8721ILl(View view) {
        Activity activity = this.f13536ill;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, H5Activity.INSTANCE.getIntent(activity, "https://storymorph.pointsculture.com/privacy.html?"));
    }

    public static void LlLI1(Activity activity) {
        if (MMKVUtils.INSTANCE.getBoolean(MainConstant.SHOW_PRIVACY, true)) {
            IL1Iii.C0067IL1Iii c0067IL1IiiM2545lLi1LL = new IL1Iii.C0067IL1Iii(activity).m2545lLi1LL(false);
            Boolean bool = Boolean.FALSE;
            c0067IL1IiiM2545lLi1LL.m2537IL(bool).Ilil(bool).m2541iILLL1(false).ILil(new PrivacyDialog(activity)).show();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13536ill;
        if (activity == null) {
            return null;
        }
        if (androidx.activity.Ll1.IL1Iii(activity)) {
            Activity activity2 = this.f13536ill;
            if (activity2.isDestroyed() || activity2.isFinishing()) {
                return null;
            }
        }
        return super.show();
    }

    public PrivacyDialog(Activity activity) {
        super(activity);
        this.f13536ill = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public /* synthetic */ void m8725lIiI(View view) {
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        if (!this.f13537) {
            MMKVUtils.INSTANCE.putBoolean(MainConstant.SHOW_PRIVACY, false);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7382lIlii(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_reject);
        TextView textView2 = (TextView) findViewById(R$id.tv_agree);
        TextView textView3 = (TextView) findViewById(R$id.tv_info);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.LI11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13493ill.m8723Ll1(view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.LiL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13505ill.m8725lIiI(view);
            }
        });
        Lil(textView3, this.f13536ill.getString(R$string.user_privacy_info), this.f13536ill.getString(R$string.terms2), this.f13536ill.getString(R$string.privacy_policy2), new IL1Iii(), new View.OnClickListener() { // from class: com.novelah.widget.dialog.Liil1L1l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13506ill.m8721ILl(view);
            }
        });
    }
}
