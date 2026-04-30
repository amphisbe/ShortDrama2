package com.lxj.xpopup.core;

import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import ii1IlLLL.I1I;
import java.util.ArrayList;
import p131iI1II.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public int f27680I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public Boolean f27681I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Boolean f27682I1I;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ArrayList f8116IIiI;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Boolean f27683IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f27684ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Boolean f27685ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public float f8117ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Boolean f27686Ilil;

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public boolean f8118IIi;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Boolean f8119IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public I1I f8120IiL;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f8121L11;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean f8122L111;

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean f8123LIll;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public boolean f27687LL1IL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Boolean f27688LLL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public Boolean f27689Lil;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f8124LlIl;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public lLi1LL f27690LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f8125Ll1;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public boolean f8126L1l;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public PointF f8127L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean f8128LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public Boolean f27691iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public Boolean f27692iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public PopupAnimation f8129iILLL1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean f8130ill;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean f8131l1IIi1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f8132lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean f8133lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public PopupPosition f8134lIlii;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public boolean f27693llI;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public int f27694llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Boolean f8135llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public View f8136lLi1LL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Lifecycle f8137lliiI1;

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public boolean f8138iILLl;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f8139il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f8140lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int f8141l;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public boolean f8142;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean f8143LLlI1;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int f81441;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f8145;

    public Rect IL1Iii() {
        int[] iArr = new int[2];
        this.f8136lLi1LL.getLocationInWindow(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], this.f8136lLi1LL.getMeasuredWidth() + i, iArr[1] + this.f8136lLi1LL.getMeasuredHeight());
    }

    public ILil() {
        Boolean bool = Boolean.TRUE;
        this.f27683IL1Iii = bool;
        this.f27685ILil = bool;
        this.f27682I1I = bool;
        this.f8119IL = bool;
        Boolean bool2 = Boolean.FALSE;
        this.f27686Ilil = bool2;
        this.f8136lLi1LL = null;
        this.f8129iILLL1 = null;
        this.f8120IiL = null;
        this.f8127L11I = null;
        this.f8117ILl = 15.0f;
        this.f27689Lil = bool2;
        this.f8135llL1ii = bool;
        this.f8134lIlii = null;
        this.f27691iIi1 = bool2;
        this.f27692iIlLiL = bool;
        this.f27681I11li1 = bool;
        this.f8140lL = 0;
        this.f27680I11L = 0;
        this.f27694llliI = 0;
        this.f8128LlLLL = true;
        this.f8133lIII = false;
        this.f27687LL1IL = true;
        this.f8122L111 = true;
        this.f8143LLlI1 = false;
        this.f8142 = false;
        this.f27693llI = false;
        this.f8131l1IIi1 = false;
        this.f8126L1l = false;
        this.f8138iILLl = false;
        this.f8118IIi = false;
        this.f8123LIll = false;
        this.f8130ill = false;
        this.f8145 = 0;
        this.f8121L11 = -1;
        this.f8124LlIl = 0;
        this.f27688LLL = bool2;
    }
}
