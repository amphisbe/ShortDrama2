package iIilII1;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: iIilII1.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class Ll1 extends iIilII1.IL1Iii {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static boolean f29993LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static int f15230iI1iI = R$id.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f15231IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final IL1Iii f15232L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View.OnAttachStateChangeListener f15233LlIl;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f15234lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final View f15235;

    /* JADX INFO: renamed from: iIilII1.Ll丨1$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static Integer f29994Ilil;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f29995I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final View f29996IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final List f29997ILil = new ArrayList();

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ViewTreeObserverOnPreDrawListenerC1042IL1Iii f15236IL;

        /* JADX INFO: renamed from: iIilII1.Ll丨1$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC1042IL1Iii implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final WeakReference f15237ill;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Log.isLoggable("ViewTarget", 2);
                IL1Iii iL1Iii = (IL1Iii) this.f15237ill.get();
                if (iL1Iii == null) {
                    return true;
                }
                iL1Iii.IL1Iii();
                return true;
            }

            public ViewTreeObserverOnPreDrawListenerC1042IL1Iii(IL1Iii iL1Iii) {
                this.f15237ill = new WeakReference(iL1Iii);
            }
        }

        public static int I1I(Context context) {
            if (f29994Ilil == null) {
                Display defaultDisplay = ((WindowManager) p048LIl.ILL.m2054IL((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f29994Ilil = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f29994Ilil.intValue();
        }

        public void IL1Iii() {
            if (this.f29997ILil.isEmpty()) {
                return;
            }
            int iM10152iILLL1 = m10152iILLL1();
            int iM10153lLi1LL = m10153lLi1LL();
            if (m10151L11I(iM10152iILLL1, iM10153lLi1LL)) {
                m10154il(iM10152iILLL1, iM10153lLi1LL);
                ILil();
            }
        }

        public void ILL(InterfaceC3360il interfaceC3360il) {
            this.f29997ILil.remove(interfaceC3360il);
        }

        public void ILil() {
            ViewTreeObserver viewTreeObserver = this.f29996IL1Iii.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f15236IL);
            }
            this.f15236IL = null;
            this.f29997ILil.clear();
        }

        public final int Ilil(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f29995I1I && this.f29996IL1Iii.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f29996IL1Iii.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            Log.isLoggable("ViewTarget", 4);
            return I1I(this.f29996IL1Iii.getContext());
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final boolean m10150IiL(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final int m10152iILLL1() {
            int paddingLeft = this.f29996IL1Iii.getPaddingLeft() + this.f29996IL1Iii.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f29996IL1Iii.getLayoutParams();
            return Ilil(this.f29996IL1Iii.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int m10153lLi1LL() {
            int paddingTop = this.f29996IL1Iii.getPaddingTop() + this.f29996IL1Iii.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f29996IL1Iii.getLayoutParams();
            return Ilil(this.f29996IL1Iii.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void m10154il(int i, int i2) {
            Iterator it = new ArrayList(this.f29997ILil).iterator();
            while (it.hasNext()) {
                ((InterfaceC3360il) it.next()).mo10157IL(i, i2);
            }
        }

        public IL1Iii(View view) {
            this.f29996IL1Iii = view;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m10149IL(InterfaceC3360il interfaceC3360il) {
            int iM10152iILLL1 = m10152iILLL1();
            int iM10153lLi1LL = m10153lLi1LL();
            if (m10151L11I(iM10152iILLL1, iM10153lLi1LL)) {
                interfaceC3360il.mo10157IL(iM10152iILLL1, iM10153lLi1LL);
                return;
            }
            if (!this.f29997ILil.contains(interfaceC3360il)) {
                this.f29997ILil.add(interfaceC3360il);
            }
            if (this.f15236IL == null) {
                ViewTreeObserver viewTreeObserver = this.f29996IL1Iii.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC1042IL1Iii viewTreeObserverOnPreDrawListenerC1042IL1Iii = new ViewTreeObserverOnPreDrawListenerC1042IL1Iii(this);
                this.f15236IL = viewTreeObserverOnPreDrawListenerC1042IL1Iii;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1042IL1Iii);
            }
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final boolean m10151L11I(int i, int i2) {
            if (m10150IiL(i) && m10150IiL(i2)) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m10148IL(Object obj) {
        f29993LLL = true;
        this.f15235.setTag(f15230iI1iI, obj);
    }

    public final void I1I() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f15233LlIl;
        if (onAttachStateChangeListener == null || !this.f15234lliiI1) {
            return;
        }
        this.f15235.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f15234lliiI1 = false;
    }

    public final Object IL1Iii() {
        return this.f15235.getTag(f15230iI1iI);
    }

    public final void ILil() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f15233LlIl;
        if (onAttachStateChangeListener == null || this.f15234lliiI1) {
            return;
        }
        this.f15235.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f15234lliiI1 = true;
    }

    @Override // iIilII1.ILL
    public void getSize(InterfaceC3360il interfaceC3360il) {
        this.f15232L11.m10149IL(interfaceC3360il);
    }

    @Override // iIilII1.ILL
    public void removeCallback(InterfaceC3360il interfaceC3360il) {
        this.f15232L11.ILL(interfaceC3360il);
    }

    public String toString() {
        return "Target for: " + this.f15235;
    }

    public Ll1(View view) {
        this.f15235 = (View) p048LIl.ILL.m2054IL(view);
        this.f15232L11 = new IL1Iii(view);
    }

    @Override // iIilII1.IL1Iii, iIilII1.ILL
    public p184li11.ILil getRequest() {
        Object objIL1Iii = IL1Iii();
        if (objIL1Iii != null) {
            if (objIL1Iii instanceof p184li11.ILil) {
                return (p184li11.ILil) objIL1Iii;
            }
            throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // iIilII1.IL1Iii, iIilII1.ILL
    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        this.f15232L11.ILil();
        if (!this.f15231IIiI) {
            I1I();
        }
    }

    @Override // iIilII1.IL1Iii, iIilII1.ILL
    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        ILil();
    }

    @Override // iIilII1.IL1Iii, iIilII1.ILL
    public void setRequest(p184li11.ILil iLil) {
        m10148IL(iLil);
    }
}
