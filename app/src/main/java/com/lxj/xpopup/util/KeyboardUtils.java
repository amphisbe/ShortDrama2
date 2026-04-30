package com.lxj.xpopup.util;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.lxj.xpopup.core.BasePopupView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class KeyboardUtils {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final SparseArray f27730IL1Iii = new SparseArray();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static int f27731ILil = 0;

    public static class IL1Iii implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ ILil f8247L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Window f8248ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int[] f8249;

        public IL1Iii(Window window, int[] iArr, ILil iLil) {
            this.f8248ill = window;
            this.f8249 = iArr;
            this.f8247L11 = iLil;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int iILil = KeyboardUtils.ILil(this.f8248ill);
            if (this.f8249[0] != iILil) {
                this.f8247L11.IL1Iii(iILil);
                this.f8249[0] = iILil;
            }
        }
    }

    public interface ILil {
        void IL1Iii(int i);
    }

    public static class SoftInputReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Context f8250ill;

        public SoftInputReceiver(Context context) {
            super(new Handler());
            this.f8250ill = context;
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i, Bundle bundle) {
            super.onReceiveResult(i, bundle);
            if (i == 1 || i == 3) {
                KeyboardUtils.m7354iILLL1(this.f8250ill);
            }
            this.f8250ill = null;
        }
    }

    public static void Ilil(Window window, BasePopupView basePopupView) {
        View viewFindViewById;
        if (basePopupView == null || (viewFindViewById = window.findViewById(R.id.content)) == null) {
            return;
        }
        SparseArray sparseArray = f27730IL1Iii;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) sparseArray.get(basePopupView.getId());
        if (onGlobalLayoutListener != null) {
            viewFindViewById.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            sparseArray.remove(basePopupView.getId());
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m7353IL(Window window, BasePopupView basePopupView, ILil iLil) {
        if (basePopupView == null) {
            return;
        }
        if ((window.getAttributes().flags & 512) != 0) {
            window.clearFlags(512);
        }
        FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.content);
        IL1Iii iL1Iii = new IL1Iii(window, new int[]{ILil(window)}, iLil);
        frameLayout.getViewTreeObserver().removeOnGlobalLayoutListener(iL1Iii);
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(iL1Iii);
        f27730IL1Iii.append(basePopupView.getId(), iL1Iii);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m7354iILLL1(Context context) {
        InputMethodManager inputMethodManager;
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 0);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m7355lLi1LL(View view) {
        InputMethodManager inputMethodManager;
        if (view == null || (inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method")) == null) {
            return;
        }
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        inputMethodManager.showSoftInput(view, 0, new SoftInputReceiver(view.getContext()));
        inputMethodManager.toggleSoftInput(2, 1);
    }

    public static void I1I(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static int ILil(Window window) {
        View decorView = window.getDecorView();
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        decorView.getBottom();
        int iAbs = Math.abs(decorView.getBottom() - rect.bottom);
        if (iAbs <= lLi1LL.LlLI1(window) + lLi1LL.iIi1(window)) {
            f27731ILil = iAbs;
            return 0;
        }
        return iAbs - f27731ILil;
    }
}
