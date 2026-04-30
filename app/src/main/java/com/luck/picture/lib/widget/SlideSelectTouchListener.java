package com.luck.picture.lib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class SlideSelectTouchListener implements RecyclerView.OnItemTouchListener {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f27658I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f27659IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I1I f27660ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f27661ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f27662Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f8026IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public float f8027IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f27663Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f27664LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public RecyclerView f8028Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f8029L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f8030iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public OverScroller f8031lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f8032lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f8033llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f8034lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f8035il;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int f8037l;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final Runnable f8025ILl = new IL1Iii();

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public int f27665iIi1 = 16;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public int f27666iIlLiL = (int) (Resources.getSystem().getDisplayMetrics().density * 56.0f);

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f27657I11li1 = 0;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f8036lL = 0;

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public boolean f27656I11L = true;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public boolean f27667llliI = true;

    public interface I1I {
        void ILil(int i, int i2, boolean z);
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SlideSelectTouchListener.this.f8031lIiI == null || !SlideSelectTouchListener.this.f8031lIiI.computeScrollOffset()) {
                return;
            }
            SlideSelectTouchListener slideSelectTouchListener = SlideSelectTouchListener.this;
            slideSelectTouchListener.m7303Ll1(slideSelectTouchListener.f8034lLi1LL);
            ViewCompat.postOnAnimation(SlideSelectTouchListener.this.f8028Ll1, SlideSelectTouchListener.this.f8025ILl);
        }
    }

    public interface ILil extends I1I {
        void I1I(int i);

        void IL1Iii(int i);
    }

    public final void ILL() {
        m7306lIiI(false);
        I1I i1i = this.f27660ILL;
        if (i1i != null && (i1i instanceof ILil)) {
            ((ILil) i1i).I1I(this.f27658I1I);
        }
        this.f27661ILil = -1;
        this.f27658I1I = -1;
        this.f8029L11I = -1;
        this.f8035il = -1;
        this.f8026IL = false;
        this.f27662Ilil = false;
        this.f8030iILLL1 = Float.MIN_VALUE;
        this.f8027IiL = Float.MIN_VALUE;
        m7308llL1ii();
    }

    public void LlLI1(int i) {
        m7306lIiI(true);
        this.f27661ILil = i;
        this.f27658I1I = i;
        this.f8029L11I = i;
        this.f8035il = i;
        I1I i1i = this.f27660ILL;
        if (i1i == null || !(i1i instanceof ILil)) {
            return;
        }
        ((ILil) i1i).IL1Iii(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public SlideSelectTouchListener m7301ILl(int i) {
        this.f8037l = i;
        return this;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m7302IiL(Context context) {
        if (this.f8031lIiI == null) {
            this.f8031lIiI = new OverScroller(context, new LinearInterpolator());
        }
    }

    public void Lil() {
        RecyclerView recyclerView = this.f8028Ll1;
        if (recyclerView == null) {
            return;
        }
        m7302IiL(recyclerView.getContext());
        if (this.f8031lIiI.isFinished()) {
            this.f8028Ll1.removeCallbacks(this.f8025ILl);
            OverScroller overScroller = this.f8031lIiI;
            overScroller.startScroll(0, overScroller.getCurrY(), 0, 5000, 100000);
            ViewCompat.postOnAnimation(this.f8028Ll1, this.f8025ILl);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m7303Ll1(int i) {
        this.f8028Ll1.scrollBy(0, i > 0 ? Math.min(i, this.f27665iIi1) : Math.max(i, -this.f27665iIi1));
        float f = this.f8030iILLL1;
        if (f != Float.MIN_VALUE) {
            float f2 = this.f8027IiL;
            if (f2 != Float.MIN_VALUE) {
                m7309lLi1LL(this.f8028Ll1, f, f2);
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m7304L11I() {
        int i;
        int i2;
        if (this.f27660ILL == null || (i = this.f27661ILil) == -1 || (i2 = this.f27658I1I) == -1) {
            return;
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(this.f27661ILil, this.f27658I1I);
        if (iMin < 0) {
            return;
        }
        int i3 = this.f8029L11I;
        if (i3 != -1 && this.f8035il != -1) {
            if (iMin > i3) {
                this.f27660ILL.ILil(i3, iMin - 1, false);
            } else if (iMin < i3) {
                this.f27660ILL.ILil(iMin, i3 - 1, true);
            }
            int i4 = this.f8035il;
            if (iMax > i4) {
                this.f27660ILL.ILil(i4 + 1, iMax, true);
            } else if (iMax < i4) {
                this.f27660ILL.ILil(iMax + 1, i4, false);
            }
        } else if (iMax - iMin == 1) {
            this.f27660ILL.ILil(iMin, iMin, true);
        } else {
            this.f27660ILL.ILil(iMin, iMax, true);
        }
        this.f8029L11I = iMin;
        this.f8035il = iMax;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m7306lIiI(boolean z) {
        this.f27659IL1Iii = z;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public SlideSelectTouchListener m7307lIlii(I1I i1i) {
        this.f27660ILL = i1i;
        return this;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m7308llL1ii() {
        try {
            OverScroller overScroller = this.f8031lIiI;
            if (overScroller == null || overScroller.isFinished()) {
                return;
            }
            this.f8028Ll1.removeCallbacks(this.f8025ILl);
            this.f8031lIiI.abortAnimation();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (!this.f27659IL1Iii || recyclerView.getAdapter() == null || recyclerView.getAdapter().getItemCount() == 0) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0 || action == 5) {
            ILL();
        }
        this.f8028Ll1 = recyclerView;
        int height = recyclerView.getHeight();
        int i = this.f27657I11li1;
        this.f27663Lil = i;
        int i2 = this.f27666iIlLiL;
        this.f27664LlLI1 = i + i2;
        int i3 = this.f8036lL;
        this.f8033llL1ii = (height + i3) - i2;
        this.f8032lIlii = height + i3;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (!this.f27659IL1Iii) {
            ILL();
            return;
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                if (!this.f8026IL && !this.f27662Ilil) {
                    m7305iILLL1(recyclerView, motionEvent);
                }
                m7310il(motionEvent);
                return;
            }
            if (action != 3 && action != 6) {
                return;
            }
        }
        ILL();
    }

    public SlideSelectTouchListener() {
        ILL();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m7305iILLL1(RecyclerView recyclerView, MotionEvent motionEvent) {
        m7309lLi1LL(recyclerView, motionEvent.getX(), motionEvent.getY());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m7309lLi1LL(RecyclerView recyclerView, float f, float f2) {
        int childAdapterPosition;
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(f, f2);
        if (viewFindChildViewUnder != null && (childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindChildViewUnder) - this.f8037l) != -1 && this.f27658I1I != childAdapterPosition) {
            this.f27658I1I = childAdapterPosition;
            m7304L11I();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m7310il(MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        int i = this.f27663Lil;
        if (y >= i && y <= this.f27664LlLI1) {
            this.f8030iILLL1 = motionEvent.getX();
            this.f8027IiL = motionEvent.getY();
            int i2 = this.f27664LlLI1;
            int i3 = this.f27663Lil;
            this.f8034lLi1LL = (int) (this.f27665iIi1 * (((i2 - i3) - (y - i3)) / (i2 - i3)) * (-1.0f));
            if (!this.f8026IL) {
                this.f8026IL = true;
                Lil();
                return;
            }
            return;
        }
        if (this.f27656I11L && y < i) {
            this.f8030iILLL1 = motionEvent.getX();
            this.f8027IiL = motionEvent.getY();
            this.f8034lLi1LL = this.f27665iIi1 * (-1);
            if (!this.f8026IL) {
                this.f8026IL = true;
                Lil();
                return;
            }
            return;
        }
        if (y >= this.f8033llL1ii && y <= this.f8032lIlii) {
            this.f8030iILLL1 = motionEvent.getX();
            this.f8027IiL = motionEvent.getY();
            float f = y;
            int i4 = this.f8033llL1ii;
            this.f8034lLi1LL = (int) (this.f27665iIi1 * ((f - i4) / (this.f8032lIlii - i4)));
            if (!this.f27662Ilil) {
                this.f27662Ilil = true;
                Lil();
                return;
            }
            return;
        }
        if (this.f27667llliI && y > this.f8032lIlii) {
            this.f8030iILLL1 = motionEvent.getX();
            this.f8027IiL = motionEvent.getY();
            this.f8034lLi1LL = this.f27665iIi1;
            if (!this.f8026IL) {
                this.f8026IL = true;
                Lil();
                return;
            }
            return;
        }
        this.f27662Ilil = false;
        this.f8026IL = false;
        this.f8030iILLL1 = Float.MIN_VALUE;
        this.f8027IiL = Float.MIN_VALUE;
        m7308llL1ii();
    }
}
