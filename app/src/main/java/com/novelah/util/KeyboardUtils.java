package com.novelah.util;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.novelah.App;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class KeyboardUtils {
    public static void ILil(View view) {
        I1I(view, 0);
    }

    public static void I1I(View view, int i) {
        InputMethodManager inputMethodManager = (InputMethodManager) App.instance.getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        inputMethodManager.showSoftInput(view, i, new ResultReceiver(new Handler()) { // from class: com.novelah.util.KeyboardUtils.1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i2, Bundle bundle) {
                if (i2 == 1 || i2 == 3) {
                    KeyboardUtils.m8523IL();
                }
            }
        });
        inputMethodManager.toggleSoftInput(2, 1);
    }

    public static void IL1Iii(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) App.instance.getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m8523IL() {
        InputMethodManager inputMethodManager = (InputMethodManager) App.instance.getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 0);
    }

    public static void Ilil(Window window) {
        if ((window.getAttributes().flags & 512) != 0) {
            window.clearFlags(512);
        }
        FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.content);
        if (frameLayout != null) {
            Object tag = frameLayout.getTag(-8);
            if (tag instanceof ViewTreeObserver.OnGlobalLayoutListener) {
                frameLayout.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) tag);
            }
        }
    }
}
