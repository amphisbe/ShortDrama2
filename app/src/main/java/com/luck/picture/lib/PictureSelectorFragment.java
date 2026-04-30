package com.luck.picture.lib;

import III.IL1Iii;
import LIIiL.iIlLiL;
import LliLiLl.InterfaceC1302il;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.animators.AlphaInAnimationAdapter;
import com.luck.picture.lib.animators.SlideInBottomAnimationAdapter;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.decoration.GridSpacingItemDecoration;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.widget.BottomNavBar;
import com.luck.picture.lib.widget.CompleteSelectView;
import com.luck.picture.lib.widget.IL1Iii;
import com.luck.picture.lib.widget.RecyclerPreloadView;
import com.luck.picture.lib.widget.SlideSelectTouchListener;
import com.luck.picture.lib.widget.TitleBar;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class PictureSelectorFragment extends PictureCommonFragment implements InterfaceC1302il {

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static final String f27501I1IILIIL = "PictureSelectorFragment";

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final Object f27502ill1LI1l = new Object();

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static int f7772lIIiIlL = 135;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f27503I1;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public int f7773I;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public PictureImageGridAdapter f27504L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public CompleteSelectView f7774LIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public TitleBar f27505i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public TextView f27506iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public TextView f27507iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean f7776iILilI;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public BottomNavBar f7778ili11;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public SlideSelectTouchListener f27508l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public III.IL1Iii f27509lL;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public RecyclerPreloadView f7779li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f7780i11i;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public long f7775LlLiLL = 0;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f7777iiIIi11 = -1;

    public class I1I implements LliLiLl.lLi1LL {
        public I1I() {
        }

        @Override // LliLiLl.lLi1LL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onComplete(LocalMediaFolder localMediaFolder) {
            PictureSelectorFragment.this.LLii1I(localMediaFolder);
        }
    }

    public class IL1Iii implements LliLiLl.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ boolean f27511IL1Iii;

        public IL1Iii(boolean z) {
            this.f27511IL1Iii = z;
        }

        @Override // LliLiLl.iILLL1
        public void IL1Iii(List list) {
            PictureSelectorFragment.this.m7034IiL(this.f27511IL1Iii, list);
        }
    }

    public class ILL implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f7781ill;

        public ILL(ArrayList arrayList) {
            this.f7781ill = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorFragment.this.I1i(this.f7781ill);
        }
    }

    public class ILil extends LliLiLl.IiL {
        public ILil() {
        }

        @Override // LliLiLl.IiL
        public void IL1Iii(ArrayList arrayList, boolean z) {
            PictureSelectorFragment.this.m7019IlILil(arrayList, z);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class ViewOnClickListenerC2523ILl implements View.OnClickListener {
        public ViewOnClickListenerC2523ILl() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PictureSelectorFragment.this.f7920LlIl.f704 && PictureSelectorFragment.this.f7920LlIl.m1107iILLL1() == 0) {
                PictureSelectorFragment.this.mo7080ili11();
            } else {
                PictureSelectorFragment.this.m7171L111();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$I丨L, reason: invalid class name */
    public class IL implements Runnable {
        public IL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorFragment.this.f7779li11.scrollToPosition(PictureSelectorFragment.this.f7777iiIIi11);
            PictureSelectorFragment.this.f7779li11.setLastVisiblePosition(PictureSelectorFragment.this.f7777iiIIi11);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$I丨iL, reason: invalid class name */
    public class IiL implements LliLiLl.ILL {
        @Override // LliLiLl.ILL
        public void onScrollStateChanged(int i) {
            if (i == 1) {
                PictureSelectorFragment.this.I1II();
            } else if (i == 0) {
                PictureSelectorFragment.this.l1ILIl();
            }
        }

        public IiL() {
        }

        @Override // LliLiLl.ILL
        public void IL1Iii(int i, int i2) {
            PictureSelectorFragment.this.m7030llL1();
        }
    }

    public class Lil extends TitleBar.IL1Iii {
        public Lil() {
        }

        @Override // com.luck.picture.lib.widget.TitleBar.IL1Iii
        public void I1I() {
            if (PictureSelectorFragment.this.f7920LlIl.f21867L1iI1) {
                if (SystemClock.uptimeMillis() - PictureSelectorFragment.this.f7775LlLiLL < 500 && PictureSelectorFragment.this.f27504L1iI1.getItemCount() > 0) {
                    PictureSelectorFragment.this.f7779li11.scrollToPosition(0);
                } else {
                    PictureSelectorFragment.this.f7775LlLiLL = SystemClock.uptimeMillis();
                }
            }
        }

        @Override // com.luck.picture.lib.widget.TitleBar.IL1Iii
        public void IL1Iii() {
            if (PictureSelectorFragment.this.f27509lL.isShowing()) {
                PictureSelectorFragment.this.f27509lL.dismiss();
            } else {
                PictureSelectorFragment.this.mo7074LlLiLL();
            }
        }

        @Override // com.luck.picture.lib.widget.TitleBar.IL1Iii
        public void ILil(View view) {
            PictureSelectorFragment.this.f27509lL.showAsDropDown(view);
        }
    }

    public class LlLI1 implements IL1Iii.IL {
        public LlLI1() {
        }

        @Override // III.IL1Iii.IL
        public void IL1Iii() {
            if (PictureSelectorFragment.this.f7920LlIl.f695i11LL) {
                return;
            }
            LIIiL.ILil.IL1Iii(PictureSelectorFragment.this.f27505i1.getImageArrow(), true);
        }

        @Override // III.IL1Iii.IL
        public void ILil() {
            if (PictureSelectorFragment.this.f7920LlIl.f695i11LL) {
                return;
            }
            LIIiL.ILil.IL1Iii(PictureSelectorFragment.this.f27505i1.getImageArrow(), false);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$Ll丨1, reason: invalid class name */
    public class Ll1 implements Runnable {
        public Ll1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorFragment.this.I1LilL();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements IL1Iii.InterfaceC0506IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ HashSet f27517IL1Iii;

        @Override // com.luck.picture.lib.widget.IL1Iii.InterfaceC0506IL1Iii
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public HashSet getSelection() {
            for (int i = 0; i < PictureSelectorFragment.this.f7920LlIl.m1107iILLL1(); i++) {
                this.f27517IL1Iii.add(Integer.valueOf(((LocalMedia) PictureSelectorFragment.this.f7920LlIl.m1105IiL().get(i)).f27638i1));
            }
            return this.f27517IL1Iii;
        }

        public L11I(HashSet hashSet) {
            this.f27517IL1Iii = hashSet;
        }

        @Override // com.luck.picture.lib.widget.IL1Iii.InterfaceC0506IL1Iii
        public void IL1Iii(int i, int i2, boolean z, boolean z2) {
            ArrayList arrayListI1I = PictureSelectorFragment.this.f27504L1iI1.I1I();
            if (arrayListI1I.size() == 0 || i > arrayListI1I.size()) {
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayListI1I.get(i);
            PictureSelectorFragment pictureSelectorFragment = PictureSelectorFragment.this;
            PictureSelectorFragment.this.f27508l1Lll.m7306lIiI(pictureSelectorFragment.m7188lIlii(localMedia, pictureSelectorFragment.f7920LlIl.m1105IiL().contains(localMedia)) != -1);
        }
    }

    public class iIi1 extends BottomNavBar.ILil {
        public iIi1() {
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.ILil
        public void IL1Iii() {
            PictureSelectorFragment.this.m7179iI1LI();
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.ILil
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void mo7037IL() {
            PictureSelectorFragment.this.m7028lIiILl1(0, true);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements LliLiLl.Ll1 {
        public iILLL1() {
        }

        @Override // LliLiLl.Ll1
        public void IL1Iii() {
            PictureSelectorFragment.this.f7920LlIl.getClass();
        }

        @Override // LliLiLl.Ll1
        public void ILil() {
            PictureSelectorFragment.this.f7920LlIl.getClass();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$lIi丨I, reason: invalid class name */
    public class lIiI extends LliLiLl.IiL {
        public lIiI() {
        }

        @Override // LliLiLl.IiL
        public void IL1Iii(ArrayList arrayList, boolean z) {
            PictureSelectorFragment.this.Ili(arrayList, z);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$lI丨lii, reason: invalid class name */
    public class lIlii implements LliLiLl.IL1Iii {

        /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$lI丨lii$IL1Iii */
        public class IL1Iii extends LliLiLl.IiL {
            public IL1Iii() {
            }

            @Override // LliLiLl.IiL
            public void IL1Iii(ArrayList arrayList, boolean z) {
                PictureSelectorFragment.this.LIIIiI(arrayList, z);
            }
        }

        public lIlii() {
        }

        @Override // LliLiLl.IL1Iii
        public void IL1Iii(int i, LocalMediaFolder localMediaFolder) {
            PictureSelectorFragment pictureSelectorFragment = PictureSelectorFragment.this;
            pictureSelectorFragment.f7780i11i = pictureSelectorFragment.f7920LlIl.f655L111 && localMediaFolder.IL1Iii() == -1;
            PictureSelectorFragment.this.f27504L1iI1.ILL(PictureSelectorFragment.this.f7780i11i);
            PictureSelectorFragment.this.f27505i1.setTitle(localMediaFolder.m7259L11I());
            LocalMediaFolder localMediaFolder2 = PictureSelectorFragment.this.f7920LlIl.f21861IIi1II;
            long jIL1Iii = localMediaFolder2.IL1Iii();
            if (PictureSelectorFragment.this.f7920LlIl.f672iiIIi11) {
                if (localMediaFolder.IL1Iii() != jIL1Iii) {
                    localMediaFolder2.LlLI1(PictureSelectorFragment.this.f27504L1iI1.I1I());
                    localMediaFolder2.m7256ILl(PictureSelectorFragment.this.f7924);
                    localMediaFolder2.I11L(PictureSelectorFragment.this.f7779li11.IL1Iii());
                    if (localMediaFolder.Ilil().size() <= 0 || localMediaFolder.ILL()) {
                        PictureSelectorFragment.this.f7924 = 1;
                        PictureSelectorFragment.this.f7920LlIl.getClass();
                        PictureSelectorFragment.this.f7919L11.mo2186lLi1LL(localMediaFolder.IL1Iii(), PictureSelectorFragment.this.f7924, PictureSelectorFragment.this.f7920LlIl.f650I, new IL1Iii());
                    } else {
                        PictureSelectorFragment.this.m7022LII1(localMediaFolder.Ilil());
                        PictureSelectorFragment.this.f7924 = localMediaFolder.I1I();
                        PictureSelectorFragment.this.f7779li11.setEnabledLoadMore(localMediaFolder.ILL());
                        PictureSelectorFragment.this.f7779li11.smoothScrollToPosition(0);
                    }
                }
            } else if (localMediaFolder.IL1Iii() != jIL1Iii) {
                PictureSelectorFragment.this.m7022LII1(localMediaFolder.Ilil());
                PictureSelectorFragment.this.f7779li11.smoothScrollToPosition(0);
            }
            PictureSelectorFragment.this.f7920LlIl.f21861IIi1II = localMediaFolder;
            PictureSelectorFragment.this.f27509lL.dismiss();
            if (PictureSelectorFragment.this.f27508l1Lll == null || !PictureSelectorFragment.this.f7920LlIl.f685l) {
                return;
            }
            PictureSelectorFragment.this.f27508l1Lll.m7301ILl(PictureSelectorFragment.this.f27504L1iI1.m7111lLi1LL() ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$ll丨L1ii, reason: invalid class name */
    public class llL1ii implements ILiL.I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String[] f27524IL1Iii;

        public llL1ii(String[] strArr) {
            this.f27524IL1Iii = strArr;
        }

        @Override // ILiL.I1I
        public void IL1Iii() {
            PictureSelectorFragment.this.m7172LIll(this.f27524IL1Iii);
        }

        @Override // ILiL.I1I
        public void onGranted() {
            PictureSelectorFragment.this.LI1();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements PictureImageGridAdapter.ILil {
        public lLi1LL() {
        }

        @Override // com.luck.picture.lib.adapter.PictureImageGridAdapter.ILil
        public void I1I(View view, int i, LocalMedia localMedia) {
            if (PictureSelectorFragment.this.f7920LlIl.f697il != 1 || !PictureSelectorFragment.this.f7920LlIl.f21859I1I) {
                if (LIIiL.iILLL1.IL1Iii()) {
                    return;
                }
                PictureSelectorFragment.this.m7028lIiILl1(i, false);
            } else {
                PictureSelectorFragment.this.f7920LlIl.f693i.clear();
                if (PictureSelectorFragment.this.m7188lIlii(localMedia, false) == 0) {
                    PictureSelectorFragment.this.m7171L111();
                }
            }
        }

        @Override // com.luck.picture.lib.adapter.PictureImageGridAdapter.ILil
        public int IL1Iii(View view, int i, LocalMedia localMedia) {
            int iM7188lIlii = PictureSelectorFragment.this.m7188lIlii(localMedia, view.isSelected());
            if (iM7188lIlii == 0) {
                PictureSelectorFragment.this.f7920LlIl.getClass();
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(PictureSelectorFragment.this.getContext(), R$anim.ps_anim_modal_in);
                int unused = PictureSelectorFragment.f7772lIIiIlL = (int) animationLoadAnimation.getDuration();
                view.startAnimation(animationLoadAnimation);
            }
            return iM7188lIlii;
        }

        @Override // com.luck.picture.lib.adapter.PictureImageGridAdapter.ILil
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void mo7038IL(View view, int i) {
            if (PictureSelectorFragment.this.f27508l1Lll == null || !PictureSelectorFragment.this.f7920LlIl.f685l) {
                return;
            }
            ((Vibrator) PictureSelectorFragment.this.getActivity().getSystemService("vibrator")).vibrate(50L);
            PictureSelectorFragment.this.f27508l1Lll.LlLI1(i);
        }

        @Override // com.luck.picture.lib.adapter.PictureImageGridAdapter.ILil
        public void ILil() {
            if (LIIiL.iILLL1.IL1Iii()) {
                return;
            }
            PictureSelectorFragment.this.m7186lIIiIlL();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorFragment$丨il, reason: invalid class name and case insensitive filesystem */
    public class RunnableC2524il implements Runnable {
        public RunnableC2524il() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorFragment.this.f27504L1iI1.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public void m7018IiLi(long j) {
        this.f7924 = 1;
        this.f7779li11.setEnabledLoadMore(true);
        this.f7920LlIl.getClass();
        p052LLIl11l.IL1Iii iL1Iii = this.f7919L11;
        int i = this.f7924;
        iL1Iii.mo2186lLi1LL(j, i, i * this.f7920LlIl.f650I, new ILil());
    }

    public final void LI1() {
        m7181iILilI(false, null);
        if (this.f7920LlIl.f695i11LL) {
            Li1iLi();
        } else {
            LLlIiil();
        }
    }

    public final boolean LLIIllII(int i) {
        int i2;
        return i != 0 && (i2 = this.f7773I) > 0 && i2 < i;
    }

    public final void ii1(List list) {
        try {
            if (this.f7920LlIl.f672iiIIi11 && this.f7776iILilI) {
                synchronized (f27502ill1LI1l) {
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (this.f27504L1iI1.I1I().contains(it.next())) {
                                it.remove();
                            }
                        }
                    } finally {
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            this.f7776iILilI = false;
        }
    }

    public static PictureSelectorFragment lILi1lLl() {
        PictureSelectorFragment pictureSelectorFragment = new PictureSelectorFragment();
        pictureSelectorFragment.setArguments(new Bundle());
        return pictureSelectorFragment;
    }

    public final void I1II() {
        if (this.f7920LlIl.f21863ILI1Ll && this.f27504L1iI1.I1I().size() > 0 && this.f27506iI.getAlpha() == 0.0f) {
            this.f27506iI.animate().setDuration(150L).alphaBy(1.0f).start();
        }
    }

    public void I1LilL() {
        if (this.f7779li11.IL1Iii()) {
            this.f7924++;
            LocalMediaFolder localMediaFolder = this.f7920LlIl.f21861IIi1II;
            long jIL1Iii = localMediaFolder != null ? localMediaFolder.IL1Iii() : 0L;
            this.f7920LlIl.getClass();
            this.f7919L11.mo2186lLi1LL(jIL1Iii, this.f7924, this.f7920LlIl.f650I, new lIiI());
        }
    }

    public final void I1i(ArrayList arrayList) {
        m71931(0L);
        Liil1L1l(false);
        this.f27504L1iI1.m7112il(arrayList);
        this.f7920LlIl.f21868L1ii1.clear();
        this.f7920LlIl.f647IL11L.clear();
        m7031L1l();
        if (this.f27504L1iI1.Ilil()) {
            m7029lilI1();
        } else {
            m7036LllL();
        }
    }

    public final void I1i1LL1() {
        this.f27509lL.setOnIBridgeAlbumWidget(new lIlii());
    }

    @Override // LliLiLl.InterfaceC1302il
    public void IL1Iii() {
        if (this.f27503I1) {
            requireView().postDelayed(new Ll1(), 350L);
        } else {
            I1LilL();
        }
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public final boolean m7020IiILI(boolean z) {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f21856I1) {
            if (!lli1ll.f659LlIl) {
                if (lli1ll.m1107iILLL1() != 0 && (!z || this.f7920LlIl.m1107iILLL1() != 1)) {
                    if (p026I1L.I1I.m1091L11I(this.f7920LlIl.m1108lLi1LL())) {
                        p026I1L.lLi1LL lli1ll2 = this.f7920LlIl;
                        int i = lli1ll2.f681lIiI;
                        if (i <= 0) {
                            i = lli1ll2.f21864ILL;
                        }
                        return lli1ll2.m1107iILLL1() == i || (!z && this.f7920LlIl.m1107iILLL1() == i - 1);
                    }
                    int iM1107iILLL1 = this.f7920LlIl.m1107iILLL1();
                    p026I1L.lLi1LL lli1ll3 = this.f7920LlIl;
                    if (iM1107iILLL1 != lli1ll3.f21864ILL && (z || lli1ll3.m1107iILLL1() != this.f7920LlIl.f21864ILL - 1)) {
                        return false;
                    }
                }
                return true;
            }
            if (lli1ll.f697il != 1) {
                int iM1107iILLL12 = lli1ll.m1107iILLL1();
                p026I1L.lLi1LL lli1ll4 = this.f7920LlIl;
                return iM1107iILLL12 == lli1ll4.f21864ILL || (!z && lli1ll4.m1107iILLL1() == this.f7920LlIl.f21864ILL - 1);
            }
        }
        return false;
    }

    public final void L11LlL(LocalMedia localMedia) {
        LocalMediaFolder localMediaFolderM224IiL;
        LocalMediaFolder localMediaFolder;
        String string;
        List listM227lLi1LL = this.f27509lL.m227lLi1LL();
        if (this.f27509lL.m225L11I() == 0) {
            localMediaFolderM224IiL = new LocalMediaFolder();
            if (TextUtils.isEmpty(this.f7920LlIl.f660LlLiLL)) {
                string = getString(this.f7920LlIl.f21862IL1Iii == p026I1L.IL.ILil() ? R$string.ps_all_audio : R$string.ps_camera_roll);
            } else {
                string = this.f7920LlIl.f660LlLiLL;
            }
            localMediaFolderM224IiL.iIlLiL(string);
            localMediaFolderM224IiL.m7263llL1ii("");
            localMediaFolderM224IiL.m7261lIiI(-1L);
            listM227lLi1LL.add(0, localMediaFolderM224IiL);
        } else {
            localMediaFolderM224IiL = this.f27509lL.m224IiL(0);
        }
        localMediaFolderM224IiL.m7263llL1ii(localMedia.m7240lIII());
        localMediaFolderM224IiL.m7262lIlii(localMedia.m7252lL());
        localMediaFolderM224IiL.LlLI1(this.f27504L1iI1.I1I());
        localMediaFolderM224IiL.m7261lIiI(-1L);
        localMediaFolderM224IiL.m7265lL(LLIIllII(localMediaFolderM224IiL.m7264il()) ? localMediaFolderM224IiL.m7264il() : localMediaFolderM224IiL.m7264il() + 1);
        LocalMediaFolder localMediaFolder2 = this.f7920LlIl.f21861IIi1II;
        if (localMediaFolder2 == null || localMediaFolder2.m7264il() == 0) {
            this.f7920LlIl.f21861IIi1II = localMediaFolderM224IiL;
        }
        int i = 0;
        while (true) {
            if (i >= listM227lLi1LL.size()) {
                localMediaFolder = null;
                break;
            }
            localMediaFolder = (LocalMediaFolder) listM227lLi1LL.get(i);
            if (TextUtils.equals(localMediaFolder.m7259L11I(), localMedia.m72551())) {
                break;
            } else {
                i++;
            }
        }
        if (localMediaFolder == null) {
            localMediaFolder = new LocalMediaFolder();
            listM227lLi1LL.add(localMediaFolder);
        }
        localMediaFolder.iIlLiL(localMedia.m72551());
        if (localMediaFolder.IL1Iii() == -1 || localMediaFolder.IL1Iii() == 0) {
            localMediaFolder.m7261lIiI(localMedia.m7218IiL());
        }
        if (this.f7920LlIl.f672iiIIi11) {
            localMediaFolder.I11L(true);
        } else if (!LLIIllII(localMediaFolderM224IiL.m7264il()) || !TextUtils.isEmpty(this.f7920LlIl.f688li11) || !TextUtils.isEmpty(this.f7920LlIl.f21883iIilII1)) {
            localMediaFolder.Ilil().add(0, localMedia);
        }
        localMediaFolder.m7265lL(LLIIllII(localMediaFolderM224IiL.m7264il()) ? localMediaFolder.m7264il() : localMediaFolder.m7264il() + 1);
        localMediaFolder.m7263llL1ii(this.f7920LlIl.f656LIl);
        localMediaFolder.m7262lIlii(localMedia.m7252lL());
        this.f27509lL.I1I(listM227lLi1LL);
    }

    /* JADX INFO: renamed from: LI1丨l, reason: contains not printable characters */
    public void m7021LI1l(Bundle bundle) {
        if (bundle == null) {
            this.f7780i11i = this.f7920LlIl.f655L111;
            return;
        }
        this.f7773I = bundle.getInt("com.luck.picture.lib.all_folder_size");
        this.f7924 = bundle.getInt("com.luck.picture.lib.current_page", this.f7924);
        this.f7777iiIIi11 = bundle.getInt("com.luck.picture.lib.current_preview_position", this.f7777iiIIi11);
        this.f7780i11i = bundle.getBoolean("com.luck.picture.lib.display_camera", this.f7920LlIl.f655L111);
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public void mo7023LIl(LocalMedia localMedia) {
        this.f27504L1iI1.m7110iILLL1(localMedia.f27638i1);
    }

    public void LLI() {
        this.f7920LlIl.getClass();
        this.f7919L11 = this.f7920LlIl.f672iiIIi11 ? new p052LLIl11l.IL(llI(), this.f7920LlIl) : new p052LLIl11l.ILil(llI(), this.f7920LlIl);
    }

    public void LLlIiil() {
        this.f7920LlIl.getClass();
        this.f7919L11.loadAllAlbum(new IL1Iii(m7027il1L()));
    }

    public void Li1iLi() {
        this.f7920LlIl.getClass();
        this.f7919L11.loadOnlyInAppDirAllMedia(new I1I());
    }

    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public final void m7024Lii1ii() {
        if (this.f7920LlIl.f665iI1L1Ll.m65IL().I11li1()) {
            this.f27505i1.setVisibility(8);
        }
        this.f27505i1.mo7299IL();
        this.f27505i1.setOnTitleBarListener(new Lil());
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    public void Liil1L1l(boolean z) {
        if (this.f7920LlIl.f665iI1L1Ll.I1I().m100LIl()) {
            int i = 0;
            while (i < this.f7920LlIl.m1107iILLL1()) {
                LocalMedia localMedia = (LocalMedia) this.f7920LlIl.m1105IiL().get(i);
                i++;
                localMedia.m7236iILiiLl(i);
                if (z) {
                    this.f27504L1iI1.m7110iILLL1(localMedia.f27638i1);
                }
            }
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void mo7025iI1iI() {
        this.f7778ili11.m7293iILLL1();
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public final void m7026iIL() {
        this.f27504L1iI1.setOnItemClickListener(new lLi1LL());
        this.f7779li11.setOnRecyclerViewScrollStateListener(new iILLL1());
        this.f7779li11.setOnRecyclerViewScrollListener(new IiL());
        if (this.f7920LlIl.f685l) {
            SlideSelectTouchListener slideSelectTouchListenerM7307lIlii = new SlideSelectTouchListener().m7301ILl(this.f27504L1iI1.m7111lLi1LL() ? 1 : 0).m7307lIlii(new com.luck.picture.lib.widget.IL1Iii(new L11I(new HashSet())));
            this.f27508l1Lll = slideSelectTouchListenerM7307lIlii;
            this.f7779li11.addOnItemTouchListener(slideSelectTouchListenerM7307lIlii);
        }
    }

    public final void il(View view) {
        this.f7779li11 = (RecyclerPreloadView) view.findViewById(R$id.recycler);
        I1LI11.lLi1LL lli1llI1I = this.f7920LlIl.f665iI1L1Ll.I1I();
        int iM1251 = lli1llI1I.m1251();
        if (LIIiL.lIlii.I1I(iM1251)) {
            this.f7779li11.setBackgroundColor(iM1251);
        } else {
            this.f7779li11.setBackgroundColor(ContextCompat.getColor(llI(), R$color.ps_color_black));
        }
        int i = this.f7920LlIl.f21857I11L;
        if (i <= 0) {
            i = 4;
        }
        if (this.f7779li11.getItemDecorationCount() == 0) {
            if (LIIiL.lIlii.ILil(lli1llI1I.m94ILl())) {
                this.f7779li11.addItemDecoration(new GridSpacingItemDecoration(i, lli1llI1I.m94ILl(), lli1llI1I.m91I1L11L()));
            } else {
                this.f7779li11.addItemDecoration(new GridSpacingItemDecoration(i, LIIiL.lLi1LL.IL1Iii(view.getContext(), 1.0f), lli1llI1I.m91I1L11L()));
            }
        }
        this.f7779li11.setLayoutManager(new GridLayoutManager(getContext(), i));
        RecyclerView.ItemAnimator itemAnimator = this.f7779li11.getItemAnimator();
        if (itemAnimator != null) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            this.f7779li11.setItemAnimator(null);
        }
        if (this.f7920LlIl.f672iiIIi11) {
            this.f7779li11.setReachBottomRow(2);
            this.f7779li11.setOnRecyclerViewPreloadListener(this);
        } else {
            this.f7779li11.setHasFixedSize(true);
        }
        PictureImageGridAdapter pictureImageGridAdapter = new PictureImageGridAdapter(getContext(), this.f7920LlIl);
        this.f27504L1iI1 = pictureImageGridAdapter;
        pictureImageGridAdapter.ILL(this.f7780i11i);
        int i2 = this.f7920LlIl.f694i11i;
        if (i2 == 1) {
            this.f7779li11.setAdapter(new AlphaInAnimationAdapter(this.f27504L1iI1));
        } else if (i2 != 2) {
            this.f7779li11.setAdapter(this.f27504L1iI1);
        } else {
            this.f7779li11.setAdapter(new SlideInBottomAnimationAdapter(this.f27504L1iI1));
        }
        m7026iIL();
    }

    /* JADX INFO: renamed from: il1L丨, reason: contains not printable characters */
    public final boolean m7027il1L() {
        Context contextRequireContext;
        int i;
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (!lli1ll.f672iiIIi11 || !lli1ll.f691ILI) {
            return false;
        }
        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
        localMediaFolder.m7261lIiI(-1L);
        if (TextUtils.isEmpty(this.f7920LlIl.f660LlLiLL)) {
            TitleBar titleBar = this.f27505i1;
            if (this.f7920LlIl.f21862IL1Iii == p026I1L.IL.ILil()) {
                contextRequireContext = requireContext();
                i = R$string.ps_all_audio;
            } else {
                contextRequireContext = requireContext();
                i = R$string.ps_camera_roll;
            }
            titleBar.setTitle(contextRequireContext.getString(i));
        } else {
            this.f27505i1.setTitle(this.f7920LlIl.f660LlLiLL);
        }
        localMediaFolder.iIlLiL(this.f27505i1.getTitleText());
        this.f7920LlIl.f21861IIi1II = localMediaFolder;
        m7018IiLi(localMediaFolder.IL1Iii());
        return true;
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: il丨l丨 */
    public void mo6981ill(String[] strArr) {
        if (strArr == null) {
            return;
        }
        m7181iILilI(false, null);
        boolean z = strArr.length > 0 && TextUtils.equals(strArr[0], ILiL.ILil.f21370ILil[0]);
        this.f7920LlIl.getClass();
        if (ILiL.IL1Iii.m335L11I(getContext(), strArr)) {
            if (z) {
                m7186lIIiIlL();
            } else {
                LI1();
            }
        } else if (z) {
            LIIiL.iIi1.I1I(getContext(), getString(R$string.ps_camera));
        } else {
            LIIiL.iIi1.I1I(getContext(), getString(R$string.ps_jurisdiction));
            mo7074LlLiLL();
        }
        ILiL.ILil.f21369IL1Iii = new String[0];
    }

    public final void l1ILIl() {
        if (!this.f7920LlIl.f21863ILI1Ll || this.f27504L1iI1.I1I().size() <= 0) {
            return;
        }
        this.f27506iI.animate().setDuration(250L).alpha(0.0f).start();
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    public void l1Lll(boolean z, LocalMedia localMedia) {
        this.f7778ili11.m7292IiL();
        this.f7774LIl.setSelectedChange(false);
        if (m7020IiILI(z)) {
            this.f27504L1iI1.m7110iILLL1(localMedia.f27638i1);
            this.f7779li11.postDelayed(new RunnableC2524il(), f7772lIIiIlL);
        } else {
            this.f27504L1iI1.m7110iILLL1(localMedia.f27638i1);
        }
        if (z) {
            return;
        }
        Liil1L1l(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7028lIiILl1(int r18, boolean r19) {
        /*
            r17 = this;
            r0 = r17
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            java.lang.String r2 = com.luck.picture.lib.PictureSelectorPreviewFragment.f77871iIl
            boolean r1 = LIIiL.IL1Iii.ILil(r1, r2)
            if (r1 == 0) goto La6
            r1 = 0
            if (r19 == 0) goto L27
            java.util.ArrayList r3 = new java.util.ArrayList
            I丨1L.l丨Li1LL r4 = r0.f7920LlIl
            java.util.ArrayList r4 = r4.m1105IiL()
            r3.<init>(r4)
            int r4 = r3.size()
            r5 = 0
        L22:
            r16 = r3
            r12 = r4
            r14 = r5
            goto L5d
        L27:
            java.util.ArrayList r3 = new java.util.ArrayList
            com.luck.picture.lib.adapter.PictureImageGridAdapter r4 = r0.f27504L1iI1
            java.util.ArrayList r4 = r4.I1I()
            r3.<init>(r4)
            I丨1L.l丨Li1LL r4 = r0.f7920LlIl
            com.luck.picture.lib.entity.LocalMediaFolder r4 = r4.f21861IIi1II
            if (r4 == 0) goto L45
            int r5 = r4.m7264il()
            long r6 = r4.IL1Iii()
            r16 = r3
            r12 = r5
            r14 = r6
            goto L5d
        L45:
            int r4 = r3.size()
            int r5 = r3.size()
            if (r5 <= 0) goto L5a
            java.lang.Object r5 = r3.get(r1)
            com.luck.picture.lib.entity.LocalMedia r5 = (com.luck.picture.lib.entity.LocalMedia) r5
            long r5 = r5.m7218IiL()
            goto L22
        L5a:
            r5 = -1
            goto L22
        L5d:
            if (r19 != 0) goto L77
            I丨1L.l丨Li1LL r3 = r0.f7920LlIl
            boolean r4 = r3.f657LIll
            if (r4 == 0) goto L77
            com.luck.picture.lib.widget.RecyclerPreloadView r4 = r0.f7779li11
            boolean r3 = r3.f651IIi
            if (r3 == 0) goto L6c
            goto L74
        L6c:
            android.content.Context r1 = r0.getContext()
            int r1 = LIIiL.lLi1LL.m1934L11I(r1)
        L74:
            i1IlIiLI.IL1Iii.I1I(r4, r1)
        L77:
            I丨1L.l丨Li1LL r1 = r0.f7920LlIl
            r1.getClass()
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            boolean r1 = LIIiL.IL1Iii.ILil(r1, r2)
            if (r1 == 0) goto La6
            com.luck.picture.lib.PictureSelectorPreviewFragment r7 = com.luck.picture.lib.PictureSelectorPreviewFragment.m7041IiL()
            com.luck.picture.lib.widget.TitleBar r1 = r0.f27505i1
            java.lang.String r9 = r1.getTitleText()
            com.luck.picture.lib.adapter.PictureImageGridAdapter r1 = r0.f27504L1iI1
            boolean r10 = r1.m7111lLi1LL()
            int r13 = r0.f7924
            r11 = r18
            r8 = r19
            r7.LLI(r8, r9, r10, r11, r12, r13, r14, r16)
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            p159liIlil.IL1Iii.IL1Iii(r1, r2, r7)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorFragment.m7028lIiILl1(int, boolean):void");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: lI丨II */
    public void mo6982lIII(LocalMedia localMedia) {
        if (!LLIIllII(this.f27509lL.m226iILLL1())) {
            this.f27504L1iI1.I1I().add(0, localMedia);
            this.f7776iILilI = true;
        }
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f697il == 1 && lli1ll.f21859I1I) {
            lli1ll.f693i.clear();
            if (m7188lIlii(localMedia, false) == 0) {
                m7171L111();
            }
        } else {
            m7188lIlii(localMedia, false);
        }
        this.f27504L1iI1.notifyItemInserted(this.f7920LlIl.f655L111 ? 1 : 0);
        PictureImageGridAdapter pictureImageGridAdapter = this.f27504L1iI1;
        boolean z = this.f7920LlIl.f655L111;
        pictureImageGridAdapter.notifyItemRangeChanged(z ? 1 : 0, pictureImageGridAdapter.I1I().size());
        p026I1L.lLi1LL lli1ll2 = this.f7920LlIl;
        if (lli1ll2.f695i11LL) {
            LocalMediaFolder localMediaFolder = lli1ll2.f21861IIi1II;
            if (localMediaFolder == null) {
                localMediaFolder = new LocalMediaFolder();
            }
            localMediaFolder.m7261lIiI(iIlLiL.Ilil(Integer.valueOf(localMedia.m72551().hashCode())));
            localMediaFolder.iIlLiL(localMedia.m72551());
            localMediaFolder.m7262lIlii(localMedia.m7252lL());
            localMediaFolder.m7263llL1ii(localMedia.m7240lIII());
            localMediaFolder.m7265lL(this.f27504L1iI1.I1I().size());
            localMediaFolder.m7256ILl(this.f7924);
            localMediaFolder.I11L(false);
            localMediaFolder.LlLI1(this.f27504L1iI1.I1I());
            this.f7779li11.setEnabledLoadMore(false);
            this.f7920LlIl.f21861IIi1II = localMediaFolder;
        } else {
            L11LlL(localMedia);
        }
        this.f7773I = 0;
        if (this.f27504L1iI1.I1I().size() > 0 || this.f7920LlIl.f21859I1I) {
            m7036LllL();
        } else {
            m7029lilI1();
        }
    }

    public final void lLi() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f697il == 1 && lli1ll.f21859I1I) {
            lli1ll.f665iI1L1Ll.m65IL().m90lL(false);
            this.f27505i1.getTitleCancelView().setVisibility(0);
            this.f7774LIl.setVisibility(8);
            return;
        }
        this.f7774LIl.I1I();
        this.f7774LIl.setSelectedChange(false);
        if (this.f7920LlIl.f665iI1L1Ll.I1I().m93ILLIi()) {
            if (this.f7774LIl.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f7774LIl.getLayoutParams();
                int i = R$id.title_bar;
                layoutParams.topToTop = i;
                ((ConstraintLayout.LayoutParams) this.f7774LIl.getLayoutParams()).bottomToBottom = i;
                if (this.f7920LlIl.f651IIi) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.f7774LIl.getLayoutParams())).topMargin = LIIiL.lLi1LL.m1934L11I(getContext());
                }
            } else if ((this.f7774LIl.getLayoutParams() instanceof RelativeLayout.LayoutParams) && this.f7920LlIl.f651IIi) {
                ((RelativeLayout.LayoutParams) this.f7774LIl.getLayoutParams()).topMargin = LIIiL.lLi1LL.m1934L11I(getContext());
            }
        }
        this.f7774LIl.setOnClickListener(new ViewOnClickListenerC2523ILl());
    }

    /* JADX INFO: renamed from: li丨lI丨1, reason: contains not printable characters */
    public final void m7029lilI1() {
        LocalMediaFolder localMediaFolder = this.f7920LlIl.f21861IIi1II;
        if (localMediaFolder == null || localMediaFolder.IL1Iii() == -1) {
            if (this.f27507iIilII1.getVisibility() == 8) {
                this.f27507iIilII1.setVisibility(0);
            }
            this.f27507iIilII1.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R$drawable.ps_ic_no_data, 0, 0);
            this.f27507iIilII1.setText(getString(this.f7920LlIl.f21862IL1Iii == p026I1L.IL.ILil() ? R$string.ps_audio_empty : R$string.ps_empty));
        }
    }

    /* JADX INFO: renamed from: llL丨1, reason: contains not printable characters */
    public final void m7030llL1() {
        int firstVisiblePosition;
        if (!this.f7920LlIl.f21863ILI1Ll || (firstVisiblePosition = this.f7779li11.getFirstVisiblePosition()) == -1) {
            return;
        }
        ArrayList arrayListI1I = this.f27504L1iI1.I1I();
        if (arrayListI1I.size() <= firstVisiblePosition || ((LocalMedia) arrayListI1I.get(firstVisiblePosition)).LlLI1() <= 0) {
            return;
        }
        this.f27506iI.setText(LIIiL.IL.Ilil(getContext(), ((LocalMedia) arrayListI1I.get(firstVisiblePosition)).LlLI1()));
    }

    /* JADX INFO: renamed from: 丨L1l, reason: contains not printable characters */
    public final void m7031L1l() {
        if (this.f7777iiIIi11 > 0) {
            this.f7779li11.post(new IL());
        }
    }

    /* JADX INFO: renamed from: 丨丨1, reason: contains not printable characters */
    public final void m70321() {
        this.f27504L1iI1.ILL(this.f7780i11i);
        m71931(0L);
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f695i11LL) {
            LLii1I(lli1ll.f21861IIi1II);
        } else {
            m7017IiL(new ArrayList(this.f7920LlIl.f647IL11L));
        }
    }

    /* JADX INFO: renamed from: 丨丨I11, reason: contains not printable characters */
    public final void m7033I11() {
        this.f27504L1iI1.ILL(this.f7780i11i);
        if (ILiL.IL1Iii.m336iILLL1(this.f7920LlIl.f21862IL1Iii, getContext())) {
            LI1();
            return;
        }
        String[] strArrIL1Iii = ILiL.ILil.IL1Iii(llI(), this.f7920LlIl.f21862IL1Iii);
        m7181iILilI(true, strArrIL1Iii);
        this.f7920LlIl.getClass();
        ILiL.IL1Iii.ILil().m340lIiI(this, strArrIL1Iii, new llL1ii(strArrIL1Iii));
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public final void m7035I() {
        this.f7778ili11.mo7294lLi1LL();
        this.f7778ili11.setOnBottomNavBarListener(new iIi1());
        this.f7778ili11.m7292IiL();
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public final void m7036LllL() {
        if (this.f27507iIilII1.getVisibility() == 0) {
            this.f27507iIilII1.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public final void m7017IiL(List list) {
        if (LIIiL.IL1Iii.I1I(getActivity())) {
            return;
        }
        if (list.size() > 0) {
            LocalMediaFolder localMediaFolder = this.f7920LlIl.f21861IIi1II;
            if (localMediaFolder == null) {
                localMediaFolder = (LocalMediaFolder) list.get(0);
                this.f7920LlIl.f21861IIi1II = localMediaFolder;
            }
            this.f27505i1.setTitle(localMediaFolder.m7259L11I());
            this.f27509lL.I1I(list);
            if (this.f7920LlIl.f672iiIIi11) {
                m7019IlILil(new ArrayList(this.f7920LlIl.f21868L1ii1), true);
                return;
            } else {
                m7022LII1(localMediaFolder.Ilil());
                return;
            }
        }
        m7029lilI1();
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public final void m7019IlILil(ArrayList arrayList, boolean z) {
        if (LIIiL.IL1Iii.I1I(getActivity())) {
            return;
        }
        this.f7779li11.setEnabledLoadMore(z);
        if (this.f7779li11.IL1Iii() && arrayList.size() == 0) {
            IL1Iii();
        } else {
            m7022LII1(arrayList);
        }
    }

    public final void Ili(List list, boolean z) {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            this.f7779li11.setEnabledLoadMore(z);
            if (this.f7779li11.IL1Iii()) {
                ii1(list);
                if (list.size() > 0) {
                    int size = this.f27504L1iI1.I1I().size();
                    this.f27504L1iI1.I1I().addAll(list);
                    PictureImageGridAdapter pictureImageGridAdapter = this.f27504L1iI1;
                    pictureImageGridAdapter.notifyItemRangeChanged(size, pictureImageGridAdapter.getItemCount());
                    m7036LllL();
                } else {
                    IL1Iii();
                }
                if (list.size() < 10) {
                    RecyclerPreloadView recyclerPreloadView = this.f7779li11;
                    recyclerPreloadView.onScrolled(recyclerPreloadView.getScrollX(), this.f7779li11.getScrollY());
                }
            }
        }
    }

    public final void LIIIiI(ArrayList arrayList, boolean z) {
        if (LIIiL.IL1Iii.I1I(getActivity())) {
            return;
        }
        this.f7779li11.setEnabledLoadMore(z);
        if (arrayList.size() == 0) {
            this.f27504L1iI1.I1I().clear();
        }
        m7022LII1(arrayList);
        this.f7779li11.onScrolled(0, 0);
        this.f7779li11.smoothScrollToPosition(0);
    }

    /* JADX INFO: renamed from: LI丨I1, reason: contains not printable characters */
    public final void m7022LII1(ArrayList arrayList) {
        long jM7185l1IIi1 = m7185l1IIi1();
        if (jM7185l1IIi1 > 0) {
            requireView().postDelayed(new ILL(arrayList), jM7185l1IIi1);
        } else {
            I1i(arrayList);
        }
    }

    public final void LLii1I(LocalMediaFolder localMediaFolder) {
        boolean z;
        String name;
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            String str = this.f7920LlIl.f21880i1;
            if (localMediaFolder != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                name = localMediaFolder.m7259L11I();
            } else {
                name = new File(str).getName();
            }
            this.f27505i1.setTitle(name);
            if (z) {
                this.f7920LlIl.f21861IIi1II = localMediaFolder;
                m7022LII1(localMediaFolder.Ilil());
            } else {
                m7029lilI1();
            }
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    public void iI() {
        m7190l(requireView());
    }

    public final void lILIlI() {
        III.IL1Iii iL1IiiM223IL = III.IL1Iii.m223IL(getContext(), this.f7920LlIl);
        this.f27509lL = iL1IiiM223IL;
        iL1IiiM223IL.setOnPopupWindowStatusListener(new LlLI1());
        I1i1LL1();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        SlideSelectTouchListener slideSelectTouchListener = this.f27508l1Lll;
        if (slideSelectTouchListener != null) {
            slideSelectTouchListener.m7308llL1ii();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("com.luck.picture.lib.all_folder_size", this.f7773I);
        bundle.putInt("com.luck.picture.lib.current_page", this.f7924);
        bundle.putInt("com.luck.picture.lib.current_preview_position", this.f7779li11.getLastVisiblePosition());
        bundle.putBoolean("com.luck.picture.lib.display_camera", this.f27504L1iI1.m7111lLi1LL());
        this.f7920LlIl.IL1Iii(this.f27509lL.m227lLi1LL());
        this.f7920LlIl.ILil(this.f27504L1iI1.I1I());
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        super.onViewCreated(view, bundle);
        m7021LI1l(bundle);
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.f27503I1 = z;
        this.f27507iIilII1 = (TextView) view.findViewById(R$id.tv_data_empty);
        this.f7774LIl = (CompleteSelectView) view.findViewById(R$id.ps_complete_select);
        this.f27505i1 = (TitleBar) view.findViewById(R$id.title_bar);
        this.f7778ili11 = (BottomNavBar) view.findViewById(R$id.bottom_nar_bar);
        this.f27506iI = (TextView) view.findViewById(R$id.tv_current_data_time);
        LLI();
        lILIlI();
        m7024Lii1ii();
        lLi();
        il(view);
        m7035I();
        if (this.f27503I1) {
            m70321();
        } else {
            m7033I11();
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo6983iILLl() {
        int iIL1Iii = p026I1L.ILil.IL1Iii(getContext(), 1, this.f7920LlIl);
        if (iIL1Iii != 0) {
            return iIL1Iii;
        }
        return R$layout.ps_fragment_selector;
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public final void m7034IiL(boolean z, List list) {
        LocalMediaFolder localMediaFolder;
        if (LIIiL.IL1Iii.I1I(getActivity())) {
            return;
        }
        if (list.size() > 0) {
            if (z) {
                localMediaFolder = (LocalMediaFolder) list.get(0);
                this.f7920LlIl.f21861IIi1II = localMediaFolder;
            } else {
                localMediaFolder = this.f7920LlIl.f21861IIi1II;
                if (localMediaFolder == null) {
                    localMediaFolder = (LocalMediaFolder) list.get(0);
                    this.f7920LlIl.f21861IIi1II = localMediaFolder;
                }
            }
            this.f27505i1.setTitle(localMediaFolder.m7259L11I());
            this.f27509lL.I1I(list);
            p026I1L.lLi1LL lli1ll = this.f7920LlIl;
            if (lli1ll.f672iiIIi11) {
                if (lli1ll.f691ILI) {
                    this.f7779li11.setEnabledLoadMore(true);
                    return;
                } else {
                    m7018IiLi(localMediaFolder.IL1Iii());
                    return;
                }
            }
            m7022LII1(localMediaFolder.Ilil());
            return;
        }
        m7029lilI1();
    }
}
