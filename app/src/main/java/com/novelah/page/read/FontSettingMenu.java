package com.novelah.page.read;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.L11I;
import com.novelah.widget.ColorSelectView;
import com.ruite.ad.utils.ReadUtils;
import com.ruite.ad.utils.SPUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class FontSettingMenu extends FrameLayout {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public TextView f27964I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public ColorSelectView f27965I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public LinearLayout f9242I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public View f9243IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public View f9244ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public View f9245I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public View f9246L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public ImageView f27966L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public ImageView f9247LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public LinearLayout f27967LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public SeekBar f9248LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public View f9249LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ImageView f27968i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public ImageView f27969iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public LinearLayout f9250iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ImageView f27970iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public RelativeLayout f9251iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public RelativeLayout f9252iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ImageView f9253ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public ColorSelectView f27971ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9254ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public ColorSelectView f27972l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public ColorSelectView f9255lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public ImageView f27973lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public LinearLayout f9256lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ImageView f9257li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public TextView f9258i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public IL f9259;

    public class I1I implements View.OnClickListener {
        public I1I() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ReadUtils.setHorizontal();
            FontSettingMenu.this.m7905l();
            if (FontSettingMenu.this.f9259 != null) {
                FontSettingMenu.this.f9259.changeOrientation();
            }
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Change_Orientation).I1I("");
        }
    }

    public class IL1Iii implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        public IL1Iii() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            if (progress < 5) {
                progress = 5;
            }
            if (progress > 95) {
                progress = 95;
            }
            L11I.IL1Iii(FontSettingMenu.this.f9254ill, progress);
            MMKVUtils.INSTANCE.putInt(MainConstant.Setting_Bright_Progress, progress);
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ReadUtils.setVertical();
            FontSettingMenu.this.m7905l();
            if (FontSettingMenu.this.f9259 != null) {
                FontSettingMenu.this.f9259.changeOrientation();
            }
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Change_Orientation).I1I("");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.FontSettingMenu$I丨L, reason: invalid class name */
    public interface IL {
        void changeOrientation();

        void onTextSizeChange();
    }

    public FontSettingMenu(Context context) {
        super(context);
        m7901lIiI(context);
    }

    public final /* synthetic */ void I11L(View view) {
        setBgSelPos(3);
    }

    public final /* synthetic */ void I11li1(View view) {
        setBgSelPos(1);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m7899ILl() {
        setOnClickListener(null);
        this.f9248LlIl.setOnSeekBarChangeListener(new IL1Iii());
        this.f27968i1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.L11丨丨丨1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9275ill.LlLI1(view);
            }
        });
        this.f9253ili11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.丨丨LLlI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9654ill.m7903llL1ii(view);
            }
        });
        this.f9247LIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.丨丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9653ill.m7902lIlii(view);
            }
        });
        this.f27969iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.llI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9513ill.iIi1(view);
            }
        });
        this.f9252iiIIi11.setOnClickListener(new ILil());
        this.f9251iILilI.setOnClickListener(new I1I());
        this.f27972l1Lll.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.l1IIi1丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9508ill.iIlLiL(view);
            }
        });
        this.f27965I1IILIIL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.L丨1l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9315ill.I11li1(view);
            }
        });
        this.f27971ill1LI1l.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.丨iI丨丨LLl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9631ill.m7904lL(view);
            }
        });
        this.f9255lIIiIlL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.I丨Ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9273ill.I11L(view);
            }
        });
    }

    public final /* synthetic */ void iIlLiL(View view) {
        setBgSelPos(0);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final /* synthetic */ void m7904lL(View view) {
        setBgSelPos(2);
    }

    private void setBgSelPos(int i) {
        this.f27972l1Lll.setViewIsSelect(i == 0);
        this.f27965I1IILIIL.setViewIsSelect(1 == i);
        this.f27971ill1LI1l.setViewIsSelect(2 == i);
        this.f9255lIIiIlL.setViewIsSelect(3 == i);
        if (i == 3) {
            ReadSettingUtil.INSTANCE.setNightStyle();
        } else {
            MMKVUtils.INSTANCE.putInt(BusKeyKt.SELECT_FONT_COLOR, i);
            ReadSettingUtil.INSTANCE.setDayStyle();
        }
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.SELECT_FONT_COLOR).I1I("");
        m7905l();
    }

    public final /* synthetic */ void LlLI1(View view) {
        int fontSize = ReadSettingUtil.INSTANCE.getFontSize();
        if (fontSize >= 18) {
            int i = fontSize - 2;
            SPUtils.putInt("readSizeKey", i);
            MMKVUtils.INSTANCE.putInt("font_size", i);
            if (fontSize == 28 || i == 16) {
                m7905l();
            }
            IL il2 = this.f9259;
            if (il2 != null) {
                il2.onTextSizeChange();
            }
        }
    }

    public final /* synthetic */ void iIi1(View view) {
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        int lineSpace = readSettingUtil.getLineSpace();
        if (lineSpace < 10) {
            int i = lineSpace + 1;
            readSettingUtil.setLineSpace(i);
            if (lineSpace == 4 || i == 10) {
                m7905l();
            }
            IL il2 = this.f9259;
            if (il2 != null) {
                il2.onTextSizeChange();
            }
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final /* synthetic */ void m7902lIlii(View view) {
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        int lineSpace = readSettingUtil.getLineSpace();
        if (lineSpace >= 5) {
            int i = lineSpace - 1;
            readSettingUtil.setLineSpace(i);
            if (lineSpace == 10 || i == 4) {
                m7905l();
            }
            IL il2 = this.f9259;
            if (il2 != null) {
                il2.onTextSizeChange();
            }
        }
    }

    public void llliI(Activity activity, IL il2) {
        this.f9259 = il2;
        this.f9254ill = activity;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final /* synthetic */ void m7903llL1ii(View view) {
        int fontSize = ReadSettingUtil.INSTANCE.getFontSize();
        if (fontSize < 28) {
            int i = fontSize + 2;
            SPUtils.putInt("readSizeKey", i);
            MMKVUtils.INSTANCE.putInt("font_size", i);
            if (fontSize == 16 || i == 28) {
                m7905l();
            }
            IL il2 = this.f9259;
            if (il2 != null) {
                il2.onTextSizeChange();
            }
        }
    }

    public void setNavigationBarHeight(int i) {
        if (this.f9243IIiI == null) {
            this.f9243IIiI = findViewById(R$id.vwNavigationBar);
        }
        this.f9243IIiI.getLayoutParams().height = i;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m7905l() {
        MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
        int i = mMKVUtils.getInt("font_size", 20);
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        int lineSpace = readSettingUtil.getLineSpace();
        if (readSettingUtil.isDay()) {
            if (i == 16) {
                this.f27968i1.setImageResource(R$drawable.icon_a_day_gary);
                this.f9253ili11.setImageResource(R$drawable.icon_aa_day);
            } else if (i == 28) {
                this.f27968i1.setImageResource(R$drawable.icon_a_day);
                this.f9253ili11.setImageResource(R$drawable.icon_aa_day_gray);
            } else {
                this.f27968i1.setImageResource(R$drawable.icon_a_day);
                this.f9253ili11.setImageResource(R$drawable.icon_aa_day);
            }
            if (lineSpace == 4) {
                this.f9247LIl.setImageResource(R$drawable.icon_reduce_day_gray);
                this.f27969iI.setImageResource(R$drawable.icon_amplify_day);
            } else if (lineSpace == 10) {
                this.f9247LIl.setImageResource(R$drawable.icon_reduce_day);
                this.f27969iI.setImageResource(R$drawable.icon_amplify_day_gray);
            } else {
                this.f9247LIl.setImageResource(R$drawable.icon_reduce_day);
                this.f27969iI.setImageResource(R$drawable.icon_amplify_day);
            }
            this.f9244ILLIi.setBackgroundColor(ContextCompat.getColor(getContext().getApplicationContext(), 2131100058));
            this.f9257li11.setImageResource(R$drawable.icon_small_day);
            this.f27970iIilII1.setImageResource(R$drawable.icon_big_day);
            this.f9249LlLiLL.setBackgroundColor(ContextCompat.getColor(getContext().getApplicationContext(), 2131099715));
            this.f9245I.setBackgroundColor(ContextCompat.getColor(getContext().getApplicationContext(), 2131099715));
            this.f9248LlIl.setProgressDrawable(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131233056));
            this.f9248LlIl.setThumb(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131233060));
            this.f27967LLL.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231058));
            this.f9251iILilI.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231017));
            this.f9256lliiI1.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231058));
            this.f9250iI1iI.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231056));
            this.f9242I1L11L.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231056));
        } else {
            if (i == 16) {
                this.f27968i1.setImageResource(R$drawable.icon_a_night_gary);
                this.f9253ili11.setImageResource(R$drawable.icon_aa_night);
            } else if (i == 28) {
                this.f27968i1.setImageResource(R$drawable.icon_a_night);
                this.f9253ili11.setImageResource(R$drawable.icon_aa_night_gray);
            } else {
                this.f27968i1.setImageResource(R$drawable.icon_a_night);
                this.f9253ili11.setImageResource(R$drawable.icon_aa_night);
            }
            if (lineSpace == 4) {
                this.f9247LIl.setImageResource(R$drawable.icon_reduce_night_gray);
                this.f27969iI.setImageResource(R$drawable.icon_amplify_night);
            } else if (lineSpace == 10) {
                this.f9247LIl.setImageResource(R$drawable.icon_reduce_night);
                this.f27969iI.setImageResource(R$drawable.icon_amplify_night_gray);
            } else {
                this.f9247LIl.setImageResource(R$drawable.icon_reduce_night);
                this.f27969iI.setImageResource(R$drawable.icon_amplify_night);
            }
            this.f9244ILLIi.setBackgroundColor(ContextCompat.getColor(getContext().getApplicationContext(), 2131099884));
            this.f9257li11.setImageResource(R$drawable.icon_small_night);
            this.f27970iIilII1.setImageResource(R$drawable.icon_daytime);
            this.f9249LlLiLL.setBackgroundColor(ContextCompat.getColor(getContext().getApplicationContext(), 2131099965));
            this.f9245I.setBackgroundColor(ContextCompat.getColor(getContext().getApplicationContext(), 2131099965));
            this.f9248LlIl.setProgressDrawable(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131233057));
            this.f9248LlIl.setThumb(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131233061));
            this.f27967LLL.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231059));
            this.f9251iILilI.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231019));
            this.f9252iiIIi11.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231019));
            this.f9256lliiI1.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231059));
            this.f9250iI1iI.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231057));
            this.f9242I1L11L.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231057));
        }
        if (ReadUtils.isVertical()) {
            if (readSettingUtil.isDay()) {
                this.f9252iiIIi11.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231020));
                this.f27964I1.setTextColor(getResources().getColor(2131099875));
                this.f9251iILilI.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231017));
                this.f9258i11i.setTextColor(getResources().getColor(2131099728));
                this.f27966L1iI1.setImageResource(R$drawable.icon_vertical);
                this.f27973lL.setImageResource(R$drawable.icon_horizontal_night);
            } else {
                this.f9252iiIIi11.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231018));
                this.f27964I1.setTextColor(getResources().getColor(2131099878));
                this.f9251iILilI.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231019));
                this.f9258i11i.setTextColor(getResources().getColor(2131100238));
                this.f27966L1iI1.setImageResource(R$drawable.icon_vertical_gray);
                this.f27973lL.setImageResource(R$drawable.icon_horizontal_night_gray);
            }
        } else if (readSettingUtil.isDay()) {
            this.f9251iILilI.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231020));
            this.f9258i11i.setTextColor(getResources().getColor(2131099875));
            this.f9252iiIIi11.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231017));
            this.f27964I1.setTextColor(getResources().getColor(2131099728));
            this.f27966L1iI1.setImageResource(R$drawable.icon_vertical_night);
            this.f27973lL.setImageResource(R$drawable.icon_horizontal);
        } else {
            this.f9251iILilI.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231018));
            this.f9258i11i.setTextColor(getResources().getColor(2131099878));
            this.f9252iiIIi11.setBackground(ContextCompat.getDrawable(getContext().getApplicationContext(), 2131231019));
            this.f27964I1.setTextColor(getResources().getColor(2131100238));
            this.f27966L1iI1.setImageResource(R$drawable.icon_vertical_night_gray);
            this.f27973lL.setImageResource(R$drawable.icon_horizontal_gray);
        }
        int i2 = mMKVUtils.getInt(BusKeyKt.SELECT_FONT_COLOR, 0);
        if (!readSettingUtil.isDay()) {
            i2 = 3;
        }
        this.f27972l1Lll.setViewIsSelect(i2 == 0);
        this.f27965I1IILIIL.setViewIsSelect(1 == i2);
        this.f27971ill1LI1l.setViewIsSelect(2 == i2);
        this.f9255lIIiIlL.setViewIsSelect(3 == i2);
    }

    public FontSettingMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m7901lIiI(context);
    }

    public void Lil() {
        this.f9248LlIl = (SeekBar) findViewById(R$id.read_setting_sb_brightness);
        this.f9244ILLIi = findViewById(R$id.ll_set_bg);
        this.f9250iI1iI = (LinearLayout) findViewById(R$id.ll_orientation);
        this.f9242I1L11L = (LinearLayout) findViewById(R$id.ll_font_seting);
        this.f9257li11 = (ImageView) findViewById(R$id.iv_size_small);
        this.f27970iIilII1 = (ImageView) findViewById(R$id.iv_size_big);
        this.f9248LlIl.setProgress(ReadSettingUtil.INSTANCE.getBrightProgress());
        this.f9243IIiI = findViewById(R$id.vwNavigationBar);
        this.f27967LLL = (LinearLayout) findViewById(R$id.read_setting_tv_font_minus);
        this.f9256lliiI1 = (LinearLayout) findViewById(R$id.read_setting_tv_font_plus);
        this.f27968i1 = (ImageView) findViewById(R$id.iv_text_font_minus);
        this.f9253ili11 = (ImageView) findViewById(R$id.iv_text_font_plus);
        this.f9247LIl = (ImageView) findViewById(R$id.iv_line_space_minus);
        this.f27969iI = (ImageView) findViewById(R$id.iv_line_space_plus);
        this.f9249LlLiLL = findViewById(R$id.v_font_gap);
        this.f9245I = findViewById(R$id.v_line_space_gap);
        this.f9252iiIIi11 = (RelativeLayout) findViewById(R$id.rl_vertical);
        this.f9251iILilI = (RelativeLayout) findViewById(R$id.rl_horizontal);
        this.f27964I1 = (TextView) findViewById(R$id.tv_vertical);
        this.f9258i11i = (TextView) findViewById(R$id.tv_horizontal);
        this.f27966L1iI1 = (ImageView) findViewById(R$id.iv_vertical);
        this.f27973lL = (ImageView) findViewById(R$id.iv_horizontal);
        this.f27972l1Lll = (ColorSelectView) findViewById(R$id.cv_gray);
        this.f27965I1IILIIL = (ColorSelectView) findViewById(R$id.cv_yellow);
        this.f27971ill1LI1l = (ColorSelectView) findViewById(R$id.cv_green);
        this.f9255lIIiIlL = (ColorSelectView) findViewById(R$id.cv_black);
        m7899ILl();
        m7905l();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final View m7900Ll1(Context context, int i) {
        return LayoutInflater.from(context).inflate(i, (ViewGroup) this, false);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m7901lIiI(Context context) {
        View viewM7900Ll1 = m7900Ll1(context, R$layout.menu_font_setting);
        this.f9246L11 = viewM7900Ll1;
        addView(viewM7900Ll1);
    }

    public FontSettingMenu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m7901lIiI(context);
    }
}
