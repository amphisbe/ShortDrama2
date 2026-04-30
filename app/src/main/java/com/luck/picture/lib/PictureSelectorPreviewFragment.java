package com.luck.picture.lib;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.luck.picture.lib.adapter.PicturePreviewAdapter;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.adapter.holder.PreviewGalleryAdapter;
import com.luck.picture.lib.adapter.holder.PreviewVideoHolder;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.decoration.HorizontalItemDecoration;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.magical.MagicalView;
import com.luck.picture.lib.magical.ViewParams;
import com.luck.picture.lib.widget.BottomNavBar;
import com.luck.picture.lib.widget.CompleteSelectView;
import com.luck.picture.lib.widget.PreviewBottomNavBar;
import com.luck.picture.lib.widget.PreviewTitleBar;
import com.luck.picture.lib.widget.TitleBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class PictureSelectorPreviewFragment extends PictureCommonFragment {

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public static final String f77871iIl = "PictureSelectorPreviewFragment";

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public String f27527I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public int f27528I1IILIIL;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public int f7788I;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f27530L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public TextView f27531LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public PreviewBottomNavBar f7789LIl;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public View f27533LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public CompleteSelectView f27534Liil1L1l;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ViewPager2 f27535i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public PreviewTitleBar f27536iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public MagicalView f27537iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public TextView f7791iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public RecyclerView f7792iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean f7793iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean f7794iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public PicturePreviewAdapter f7795ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public int f27538ill1LI1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public boolean f27539l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public int f7798lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public boolean f27540lL;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public PreviewGalleryAdapter f78011;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f7802i11i;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ArrayList f7800li11 = new ArrayList();

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f7790LlLiLL = true;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public long f7803i11LL = -1;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public boolean f27532LL = true;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public boolean f7796i1I1I1l = false;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public List f7797iILiiLl = new ArrayList();

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public boolean f27529ILI1Ll = false;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final ViewPager2.OnPageChangeCallback f7799l = new C2525ILl();

    public class I11L implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ I1LI11.lLi1LL f7804ill;

        public I11L(I1LI11.lLi1LL lli1ll) {
            this.f7804ill = lli1ll;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onClick(android.view.View r5) {
            /*
                r4 = this;
                I1LI11.l丨Li1LL r5 = r4.f7804ill
                boolean r5 = r5.m93ILLIi()
                r0 = 1
                r1 = 0
                if (r5 == 0) goto L2f
                com.luck.picture.lib.PictureSelectorPreviewFragment r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.this
                I丨1L.l丨Li1LL r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.L1li1(r5)
                int r5 = r5.m1107iILLL1()
                if (r5 != 0) goto L2f
                com.luck.picture.lib.PictureSelectorPreviewFragment r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.this
                java.util.ArrayList r2 = r5.f7800li11
                androidx.viewpager2.widget.ViewPager2 r3 = r5.f27535i1
                int r3 = r3.getCurrentItem()
                java.lang.Object r2 = r2.get(r3)
                com.luck.picture.lib.entity.LocalMedia r2 = (com.luck.picture.lib.entity.LocalMedia) r2
                int r5 = r5.m7188lIlii(r2, r1)
                if (r5 != 0) goto L2d
                goto L3b
            L2d:
                r0 = r1
                goto L3b
            L2f:
                com.luck.picture.lib.PictureSelectorPreviewFragment r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.this
                I丨1L.l丨Li1LL r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.lI11lLL(r5)
                int r5 = r5.m1107iILLL1()
                if (r5 <= 0) goto L2d
            L3b:
                com.luck.picture.lib.PictureSelectorPreviewFragment r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.this
                I丨1L.l丨Li1LL r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.Lli(r5)
                boolean r5 = r5.f704
                if (r5 == 0) goto L57
                com.luck.picture.lib.PictureSelectorPreviewFragment r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.this
                I丨1L.l丨Li1LL r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.m7042IliLL1i(r5)
                int r5 = r5.m1107iILLL1()
                if (r5 != 0) goto L57
                com.luck.picture.lib.PictureSelectorPreviewFragment r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.this
                r5.mo7080ili11()
                return
            L57:
                if (r0 == 0) goto L5e
                com.luck.picture.lib.PictureSelectorPreviewFragment r5 = com.luck.picture.lib.PictureSelectorPreviewFragment.this
                com.luck.picture.lib.PictureSelectorPreviewFragment.m7059L(r5)
            L5e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorPreviewFragment.I11L.onClick(android.view.View):void");
        }
    }

    public class I11li1 implements LliLiLl.ILil {
        public I11li1() {
        }

        @Override // LliLiLl.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(int[] iArr) {
            PictureSelectorPreviewFragment.this.m7076iL11ll(iArr);
        }
    }

    public class I1I implements PreviewGalleryAdapter.I1I {

        public class IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ int f7806ill;

            public IL1Iii(int i) {
                this.f7806ill = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (PictureSelectorPreviewFragment.this.f7920LlIl.f657LIll) {
                    PictureSelectorPreviewFragment.this.f7795ili11.m7118il(this.f7806ill);
                }
            }
        }

        @Override // com.luck.picture.lib.adapter.holder.PreviewGalleryAdapter.I1I
        public void IL1Iii(int i, LocalMedia localMedia, View view) {
            if (i == -1) {
                return;
            }
            String string = TextUtils.isEmpty(PictureSelectorPreviewFragment.this.f7920LlIl.f660LlLiLL) ? PictureSelectorPreviewFragment.this.getString(R$string.ps_camera_roll) : PictureSelectorPreviewFragment.this.f7920LlIl.f660LlLiLL;
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.f7794iiIIi11 || TextUtils.equals(pictureSelectorPreviewFragment.f27527I1, string) || TextUtils.equals(localMedia.m72551(), PictureSelectorPreviewFragment.this.f27527I1)) {
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
                if (!pictureSelectorPreviewFragment2.f7794iiIIi11) {
                    i = pictureSelectorPreviewFragment2.f7802i11i ? localMedia.f27638i1 - 1 : localMedia.f27638i1;
                }
                if (i == pictureSelectorPreviewFragment2.f27535i1.getCurrentItem() && localMedia.m7250iILLl()) {
                    return;
                }
                LocalMedia localMediaI1I = PictureSelectorPreviewFragment.this.f7795ili11.I1I(i);
                if (localMediaI1I == null || (TextUtils.equals(localMedia.m7240lIII(), localMediaI1I.m7240lIII()) && localMedia.iIlLiL() == localMediaI1I.iIlLiL())) {
                    if (PictureSelectorPreviewFragment.this.f27535i1.getAdapter() != null) {
                        PictureSelectorPreviewFragment.this.f27535i1.setAdapter(null);
                        PictureSelectorPreviewFragment pictureSelectorPreviewFragment3 = PictureSelectorPreviewFragment.this;
                        pictureSelectorPreviewFragment3.f27535i1.setAdapter(pictureSelectorPreviewFragment3.f7795ili11);
                    }
                    PictureSelectorPreviewFragment.this.f27535i1.setCurrentItem(i, false);
                    PictureSelectorPreviewFragment.this.LIIIiI(localMedia);
                    PictureSelectorPreviewFragment.this.f27535i1.post(new IL1Iii(i));
                }
            }
        }

        public I1I() {
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PictureSelectorPreviewFragment.this.f27533LiL1.performClick();
        }
    }

    public class ILL implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int[] f7809ill;

        public ILL(int[] iArr) {
            this.f7809ill = iArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            MagicalView magicalView = PictureSelectorPreviewFragment.this.f27537iIilII1;
            int[] iArr = this.f7809ill;
            magicalView.m7277IIi(iArr[0], iArr[1], false);
        }
    }

    public class ILil extends WrapContentLinearLayoutManager {

        public class IL1Iii extends LinearSmoothScroller {
            public IL1Iii(Context context) {
                super(context);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 300.0f / displayMetrics.densityDpi;
            }
        }

        public ILil(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            super.smoothScrollToPosition(recyclerView, state, i);
            IL1Iii iL1Iii = new IL1Iii(recyclerView.getContext());
            iL1Iii.setTargetPosition(i);
            startSmoothScroll(iL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C2525ILl extends ViewPager2.OnPageChangeCallback {
        public C2525ILl() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            if (PictureSelectorPreviewFragment.this.f7800li11.size() > i) {
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
                int i3 = pictureSelectorPreviewFragment.f27538ill1LI1l / 2;
                ArrayList arrayList = pictureSelectorPreviewFragment.f7800li11;
                if (i2 >= i3) {
                    i++;
                }
                LocalMedia localMedia = (LocalMedia) arrayList.get(i);
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
                pictureSelectorPreviewFragment2.f7791iIl1il.setSelected(pictureSelectorPreviewFragment2.LLii1I(localMedia));
                PictureSelectorPreviewFragment.this.LIIIiI(localMedia);
                PictureSelectorPreviewFragment.this.m7089LllL(localMedia);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            pictureSelectorPreviewFragment.f7788I = i;
            pictureSelectorPreviewFragment.f27536iI.setTitle((PictureSelectorPreviewFragment.this.f7788I + 1) + "/" + PictureSelectorPreviewFragment.this.f27528I1IILIIL);
            if (PictureSelectorPreviewFragment.this.f7800li11.size() > i) {
                LocalMedia localMedia = (LocalMedia) PictureSelectorPreviewFragment.this.f7800li11.get(i);
                PictureSelectorPreviewFragment.this.m7089LllL(localMedia);
                if (PictureSelectorPreviewFragment.this.m7087IiL()) {
                    PictureSelectorPreviewFragment.this.m7078iiLL(i);
                }
                if (PictureSelectorPreviewFragment.this.f7920LlIl.f657LIll) {
                    PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
                    if (pictureSelectorPreviewFragment2.f7794iiIIi11 && pictureSelectorPreviewFragment2.f7920LlIl.f21871LII) {
                        PictureSelectorPreviewFragment.this.ii1(i);
                    } else {
                        PictureSelectorPreviewFragment.this.f7795ili11.m7118il(i);
                    }
                } else if (PictureSelectorPreviewFragment.this.f7920LlIl.f21871LII) {
                    PictureSelectorPreviewFragment.this.ii1(i);
                }
                PictureSelectorPreviewFragment.this.LIIIiI(localMedia);
                PictureSelectorPreviewFragment.this.f7789LIl.m7298L11I(p026I1L.I1I.m1091L11I(localMedia.m7252lL()) || p026I1L.I1I.m1088IL(localMedia.m7252lL()));
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment3 = PictureSelectorPreviewFragment.this;
                if (pictureSelectorPreviewFragment3.f27530L1iI1 || pictureSelectorPreviewFragment3.f7794iiIIi11 || pictureSelectorPreviewFragment3.f7920LlIl.f695i11LL || !PictureSelectorPreviewFragment.this.f7920LlIl.f672iiIIi11) {
                    return;
                }
                if (PictureSelectorPreviewFragment.this.f7790LlLiLL) {
                    if (i == r0.f7795ili11.getItemCount() - 11 || i == PictureSelectorPreviewFragment.this.f7795ili11.getItemCount() - 1) {
                        PictureSelectorPreviewFragment.this.Ili();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$I丨L, reason: invalid class name */
    public class IL extends ItemTouchHelper.Callback {

        /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$I丨L$IL1Iii */
        public class IL1Iii extends AnimatorListenerAdapter {
            public IL1Iii() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PictureSelectorPreviewFragment.this.f7796i1I1I1l = true;
            }
        }

        /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$I丨L$ILil */
        public class ILil extends AnimatorListenerAdapter {
            public ILil() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PictureSelectorPreviewFragment.this.f27532LL = true;
            }
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            int iM7156iILLL1;
            viewHolder.itemView.setAlpha(1.0f);
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.f7796i1I1I1l) {
                pictureSelectorPreviewFragment.f7796i1I1I1l = false;
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewHolder.itemView, "scaleX", 1.1f, 1.0f), ObjectAnimator.ofFloat(viewHolder.itemView, "scaleY", 1.1f, 1.0f));
                animatorSet.setInterpolator(new LinearInterpolator());
                animatorSet.setDuration(50L);
                animatorSet.start();
                animatorSet.addListener(new ILil());
            }
            super.clearView(recyclerView, viewHolder);
            PictureSelectorPreviewFragment.this.f78011.notifyItemChanged(viewHolder.getAbsoluteAdapterPosition());
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment2.f7794iiIIi11 && PictureSelectorPreviewFragment.this.f27535i1.getCurrentItem() != (iM7156iILLL1 = pictureSelectorPreviewFragment2.f78011.m7156iILLL1()) && iM7156iILLL1 != -1) {
                if (PictureSelectorPreviewFragment.this.f27535i1.getAdapter() != null) {
                    PictureSelectorPreviewFragment.this.f27535i1.setAdapter(null);
                    PictureSelectorPreviewFragment pictureSelectorPreviewFragment3 = PictureSelectorPreviewFragment.this;
                    pictureSelectorPreviewFragment3.f27535i1.setAdapter(pictureSelectorPreviewFragment3.f7795ili11);
                }
                PictureSelectorPreviewFragment.this.f27535i1.setCurrentItem(iM7156iILLL1, false);
            }
            if (!PictureSelectorPreviewFragment.this.f7920LlIl.f665iI1L1Ll.I1I().m100LIl() || LIIiL.IL1Iii.I1I(PictureSelectorPreviewFragment.this.getActivity())) {
                return;
            }
            List<Fragment> fragments = PictureSelectorPreviewFragment.this.getActivity().getSupportFragmentManager().getFragments();
            for (int i = 0; i < fragments.size(); i++) {
                Fragment fragment = fragments.get(i);
                if (fragment instanceof PictureCommonFragment) {
                    ((PictureCommonFragment) fragment).Liil1L1l(true);
                }
            }
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean isLongPressDragEnabled() {
            return true;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.f27532LL) {
                pictureSelectorPreviewFragment.f27532LL = false;
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewHolder.itemView, "scaleX", 1.0f, 1.1f), ObjectAnimator.ofFloat(viewHolder.itemView, "scaleY", 1.0f, 1.1f));
                animatorSet.setDuration(50L);
                animatorSet.setInterpolator(new LinearInterpolator());
                animatorSet.start();
                animatorSet.addListener(new IL1Iii());
            }
            super.onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, z);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        }

        public IL() {
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            viewHolder.itemView.setAlpha(0.7f);
            return ItemTouchHelper.Callback.makeMovementFlags(12, 0);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public long getAnimationDuration(RecyclerView recyclerView, int i, float f, float f2) {
            return super.getAnimationDuration(recyclerView, i, f, f2);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            try {
                int absoluteAdapterPosition = viewHolder.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = viewHolder2.getAbsoluteAdapterPosition();
                if (absoluteAdapterPosition < absoluteAdapterPosition2) {
                    int i = absoluteAdapterPosition;
                    while (i < absoluteAdapterPosition2) {
                        int i2 = i + 1;
                        Collections.swap(PictureSelectorPreviewFragment.this.f78011.getData(), i, i2);
                        Collections.swap(PictureSelectorPreviewFragment.this.f7920LlIl.m1105IiL(), i, i2);
                        PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
                        if (pictureSelectorPreviewFragment.f7794iiIIi11) {
                            Collections.swap(pictureSelectorPreviewFragment.f7800li11, i, i2);
                        }
                        i = i2;
                    }
                } else {
                    for (int i3 = absoluteAdapterPosition; i3 > absoluteAdapterPosition2; i3--) {
                        int i4 = i3 - 1;
                        Collections.swap(PictureSelectorPreviewFragment.this.f78011.getData(), i3, i4);
                        Collections.swap(PictureSelectorPreviewFragment.this.f7920LlIl.m1105IiL(), i3, i4);
                        PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
                        if (pictureSelectorPreviewFragment2.f7794iiIIi11) {
                            Collections.swap(pictureSelectorPreviewFragment2.f7800li11, i3, i4);
                        }
                    }
                }
                PictureSelectorPreviewFragment.this.f78011.notifyItemMoved(absoluteAdapterPosition, absoluteAdapterPosition2);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
            super.onSelectedChanged(viewHolder, i);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$I丨iL, reason: invalid class name */
    public class IiL implements Runnable {
        public IiL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            pictureSelectorPreviewFragment.f7795ili11.m7115L11I(pictureSelectorPreviewFragment.f7788I);
        }
    }

    public class Lil implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f7815ill;

        public Lil(int i) {
            this.f7815ill = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSelectorPreviewFragment.this.f7795ili11.ILL(this.f7815ill);
        }
    }

    public class LlLI1 implements LliLiLl.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f27546IL1Iii;

        public LlLI1(int i) {
            this.f27546IL1Iii = i;
        }

        @Override // LliLiLl.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(int[] iArr) {
            PictureSelectorPreviewFragment.this.m7071LI1l(iArr[0], iArr[1], this.f27546IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$Ll丨1, reason: invalid class name */
    public class Ll1 implements i1IlIiLI.I1I {
        public Ll1() {
        }

        @Override // i1IlIiLI.I1I
        public void I1I() {
            PictureSelectorPreviewFragment.this.m7067IiLi();
        }

        @Override // i1IlIiLI.I1I
        public void IL1Iii(boolean z) {
            PictureSelectorPreviewFragment.this.LLlIiil(z);
        }

        @Override // i1IlIiLI.I1I
        public void ILil(MagicalView magicalView, boolean z) {
            PictureSelectorPreviewFragment.this.m7072Lii1ii(magicalView, z);
        }

        @Override // i1IlIiLI.I1I
        public void Ilil() {
            PictureSelectorPreviewFragment.this.LLIIllII();
        }

        @Override // i1IlIiLI.I1I
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void mo7090IL(float f) {
            PictureSelectorPreviewFragment.this.il(f);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements LliLiLl.ILil {
        public L11I() {
        }

        @Override // LliLiLl.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(int[] iArr) {
            PictureSelectorPreviewFragment.this.m7083L1l(iArr);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$L丨lLLL, reason: invalid class name */
    public class LlLLL implements BasePreviewHolder.IL1Iii {
        public LlLLL() {
        }

        public /* synthetic */ LlLLL(PictureSelectorPreviewFragment pictureSelectorPreviewFragment, Ll1 ll1) {
            this();
        }

        @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder.IL1Iii
        public void IL1Iii() {
            if (PictureSelectorPreviewFragment.this.f7920LlIl.f651IIi) {
                PictureSelectorPreviewFragment.this.I1LilL();
                return;
            }
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.f27530L1iI1) {
                if (pictureSelectorPreviewFragment.f7920LlIl.f657LIll) {
                    PictureSelectorPreviewFragment.this.f27537iIilII1.iIlLiL();
                    return;
                } else {
                    PictureSelectorPreviewFragment.this.i1iL1();
                    return;
                }
            }
            if (pictureSelectorPreviewFragment.f7794iiIIi11 || !pictureSelectorPreviewFragment.f7920LlIl.f657LIll) {
                PictureSelectorPreviewFragment.this.m7192lliiI1();
            } else {
                PictureSelectorPreviewFragment.this.f27537iIilII1.iIlLiL();
            }
        }

        @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder.IL1Iii
        public void ILil(LocalMedia localMedia) {
            if (PictureSelectorPreviewFragment.this.f7920LlIl.f654L11) {
                return;
            }
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.f27530L1iI1) {
                pictureSelectorPreviewFragment.m7088I(localMedia);
            }
        }

        @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder.IL1Iii
        public void I1I(String str) {
            if (TextUtils.isEmpty(str)) {
                PictureSelectorPreviewFragment.this.f27536iI.setTitle((PictureSelectorPreviewFragment.this.f7788I + 1) + "/" + PictureSelectorPreviewFragment.this.f27528I1IILIIL);
                return;
            }
            PictureSelectorPreviewFragment.this.f27536iI.setTitle(str);
        }
    }

    public class iIi1 implements LliLiLl.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ LocalMedia f27552IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ LliLiLl.ILil f27553ILil;

        public iIi1(LocalMedia localMedia, LliLiLl.ILil iLil) {
            this.f27552IL1Iii = localMedia;
            this.f27553ILil = iLil;
        }

        @Override // LliLiLl.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(p095iIlI.ILil iLil) {
            if (iLil.I1I() > 0) {
                this.f27552IL1Iii.m7232iil1(iLil.I1I());
            }
            if (iLil.ILil() > 0) {
                this.f27552IL1Iii.LL(iLil.ILil());
            }
            LliLiLl.ILil iLil2 = this.f27553ILil;
            if (iLil2 != null) {
                iLil2.IL1Iii(new int[]{this.f27552IL1Iii.getWidth(), this.f27552IL1Iii.getHeight()});
            }
        }
    }

    public class iIlLiL implements LliLiLl.ILil {
        public iIlLiL() {
        }

        @Override // LliLiLl.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(int[] iArr) {
            PictureSelectorPreviewFragment.this.m7076iL11ll(iArr);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends BottomNavBar.ILil {
        public iILLL1() {
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.ILil
        public void I1I() {
            int currentItem = PictureSelectorPreviewFragment.this.f27535i1.getCurrentItem();
            if (PictureSelectorPreviewFragment.this.f7800li11.size() > currentItem) {
                PictureSelectorPreviewFragment.this.m7188lIlii((LocalMedia) PictureSelectorPreviewFragment.this.f7800li11.get(currentItem), false);
            }
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.ILil
        public void IL1Iii() {
            PictureSelectorPreviewFragment.this.m7179iI1LI();
        }

        @Override // com.luck.picture.lib.widget.BottomNavBar.ILil
        public void ILil() {
            PictureSelectorPreviewFragment.this.f7920LlIl.getClass();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$lIi丨I, reason: invalid class name */
    public class lIiI extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f7817ill;

        public lIiI(boolean z) {
            this.f7817ill = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PictureSelectorPreviewFragment.this.f27539l1Lll = false;
            if (LIIiL.lIiI.Ilil() && PictureSelectorPreviewFragment.this.isAdded()) {
                Window window = PictureSelectorPreviewFragment.this.requireActivity().getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (!this.f7817ill) {
                    attributes.flags &= -1025;
                    window.setAttributes(attributes);
                    window.clearFlags(512);
                } else {
                    attributes.flags |= 1024;
                    attributes.layoutInDisplayCutoutMode = 1;
                    window.setAttributes(attributes);
                    window.addFlags(512);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$lI丨lii, reason: invalid class name */
    public class lIlii implements LliLiLl.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ LocalMedia f27557IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ LliLiLl.ILil f27558ILil;

        public lIlii(LocalMedia localMedia, LliLiLl.ILil iLil) {
            this.f27557IL1Iii = localMedia;
            this.f27558ILil = iLil;
        }

        @Override // LliLiLl.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(p095iIlI.ILil iLil) {
            if (iLil.I1I() > 0) {
                this.f27557IL1Iii.m7232iil1(iLil.I1I());
            }
            if (iLil.ILil() > 0) {
                this.f27557IL1Iii.LL(iLil.ILil());
            }
            LliLiLl.ILil iLil2 = this.f27558ILil;
            if (iLil2 != null) {
                iLil2.IL1Iii(new int[]{this.f27557IL1Iii.getWidth(), this.f27557IL1Iii.getHeight()});
            }
        }
    }

    public class llliI extends TitleBar.IL1Iii {
        public llliI() {
        }

        @Override // com.luck.picture.lib.widget.TitleBar.IL1Iii
        public void IL1Iii() {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.f27530L1iI1) {
                if (pictureSelectorPreviewFragment.f7920LlIl.f657LIll) {
                    PictureSelectorPreviewFragment.this.f27537iIilII1.iIlLiL();
                    return;
                } else {
                    PictureSelectorPreviewFragment.this.i1iL1();
                    return;
                }
            }
            if (pictureSelectorPreviewFragment.f7794iiIIi11 || !pictureSelectorPreviewFragment.f7920LlIl.f657LIll) {
                PictureSelectorPreviewFragment.this.m7192lliiI1();
            } else {
                PictureSelectorPreviewFragment.this.f27537iIilII1.iIlLiL();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$ll丨L1ii, reason: invalid class name */
    public class llL1ii implements LliLiLl.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f27560IL1Iii;

        public llL1ii(int i) {
            this.f27560IL1Iii = i;
        }

        @Override // LliLiLl.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(int[] iArr) {
            PictureSelectorPreviewFragment.this.m7071LI1l(iArr[0], iArr[1], this.f27560IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements PreviewGalleryAdapter.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ItemTouchHelper f27562IL1Iii;

        public lLi1LL(ItemTouchHelper itemTouchHelper) {
            this.f27562IL1Iii = itemTouchHelper;
        }

        @Override // com.luck.picture.lib.adapter.holder.PreviewGalleryAdapter.IL
        public void IL1Iii(RecyclerView.ViewHolder viewHolder, int i, View view) {
            ((Vibrator) PictureSelectorPreviewFragment.this.getActivity().getSystemService("vibrator")).vibrate(50L);
            if (PictureSelectorPreviewFragment.this.f78011.getItemCount() != PictureSelectorPreviewFragment.this.f7920LlIl.f21864ILL) {
                this.f27562IL1Iii.startDrag(viewHolder);
            } else if (viewHolder.getLayoutPosition() != PictureSelectorPreviewFragment.this.f78011.getItemCount() - 1) {
                this.f27562IL1Iii.startDrag(viewHolder);
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2526il implements LliLiLl.ILil {
        public C2526il() {
        }

        @Override // LliLiLl.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(int[] iArr) {
            PictureSelectorPreviewFragment.this.m7083L1l(iArr);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$丨lL, reason: invalid class name */
    public class lL extends LliLiLl.IiL {
        public lL() {
        }

        @Override // LliLiLl.IiL
        public void IL1Iii(ArrayList arrayList, boolean z) {
            PictureSelectorPreviewFragment.this.m7069IlLLl(arrayList, z);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$丨l丨, reason: invalid class name */
    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PictureSelectorPreviewFragment.this.m7084iIli1();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorPreviewFragment$丨丨丨1丨, reason: invalid class name */
    public class C1 implements View.OnClickListener {
        public C1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment.f27530L1iI1) {
                pictureSelectorPreviewFragment.m7084iIli1();
                return;
            }
            LocalMedia localMedia = (LocalMedia) pictureSelectorPreviewFragment.f7800li11.get(pictureSelectorPreviewFragment.f27535i1.getCurrentItem());
            PictureSelectorPreviewFragment pictureSelectorPreviewFragment2 = PictureSelectorPreviewFragment.this;
            if (pictureSelectorPreviewFragment2.m7188lIlii(localMedia, pictureSelectorPreviewFragment2.f7791iIl1il.isSelected()) == 0) {
                PictureSelectorPreviewFragment.this.f7920LlIl.getClass();
                PictureSelectorPreviewFragment pictureSelectorPreviewFragment3 = PictureSelectorPreviewFragment.this;
                pictureSelectorPreviewFragment3.f7791iIl1il.startAnimation(AnimationUtils.loadAnimation(pictureSelectorPreviewFragment3.getContext(), R$anim.ps_anim_modal_in));
            }
        }
    }

    public final void I1LilL() {
        if (this.f27539l1Lll) {
            return;
        }
        boolean z = this.f27536iI.getTranslationY() == 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        float f = z ? 0.0f : -this.f27536iI.getHeight();
        float f2 = z ? -this.f27536iI.getHeight() : 0.0f;
        float f3 = z ? 1.0f : 0.0f;
        float f4 = z ? 0.0f : 1.0f;
        for (int i = 0; i < this.f7797iILiiLl.size(); i++) {
            View view = (View) this.f7797iILiiLl.get(i);
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", f3, f4));
            if (view instanceof TitleBar) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(view, "translationY", f, f2));
            }
        }
        animatorSet.setDuration(350L);
        animatorSet.start();
        this.f27539l1Lll = true;
        animatorSet.addListener(new lIiI(z));
        if (z) {
            m70851();
        } else {
            l1L();
        }
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public void m7075iIL(ViewGroup viewGroup) {
        I1LI11.lLi1LL lli1llI1I = this.f7920LlIl.f665iI1L1Ll.I1I();
        if (lli1llI1I.iIilII1()) {
            this.f7792iI1LI = new RecyclerView(getContext());
            if (LIIiL.lIlii.I1I(lli1llI1I.Lil())) {
                this.f7792iI1LI.setBackgroundResource(lli1llI1I.Lil());
            } else {
                this.f7792iI1LI.setBackgroundResource(R$drawable.ps_preview_gallery_bg);
            }
            viewGroup.addView(this.f7792iI1LI);
            ViewGroup.LayoutParams layoutParams = this.f7792iI1LI.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
                layoutParams2.bottomToTop = R$id.bottom_nar_bar;
                layoutParams2.startToStart = 0;
                layoutParams2.endToEnd = 0;
            }
            ILil iLil = new ILil(getContext());
            RecyclerView.ItemAnimator itemAnimator = this.f7792iI1LI.getItemAnimator();
            if (itemAnimator != null) {
                ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            }
            if (this.f7792iI1LI.getItemDecorationCount() == 0) {
                this.f7792iI1LI.addItemDecoration(new HorizontalItemDecoration(Integer.MAX_VALUE, LIIiL.lLi1LL.IL1Iii(getContext(), 6.0f)));
            }
            iLil.setOrientation(0);
            this.f7792iI1LI.setLayoutManager(iLil);
            if (this.f7920LlIl.m1107iILLL1() > 0) {
                this.f7792iI1LI.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(getContext(), R$anim.ps_anim_layout_fall_enter));
            }
            this.f78011 = new PreviewGalleryAdapter(this.f7920LlIl, this.f7794iiIIi11);
            LIIIiI((LocalMedia) this.f7800li11.get(this.f7788I));
            this.f7792iI1LI.setAdapter(this.f78011);
            this.f78011.setItemClickListener(new I1I());
            if (this.f7920LlIl.m1107iILLL1() > 0) {
                this.f7792iI1LI.setVisibility(0);
            } else {
                this.f7792iI1LI.setVisibility(4);
            }
            m7077ii1(this.f7792iI1LI);
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new IL());
            itemTouchHelper.attachToRecyclerView(this.f7792iI1LI);
            this.f78011.setItemLongClickListener(new lLi1LL(itemTouchHelper));
        }
    }

    public void il(float f) {
        for (int i = 0; i < this.f7797iILiiLl.size(); i++) {
            if (!(this.f7797iILiiLl.get(i) instanceof TitleBar)) {
                ((View) this.f7797iILiiLl.get(i)).setAlpha(f);
            }
        }
    }

    public final void l1L() {
        for (int i = 0; i < this.f7797iILiiLl.size(); i++) {
            ((View) this.f7797iILiiLl.get(i)).setEnabled(true);
        }
        this.f7789LIl.getEditor().setEnabled(true);
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Li1iLi(bundle);
        this.f7793iILilI = bundle != null;
        this.f27538ill1LI1l = LIIiL.lLi1LL.Ilil(getContext());
        this.f7798lIIiIlL = LIIiL.lLi1LL.m1935iILLL1(getContext());
        this.f27536iI = (PreviewTitleBar) view.findViewById(R$id.title_bar);
        this.f7791iIl1il = (TextView) view.findViewById(R$id.ps_tv_selected);
        this.f27531LI11 = (TextView) view.findViewById(R$id.ps_tv_selected_word);
        this.f27533LiL1 = view.findViewById(R$id.select_click_area);
        this.f27534Liil1L1l = (CompleteSelectView) view.findViewById(R$id.ps_complete_select);
        this.f27537iIilII1 = (MagicalView) view.findViewById(R$id.magical);
        this.f27535i1 = new ViewPager2(getContext());
        this.f7789LIl = (PreviewBottomNavBar) view.findViewById(R$id.bottom_nar_bar);
        this.f27537iIilII1.setMagicalContent(this.f27535i1);
        m7079il1L();
        m7081lIiILl1();
        m7077ii1(this.f27536iI, this.f7791iIl1il, this.f27531LI11, this.f27533LiL1, this.f27534Liil1L1l, this.f7789LIl);
        lILIlI();
        LI1();
        m7070IiILI(this.f7800li11);
        if (this.f27530L1iI1) {
            IliI();
        } else {
            illl();
            m7075iIL((ViewGroup) view);
            I1i1LL1();
        }
        LIlIlIL();
    }

    /* JADX INFO: renamed from: 丨丨1, reason: contains not printable characters */
    public final void m70851() {
        for (int i = 0; i < this.f7797iILiiLl.size(); i++) {
            ((View) this.f7797iILiiLl.get(i)).setEnabled(false);
        }
        this.f7789LIl.getEditor().setEnabled(false);
    }

    private void I1i1LL1() {
        I1LI11.lLi1LL lli1llI1I = this.f7920LlIl.f665iI1L1Ll.I1I();
        if (LIIiL.lIlii.I1I(lli1llI1I.LL1IL())) {
            this.f7791iIl1il.setBackgroundResource(lli1llI1I.LL1IL());
        } else if (LIIiL.lIlii.I1I(lli1llI1I.m104L1l())) {
            this.f7791iIl1il.setBackgroundResource(lli1llI1I.m104L1l());
        }
        if (LIIiL.lIlii.I1I(lli1llI1I.llI())) {
            this.f27531LI11.setText(getString(lli1llI1I.llI()));
        } else if (LIIiL.lIlii.m1931lLi1LL(lli1llI1I.m124LLlI1())) {
            this.f27531LI11.setText(lli1llI1I.m124LLlI1());
        } else {
            this.f27531LI11.setText("");
        }
        if (LIIiL.lIlii.ILil(lli1llI1I.m111l1IIi1())) {
            this.f27531LI11.setTextSize(lli1llI1I.m111l1IIi1());
        }
        if (LIIiL.lIlii.I1I(lli1llI1I.m123())) {
            this.f27531LI11.setTextColor(lli1llI1I.m123());
        }
        if (LIIiL.lIlii.ILil(lli1llI1I.m99L111())) {
            if (this.f7791iIl1il.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                if (this.f7791iIl1il.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.f7791iIl1il.getLayoutParams())).rightMargin = lli1llI1I.m99L111();
                }
            } else if (this.f7791iIl1il.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.f7791iIl1il.getLayoutParams()).rightMargin = lli1llI1I.m99L111();
            }
        }
        this.f27534Liil1L1l.I1I();
        this.f27534Liil1L1l.setSelectedChange(true);
        if (lli1llI1I.m93ILLIi()) {
            if (this.f27534Liil1L1l.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f27534Liil1L1l.getLayoutParams();
                int i = R$id.title_bar;
                layoutParams.topToTop = i;
                ((ConstraintLayout.LayoutParams) this.f27534Liil1L1l.getLayoutParams()).bottomToBottom = i;
                if (this.f7920LlIl.f651IIi) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.f27534Liil1L1l.getLayoutParams())).topMargin = LIIiL.lLi1LL.m1934L11I(getContext());
                }
            } else if ((this.f27534Liil1L1l.getLayoutParams() instanceof RelativeLayout.LayoutParams) && this.f7920LlIl.f651IIi) {
                ((RelativeLayout.LayoutParams) this.f27534Liil1L1l.getLayoutParams()).topMargin = LIIiL.lLi1LL.m1934L11I(getContext());
            }
        }
        if (lli1llI1I.m109ili11()) {
            if (this.f7791iIl1il.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f7791iIl1il.getLayoutParams();
                int i2 = R$id.bottom_nar_bar;
                layoutParams2.topToTop = i2;
                ((ConstraintLayout.LayoutParams) this.f7791iIl1il.getLayoutParams()).bottomToBottom = i2;
                ((ConstraintLayout.LayoutParams) this.f27531LI11.getLayoutParams()).topToTop = i2;
                ((ConstraintLayout.LayoutParams) this.f27531LI11.getLayoutParams()).bottomToBottom = i2;
                ((ConstraintLayout.LayoutParams) this.f27533LiL1.getLayoutParams()).topToTop = i2;
                ((ConstraintLayout.LayoutParams) this.f27533LiL1.getLayoutParams()).bottomToBottom = i2;
            }
        } else if (this.f7920LlIl.f651IIi) {
            if (this.f27531LI11.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.f27531LI11.getLayoutParams())).topMargin = LIIiL.lLi1LL.m1934L11I(getContext());
            } else if (this.f27531LI11.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.f27531LI11.getLayoutParams()).topMargin = LIIiL.lLi1LL.m1934L11I(getContext());
            }
        }
        this.f27534Liil1L1l.setOnClickListener(new I11L(lli1llI1I));
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public static PictureSelectorPreviewFragment m7041IiL() {
        PictureSelectorPreviewFragment pictureSelectorPreviewFragment = new PictureSelectorPreviewFragment();
        pictureSelectorPreviewFragment.setArguments(new Bundle());
        return pictureSelectorPreviewFragment;
    }

    private void LI1() {
        if (this.f7920LlIl.f665iI1L1Ll.m65IL().I11li1()) {
            this.f27536iI.setVisibility(8);
        }
        this.f27536iI.mo7299IL();
        this.f27536iI.setOnTitleBarListener(new llliI());
        this.f27536iI.setTitle((this.f7788I + 1) + "/" + this.f27528I1IILIIL);
        this.f27536iI.getImageDelete().setOnClickListener(new l());
        this.f27533LiL1.setOnClickListener(new C1());
        this.f7791iIl1il.setOnClickListener(new IL1Iii());
    }

    private void illl() {
        this.f7789LIl.mo7294lLi1LL();
        this.f7789LIl.m7292IiL();
        this.f7789LIl.setOnBottomNavBarListener(new iILLL1());
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public void m7067IiLi() {
        if (this.f27530L1iI1 && m7173LlIl() && m7087IiL()) {
            mo7080ili11();
        } else {
            m7192lliiI1();
        }
    }

    public final void IlILI(LocalMedia localMedia, boolean z, LliLiLl.ILil iLil) {
        if (!z || ((localMedia.getWidth() > 0 && localMedia.getHeight() > 0 && localMedia.getWidth() <= localMedia.getHeight()) || !this.f7920LlIl.f673iil1)) {
            iLil.IL1Iii(new int[]{localMedia.getWidth(), localMedia.getHeight()});
        } else {
            this.f27535i1.setAlpha(0.0f);
            LIIiL.ILL.m1899lIiI(getContext(), localMedia.m7229iILLL1(), new iIi1(localMedia, iLil));
        }
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public final boolean m7068IlILil() {
        PicturePreviewAdapter picturePreviewAdapter = this.f7795ili11;
        return picturePreviewAdapter != null && picturePreviewAdapter.m7113IL(this.f27535i1.getCurrentItem());
    }

    public final void Ili() {
        this.f7924++;
        this.f7920LlIl.getClass();
        this.f7919L11.mo2186lLi1LL(this.f7803i11LL, this.f7924, this.f7920LlIl.f650I, new lL());
    }

    public final void IliI() {
        this.f27536iI.getImageDelete().setVisibility(this.f27540lL ? 0 : 8);
        this.f7791iIl1il.setVisibility(8);
        this.f7789LIl.setVisibility(8);
        this.f27534Liil1L1l.setVisibility(8);
    }

    public final void L11LlL() {
        BasePreviewHolder basePreviewHolderILil;
        PicturePreviewAdapter picturePreviewAdapter = this.f7795ili11;
        if (picturePreviewAdapter == null || (basePreviewHolderILil = picturePreviewAdapter.ILil(this.f27535i1.getCurrentItem())) == null) {
            return;
        }
        basePreviewHolderILil.mo7124Ll1();
    }

    /* JADX INFO: renamed from: LI1丨l, reason: contains not printable characters */
    public final void m7071LI1l(int i, int i2, int i3) {
        int i4;
        int i5;
        this.f27537iIilII1.m7280LlLLL(i, i2, true);
        if (this.f7802i11i) {
            i3++;
        }
        ViewParams viewParamsM9985IL = i1IlIiLI.IL1Iii.m9985IL(i3);
        if (viewParamsM9985IL == null || i == 0) {
            i4 = i2;
            i5 = i;
        } else if (i2 != 0) {
            this.f27537iIilII1.m7286(viewParamsM9985IL.f7992ill, viewParamsM9985IL.f7993, viewParamsM9985IL.f7990L11, viewParamsM9985IL.f7991LlIl, i, i2);
            return;
        } else {
            i5 = i;
            i4 = i2;
        }
        this.f27537iIilII1.m7286(0, 0, 0, 0, i5, i4);
    }

    public final void LIIIiI(LocalMedia localMedia) {
        if (this.f78011 == null || !this.f7920LlIl.f665iI1L1Ll.I1I().iIilII1()) {
            return;
        }
        this.f78011.m7154IiL(localMedia);
    }

    public void LLI(boolean z, String str, boolean z2, int i, int i2, int i3, long j, ArrayList arrayList) {
        this.f7924 = i3;
        this.f7803i11LL = j;
        this.f7800li11 = arrayList;
        this.f27528I1IILIIL = i2;
        this.f7788I = i;
        this.f27527I1 = str;
        this.f7802i11i = z2;
        this.f7794iiIIi11 = z;
    }

    public void LLIIllII() {
        BasePreviewHolder basePreviewHolderILil = this.f7795ili11.ILil(this.f27535i1.getCurrentItem());
        if (basePreviewHolderILil == null) {
            return;
        }
        if (basePreviewHolderILil.f7844iILLL1.getVisibility() == 8) {
            basePreviewHolderILil.f7844iILLL1.setVisibility(0);
        }
        if (basePreviewHolderILil instanceof PreviewVideoHolder) {
            PreviewVideoHolder previewVideoHolder = (PreviewVideoHolder) basePreviewHolderILil;
            if (previewVideoHolder.f7902L11I.getVisibility() == 0) {
                previewVideoHolder.f7902L11I.setVisibility(8);
            }
        }
    }

    public boolean LLii1I(LocalMedia localMedia) {
        return this.f7920LlIl.m1105IiL().contains(localMedia);
    }

    public void LLlIiil(boolean z) {
        BasePreviewHolder basePreviewHolderILil;
        ViewParams viewParamsM9985IL = i1IlIiLI.IL1Iii.m9985IL(this.f7802i11i ? this.f7788I + 1 : this.f7788I);
        if (viewParamsM9985IL == null || (basePreviewHolderILil = this.f7795ili11.ILil(this.f27535i1.getCurrentItem())) == null) {
            return;
        }
        basePreviewHolderILil.f7844iILLL1.getLayoutParams().width = viewParamsM9985IL.f7990L11;
        basePreviewHolderILil.f7844iILLL1.getLayoutParams().height = viewParamsM9985IL.f7991LlIl;
        basePreviewHolderILil.f7844iILLL1.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    public void Li1iLi(Bundle bundle) {
        if (bundle != null) {
            this.f7924 = bundle.getInt("com.luck.picture.lib.current_page", 1);
            this.f7803i11LL = bundle.getLong("com.luck.picture.lib.current_bucketId", -1L);
            this.f7788I = bundle.getInt("com.luck.picture.lib.current_preview_position", this.f7788I);
            this.f7802i11i = bundle.getBoolean("com.luck.picture.lib.display_camera", this.f7802i11i);
            this.f27528I1IILIIL = bundle.getInt("com.luck.picture.lib.current_album_total", this.f27528I1IILIIL);
            this.f27530L1iI1 = bundle.getBoolean("com.luck.picture.lib.external_preview", this.f27530L1iI1);
            this.f27540lL = bundle.getBoolean("com.luck.picture.lib.external_preview_display_delete", this.f27540lL);
            this.f7794iiIIi11 = bundle.getBoolean("com.luck.picture.lib.bottom_preview", this.f7794iiIIi11);
            this.f27527I1 = bundle.getString("com.luck.picture.lib.current_album_name", "");
            if (this.f7800li11.size() == 0) {
                this.f7800li11.addAll(new ArrayList(this.f7920LlIl.f21869L1li1));
            }
        }
    }

    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public void m7072Lii1ii(MagicalView magicalView, boolean z) {
        int width;
        int height;
        BasePreviewHolder basePreviewHolderILil = this.f7795ili11.ILil(this.f27535i1.getCurrentItem());
        if (basePreviewHolderILil == null) {
            return;
        }
        LocalMedia localMedia = (LocalMedia) this.f7800li11.get(this.f27535i1.getCurrentItem());
        if (!localMedia.m7234ill() || localMedia.m7224Ll1() <= 0 || localMedia.ILL() <= 0) {
            width = localMedia.getWidth();
            height = localMedia.getHeight();
        } else {
            width = localMedia.m7224Ll1();
            height = localMedia.ILL();
        }
        if (LIIiL.ILL.m1893ILl(width, height)) {
            basePreviewHolderILil.f7844iILLL1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            basePreviewHolderILil.f7844iILLL1.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        if (basePreviewHolderILil instanceof PreviewVideoHolder) {
            PreviewVideoHolder previewVideoHolder = (PreviewVideoHolder) basePreviewHolderILil;
            if (this.f7920LlIl.f21871LII) {
                ii1(this.f27535i1.getCurrentItem());
            } else {
                if (previewVideoHolder.f7902L11I.getVisibility() != 8 || m7068IlILil()) {
                    return;
                }
                previewVideoHolder.f7902L11I.setVisibility(0);
            }
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    public void Liil1L1l(boolean z) {
        if (this.f7920LlIl.f665iI1L1Ll.I1I().i1() && this.f7920LlIl.f665iI1L1Ll.I1I().m100LIl()) {
            int i = 0;
            while (i < this.f7920LlIl.m1107iILLL1()) {
                LocalMedia localMedia = (LocalMedia) this.f7920LlIl.m1105IiL().get(i);
                i++;
                localMedia.m7236iILiiLl(i);
            }
        }
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public PicturePreviewAdapter m7073LilI() {
        return new PicturePreviewAdapter(this.f7920LlIl);
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    public void i1() {
        if (this.f7920LlIl.f651IIi) {
            l1L();
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: iI1i丨I */
    public void mo7025iI1iI() {
        this.f7789LIl.m7293iILLL1();
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public final void m7076iL11ll(int[] iArr) {
        int i;
        int i2;
        ViewParams viewParamsM9985IL = i1IlIiLI.IL1Iii.m9985IL(this.f7802i11i ? this.f7788I + 1 : this.f7788I);
        if (viewParamsM9985IL == null || (i = iArr[0]) == 0 || (i2 = iArr[1]) == 0) {
            this.f27537iIilII1.m7286(0, 0, 0, 0, iArr[0], iArr[1]);
            this.f27537iIilII1.LL1IL(iArr[0], iArr[1], false);
        } else {
            this.f27537iIilII1.m7286(viewParamsM9985IL.f7992ill, viewParamsM9985IL.f7993, viewParamsM9985IL.f7990L11, viewParamsM9985IL.f7991LlIl, i, i2);
            this.f27537iIilII1.m7282lIII();
        }
    }

    public final void ii1(int i) {
        this.f27535i1.post(new Lil(i));
    }

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public void m7077ii1(View... viewArr) {
        Collections.addAll(this.f7797iILiiLl, viewArr);
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public final void m7078iiLL(int i) {
        LocalMedia localMedia = (LocalMedia) this.f7800li11.get(i);
        if (p026I1L.I1I.m1091L11I(localMedia.m7252lL())) {
            IlILI(localMedia, false, new LlLI1(i));
        } else {
            l11(localMedia, false, new llL1ii(i));
        }
    }

    /* JADX INFO: renamed from: il1L丨, reason: contains not printable characters */
    public final void m7079il1L() {
        ArrayList arrayList;
        I1LI11.lLi1LL lli1llI1I = this.f7920LlIl.f665iI1L1Ll.I1I();
        if (LIIiL.lIlii.I1I(lli1llI1I.m113lIII())) {
            this.f27537iIilII1.setBackgroundColor(lli1llI1I.m113lIII());
            return;
        }
        if (this.f7920LlIl.f21862IL1Iii == p026I1L.IL.ILil() || ((arrayList = this.f7800li11) != null && arrayList.size() > 0 && p026I1L.I1I.m1088IL(((LocalMedia) this.f7800li11.get(0)).m7252lL()))) {
            this.f27537iIilII1.setBackgroundColor(ContextCompat.getColor(getContext(), R$color.ps_color_white));
        } else {
            this.f27537iIilII1.setBackgroundColor(ContextCompat.getColor(getContext(), R$color.ps_color_black));
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public void mo7080ili11() {
        PicturePreviewAdapter picturePreviewAdapter = this.f7795ili11;
        if (picturePreviewAdapter != null) {
            picturePreviewAdapter.destroy();
        }
        super.mo7080ili11();
    }

    public final void l1ILIl(boolean z, LocalMedia localMedia) {
        if (this.f78011 == null || !this.f7920LlIl.f665iI1L1Ll.I1I().iIilII1()) {
            return;
        }
        if (this.f7792iI1LI.getVisibility() == 4) {
            this.f7792iI1LI.setVisibility(0);
        }
        if (z) {
            if (this.f7920LlIl.f697il == 1) {
                this.f78011.clear();
            }
            this.f78011.Ilil(localMedia);
            this.f7792iI1LI.smoothScrollToPosition(this.f78011.getItemCount() - 1);
            return;
        }
        this.f78011.ILL(localMedia);
        if (this.f7920LlIl.m1107iILLL1() == 0) {
            this.f7792iI1LI.setVisibility(4);
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    public void l1Lll(boolean z, LocalMedia localMedia) {
        this.f7791iIl1il.setSelected(this.f7920LlIl.m1105IiL().contains(localMedia));
        this.f7789LIl.m7292IiL();
        this.f27534Liil1L1l.setSelectedChange(true);
        m7089LllL(localMedia);
        l1ILIl(z, localMedia);
    }

    public void lILIlI() {
        if (this.f27530L1iI1) {
            return;
        }
        this.f7920LlIl.getClass();
        this.f7919L11 = this.f7920LlIl.f672iiIIi11 ? new p052LLIl11l.IL(llI(), this.f7920LlIl) : new p052LLIl11l.ILil(llI(), this.f7920LlIl);
    }

    public void lILi1lLl(int i, int i2, ArrayList arrayList, boolean z) {
        this.f7800li11 = arrayList;
        this.f27528I1IILIIL = i2;
        this.f7788I = i;
        this.f27540lL = z;
        this.f27530L1iI1 = true;
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void mo7082li11(Intent intent) {
        if (this.f7800li11.size() > this.f27535i1.getCurrentItem()) {
            LocalMedia localMedia = (LocalMedia) this.f7800li11.get(this.f27535i1.getCurrentItem());
            Uri uriILil = p026I1L.IL1Iii.ILil(intent);
            localMedia.m7238lIIiIlL(uriILil != null ? uriILil.getPath() : "");
            localMedia.m7248i11i(p026I1L.IL1Iii.m1099IiL(intent));
            localMedia.I1(p026I1L.IL1Iii.Ilil(intent));
            localMedia.L1iI1(p026I1L.IL1Iii.m1101lLi1LL(intent));
            localMedia.lL(p026I1L.IL1Iii.m1100iILLL1(intent));
            localMedia.l1Lll(p026I1L.IL1Iii.I1I(intent));
            localMedia.ill1LI1l(!TextUtils.isEmpty(localMedia.m7216ILl()));
            localMedia.I1IILIIL(p026I1L.IL1Iii.m1098IL(intent));
            localMedia.LI11(localMedia.m7234ill());
            localMedia.li(localMedia.m7216ILl());
            if (this.f7920LlIl.m1105IiL().contains(localMedia)) {
                LocalMedia localMediaM7225L11I = localMedia.m7225L11I();
                if (localMediaM7225L11I != null) {
                    localMediaM7225L11I.m7238lIIiIlL(localMedia.m7216ILl());
                    localMediaM7225L11I.ill1LI1l(localMedia.m7234ill());
                    localMediaM7225L11I.LI11(localMedia.m7219L11());
                    localMediaM7225L11I.I1IILIIL(localMedia.m7239lIiI());
                    localMediaM7225L11I.li(localMedia.m7216ILl());
                    localMediaM7225L11I.m7248i11i(p026I1L.IL1Iii.m1099IiL(intent));
                    localMediaM7225L11I.I1(p026I1L.IL1Iii.Ilil(intent));
                    localMediaM7225L11I.L1iI1(p026I1L.IL1Iii.m1101lLi1LL(intent));
                    localMediaM7225L11I.lL(p026I1L.IL1Iii.m1100iILLL1(intent));
                    localMediaM7225L11I.l1Lll(p026I1L.IL1Iii.I1I(intent));
                }
                LL(localMedia);
            } else {
                m7188lIlii(localMedia, false);
            }
            this.f7795ili11.notifyItemChanged(this.f27535i1.getCurrentItem());
            LIIIiI(localMedia);
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        PicturePreviewAdapter picturePreviewAdapter = this.f7795ili11;
        if (picturePreviewAdapter != null) {
            picturePreviewAdapter.destroy();
        }
        ViewPager2 viewPager2 = this.f27535i1;
        if (viewPager2 != null) {
            viewPager2.unregisterOnPageChangeCallback(this.f7799l);
        }
        super.onDestroy();
    }

    /* JADX INFO: renamed from: 丨L1l, reason: contains not printable characters */
    public final void m7083L1l(int[] iArr) {
        int i;
        this.f27537iIilII1.m7280LlLLL(iArr[0], iArr[1], false);
        ViewParams viewParamsM9985IL = i1IlIiLI.IL1Iii.m9985IL(this.f7802i11i ? this.f7788I + 1 : this.f7788I);
        if (viewParamsM9985IL == null || ((i = iArr[0]) == 0 && iArr[1] == 0)) {
            this.f27535i1.post(new ILL(iArr));
            this.f27537iIilII1.setBackgroundAlpha(1.0f);
            for (int i2 = 0; i2 < this.f7797iILiiLl.size(); i2++) {
                ((View) this.f7797iILiiLl.get(i2)).setAlpha(1.0f);
            }
        } else {
            this.f27537iIilII1.m7286(viewParamsM9985IL.f7992ill, viewParamsM9985IL.f7993, viewParamsM9985IL.f7990L11, viewParamsM9985IL.f7991LlIl, i, iArr[1]);
            this.f27537iIilII1.m7283iILLl(false);
        }
        ObjectAnimator.ofFloat(this.f27535i1, "alpha", 0.0f, 1.0f).setDuration(50L).start();
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public final void m7084iIli1() {
        if (this.f27540lL) {
            this.f7920LlIl.getClass();
        }
    }

    /* JADX INFO: renamed from: 丨丨I11, reason: contains not printable characters */
    public void m7086I11(LocalMedia localMedia) {
        if (this.f7793iILilI || this.f7794iiIIi11 || !this.f7920LlIl.f657LIll) {
            return;
        }
        this.f27535i1.post(new IiL());
        if (p026I1L.I1I.m1091L11I(localMedia.m7252lL())) {
            IlILI(localMedia, !p026I1L.I1I.m1092iILLL1(localMedia.m7229iILLL1()), new L11I());
        } else {
            l11(localMedia, !p026I1L.I1I.m1092iILLL1(localMedia.m7229iILLL1()), new C2526il());
        }
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public final boolean m7087IiL() {
        return !this.f7794iiIIi11 && this.f7920LlIl.f657LIll;
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public final void m7088I(LocalMedia localMedia) {
        this.f7920LlIl.getClass();
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public void m7089LllL(LocalMedia localMedia) {
        if (this.f7920LlIl.f665iI1L1Ll.I1I().i1() && this.f7920LlIl.f665iI1L1Ll.I1I().m100LIl()) {
            this.f7791iIl1il.setText("");
            for (int i = 0; i < this.f7920LlIl.m1107iILLL1(); i++) {
                LocalMedia localMedia2 = (LocalMedia) this.f7920LlIl.m1105IiL().get(i);
                if (TextUtils.equals(localMedia2.m7240lIII(), localMedia.m7240lIII()) || localMedia2.iIlLiL() == localMedia.iIlLiL()) {
                    localMedia.m7236iILiiLl(localMedia2.I11L());
                    localMedia2.LIlLi(localMedia.LL1IL());
                    this.f7791iIl1il.setText(LIIiL.iIlLiL.m1923iILLL1(Integer.valueOf(localMedia.I11L())));
                }
            }
        }
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final void m7069IlLLl(List list, boolean z) {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            this.f7790LlLiLL = z;
            if (z) {
                if (list.size() > 0) {
                    int size = this.f7800li11.size();
                    this.f7800li11.addAll(list);
                    this.f7795ili11.notifyItemRangeChanged(size, this.f7800li11.size());
                    return;
                }
                Ili();
            }
        }
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public final void m7070IiILI(ArrayList arrayList) {
        int i;
        boolean z;
        PicturePreviewAdapter picturePreviewAdapterM7073LilI = m7073LilI();
        this.f7795ili11 = picturePreviewAdapterM7073LilI;
        picturePreviewAdapterM7073LilI.setData(arrayList);
        this.f7795ili11.setOnPreviewEventListener(new LlLLL(this, null));
        this.f27535i1.setOrientation(0);
        this.f27535i1.setAdapter(this.f7795ili11);
        this.f7920LlIl.f21869L1li1.clear();
        if (arrayList.size() != 0 && this.f7788I < arrayList.size() && (i = this.f7788I) >= 0) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i);
            PreviewBottomNavBar previewBottomNavBar = this.f7789LIl;
            if (!p026I1L.I1I.m1091L11I(localMedia.m7252lL()) && !p026I1L.I1I.m1088IL(localMedia.m7252lL())) {
                z = false;
            } else {
                z = true;
            }
            previewBottomNavBar.m7298L11I(z);
            this.f7791iIl1il.setSelected(this.f7920LlIl.m1105IiL().contains(arrayList.get(this.f27535i1.getCurrentItem())));
            this.f27535i1.registerOnPageChangeCallback(this.f7799l);
            this.f27535i1.setPageTransformer(new MarginPageTransformer(LIIiL.lLi1LL.IL1Iii(llI(), 3.0f)));
            this.f27535i1.setCurrentItem(this.f7788I, false);
            Liil1L1l(false);
            m7089LllL((LocalMedia) arrayList.get(this.f7788I));
            m7086I11(localMedia);
            return;
        }
        mo7074LlLiLL();
    }

    public final void LIlIlIL() {
        float f = 1.0f;
        if (m7087IiL()) {
            if (!this.f7793iILilI) {
                f = 0.0f;
            }
            this.f27537iIilII1.setBackgroundAlpha(f);
            for (int i = 0; i < this.f7797iILiiLl.size(); i++) {
                if (!(this.f7797iILiiLl.get(i) instanceof TitleBar)) {
                    ((View) this.f7797iILiiLl.get(i)).setAlpha(f);
                }
            }
            return;
        }
        this.f27537iIilII1.setBackgroundAlpha(1.0f);
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void mo7074LlLiLL() {
        lLi();
    }

    public final void i1iL1() {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            if (this.f7920LlIl.f651IIi) {
                l1L();
            }
            mo7080ili11();
        }
    }

    public final void l11(LocalMedia localMedia, boolean z, LliLiLl.ILil iLil) {
        int iM7224Ll1;
        int iILL;
        boolean z2 = true;
        if (LIIiL.ILL.m1893ILl(localMedia.getWidth(), localMedia.getHeight())) {
            iM7224Ll1 = this.f27538ill1LI1l;
            iILL = this.f7798lIIiIlL;
        } else {
            int width = localMedia.getWidth();
            int height = localMedia.getHeight();
            if (z && ((width <= 0 || height <= 0 || width > height) && this.f7920LlIl.f673iil1)) {
                this.f27535i1.setAlpha(0.0f);
                LIIiL.ILL.m1898iILLL1(getContext(), localMedia.m7229iILLL1(), new lIlii(localMedia, iLil));
                z2 = false;
            }
            iM7224Ll1 = width;
            iILL = height;
        }
        if (localMedia.m7234ill() && localMedia.m7224Ll1() > 0 && localMedia.ILL() > 0) {
            iM7224Ll1 = localMedia.m7224Ll1();
            iILL = localMedia.ILL();
        }
        if (z2) {
            iLil.IL1Iii(new int[]{iM7224Ll1, iILL});
        }
    }

    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    public void m7081lIiILl1() {
        if (m7087IiL()) {
            this.f27537iIilII1.setOnMojitoViewCallback(new Ll1());
        }
    }

    public final void lLi() {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            if (this.f27530L1iI1) {
                if (this.f7920LlIl.f657LIll) {
                    this.f27537iIilII1.iIlLiL();
                    return;
                } else {
                    mo7080ili11();
                    return;
                }
            }
            if (this.f7794iiIIi11) {
                m7192lliiI1();
            } else if (this.f7920LlIl.f657LIll) {
                this.f27537iIilII1.iIlLiL();
            } else {
                m7192lliiI1();
            }
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (m7087IiL()) {
            int size = this.f7800li11.size();
            int i = this.f7788I;
            if (size > i) {
                LocalMedia localMedia = (LocalMedia) this.f7800li11.get(i);
                if (p026I1L.I1I.m1091L11I(localMedia.m7252lL())) {
                    IlILI(localMedia, false, new iIlLiL());
                } else {
                    l11(localMedia, false, new I11li1());
                }
            }
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        int i3;
        if (m7087IiL()) {
            return null;
        }
        I1LI11.IL ilIlil = this.f7920LlIl.f665iI1L1Ll.Ilil();
        if (ilIlil.f21063I1I != 0 && ilIlil.f56IL != 0) {
            FragmentActivity activity = getActivity();
            if (z) {
                i3 = ilIlil.f21063I1I;
            } else {
                i3 = ilIlil.f56IL;
            }
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, i3);
            if (z) {
                iIilII1();
                return animationLoadAnimation;
            }
            i1();
            return animationLoadAnimation;
        }
        return super.onCreateAnimation(i, z, i2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (m7068IlILil()) {
            L11LlL();
            this.f27529ILI1Ll = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f27529ILI1Ll) {
            L11LlL();
            this.f27529ILI1Ll = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("com.luck.picture.lib.current_page", this.f7924);
        bundle.putLong("com.luck.picture.lib.current_bucketId", this.f7803i11LL);
        bundle.putInt("com.luck.picture.lib.current_preview_position", this.f7788I);
        bundle.putInt("com.luck.picture.lib.current_album_total", this.f27528I1IILIIL);
        bundle.putBoolean("com.luck.picture.lib.external_preview", this.f27530L1iI1);
        bundle.putBoolean("com.luck.picture.lib.external_preview_display_delete", this.f27540lL);
        bundle.putBoolean("com.luck.picture.lib.display_camera", this.f7802i11i);
        bundle.putBoolean("com.luck.picture.lib.bottom_preview", this.f7794iiIIi11);
        bundle.putString("com.luck.picture.lib.current_album_name", this.f27527I1);
        this.f7920LlIl.m1104IL(this.f7800li11);
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo6983iILLl() {
        int iIL1Iii = p026I1L.ILil.IL1Iii(getContext(), 2, this.f7920LlIl);
        if (iIL1Iii != 0) {
            return iIL1Iii;
        }
        return R$layout.ps_fragment_preview;
    }
}
