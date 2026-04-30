package com.lxj.xpopup.core;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.lxj.xpopup.R$style;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.util.XPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IL1Iii extends Dialog {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public BasePopupView f8115ill;

    public IL1Iii(Context context) {
        super(context, R$style._XPopup_TransparentDialog);
    }

    public final int IL1Iii() {
        int i = this.f8115ill.popupInfo.f8140lL;
        return i == 0 ? LlIILI.IL1Iii.ILil() : i;
    }

    public void Ilil() {
        if (!this.f8115ill.popupInfo.f27681I11li1.booleanValue()) {
            I1I();
        }
        int i = this.f8115ill.popupInfo.f27680I11L;
        if (i == 0) {
            i = LlIILI.IL1Iii.f2079iILLL1;
        }
        if (Build.VERSION.SDK_INT < 26 || i == 0) {
            return;
        }
        View decorView = getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(i > 0 ? systemUiVisibility | 16 : systemUiVisibility & (-17));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m7326lLi1LL() {
        if (!this.f8115ill.popupInfo.f27692iIlLiL.booleanValue()) {
            getWindow().getDecorView().setSystemUiVisibility(((ViewGroup) getWindow().getDecorView()).getSystemUiVisibility() | 1284);
            return;
        }
        int i = this.f8115ill.popupInfo.f27694llliI;
        if (i == 0) {
            i = LlIILI.IL1Iii.f2080lLi1LL;
        }
        if (i != 0) {
            View decorView = getWindow().getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(i > 0 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            getWindow().setStatusBarColor(this.f8115ill.popupInfo.f8124LlIl);
        }
    }

    public void I1I() {
        ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            int id = childAt.getId();
            if (id != -1 && "navigationBarBackground".equals(ILil(id))) {
                childAt.setVisibility(4);
            }
        }
        viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() | 4610);
    }

    public final String ILil(int i) {
        try {
            return getContext().getResources().getResourceEntryName(i);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL1Iii m7324IL(BasePopupView basePopupView) {
        if (basePopupView.getParent() != null) {
            ((ViewGroup) basePopupView.getParent()).removeView(basePopupView);
        }
        this.f8115ill = basePopupView;
        return this;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7325iILLL1(int i, boolean z) {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (z) {
            attributes.flags = i | attributes.flags;
        } else {
            attributes.flags = (~i) & attributes.flags;
        }
        getWindow().setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        BasePopupView basePopupView;
        ILil iLil;
        int i;
        super.onCreate(bundle);
        if (getWindow() != null && (basePopupView = this.f8115ill) != null && (iLil = basePopupView.popupInfo) != null) {
            if (iLil.f8131l1IIi1 && XPermission.m7360lIiI(getContext(), new String[0]).m7367lIlii()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    getWindow().setType(2038);
                } else {
                    getWindow().setType(2003);
                }
            }
            if (this.f8115ill.popupInfo.f8130ill) {
                getWindow().addFlags(128);
            }
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            getWindow().getAttributes().format = -2;
            getWindow().setFlags(16777216, 16777216);
            getWindow().setSoftInputMode(16);
            getWindow().setLayout(-1, -1);
            getWindow().getDecorView().setSystemUiVisibility(1280);
            getWindow().setBackgroundDrawable(null);
            m7325iILLL1(201326592, false);
            getWindow().setStatusBarColor(0);
            int iIL1Iii = IL1Iii();
            if (iIL1Iii != 0) {
                getWindow().setNavigationBarColor(iIL1Iii);
            }
            getWindow().addFlags(Integer.MIN_VALUE);
            ILil iLil2 = this.f8115ill.popupInfo;
            if (!iLil2.f27687LL1IL) {
                if (iLil2.f27688LLL.booleanValue()) {
                    i = 131080;
                } else {
                    i = 8;
                }
                m7325iILLL1(i, true);
            } else if (iLil2.f27688LLL.booleanValue()) {
                m7325iILLL1(131072, true);
            }
            m7326lLi1LL();
            Ilil();
            setContentView(this.f8115ill);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        BasePopupView basePopupView;
        super.onWindowFocusChanged(z);
        m7326lLi1LL();
        Ilil();
        if (z && (basePopupView = this.f8115ill) != null && basePopupView.hasMoveUp && basePopupView.popupStatus == PopupStatus.Show) {
            basePopupView.focusAndProcessBackPress();
            KeyboardUtils.m7355lLi1LL(this.f8115ill);
        }
    }
}
