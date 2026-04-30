package com.luck.picture.lib.widget;

import I1LI11.iILLL1;
import LIIiL.lIlii;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import p026I1L.IL;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class TitleBar extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public lLi1LL f8039I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public MarqueeTextView f8040IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public View f8041ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ImageView f8042L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public View f27668LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ImageView f8043LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public View f8044iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public IL1Iii f27669iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RelativeLayout f8045ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f8046lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public RelativeLayout f8047li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ImageView f8048;

    public static class IL1Iii {
        public void I1I() {
        }

        public abstract void IL1Iii();

        public void ILil(View view) {
        }
    }

    public TitleBar(Context context) {
        super(context);
        I1I();
    }

    public void IL1Iii() {
    }

    /* JADX INFO: renamed from: I丨L */
    public void mo7299IL() {
        if (this.f8039I1L11L.f651IIi) {
            this.f8041ILLIi.getLayoutParams().height = LIIiL.lLi1LL.m1934L11I(getContext());
        }
        iILLL1 iilll1M65IL = this.f8039I1L11L.f665iI1L1Ll.m65IL();
        int iM88lLi1LL = iilll1M65IL.m88lLi1LL();
        if (lIlii.ILil(iM88lLi1LL)) {
            this.f8047li11.getLayoutParams().height = iM88lLi1LL;
        } else {
            this.f8047li11.getLayoutParams().height = LIIiL.lLi1LL.IL1Iii(getContext(), 48.0f);
        }
        if (this.f27668LLL != null) {
            if (iilll1M65IL.iIi1()) {
                this.f27668LLL.setVisibility(0);
                if (lIlii.I1I(iilll1M65IL.m84iILLL1())) {
                    this.f27668LLL.setBackgroundColor(iilll1M65IL.m84iILLL1());
                }
            } else {
                this.f27668LLL.setVisibility(8);
            }
        }
        int iIlil = iilll1M65IL.Ilil();
        if (lIlii.I1I(iIlil)) {
            setBackgroundColor(iIlil);
        }
        int iLlLI1 = iilll1M65IL.LlLI1();
        if (lIlii.I1I(iLlLI1)) {
            this.f8048.setImageResource(iLlLI1);
        }
        String string = lIlii.I1I(iilll1M65IL.m79ILl()) ? getContext().getString(iilll1M65IL.m79ILl()) : iilll1M65IL.m85lIiI();
        if (lIlii.m1931lLi1LL(string)) {
            this.f8040IIiI.setText(string);
        }
        int iM86lIlii = iilll1M65IL.m86lIlii();
        if (lIlii.ILil(iM86lIlii)) {
            this.f8040IIiI.setTextSize(iM86lIlii);
        }
        int iM87llL1ii = iilll1M65IL.m87llL1ii();
        if (lIlii.I1I(iM87llL1ii)) {
            this.f8040IIiI.setTextColor(iM87llL1ii);
        }
        if (this.f8039I1L11L.f695i11LL) {
            this.f8042L11.setImageResource(R$drawable.ps_ic_trans_1px);
        } else {
            int iLil = iilll1M65IL.Lil();
            if (lIlii.I1I(iLil)) {
                this.f8042L11.setImageResource(iLil);
            }
        }
        int iM80IL = iilll1M65IL.m80IL();
        if (lIlii.I1I(iM80IL)) {
            this.f8045ill.setBackgroundResource(iM80IL);
        }
        if (iilll1M65IL.iIlLiL()) {
            this.f8046lliiI1.setVisibility(8);
        } else {
            this.f8046lliiI1.setVisibility(0);
            int iM81IiL = iilll1M65IL.m81IiL();
            if (lIlii.I1I(iM81IiL)) {
                this.f8046lliiI1.setBackgroundResource(iM81IiL);
            }
            String string2 = lIlii.I1I(iilll1M65IL.ILL()) ? getContext().getString(iilll1M65IL.ILL()) : iilll1M65IL.m83L11I();
            if (lIlii.m1931lLi1LL(string2)) {
                this.f8046lliiI1.setText(string2);
            }
            int iM89il = iilll1M65IL.m89il();
            if (lIlii.I1I(iM89il)) {
                this.f8046lliiI1.setTextColor(iM89il);
            }
            int iM82Ll1 = iilll1M65IL.m82Ll1();
            if (lIlii.ILil(iM82Ll1)) {
                this.f8046lliiI1.setTextSize(iM82Ll1);
            }
        }
        int iIL1Iii = iilll1M65IL.IL1Iii();
        if (lIlii.I1I(iIL1Iii)) {
            this.f8043LlIl.setBackgroundResource(iIL1Iii);
        } else {
            this.f8043LlIl.setBackgroundResource(R$drawable.ps_ic_delete);
        }
    }

    public ImageView getImageArrow() {
        return this.f8042L11;
    }

    public ImageView getImageDelete() {
        return this.f8043LlIl;
    }

    public View getTitleBarLine() {
        return this.f27668LLL;
    }

    public TextView getTitleCancelView() {
        return this.f8046lliiI1;
    }

    public String getTitleText() {
        return this.f8040IIiI.getText().toString();
    }

    public void setOnTitleBarListener(IL1Iii iL1Iii) {
        this.f27669iIilII1 = iL1Iii;
    }

    public void setTitle(String str) {
        this.f8040IIiI.setText(str);
    }

    public TitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        I1I();
    }

    public void I1I() {
        Context context;
        int i;
        ILil();
        setClickable(true);
        setFocusable(true);
        this.f8039I1L11L = p026I1L.iILLL1.I1I().m1103IL();
        this.f8041ILLIi = findViewById(R$id.top_status_bar);
        this.f8047li11 = (RelativeLayout) findViewById(R$id.rl_title_bar);
        this.f8048 = (ImageView) findViewById(R$id.ps_iv_left_back);
        this.f8045ill = (RelativeLayout) findViewById(R$id.ps_rl_album_bg);
        this.f8043LlIl = (ImageView) findViewById(R$id.ps_iv_delete);
        this.f8044iI1iI = findViewById(R$id.ps_rl_album_click);
        this.f8040IIiI = (MarqueeTextView) findViewById(R$id.ps_tv_title);
        this.f8042L11 = (ImageView) findViewById(R$id.ps_iv_arrow);
        this.f8046lliiI1 = (TextView) findViewById(R$id.ps_tv_cancel);
        this.f27668LLL = findViewById(R$id.title_bar_line);
        this.f8048.setOnClickListener(this);
        this.f8046lliiI1.setOnClickListener(this);
        this.f8045ill.setOnClickListener(this);
        this.f8047li11.setOnClickListener(this);
        this.f8044iI1iI.setOnClickListener(this);
        setBackgroundColor(ContextCompat.getColor(getContext(), R$color.ps_color_grey));
        IL1Iii();
        if (TextUtils.isEmpty(this.f8039I1L11L.f660LlLiLL)) {
            if (this.f8039I1L11L.f21862IL1Iii == IL.ILil()) {
                context = getContext();
                i = R$string.ps_all_audio;
            } else {
                context = getContext();
                i = R$string.ps_camera_roll;
            }
            setTitle(context.getString(i));
            return;
        }
        setTitle(this.f8039I1L11L.f660LlLiLL);
    }

    public void ILil() {
        LayoutInflater.from(getContext()).inflate(R$layout.ps_title_bar, this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        IL1Iii iL1Iii;
        int id = view.getId();
        if (id != R$id.ps_iv_left_back && id != R$id.ps_tv_cancel) {
            if (id != R$id.ps_rl_album_bg && id != R$id.ps_rl_album_click) {
                if (id == R$id.rl_title_bar && (iL1Iii = this.f27669iIilII1) != null) {
                    iL1Iii.I1I();
                    return;
                }
                return;
            }
            IL1Iii iL1Iii2 = this.f27669iIilII1;
            if (iL1Iii2 != null) {
                iL1Iii2.ILil(this);
                return;
            }
            return;
        }
        IL1Iii iL1Iii3 = this.f27669iIilII1;
        if (iL1Iii3 != null) {
            iL1Iii3.IL1Iii();
        }
    }

    public TitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        I1I();
    }
}
