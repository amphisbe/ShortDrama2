package Ll11;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.media3.common.C;
import androidx.mediarouter.media.MediaRouter;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.R$id;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Ll11.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IiL implements L11I {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f23106I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public int f23107I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f1969I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Window f1970IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f1971ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public iILLL1 f1972I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Fragment f1973L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f23108L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f1974LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ViewGroup f23109LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Dialog f1975LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f1976LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Ll11.ILil f23110i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f23111iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public IiL f1977iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f23112iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f1978iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public Map f1979iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public Ll11.IL1Iii f1980ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public int f23113ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f1981ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public int f23114l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public int f23115lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public ViewGroup f1982lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f1983li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f1984i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public androidx.fragment.app.Fragment f1985;

    /* JADX INFO: renamed from: Ll11.I丨iL$IL1Iii */
    public static class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ int f1986L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ Integer f1987LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewGroup.LayoutParams f1988ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ View f1989;

        public IL1Iii(ViewGroup.LayoutParams layoutParams, View view, int i, Integer num) {
            this.f1988ill = layoutParams;
            this.f1989 = view;
            this.f1986L11 = i;
            this.f1987LlIl = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1988ill.height = (this.f1989.getHeight() + this.f1986L11) - this.f1987LlIl.intValue();
            View view = this.f1989;
            view.setPadding(view.getPaddingLeft(), (this.f1989.getPaddingTop() + this.f1986L11) - this.f1987LlIl.intValue(), this.f1989.getPaddingRight(), this.f1989.getPaddingBottom());
            this.f1989.setLayoutParams(this.f1988ill);
        }
    }

    public IiL(Activity activity) {
        this.f1969I1L11L = false;
        this.f1971ILLIi = false;
        this.f1983li11 = false;
        this.f23112iIilII1 = false;
        this.f1974LIl = 0;
        this.f23111iI = 0;
        this.f1976LlLiLL = 0;
        this.f1972I = null;
        this.f1979iiIIi11 = new HashMap();
        this.f1978iILilI = 0;
        this.f23106I1 = false;
        this.f1984i11i = false;
        this.f23108L1iI1 = false;
        this.f23115lL = 0;
        this.f23114l1Lll = 0;
        this.f23107I1IILIIL = 0;
        this.f23113ill1LI1l = 0;
        this.f1969I1L11L = true;
        this.f1981ill = activity;
        m2451(activity.getWindow());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m2417IL(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (((childAt instanceof DrawerLayout) && m2417IL(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2438iILLL1() {
        int iM2422l = this.f23110i1.f1962lIIiIlL ? m2422l(this.f1981ill) : 0;
        int i = this.f1978iILilI;
        if (i == 1) {
            m2416ILLIi(this.f1981ill, iM2422l, this.f23110i1.f23091I1IILIIL);
        } else if (i == 2) {
            m2420li11(this.f1981ill, iM2422l, this.f23110i1.f23091I1IILIIL);
        } else {
            if (i != 3) {
                return;
            }
            m2415I1L11L(this.f1981ill, iM2422l, this.f23110i1.f23101ill1LI1l);
        }
    }

    /* JADX INFO: renamed from: Ll11.I丨iL$ILil */
    public static /* synthetic */ class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f23116IL1Iii;

        static {
            int[] iArr = new int[BarHide.values().length];
            f23116IL1Iii = iArr;
            try {
                iArr[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23116IL1Iii[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23116IL1Iii[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23116IL1Iii[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static void m2415I1L11L(Activity activity, int i, View... viewArr) {
        if (activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = R$id.immersion_fits_layout_overlap;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, 0);
                    }
                    layoutParams.height = i;
                    view.setLayoutParams(layoutParams);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static void m2416ILLIi(Activity activity, int i, View... viewArr) {
        if (activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = R$id.immersion_fits_layout_overlap;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    }
                    int i3 = layoutParams.height;
                    if (i3 == -2 || i3 == -1) {
                        view.post(new IL1Iii(layoutParams, view, i, num));
                    } else {
                        layoutParams.height = i3 + (i - num.intValue());
                        view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                        view.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static void m2420li11(Activity activity, int i, View... viewArr) {
        if (activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = R$id.immersion_fits_layout_overlap;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (marginLayoutParams.topMargin + i) - num.intValue(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static int m2422l(Activity activity) {
        return new Ll11.IL1Iii(activity).m2411L11I();
    }

    public int I11L() {
        return this.f23114l1Lll;
    }

    public int I11li1() {
        return this.f23115lL;
    }

    public final void I1I() {
        if (this.f1981ill != null) {
            iILLL1 iilll1 = this.f1972I;
            if (iilll1 != null) {
                iilll1.IL1Iii();
                this.f1972I = null;
            }
            lLi1LL.ILil().m2478IL(this);
            ILL.IL1Iii().removeOnNavigationBarListener(this.f23110i1.f1961iILiiLl);
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final int m2423IIiI(int i) {
        return (Build.VERSION.SDK_INT < 26 || !this.f23110i1.f23100iIilII1) ? i : i | 16;
    }

    @Override // Ll11.InterfaceC1289ILl
    public void IL1Iii(boolean z) {
        View viewFindViewById = this.f1982lliiI1.findViewById(IL.f23105ILil);
        if (viewFindViewById != null) {
            this.f1980ili11 = new Ll11.IL1Iii(this.f1981ill);
            int paddingBottom = this.f23109LLL.getPaddingBottom();
            int paddingRight = this.f23109LLL.getPaddingRight();
            if (z) {
                viewFindViewById.setVisibility(0);
                if (!m2417IL(this.f1982lliiI1.findViewById(R.id.content))) {
                    if (this.f1974LIl == 0) {
                        this.f1974LIl = this.f1980ili11.m2408IL();
                    }
                    if (this.f23111iI == 0) {
                        this.f23111iI = this.f1980ili11.m2413lLi1LL();
                    }
                    if (!this.f23110i1.f1945I1L11L) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                        if (this.f1980ili11.m2410Ll1()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.f1974LIl;
                            layoutParams.height = paddingBottom;
                            if (this.f23110i1.f1953iI1iI) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = GravityCompat.END;
                            int i = this.f23111iI;
                            layoutParams.width = i;
                            if (this.f23110i1.f1953iI1iI) {
                                i = 0;
                            }
                            paddingRight = i;
                            paddingBottom = 0;
                        }
                        viewFindViewById.setLayoutParams(layoutParams);
                    }
                }
                m2448lliiI1(0, this.f23109LLL.getPaddingTop(), paddingRight, paddingBottom);
            }
            viewFindViewById.setVisibility(8);
            paddingBottom = 0;
            paddingRight = 0;
            m2448lliiI1(0, this.f23109LLL.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    public final void ILL() {
        if (this.f23110i1.f23093LI11) {
            this.f1984i11i = true;
            this.f23109LLL.post(this);
        } else {
            this.f1984i11i = false;
            m2428L11();
        }
    }

    public final void ILil() {
        int i;
        int i2;
        Ll11.ILil iLil = this.f23110i1;
        if (iLil.f23098i1 && (i2 = iLil.f1959ill) != 0) {
            iI(i2 > -4539718, iLil.f1950LIl);
        }
        Ll11.ILil iLil2 = this.f23110i1;
        if (!iLil2.f1958ili11 || (i = iLil2.f1968) == 0) {
            return;
        }
        m2426IIi(i > -4539718, iLil2.f23099iI);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public IiL m2424ILl(boolean z) {
        this.f23110i1.f1953iI1iI = z;
        return this;
    }

    public final void Ilil() {
        if (this.f1977iI1iI == null) {
            this.f1977iI1iI = m2419iILilI(this.f1981ill);
        }
        IiL iiL = this.f1977iI1iI;
        if (iiL == null || iiL.f23106I1) {
            return;
        }
        iiL.LL1IL();
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final void m2425I() {
        Ll11.IL1Iii iL1Iii = new Ll11.IL1Iii(this.f1981ill);
        this.f1980ili11 = iL1Iii;
        if (!this.f23106I1 || this.f1984i11i) {
            this.f1976LlLiLL = iL1Iii.IL1Iii();
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public IiL m2426IIi(boolean z, float f) {
        this.f23110i1.f23100iIilII1 = z;
        if (z && !m2418L1l()) {
            this.f23110i1.f1963lliiI1 = f;
            return this;
        }
        Ll11.ILil iLil = this.f23110i1;
        iLil.f1963lliiI1 = iLil.f23095LLL;
        return this;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m2427IiL() {
        if (Build.VERSION.SDK_INT < 28 || this.f23106I1) {
            return;
        }
        WindowManager.LayoutParams attributes = this.f1970IIiI.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        this.f1970IIiI.setAttributes(attributes);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final int m2429L111(int i) {
        if (!this.f23106I1) {
            this.f23110i1.f1949L11 = this.f1970IIiI.getNavigationBarColor();
        }
        int i2 = i | 1024;
        Ll11.ILil iLil = this.f23110i1;
        if (iLil.f1953iI1iI && iLil.f23094LL) {
            i2 = i | 1536;
        }
        this.f1970IIiI.clearFlags(67108864);
        if (this.f1980ili11.ILL()) {
            this.f1970IIiI.clearFlags(C.BUFFER_FLAG_FIRST_SAMPLE);
        }
        this.f1970IIiI.addFlags(Integer.MIN_VALUE);
        Ll11.ILil iLil2 = this.f23110i1;
        if (iLil2.f1952LlLiLL) {
            this.f1970IIiI.setStatusBarColor(ColorUtils.blendARGB(iLil2.f1959ill, iLil2.f1948I, iLil2.f1951LlIl));
        } else {
            this.f1970IIiI.setStatusBarColor(ColorUtils.blendARGB(iLil2.f1959ill, 0, iLil2.f1951LlIl));
        }
        Ll11.ILil iLil3 = this.f23110i1;
        if (iLil3.f23094LL) {
            this.f1970IIiI.setNavigationBarColor(ColorUtils.blendARGB(iLil3.f1968, iLil3.f1957iiIIi11, iLil3.f1963lliiI1));
            return i2;
        }
        this.f1970IIiI.setNavigationBarColor(iLil3.f1949L11);
        return i2;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public IiL m2430LIl(int i) {
        this.f23110i1.f1959ill = i;
        return this;
    }

    public void LL1IL() {
        if (this.f23110i1.f19651) {
            m2439iiIIi11();
            m2432LlIl();
            m2435L11I();
            m2447lLi1LL();
            m2433LlLiLL();
            this.f23106I1 = true;
        }
    }

    public int Lil() {
        return this.f1976LlLiLL;
    }

    public Activity LlLI1() {
        return this.f1981ill;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final void m2433LlLiLL() {
        if (this.f23110i1.f1956iILilI.size() != 0) {
            for (Map.Entry entry : this.f23110i1.f1956iILilI.entrySet()) {
                View view = (View) entry.getKey();
                Map map = (Map) entry.getValue();
                Integer numValueOf = Integer.valueOf(this.f23110i1.f1959ill);
                Integer numValueOf2 = Integer.valueOf(this.f23110i1.f1948I);
                for (Map.Entry entry2 : map.entrySet()) {
                    Integer num = (Integer) entry2.getKey();
                    numValueOf2 = (Integer) entry2.getValue();
                    numValueOf = num;
                }
                if (view != null) {
                    if (Math.abs(this.f23110i1.f23090I1 - 0.0f) == 0.0f) {
                        view.setBackgroundColor(ColorUtils.blendARGB(numValueOf.intValue(), numValueOf2.intValue(), this.f23110i1.f1951LlIl));
                    } else {
                        view.setBackgroundColor(ColorUtils.blendARGB(numValueOf.intValue(), numValueOf2.intValue(), this.f23110i1.f23090I1));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m2434Ll1() {
        View viewFindViewById = this.f1982lliiI1.findViewById(IL.f23105ILil);
        Ll11.ILil iLil = this.f23110i1;
        if (!iLil.f23094LL || !iLil.f1960i1I1I1l) {
            lLi1LL.ILil().m2478IL(this);
            viewFindViewById.setVisibility(8);
        } else if (viewFindViewById != null) {
            lLi1LL.ILil().IL1Iii(this);
            lLi1LL.ILil().I1I(this.f1981ill.getApplication());
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public Window m2436LlLLL() {
        return this.f1970IIiI;
    }

    public final void i1() {
        ViewGroup viewGroup = this.f1982lliiI1;
        int i = IL.f23104IL1Iii;
        View viewFindViewById = viewGroup.findViewById(i);
        if (viewFindViewById == null) {
            viewFindViewById = new View(this.f1981ill);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f1980ili11.m2411L11I());
            layoutParams.gravity = 48;
            viewFindViewById.setLayoutParams(layoutParams);
            viewFindViewById.setVisibility(0);
            viewFindViewById.setId(i);
            this.f1982lliiI1.addView(viewFindViewById);
        }
        Ll11.ILil iLil = this.f23110i1;
        if (iLil.f1952LlLiLL) {
            viewFindViewById.setBackgroundColor(ColorUtils.blendARGB(iLil.f1959ill, iLil.f1948I, iLil.f1951LlIl));
        } else {
            viewFindViewById.setBackgroundColor(ColorUtils.blendARGB(iLil.f1959ill, 0, iLil.f1951LlIl));
        }
    }

    public IiL iI(boolean z, float f) {
        this.f23110i1.f1964li11 = z;
        if (z && !m2421iILLl()) {
            this.f23110i1.f1951LlIl = f;
            return this;
        }
        Ll11.ILil iLil = this.f23110i1;
        iLil.f1967i11LL = iLil.f1954iIl1il;
        iLil.f1951LlIl = iLil.f1946IIiI;
        return this;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final int m2437iI1iI(int i) {
        return this.f23110i1.f1964li11 ? i | 8192 : i;
    }

    public Fragment iIi1() {
        return this.f1973L11;
    }

    public final void iIilII1() {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup viewGroup = this.f1982lliiI1;
        int i = IL.f23105ILil;
        View viewFindViewById = viewGroup.findViewById(i);
        if (viewFindViewById == null) {
            viewFindViewById = new View(this.f1981ill);
            viewFindViewById.setId(i);
            this.f1982lliiI1.addView(viewFindViewById);
        }
        if (this.f1980ili11.m2410Ll1()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f1980ili11.m2408IL());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f1980ili11.m2413lLi1LL(), -1);
            layoutParams.gravity = GravityCompat.END;
        }
        viewFindViewById.setLayoutParams(layoutParams);
        Ll11.ILil iLil = this.f23110i1;
        viewFindViewById.setBackgroundColor(ColorUtils.blendARGB(iLil.f1968, iLil.f1957iiIIi11, iLil.f1963lliiI1));
        Ll11.ILil iLil2 = this.f23110i1;
        if (iLil2.f23094LL && iLil2.f1960i1I1I1l && !iLil2.f1945I1L11L) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public int iIlLiL() {
        return this.f23113ill1LI1l;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public IiL m2440ili11(int i) {
        return m2430LIl(ContextCompat.getColor(this.f1981ill, i));
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m2442l1IIi1() {
        return this.f1983li11;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2443lIiI() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.f1982lliiI1
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r0 = m2417IL(r0)
            r1 = 0
            if (r0 == 0) goto L14
            r5.m2448lliiI1(r1, r1, r1, r1)
            return
        L14:
            Ll11.ILil r0 = r5.f23110i1
            boolean r0 = r0.f23102l1Lll
            if (r0 == 0) goto L26
            int r0 = r5.f1978iILilI
            r2 = 4
            if (r0 != r2) goto L26
            Ll11.IL1Iii r0 = r5.f1980ili11
            int r0 = r0.m2411L11I()
            goto L27
        L26:
            r0 = r1
        L27:
            Ll11.ILil r2 = r5.f23110i1
            boolean r2 = r2.f23093LI11
            if (r2 == 0) goto L36
            Ll11.IL1Iii r0 = r5.f1980ili11
            int r0 = r0.m2411L11I()
            int r2 = r5.f1976LlLiLL
            int r0 = r0 + r2
        L36:
            Ll11.IL1Iii r2 = r5.f1980ili11
            boolean r2 = r2.ILL()
            if (r2 == 0) goto L88
            Ll11.ILil r2 = r5.f23110i1
            boolean r3 = r2.f23094LL
            if (r3 == 0) goto L88
            boolean r3 = r2.f1960i1I1I1l
            if (r3 == 0) goto L88
            boolean r2 = r2.f1953iI1iI
            if (r2 != 0) goto L65
            Ll11.IL1Iii r2 = r5.f1980ili11
            boolean r2 = r2.m2410Ll1()
            if (r2 == 0) goto L5d
            Ll11.IL1Iii r2 = r5.f1980ili11
            int r2 = r2.m2408IL()
            r3 = r2
            r2 = r1
            goto L67
        L5d:
            Ll11.IL1Iii r2 = r5.f1980ili11
            int r2 = r2.m2413lLi1LL()
            r3 = r1
            goto L67
        L65:
            r2 = r1
            r3 = r2
        L67:
            Ll11.ILil r4 = r5.f23110i1
            boolean r4 = r4.f1945I1L11L
            if (r4 == 0) goto L79
            Ll11.IL1Iii r4 = r5.f1980ili11
            boolean r4 = r4.m2410Ll1()
            if (r4 == 0) goto L77
            r3 = r1
            goto L8a
        L77:
            r2 = r1
            goto L8a
        L79:
            Ll11.IL1Iii r4 = r5.f1980ili11
            boolean r4 = r4.m2410Ll1()
            if (r4 != 0) goto L8a
            Ll11.IL1Iii r2 = r5.f1980ili11
            int r2 = r2.m2413lLi1LL()
            goto L8a
        L88:
            r2 = r1
            r3 = r2
        L8a:
            r5.m2448lliiI1(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ll11.IiL.m2443lIiI():void");
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final int m2444lIII(int i) {
        int i2 = ILil.f23116IL1Iii[this.f23110i1.f1947ILLIi.ordinal()];
        if (i2 == 1) {
            i |= 518;
        } else if (i2 == 2) {
            i |= 1028;
        } else if (i2 == 3) {
            i |= MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_PROVIDER_REMOVED;
        }
        return i | 4096;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public Ll11.ILil m2445lIlii() {
        return this.f23110i1;
    }

    public boolean llI() {
        return this.f23106I1;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Ll11.IL1Iii m2446llL1ii() {
        if (this.f1980ili11 == null) {
            this.f1980ili11 = new Ll11.IL1Iii(this.f1981ill);
        }
        return this.f1980ili11;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2447lLi1LL() {
        if (!this.f1971ILLIi) {
            if (this.f23110i1.f23096LiL1) {
                if (this.f1972I == null) {
                    this.f1972I = new iILLL1(this);
                }
                this.f1972I.I1I(this.f23110i1.f23097Liil1L1l);
                return;
            } else {
                iILLL1 iilll1 = this.f1972I;
                if (iilll1 != null) {
                    iilll1.ILil();
                    return;
                }
                return;
            }
        }
        IiL iiL = this.f1977iI1iI;
        if (iiL != null) {
            if (iiL.f23110i1.f23096LiL1) {
                if (iiL.f1972I == null) {
                    iiL.f1972I = new iILLL1(iiL);
                }
                IiL iiL2 = this.f1977iI1iI;
                iiL2.f1972I.I1I(iiL2.f23110i1.f23097Liil1L1l);
                return;
            }
            iILLL1 iilll12 = iiL.f1972I;
            if (iilll12 != null) {
                iilll12.ILil();
            }
        }
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m2448lliiI1(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.f23109LLL;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.f23115lL = i;
        this.f23114l1Lll = i2;
        this.f23107I1IILIIL = i3;
        this.f23113ill1LI1l = i4;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int m2450lL() {
        return this.f23107I1IILIIL;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m2451(Window window) {
        this.f1970IIiI = window;
        this.f23110i1 = new Ll11.ILil();
        ViewGroup viewGroup = (ViewGroup) this.f1970IIiI.getDecorView();
        this.f1982lliiI1 = viewGroup;
        this.f23109LLL = (ViewGroup) viewGroup.findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m2452LLlI1() {
        this.f1970IIiI.addFlags(67108864);
        i1();
        if (this.f1980ili11.ILL() || lIiI.m2473L11I()) {
            Ll11.ILil iLil = this.f23110i1;
            if (iLil.f23094LL && iLil.f1960i1I1I1l) {
                this.f1970IIiI.addFlags(C.BUFFER_FLAG_FIRST_SAMPLE);
            } else {
                this.f1970IIiI.clearFlags(C.BUFFER_FLAG_FIRST_SAMPLE);
            }
            if (this.f1974LIl == 0) {
                this.f1974LIl = this.f1980ili11.m2408IL();
            }
            if (this.f23111iI == 0) {
                this.f23111iI = this.f1980ili11.m2413lLi1LL();
            }
            iIilII1();
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public androidx.fragment.app.Fragment m24531() {
        return this.f1985;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m2454() {
        if (this.f1971ILLIi || !this.f23106I1 || this.f23110i1 == null) {
            return;
        }
        if (lIiI.m2473L11I() && this.f23110i1.f1955iI1LI) {
            LL1IL();
        } else if (this.f23110i1.f1947ILLIi != BarHide.FLAG_SHOW_BAR) {
            m2432LlIl();
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static boolean m2418L1l() {
        if (!lIiI.m2475lIiI() && Build.VERSION.SDK_INT < 26) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static IiL m2419iILilI(Activity activity) {
        return llliI().ILil(activity);
    }

    public static Lil llliI() {
        return Lil.Ilil();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static boolean m2421iILLl() {
        if (!lIiI.m2475lIiI()) {
            lIiI.ILL();
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m2428L11() {
        m2425I();
        m2443lIiI();
        if (!this.f1971ILLIi && lIiI.m2473L11I()) {
            m2434Ll1();
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m2431LIll(Configuration configuration) {
        if (!lIiI.m2473L11I()) {
            m2435L11I();
        } else if (this.f23106I1 && !this.f1971ILLIi && this.f23110i1.f1960i1I1I1l) {
            LL1IL();
        } else {
            m2435L11I();
        }
    }

    public final void LLL() {
        if (lIiI.m2475lIiI()) {
            LlLI1.ILil(this.f1970IIiI, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.f23110i1.f1964li11);
            Ll11.ILil iLil = this.f23110i1;
            if (iLil.f23094LL) {
                LlLI1.ILil(this.f1970IIiI, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", iLil.f23100iIilII1);
            }
        }
        if (lIiI.ILL()) {
            Ll11.ILil iLil2 = this.f23110i1;
            int i = iLil2.f1967i11LL;
            if (i != 0) {
                LlLI1.m2458IL(this.f1981ill, i);
            } else {
                LlLI1.Ilil(this.f1981ill, iLil2.f1964li11);
            }
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m2432LlIl() {
        int iM2423IIiI = 256;
        if (!lIiI.m2473L11I()) {
            m2427IiL();
            iM2423IIiI = m2423IIiI(m2437iI1iI(m2429L111(256)));
        } else {
            m2452LLlI1();
        }
        this.f1982lliiI1.setSystemUiVisibility(m2444lIII(iM2423IIiI));
        LLL();
        if (this.f23110i1.f1961iILiiLl != null) {
            ILL.IL1Iii().ILil(this.f1981ill.getApplication());
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2435L11I() {
        if (!lIiI.m2473L11I()) {
            m2449il();
        } else {
            ILL();
        }
        m2438iILLL1();
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final void m2439iiIIi11() {
        ILil();
        m2425I();
        IiL iiL = this.f1977iI1iI;
        if (iiL != null) {
            if (this.f1971ILLIi) {
                iiL.f23110i1 = this.f23110i1;
            }
            if (this.f23112iIilII1 && iiL.f23108L1iI1) {
                iiL.f23110i1.f23096LiL1 = false;
            }
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m2441ill() {
        IiL iiL;
        I1I();
        if (this.f23112iIilII1 && (iiL = this.f1977iI1iI) != null) {
            Ll11.ILil iLil = iiL.f23110i1;
            iLil.f23096LiL1 = iiL.f23108L1iI1;
            if (iLil.f1947ILLIi != BarHide.FLAG_SHOW_BAR) {
                iiL.m2432LlIl();
            }
        }
        this.f23106I1 = false;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2428L11();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m2449il() {
        int iM2411L11I;
        m2425I();
        if (m2417IL(this.f1982lliiI1.findViewById(R.id.content))) {
            m2448lliiI1(0, 0, 0, 0);
            return;
        }
        if (this.f23110i1.f23102l1Lll && this.f1978iILilI == 4) {
            iM2411L11I = this.f1980ili11.m2411L11I();
        } else {
            iM2411L11I = 0;
        }
        if (this.f23110i1.f23093LI11) {
            iM2411L11I = this.f1980ili11.m2411L11I() + this.f1976LlLiLL;
        }
        m2448lliiI1(0, iM2411L11I, 0, 0);
    }

    public IiL(androidx.fragment.app.Fragment fragment) {
        this.f1969I1L11L = false;
        this.f1971ILLIi = false;
        this.f1983li11 = false;
        this.f23112iIilII1 = false;
        this.f1974LIl = 0;
        this.f23111iI = 0;
        this.f1976LlLiLL = 0;
        this.f1972I = null;
        this.f1979iiIIi11 = new HashMap();
        this.f1978iILilI = 0;
        this.f23106I1 = false;
        this.f1984i11i = false;
        this.f23108L1iI1 = false;
        this.f23115lL = 0;
        this.f23114l1Lll = 0;
        this.f23107I1IILIIL = 0;
        this.f23113ill1LI1l = 0;
        this.f1971ILLIi = true;
        this.f1981ill = fragment.getActivity();
        this.f1985 = fragment;
        Ilil();
        m2451(this.f1981ill.getWindow());
    }

    public IiL(Fragment fragment) {
        this.f1969I1L11L = false;
        this.f1971ILLIi = false;
        this.f1983li11 = false;
        this.f23112iIilII1 = false;
        this.f1974LIl = 0;
        this.f23111iI = 0;
        this.f1976LlLiLL = 0;
        this.f1972I = null;
        this.f1979iiIIi11 = new HashMap();
        this.f1978iILilI = 0;
        this.f23106I1 = false;
        this.f1984i11i = false;
        this.f23108L1iI1 = false;
        this.f23115lL = 0;
        this.f23114l1Lll = 0;
        this.f23107I1IILIIL = 0;
        this.f23113ill1LI1l = 0;
        this.f1971ILLIi = true;
        this.f1981ill = fragment.getActivity();
        this.f1973L11 = fragment;
        Ilil();
        m2451(this.f1981ill.getWindow());
    }

    public IiL(DialogFragment dialogFragment) {
        this.f1969I1L11L = false;
        this.f1971ILLIi = false;
        this.f1983li11 = false;
        this.f23112iIilII1 = false;
        this.f1974LIl = 0;
        this.f23111iI = 0;
        this.f1976LlLiLL = 0;
        this.f1972I = null;
        this.f1979iiIIi11 = new HashMap();
        this.f1978iILilI = 0;
        this.f23106I1 = false;
        this.f1984i11i = false;
        this.f23108L1iI1 = false;
        this.f23115lL = 0;
        this.f23114l1Lll = 0;
        this.f23107I1IILIIL = 0;
        this.f23113ill1LI1l = 0;
        this.f23112iIilII1 = true;
        this.f1983li11 = true;
        this.f1981ill = dialogFragment.getActivity();
        this.f1985 = dialogFragment;
        this.f1975LlIl = dialogFragment.getDialog();
        Ilil();
        m2451(this.f1975LlIl.getWindow());
    }

    public IiL(android.app.DialogFragment dialogFragment) {
        this.f1969I1L11L = false;
        this.f1971ILLIi = false;
        this.f1983li11 = false;
        this.f23112iIilII1 = false;
        this.f1974LIl = 0;
        this.f23111iI = 0;
        this.f1976LlLiLL = 0;
        this.f1972I = null;
        this.f1979iiIIi11 = new HashMap();
        this.f1978iILilI = 0;
        this.f23106I1 = false;
        this.f1984i11i = false;
        this.f23108L1iI1 = false;
        this.f23115lL = 0;
        this.f23114l1Lll = 0;
        this.f23107I1IILIIL = 0;
        this.f23113ill1LI1l = 0;
        this.f23112iIilII1 = true;
        this.f1983li11 = true;
        this.f1981ill = dialogFragment.getActivity();
        this.f1973L11 = dialogFragment;
        this.f1975LlIl = dialogFragment.getDialog();
        Ilil();
        m2451(this.f1975LlIl.getWindow());
    }
}
