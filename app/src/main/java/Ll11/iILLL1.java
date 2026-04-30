package Ll11;

import android.R;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.gyf.immersionbar.BarHide;

/* JADX INFO: renamed from: Ll11.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iILLL1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f1995I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public View f1996IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f1997ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public View f1998L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f23121LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View f1999LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f2000iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IiL f2001ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f2002lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f2003li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Window f2004;

    public void I1I(int i) {
        this.f2004.setSoftInputMode(i);
        if (this.f2003li11) {
            return;
        }
        this.f1998L11.getViewTreeObserver().addOnGlobalLayoutListener(this);
        this.f2003li11 = true;
    }

    public void IL1Iii() {
        if (this.f2003li11) {
            this.f1998L11.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f2003li11 = false;
        }
    }

    public void ILil() {
        if (this.f2003li11) {
            if (this.f1996IIiI != null) {
                this.f1999LlIl.setPadding(this.f2002lliiI1, this.f23121LLL, this.f2000iI1iI, this.f1995I1L11L);
            } else {
                this.f1999LlIl.setPadding(this.f2001ill.I11li1(), this.f2001ill.I11L(), this.f2001ill.m2450lL(), this.f2001ill.iIlLiL());
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        IiL iiL = this.f2001ill;
        if (iiL == null || iiL.m2445lIlii() == null || !this.f2001ill.m2445lIlii().f23096LiL1) {
            return;
        }
        IL1Iii iL1IiiM2446llL1ii = this.f2001ill.m2446llL1ii();
        int iM2408IL = iL1IiiM2446llL1ii.m2410Ll1() ? iL1IiiM2446llL1ii.m2408IL() : iL1IiiM2446llL1ii.m2413lLi1LL();
        Rect rect = new Rect();
        this.f1998L11.getWindowVisibleDisplayFrame(rect);
        int height = this.f1999LlIl.getHeight() - rect.bottom;
        if (height != this.f1997ILLIi) {
            this.f1997ILLIi = height;
            int i = 0;
            int i2 = 1;
            if (IiL.m2417IL(this.f2004.getDecorView().findViewById(R.id.content))) {
                if (height - iM2408IL > iM2408IL) {
                    i = i2;
                }
            } else if (this.f1996IIiI != null) {
                if (this.f2001ill.m2445lIlii().f23093LI11) {
                    height += this.f2001ill.Lil() + iL1IiiM2446llL1ii.m2411L11I();
                }
                if (this.f2001ill.m2445lIlii().f23102l1Lll) {
                    height += iL1IiiM2446llL1ii.m2411L11I();
                }
                if (height > iM2408IL) {
                    i = height + this.f1995I1L11L;
                } else {
                    i2 = 0;
                }
                this.f1999LlIl.setPadding(this.f2002lliiI1, this.f23121LLL, this.f2000iI1iI, i);
                i = i2;
            } else {
                int iIIlLiL = this.f2001ill.iIlLiL();
                int i3 = height - iM2408IL;
                if (i3 > iM2408IL) {
                    iIIlLiL = i3 + iM2408IL;
                    i = 1;
                }
                this.f1999LlIl.setPadding(this.f2001ill.I11li1(), this.f2001ill.I11L(), this.f2001ill.m2450lL(), iIIlLiL);
            }
            this.f2001ill.m2445lIlii().getClass();
            if (i != 0 || this.f2001ill.m2445lIlii().f1947ILLIi == BarHide.FLAG_SHOW_BAR) {
                return;
            }
            this.f2001ill.m2432LlIl();
        }
    }

    public iILLL1(IiL iiL) {
        this.f2002lliiI1 = 0;
        this.f23121LLL = 0;
        this.f2000iI1iI = 0;
        this.f1995I1L11L = 0;
        this.f2001ill = iiL;
        Window windowM2436LlLLL = iiL.m2436LlLLL();
        this.f2004 = windowM2436LlLLL;
        View decorView = windowM2436LlLLL.getDecorView();
        this.f1998L11 = decorView;
        FrameLayout frameLayout = (FrameLayout) decorView.findViewById(R.id.content);
        if (iiL.m2442l1IIi1()) {
            Fragment fragmentM24531 = iiL.m24531();
            if (fragmentM24531 != null) {
                this.f1996IIiI = fragmentM24531.getView();
            } else {
                android.app.Fragment fragmentIIi1 = iiL.iIi1();
                if (fragmentIIi1 != null) {
                    this.f1996IIiI = fragmentIIi1.getView();
                }
            }
        } else {
            View childAt = frameLayout.getChildAt(0);
            this.f1996IIiI = childAt;
            if (childAt != null && (childAt instanceof DrawerLayout)) {
                this.f1996IIiI = ((DrawerLayout) childAt).getChildAt(0);
            }
        }
        View view = this.f1996IIiI;
        if (view != null) {
            this.f2002lliiI1 = view.getPaddingLeft();
            this.f23121LLL = this.f1996IIiI.getPaddingTop();
            this.f2000iI1iI = this.f1996IIiI.getPaddingRight();
            this.f1995I1L11L = this.f1996IIiI.getPaddingBottom();
        }
        View view2 = this.f1996IIiI;
        this.f1999LlIl = view2 != null ? view2 : frameLayout;
    }
}
