package LL1IL;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.bigkoo.pickerview.R$id;
import com.bigkoo.pickerview.R$layout;
import com.bigkoo.pickerview.R$style;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f1508I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public p2851.IL1Iii f1509IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ViewGroup f1511L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Animation f22689LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ViewGroup f1513LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Animation f1514iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public View f22691iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f1516ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f1517lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Dialog f1518li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ViewGroup f1519;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f1510ILLIi = 80;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f22690i1 = true;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public View.OnKeyListener f1515ili11 = new IL();

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final View.OnTouchListener f1512LIl = new lLi1LL();

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IL1Iii iL1Iii = IL1Iii.this;
            iL1Iii.f1509IIiI.f20976lIII.removeView(iL1Iii.f1511L11);
            IL1Iii.this.f1508I1L11L = false;
            IL1Iii.this.f1517lliiI1 = false;
            IL1Iii.m2169IL(IL1Iii.this);
        }
    }

    /* JADX INFO: renamed from: LL1IL.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class ViewOnClickListenerC0053IL1Iii implements View.OnClickListener {
        public ViewOnClickListenerC0053IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IL1Iii.this.m2178lLi1LL();
        }
    }

    public class ILil implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public ILil() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            IL1Iii.this.m2171IiL();
        }
    }

    /* JADX INFO: renamed from: LL1IL.IL1Iii$I丨L, reason: invalid class name */
    public class IL implements View.OnKeyListener {
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0 || !IL1Iii.this.Lil()) {
                return false;
            }
            IL1Iii.this.m2178lLi1LL();
            return true;
        }

        public IL() {
        }
    }

    /* JADX INFO: renamed from: LL1IL.IL1Iii$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements DialogInterface.OnDismissListener {
        public iILLL1() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            IL1Iii.m2169IL(IL1Iii.this);
        }
    }

    /* JADX INFO: renamed from: LL1IL.IL1Iii$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements View.OnTouchListener {
        public lLi1LL() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                IL1Iii.this.m2178lLi1LL();
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public abstract boolean mo2170ILl();

    public final void I11li1() {
        Dialog dialog = this.f1518li11;
        if (dialog != null) {
            dialog.show();
        }
    }

    public final Animation ILL() {
        return AnimationUtils.loadAnimation(this.f1516ill, p153lIII.I1I.IL1Iii(this.f1510ILLIi, false));
    }

    public void Ilil() {
        if (this.f1513LlIl != null) {
            Dialog dialog = new Dialog(this.f1516ill, R$style.custom_dialog2);
            this.f1518li11 = dialog;
            dialog.setCancelable(this.f1509IIiI.f20956ILLIi);
            this.f1518li11.setContentView(this.f1513LlIl);
            Window window = this.f1518li11.getWindow();
            if (window != null) {
                window.setWindowAnimations(R$style.picker_view_scale_anim);
                window.setGravity(17);
            }
            this.f1518li11.setOnDismissListener(new iILLL1());
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m2171IiL() {
        this.f1509IIiI.f20976lIII.post(new I1I());
    }

    public final void LlLI1(View view) {
        this.f1509IIiI.f20976lIII.addView(view);
        if (this.f22690i1) {
            this.f1519.startAnimation(this.f1514iI1iI);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public View m2173L11I(int i) {
        return this.f1519.findViewById(i);
    }

    public IL1Iii iIi1(boolean z) {
        ViewGroup viewGroup = this.f1511L11;
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(R$id.outmost_container);
            if (z) {
                viewFindViewById.setOnTouchListener(this.f1512LIl);
                return this;
            }
            viewFindViewById.setOnTouchListener(null);
        }
        return this;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2174iILLL1() {
        Dialog dialog = this.f1518li11;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m2175lIiI() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1516ill);
        if (mo2170ILl()) {
            ViewGroup viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R$layout.layout_basepickerview, (ViewGroup) null, false);
            this.f1513LlIl = viewGroup;
            viewGroup.setBackgroundColor(0);
            ViewGroup viewGroup2 = (ViewGroup) this.f1513LlIl.findViewById(R$id.content_container);
            this.f1519 = viewGroup2;
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            viewGroup2.setLayoutParams(layoutParams);
            Ilil();
            this.f1513LlIl.setOnClickListener(new ViewOnClickListenerC0053IL1Iii());
        } else {
            p2851.IL1Iii iL1Iii = this.f1509IIiI;
            if (iL1Iii.f20976lIII == null) {
                iL1Iii.f20976lIII = (ViewGroup) ((Activity) this.f1516ill).getWindow().getDecorView();
            }
            ViewGroup viewGroup3 = (ViewGroup) layoutInflaterFrom.inflate(R$layout.layout_basepickerview, this.f1509IIiI.f20976lIII, false);
            this.f1511L11 = viewGroup3;
            viewGroup3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            int i = this.f1509IIiI.f34489LLL;
            if (i != -1) {
                this.f1511L11.setBackgroundColor(i);
            }
            ViewGroup viewGroup4 = (ViewGroup) this.f1511L11.findViewById(R$id.content_container);
            this.f1519 = viewGroup4;
            viewGroup4.setLayoutParams(layoutParams);
        }
        m2176lIlii(true);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m2177llL1ii() {
        Dialog dialog = this.f1518li11;
        if (dialog != null) {
            dialog.setCancelable(this.f1509IIiI.f20956ILLIi);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Animation m2179il() {
        return AnimationUtils.loadAnimation(this.f1516ill, p153lIII.I1I.IL1Iii(this.f1510ILLIi, true));
    }

    public IL1Iii(Context context) {
        this.f1516ill = context;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ p080LlLLL.ILil m2169IL(IL1Iii iL1Iii) {
        iL1Iii.getClass();
        return null;
    }

    public boolean Lil() {
        if (mo2170ILl()) {
            return false;
        }
        if (this.f1511L11.getParent() == null && !this.f1508I1L11L) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m2172Ll1() {
        this.f1514iI1iI = m2179il();
        this.f22689LLL = ILL();
    }

    public void iIlLiL() {
        if (mo2170ILl()) {
            I11li1();
        } else {
            if (Lil()) {
                return;
            }
            this.f1508I1L11L = true;
            LlLI1(this.f1511L11);
            this.f1511L11.requestFocus();
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m2176lIlii(boolean z) {
        ViewGroup viewGroup;
        if (mo2170ILl()) {
            viewGroup = this.f1513LlIl;
        } else {
            viewGroup = this.f1511L11;
        }
        viewGroup.setFocusable(z);
        viewGroup.setFocusableInTouchMode(z);
        if (z) {
            viewGroup.setOnKeyListener(this.f1515ili11);
        } else {
            viewGroup.setOnKeyListener(null);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2178lLi1LL() {
        if (mo2170ILl()) {
            m2174iILLL1();
            return;
        }
        if (this.f1517lliiI1) {
            return;
        }
        if (this.f22690i1) {
            this.f22689LLL.setAnimationListener(new ILil());
            this.f1519.startAnimation(this.f22689LLL);
        } else {
            m2171IiL();
        }
        this.f1517lliiI1 = true;
    }
}
