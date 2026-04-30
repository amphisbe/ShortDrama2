package com.novelah.page.read.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.blankj.utilcode.util.lLi1LL;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.NovelBean;
import com.novelah.page.read.BookView;
import com.novelah.page.read.C2957ill;
import com.novelah.page.read.C2958lIII;
import com.novelah.page.read.IL1iLI;
import com.novelah.page.read.LL1IL;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.TxtChapter;
import com.novelah.page.read.TxtChar;
import com.novelah.page.read.TxtLine;
import com.novelah.page.read.iILLL1;
import com.novelah.page.read.li1Ii1i;
import com.novelah.storyon.R$drawable;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.util.AbstractC3170LLlI1;
import com.novelah.util.ILLIi;
import com.ruite.ad.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class VerticalBookView extends View implements LifecycleOwner {

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public static final String f9585I11IIi = "VerticalBookView";

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f28109I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public TxtChar f28110I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f9586I1L11L;

    /* JADX INFO: renamed from: IIi1II, reason: collision with root package name */
    public String f28111IIi1II;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f9587IIiI;

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public boolean f9588IL11L;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public int f28112ILI1Ll;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public float f9589ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public TextPaint f9590I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f9591L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public List f28113L1iI1;

    /* JADX INFO: renamed from: L1ii1, reason: collision with root package name */
    public boolean f28114L1ii1;

    /* JADX INFO: renamed from: L1li1, reason: collision with root package name */
    public boolean f28115L1li1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int f28116LI11;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public TxtChapter f28117LII;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public int f28118LIlLi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public TextPaint f9592LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public List f28119LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f28120LLL;

    /* JADX INFO: renamed from: Li1l, reason: collision with root package name */
    public Runnable f28121Li1l;

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public int f9593Li1IL1;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public int f28122LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public Path f28123Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f9594LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f9595LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f28124i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f28125iI;

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public Paint f9596iI1L1Ll;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f9597iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f28126iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public RectF f9598iIl1il;

    /* JADX INFO: renamed from: iIlL1, reason: collision with root package name */
    public IL1iLI f28127iIlL1;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public List f9599iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public String f9600iILilI;

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public List f9601iLiLI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public Paint f9602iiIIi11;

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public boolean f9603iil1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f9604ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public TxtChar f28128ill1LI1l;

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public int f9605iliiL;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LifecycleRegistry f9606ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public List f9607i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public float f9608iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public TxtChar f28129l1Lll;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public int f28130lI1I1;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public RectF f9609lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public TxtChar f28131lL;

    /* JADX INFO: renamed from: lLIL1, reason: collision with root package name */
    public List f28132lLIL1;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public int f28133li;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public NovelBean f9610l;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f9611lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public TextPaint f9612li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public li1Ii1i f96131;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public ChapterBean f96141iIl;

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public boolean f9615ILI;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public boolean f9616IillIi;

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public boolean f9617i;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f9618i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public RectF f9619i11LL;

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public Paint f9620ili;

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public int f9621llI11I;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextPaint f9622;

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VerticalBookView.this.f28131lL == null && VerticalBookView.this.f96131 != null) {
                LogUtil.INSTANCE.e(VerticalBookView.f9585I11IIi, VerticalBookView.this.f96131.f9640L11 + ":" + VerticalBookView.this.f96131.f9648ill);
                if (VerticalBookView.this.f28118LIlLi <= 0 || VerticalBookView.this.f28130lI1I1 <= 0) {
                    return;
                }
                VerticalBookView.this.f9603iil1 = true;
                TxtChar txtCharLil = iILLL1.llliI().Lil(VerticalBookView.this.f96131, VerticalBookView.this.f28118LIlLi, VerticalBookView.this.f28130lI1I1);
                TxtLine txtLineLlLI1 = iILLL1.llliI().LlLI1(VerticalBookView.this.f96131, VerticalBookView.this.f28118LIlLi, VerticalBookView.this.f28130lI1I1);
                if (txtLineLlLI1 != null && txtLineLlLI1.getParagraphId() == 0) {
                    VerticalBookView.this.f9603iil1 = false;
                    return;
                }
                if (txtCharLil == null || txtLineLlLI1 == null) {
                    return;
                }
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Clear_High_Light).I1I("");
                VerticalBookView.this.f9603iil1 = true;
                VerticalBookView.this.f28131lL = iILLL1.llliI().iIi1(VerticalBookView.this.f96131, txtCharLil);
                VerticalBookView.this.f28110I1IILIIL = iILLL1.llliI().m8034llL1ii(VerticalBookView.this.f96131, txtCharLil);
                VerticalBookView.this.m8067ILl();
                ArrayList arrayList = new ArrayList();
                if (VerticalBookView.this.f28117LII.m7960il() != null) {
                    for (li1Ii1i li1ii1i : VerticalBookView.this.f28117LII.m7960il()) {
                        List list = li1ii1i.f28146l1Lll;
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((TxtLine) it.next()).getParagraphId() == txtLineLlLI1.getParagraphId()) {
                                        arrayList.add(li1ii1i);
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
                int i = 0;
                while (i < arrayList.size()) {
                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.High_Light_Event).I1I(new l11IL.IL1Iii(txtLineLlLI1.getParagraphId(), ((li1Ii1i) arrayList.get(i)).f9648ill, ((li1Ii1i) arrayList.get(i)).f9640L11, i == 0, i == arrayList.size() - 1, VerticalBookView.this.f28133li, arrayList.size(), ((li1Ii1i) arrayList.get(i)).f9640L11 == VerticalBookView.this.f96131.f9640L11 && ((li1Ii1i) arrayList.get(i)).f9648ill == VerticalBookView.this.f96131.f9648ill));
                    i++;
                }
            }
        }
    }

    public VerticalBookView(Context context) {
        super(context);
        this.f9606ill = new LifecycleRegistry(this);
        this.f28113L1iI1 = new ArrayList();
        this.f28131lL = null;
        this.f28129l1Lll = null;
        this.f28110I1IILIIL = null;
        this.f28128ill1LI1l = null;
        this.f9609lIIiIlL = null;
        this.f9619i11LL = null;
        this.f9598iIl1il = null;
        this.f28116LI11 = 0;
        this.f28122LiL1 = 0;
        this.f28123Liil1L1l = new Path();
        this.f28119LL = new ArrayList();
        this.f9607i1I1I1l = new ArrayList();
        this.f9599iI1LI = new ArrayList();
        this.f9608iILiiLl = 0.0f;
        this.f28118LIlLi = 0;
        this.f28130lI1I1 = 0;
        this.f28133li = 0;
        this.f9616IillIi = false;
        this.f9603iil1 = false;
        this.f9615ILI = true;
        this.f28132lLIL1 = new ArrayList();
        this.f9596iI1L1Ll = null;
        this.f9601iLiLI = null;
        this.f9620ili = null;
        this.f9593Li1IL1 = R$drawable.icon_check_start;
        this.f9605iliiL = R$drawable.icon_check_end;
        this.f28111IIi1II = "";
        this.f9617i = false;
        this.f28115L1li1 = false;
        this.f9588IL11L = false;
        this.f28121Li1l = new IL1Iii();
        this.f9621llI11I = -1;
        llI();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    private int m8074LlLLL(Canvas canvas) {
        int i = 0;
        while (true) {
            if (i >= this.f28132lLIL1.size()) {
                i = 0;
                break;
            }
            TxtLine txtLine = (TxtLine) this.f28132lLIL1.get(i);
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                break;
            }
            i++;
        }
        if (((TxtLine) this.f28132lLIL1.get(i)).getCharsData() != null && !((TxtLine) this.f28132lLIL1.get(i)).getCharsData().isEmpty()) {
            TxtChar txtChar = ((TxtLine) this.f28132lLIL1.get(i)).getCharsData().get(0);
            this.f28131lL = txtChar;
            Bitmap bitmapLL1IL = LL1IL(getContext(), this.f9593Li1IL1);
            float fDip2px = txtChar.getTopLeftPosition().x - ScreenUtils.dip2px(App.instance, 7.0f);
            int i2 = ((TxtLine) this.f28132lLIL1.get(i)).getCharsData().get(((TxtLine) this.f28132lLIL1.get(i)).getCharsData().size() - 1).getBottomRightPosition().y;
            int i3 = ((TxtLine) this.f28132lLIL1.get(i)).getCharsData().get(0).getTopLeftPosition().y;
            canvas.drawBitmap(bitmapLL1IL, fDip2px, txtChar.getBottomRightPosition().y - this.f9618i11i, this.f9620ili);
        }
        return i;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    private synchronized void m8079lIlii(Canvas canvas) {
        canvas.drawColor(LL1IL.ILil().f9280ILl);
        iIi1(canvas);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    private TextPaint m8086(BookView.SelectMode selectMode, int i) {
        if (i == 1) {
            this.f9622.setTypeface(Typeface.defaultFromStyle(1));
            return this.f9622;
        }
        if (i == 2) {
            this.f9622.setTypeface(Typeface.defaultFromStyle(2));
            return this.f9622;
        }
        if (i == 3) {
            this.f9622.setTypeface(Typeface.defaultFromStyle(3));
            return this.f9622;
        }
        this.f9622.setTypeface(Typeface.defaultFromStyle(0));
        return this.f9622;
    }

    private void I11L(Canvas canvas, String str, float f, TextPaint textPaint, float f2, int i, List list) {
        TxtLine txtLine;
        float desiredWidth = this.f9587IIiI;
        BookView.SelectMode selectionMode = BookView.SelectMode.Normal;
        if (list == null || i >= list.size() || i <= -1) {
            txtLine = null;
        } else {
            selectionMode = ((TxtLine) list.get(i)).getSelectionMode();
            txtLine = (TxtLine) list.get(i);
        }
        if (iILLL1.m8015l1IIi1(str)) {
            canvas.drawText(this.f9604ili11, desiredWidth, f2, m8087LLlI1(selectionMode));
            desiredWidth += Layout.getDesiredWidth(this.f9604ili11, textPaint);
            str = str.substring(ReadSettingUtil.INSTANCE.intent());
        }
        int length = str.length() - 1;
        if (list != null) {
            txtLine.setParagraphIndex(((TxtLine) list.get(i)).getParagraphIndex());
            txtLine.setParagraphId(((TxtLine) list.get(i)).getParagraphId());
            float f3 = ((this.f9595LlLiLL - (this.f9587IIiI + this.f9611lliiI1)) - f) / length;
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                for (int i2 = 0; i2 < txtLine.getCharsData().size(); i2++) {
                    String strValueOf = String.valueOf(txtLine.getCharsData().get(i2).getChardata());
                    float desiredWidth2 = Layout.getDesiredWidth(strValueOf, textPaint);
                    canvas.drawText(strValueOf, desiredWidth, f2, m8086(selectionMode, txtLine.getCharsData().get(i2).getCharType()));
                    if (i2 == 0) {
                        txtLine.getCharsData().get(i2).setCharWidth((f3 / 2.0f) + desiredWidth2);
                    }
                    if (i2 == length) {
                        txtLine.getCharsData().get(i2).setCharWidth((f3 / 2.0f) + desiredWidth2);
                    }
                    float f4 = desiredWidth2 + f3;
                    txtLine.getCharsData().get(i2).setCharWidth(f4);
                    desiredWidth += f4;
                }
            }
            list.set(i, txtLine);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m8067ILl() {
        this.f28111IIi1II = "";
        List list = this.f96131.f28140I1;
        if (list == null || list.isEmpty()) {
            return;
        }
        String strM8100lIiI = this.f96131.m8100lIiI(r0.f28140I1.size() - 1);
        String strM8100lIiI2 = this.f96131.m8100lIiI(0);
        if (this.f28110I1IILIIL != null && !TextUtils.isEmpty(this.f96131.ILL()) && !TextUtils.isEmpty(strM8100lIiI) && strM8100lIiI.charAt(strM8100lIiI.length() - 1) == this.f28110I1IILIIL.getChardata()) {
            this.f28111IIi1II = this.f96131.f9639I;
            return;
        }
        if (this.f28131lL == null || TextUtils.isEmpty(this.f96131.m8098Ll1()) || TextUtils.isEmpty(strM8100lIiI2) || strM8100lIiI2.charAt(0) != this.f28131lL.getChardata() || this.f28131lL.getChardata() == 12288) {
            return;
        }
        this.f28111IIi1II = this.f96131.f9646iiIIi11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public /* synthetic */ void m8068IIi(Integer num) {
        if (this.f28117LII == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f28117LII.m7960il() != null) {
            for (li1Ii1i li1ii1i : this.f28117LII.m7960il()) {
                List list = li1ii1i.f28146l1Lll;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((TxtLine) it.next()).getParagraphId() == num.intValue()) {
                                arrayList.add(li1ii1i);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.High_Light_Event).I1I(new l11IL.IL1Iii(num.intValue(), ((li1Ii1i) arrayList.get(i)).f9648ill, ((li1Ii1i) arrayList.get(i)).f9640L11, i == 0, i == arrayList.size() - 1, 0, arrayList.size(), ((li1Ii1i) arrayList.get(i)).f9640L11 == this.f96131.f9640L11 && ((li1Ii1i) arrayList.get(i)).f9648ill == this.f96131.f9648ill, false));
            i++;
        }
    }

    private void Lil(li1Ii1i li1ii1i) {
        int i;
        if (li1ii1i == null) {
            return;
        }
        try {
            if (li1ii1i.f9642LlIl != 0) {
                return;
            }
            List list = iILLL1.llliI().f28063IL1Iii;
            if (AbstractC3165ILl.IL1Iii(list) || li1ii1i.f9648ill != 0 || (i = li1ii1i.f9640L11) <= -1 || i >= list.size() || list.get(i) == null || TextUtils.isEmpty(((ChapterBean) list.get(i)).getFullContent()) || !((ChapterBean) list.get(i)).getFullContent().equals("true") || TextUtils.isEmpty(((ChapterBean) list.get(i)).getContent()) || ((ChapterBean) list.get(i)).getParagraphList().isEmpty() || ((ChapterBean) list.get(i)).getShowAutoPay() != 1 || TextUtils.isEmpty(((ChapterBean) list.get(i)).getShowTipByVipPay())) {
                return;
            }
            String[] strArrSplit = ((ChapterBean) list.get(i)).getShowTipByVipPay().split("\\|");
            if (strArrSplit.length > 1 && "1".equals(strArrSplit[0])) {
                if (getContext() != null) {
                    ILLIi.Ilil(getContext(), strArrSplit[1] + "");
                } else {
                    ILLIi.Ilil(App.instance, strArrSplit[1] + "");
                }
            }
            ((ChapterBean) list.get(i)).setShowAutoPay(0);
            ((ChapterBean) list.get(i)).setShowTipByVipPay("");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    private boolean m8072L1l(int i, int i2) {
        for (C2958lIII c2958lIII : this.f28119LL) {
            if (c2958lIII != null && c2958lIII.ILil() != null && c2958lIII.ILil().contains(i, i2)) {
                this.f9621llI11I = c2958lIII.IL1Iii();
                return true;
            }
        }
        return false;
    }

    private void iIi1(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        ScreenUtils.dip2px(App.instance, 10.0f);
        if (this.f9610l.getChapterTotalNum() > 0) {
            float f = this.f9590I.getFontMetrics().top;
            lLi1LL.IL1Iii();
            this.f9590I.measureText("0");
        }
    }

    private void iIlLiL(Canvas canvas) {
        if (this.f28132lLIL1.isEmpty()) {
            return;
        }
        int size = this.f28132lLIL1.size();
        while (true) {
            size--;
            if (size < 0) {
                size = 0;
                break;
            }
            TxtLine txtLine = (TxtLine) this.f28132lLIL1.get(size);
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                break;
            }
        }
        if (((TxtLine) this.f28132lLIL1.get(size)).getCharsData() == null || ((TxtLine) this.f28132lLIL1.get(size)).getCharsData().isEmpty()) {
            return;
        }
        TxtChar txtChar = ((TxtLine) this.f28132lLIL1.get(size)).getCharsData().get(((TxtLine) this.f28132lLIL1.get(size)).getCharsData().size() - 1);
        this.f28110I1IILIIL = txtChar;
        Bitmap bitmapLL1IL = LL1IL(getContext(), this.f9605iliiL);
        int i = txtChar.getBottomRightPosition().x - ((this.f28109I1 * 3) / 5);
        int i2 = ((TxtLine) this.f28132lLIL1.get(size)).getCharsData().get(((TxtLine) this.f28132lLIL1.get(size)).getCharsData().size() - 1).getBottomRightPosition().y;
        int i3 = ((TxtLine) this.f28132lLIL1.get(size)).getCharsData().get(0).getTopLeftPosition().y;
        canvas.drawBitmap(bitmapLL1IL, i, txtChar.getTopRightPosition().y, this.f9620ili);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    private void m8076l1IIi1() {
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Clear_High_Light).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.view.Ll丨1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28107IL1Iii.m8082iILLl(obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Go_High_Light_Event, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.view.lIi丨I
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28134IL1Iii.m8068IIi((Integer) obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.High_Light_Event, l11IL.IL1Iii.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.view.IL丨丨l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28105IL1Iii.m8090LIll((l11IL.IL1Iii) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    private float m8078lIII(Canvas canvas, float f, float f2, String str, int i, int i2) {
        int desiredWidth = (int) (this.f9587IIiI + Layout.getDesiredWidth(str + " ", this.f9622));
        float fDip2px = f - ((float) ScreenUtils.dip2px(App.instance, 5.0f));
        Bitmap bitmapM8089L111 = m8089L111(getContext(), LL1IL.ILil().f9295lIlii, desiredWidth);
        float desiredWidth2 = ((float) this.f9587IIiI) + Layout.getDesiredWidth(str + " ", this.f9622) + ScreenUtils.dip2px(App.instance, 1.0f);
        int desiredWidth3 = (int) (((float) this.f9587IIiI) + Layout.getDesiredWidth(str, this.f9622));
        int i3 = (int) (fDip2px - ((float) ((this.f9618i11i * 2) / 3)));
        int desiredWidth4 = (int) (((float) this.f9587IIiI) + Layout.getDesiredWidth(str, this.f9622) + ((float) (this.f28109I1 * 2)));
        int i4 = this.f9618i11i;
        Rect rect = new Rect(desiredWidth3, i3, desiredWidth4, (int) ((fDip2px - ((i4 * 2) / 3)) + (i4 * 2)));
        this.f28113L1iI1.add(new C2957ill((int) (this.f9587IIiI + Layout.getDesiredWidth(str, this.f9622) + (this.f28109I1 / 2)), (int) ((fDip2px - ((r5 * 2) / 3)) + this.f9618i11i), i2));
        this.f9607i1I1I1l.add(rect);
        this.f9599iI1LI.add(Integer.valueOf(i2));
        this.f28119LL.add(new C2958lIII(i2, rect));
        canvas.drawBitmap(bitmapM8089L111, desiredWidth2, fDip2px - ((this.f9618i11i * 2) / 3), this.f9592LIl);
        String strILil = AbstractC3170LLlI1.ILil(i);
        canvas.drawText(strILil, desiredWidth2 + (((this.f28109I1 - Layout.getDesiredWidth(strILil, this.f9592LIl)) * 2.0f) / 4.0f), ScreenUtils.dip2px(App.instance, 1.0f) + fDip2px, this.f9592LIl);
        return fDip2px;
    }

    private void llliI(Canvas canvas, String str, float f, TextPaint textPaint, float f2, int i, List list) {
        TxtLine txtLine;
        float desiredWidth = this.f9587IIiI;
        BookView.SelectMode selectionMode = BookView.SelectMode.Normal;
        if (list == null || i >= list.size() || i <= -1) {
            txtLine = null;
        } else {
            selectionMode = ((TxtLine) list.get(i)).getSelectionMode();
            txtLine = (TxtLine) list.get(i);
        }
        if (iILLL1.m8015l1IIi1(str)) {
            canvas.drawText(this.f9604ili11, desiredWidth, f2, m8087LLlI1(selectionMode));
            desiredWidth += Layout.getDesiredWidth(this.f9604ili11, textPaint);
            str = str.substring(ReadSettingUtil.INSTANCE.intent());
        }
        int length = str.length() - 1;
        if (list != null) {
            txtLine.setParagraphIndex(((TxtLine) list.get(i)).getParagraphIndex());
            txtLine.setParagraphId(((TxtLine) list.get(i)).getParagraphId());
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                for (int i2 = 0; i2 < txtLine.getCharsData().size(); i2++) {
                    String strValueOf = String.valueOf(txtLine.getCharsData().get(i2).getChardata());
                    float desiredWidth2 = Layout.getDesiredWidth(strValueOf, textPaint);
                    canvas.drawText(strValueOf, desiredWidth, f2, m8086(selectionMode, txtLine.getCharsData().get(i2).getCharType()));
                    if (i2 == 0) {
                        txtLine.getCharsData().get(i2).setCharWidth(desiredWidth2 + 0.0f);
                    }
                    if (i2 == length) {
                        txtLine.getCharsData().get(i2).setCharWidth(desiredWidth2 + 0.0f);
                    }
                    float f3 = desiredWidth2 + 0.0f;
                    txtLine.getCharsData().get(i2).setCharWidth(f3);
                    desiredWidth += f3;
                }
            }
            list.set(i, txtLine);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    private void m8080llL1ii() {
        try {
            if (this.f28123Liil1L1l == null || this.f9603iil1) {
                return;
            }
            this.f9603iil1 = false;
            removeCallbacks(this.f28121Li1l);
            this.f28131lL = null;
            this.f28123Liil1L1l.reset();
            this.f28127iIlL1.onTouchClearCursor();
            this.f9617i = false;
            m8085l();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    private void m8084lL(Canvas canvas) {
        if (this.f28115L1li1) {
            m8074LlLLL(canvas);
        }
        for (TxtLine txtLine : this.f28132lLIL1) {
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                TxtChar txtChar = txtLine.getCharsData().get(0);
                TxtChar txtChar2 = txtLine.getCharsData().get(txtLine.getCharsData().size() - 1);
                canvas.drawRect(new RectF(txtChar.getTopLeftPosition().x, txtChar.getTopLeftPosition().y, txtChar2.getTopRightPosition().x, txtChar2.getBottomRightPosition().y), this.f9596iI1L1Ll);
            }
        }
        if (this.f9588IL11L) {
            iIlLiL(canvas);
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    private void m8085l() {
        List<TxtLine> list = this.f28132lLIL1;
        if (list == null) {
            return;
        }
        for (TxtLine txtLine : list) {
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                TxtChar txtChar = txtLine.getCharsData().get(0);
                TxtChar txtChar2 = txtLine.getCharsData().get(txtLine.getCharsData().size() - 1);
                invalidate(new Rect(txtChar.getTopLeftPosition().x, txtChar.getTopLeftPosition().y, txtChar2.getTopRightPosition().x, txtChar2.getBottomRightPosition().y));
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    private TextPaint m8087LLlI1(BookView.SelectMode selectMode) {
        this.f9622.setTypeface(Typeface.defaultFromStyle(0));
        return this.f9622;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final /* synthetic */ void m8090LIll(l11IL.IL1Iii iL1Iii) {
        int iDip2px;
        int i;
        li1Ii1i li1ii1i = this.f96131;
        if (li1ii1i.f9648ill == iL1Iii.f30907ILil && li1ii1i.f9640L11 == iL1Iii.f30905I1I) {
            this.f28115L1li1 = iL1Iii.f16737IL;
            this.f9588IL11L = iL1Iii.f30908Ilil;
            this.f28132lLIL1.clear();
            for (TxtLine txtLine : this.f96131.f28146l1Lll) {
                if (txtLine.getParagraphId() == iL1Iii.f30906IL1Iii) {
                    this.f28132lLIL1.add(txtLine);
                }
            }
            this.f28131lL = ((TxtLine) this.f28132lLIL1.get(0)).getCharsData().get(0);
            List list = this.f28132lLIL1;
            List<TxtChar> charsData = ((TxtLine) list.get(list.size() - 1)).getCharsData();
            this.f28110I1IILIIL = charsData.get(charsData.size() - 1);
            this.f9617i = true;
            this.f9603iil1 = true;
            int i2 = this.f28131lL.getTopLeftPosition().x;
            int i3 = this.f28110I1IILIIL.getTopLeftPosition().x;
            int i4 = this.f28131lL.getBottomLeftPosition().y;
            int i5 = this.f28110I1IILIIL.getBottomLeftPosition().y;
            Bitmap bitmapLL1IL = LL1IL(getContext(), this.f9593Li1IL1);
            float fDip2px = i2 - i3 > 0 ? i3 + ((i4 - i3) / 2) + ScreenUtils.dip2px(App.instance, 12.0f) : i2 + ((i3 - i2) / 2) + ScreenUtils.dip2px(App.instance, 12.0f);
            App app = App.instance;
            ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
            if ((i4 - ScreenUtils.dip2px(app, readSettingUtil.getFontSize())) - ScreenUtils.dip2px(App.instance, 60.0f) < 0) {
                iDip2px = i4 + ((bitmapLL1IL.getHeight() * 3) / 5);
                i = iL1Iii.f16741lLi1LL;
            } else {
                iDip2px = (i4 - ScreenUtils.dip2px(App.instance, readSettingUtil.getFontSize())) - ScreenUtils.dip2px(App.instance, 5.0f);
                i = iL1Iii.f16741lLi1LL;
            }
            float f = iDip2px + i;
            if (this.f28115L1li1 && iL1Iii.f16739L11I) {
                if (iL1Iii.f16738IiL) {
                    this.f28127iIlL1.onLongPress(false, fDip2px, f, ((TxtLine) this.f28132lLIL1.get(0)).getParagraphIndex(), this.f96131.f9640L11);
                } else if (getContext() instanceof Activity) {
                    m8092(fDip2px, ((TxtLine) this.f28132lLIL1.get(0)).getParagraphIndex(), getHeight() - iL1Iii.f16741lLi1LL);
                }
            }
            m8085l();
        }
    }

    public final void LlLI1() {
        try {
            if (this.f28123Liil1L1l != null) {
                removeCallbacks(this.f28121Li1l);
                this.f28131lL = null;
                this.f28123Liil1L1l.reset();
                this.f9617i = false;
                this.f9603iil1 = false;
                m8085l();
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f9606ill;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m8091ill(NovelBean novelBean, TxtChapter txtChapter, li1Ii1i li1ii1i, boolean z, ChapterBean chapterBean) {
        this.f96141iIl = chapterBean;
        this.f9610l = novelBean;
        this.f28117LII = txtChapter;
        this.f96131 = li1ii1i;
        if (txtChapter != null) {
            this.f9600iILilI = txtChapter.f28035I1I;
        }
        this.f28114L1ii1 = z;
        this.f28112ILI1Ll = LL1IL.ILil().f28006iIi1;
        llI();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        String str;
        float f2;
        super.onDraw(canvas);
        if (this.f96131 == null || this.f9610l == null || this.f28117LII == null || this.f28112ILI1Ll <= 0) {
            return;
        }
        m8079lIlii(canvas);
        if (this.f28114L1ii1) {
            return;
        }
        float f3 = -this.f9622.getFontMetrics().top;
        Paint.FontMetrics fontMetrics = this.f9612li11.getFontMetrics();
        Paint.FontMetrics fontMetrics2 = this.f9622.getFontMetrics();
        float textSize = this.f28120LLL + this.f9622.getTextSize();
        float textSize2 = this.f9586I1L11L + this.f9622.getTextSize();
        float textSize3 = this.f9597iI1iI + this.f9612li11.getTextSize();
        float textSize4 = this.f9589ILLIi + this.f9622.getTextSize();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            li1Ii1i li1ii1i = this.f96131;
            i = li1ii1i.f9645iILilI;
            if (i3 >= i) {
                break;
            }
            String str2 = (String) li1ii1i.f28140I1.get(i3);
            str2.length();
            this.f9612li11.setColor(this.f28124i1);
            if (i3 == 0) {
                f3 += this.f28126iIilII1;
            }
            float fMeasureText = ((int) (this.f9595LlLiLL - this.f9612li11.measureText(str2))) / 2;
            canvas.drawText(str2, fMeasureText, f3, this.f9612li11);
            float f4 = this.f9612li11.getFontMetrics().descent + f3;
            float fAbs = Math.abs(fontMetrics.ascent) + Math.abs(fontMetrics.descent);
            List list = this.f96131.f28146l1Lll;
            if (list != null) {
                for (TxtChar txtChar : ((TxtLine) list.get(i3)).getCharsData()) {
                    Paint.FontMetrics fontMetrics3 = fontMetrics;
                    float charWidth = fMeasureText + txtChar.getCharWidth();
                    float f5 = textSize3;
                    Point point = new Point();
                    txtChar.setTopLeftPosition(point);
                    int i5 = (int) fMeasureText;
                    point.x = i5;
                    float f6 = textSize4;
                    point.y = (int) f3;
                    Point point2 = new Point();
                    txtChar.setBottomLeftPosition(point2);
                    point2.x = i5;
                    int i6 = (int) f4;
                    point2.y = i6;
                    float f7 = f3;
                    Point point3 = new Point();
                    txtChar.setTopRightPosition(point3);
                    int i7 = i4;
                    int i8 = (int) charWidth;
                    point3.x = i8;
                    point3.y = (int) (f4 - fAbs);
                    Point point4 = new Point();
                    txtChar.setBottomRightPosition(point4);
                    point4.x = i8;
                    point4.y = i6;
                    i4 = i7 + 1;
                    txtChar.setIndex(i4);
                    txtChar.setRect(new Rect(point.x, point3.x, point2.x, point4.y));
                    textSize3 = f5;
                    fontMetrics = fontMetrics3;
                    textSize4 = f6;
                    f3 = f7;
                    fMeasureText = charWidth;
                }
            }
            float f8 = f3;
            Paint.FontMetrics fontMetrics4 = fontMetrics;
            float f9 = textSize3;
            float f10 = textSize4;
            f3 = i3 == this.f96131.f9645iILilI + (-1) ? f8 + f10 : f8 + f9;
            i3++;
            textSize3 = f9;
            fontMetrics = fontMetrics4;
            textSize4 = f10;
        }
        Canvas canvas2 = canvas;
        int i9 = 1;
        BookView.SelectMode selectMode = BookView.SelectMode.Normal;
        float f11 = f3;
        int i10 = i4;
        int i11 = i;
        while (i11 < this.f96131.f28140I1.size()) {
            String str3 = (String) this.f96131.f28140I1.get(i11);
            if (i11 < this.f96131.f28146l1Lll.size() && this.f96131.f28146l1Lll.get(i11) != null) {
                ((TxtLine) this.f96131.f28146l1Lll.get(i11)).getSelectionMode();
            }
            int iIntValue = ((Integer) this.f96131.f28147lL.get(i11)).intValue();
            int iIntValue2 = ((Integer) this.f96131.f28141L1iI1.get(i11)).intValue();
            str3.length();
            this.f9622.setColor(this.f28124i1);
            this.f9608iILiiLl = 0.0f;
            StaticLayout staticLayout = new StaticLayout(str3, this.f9622, this.f28112ILI1Ll, Layout.Alignment.ALIGN_NORMAL, 0.0f, 0.0f, false);
            float desiredWidth = Layout.getDesiredWidth(str3, staticLayout.getLineStart(0), staticLayout.getLineEnd(0), this.f9622);
            if (!iILLL1.m8013LlIl(str3)) {
                llliI(canvas, str3, desiredWidth, this.f9622, f11, i11, this.f96131.f28146l1Lll);
                i2 = i11;
                if (iIntValue <= 0) {
                    f = textSize;
                    Iterator it = this.f28119LL.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C2958lIII c2958lIII = (C2958lIII) it.next();
                        if (c2958lIII.IL1Iii() == iIntValue2) {
                            this.f28119LL.remove(c2958lIII);
                            break;
                        }
                    }
                } else {
                    ChapterBean chapterBean = this.f96141iIl;
                    if (chapterBean == null) {
                        str = str3;
                        f2 = f11;
                        f = textSize;
                        m8078lIII(canvas, f2, f, str, iIntValue, iIntValue2);
                    } else if (chapterBean.commentSwitch != i9) {
                        f = textSize;
                        Iterator it2 = this.f28119LL.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            C2958lIII c2958lIII2 = (C2958lIII) it2.next();
                            if (c2958lIII2.IL1Iii() == iIntValue2) {
                                this.f28119LL.remove(c2958lIII2);
                                break;
                            }
                        }
                    } else {
                        str = str3;
                        f2 = f11;
                        f = textSize;
                        m8078lIII(canvas, f2, f, str, iIntValue, iIntValue2);
                    }
                    f11 = f2;
                    str3 = str;
                }
            } else {
                if (TextUtils.isEmpty(this.f9600iILilI) || !MainConstant.zh_CN.equals(this.f9600iILilI)) {
                    llliI(canvas, str3, desiredWidth, this.f9622, f11, i11, this.f96131.f28146l1Lll);
                } else {
                    I11L(canvas2, str3, desiredWidth, this.f9622, f11, i11, this.f96131.f28146l1Lll);
                }
                i2 = i11;
                f = textSize;
            }
            float desiredWidth2 = this.f9587IIiI;
            if (iILLL1.m8015l1IIi1(str3)) {
                desiredWidth2 += Layout.getDesiredWidth(this.f9604ili11, this.f9622);
            }
            float f12 = (f11 - this.f9608iILiiLl) + this.f9622.getFontMetrics().descent;
            float fAbs2 = Math.abs(fontMetrics2.ascent) + Math.abs(fontMetrics2.descent);
            List list2 = this.f96131.f28146l1Lll;
            if (list2 != null) {
                for (TxtChar txtChar2 : ((TxtLine) list2.get(i2)).getCharsData()) {
                    float charWidth2 = txtChar2.getCharWidth() + desiredWidth2;
                    Point point5 = new Point();
                    txtChar2.setTopLeftPosition(point5);
                    int i12 = (int) desiredWidth2;
                    point5.x = i12;
                    int i13 = (int) (f12 - fAbs2);
                    point5.y = i13;
                    Point point6 = new Point();
                    txtChar2.setBottomLeftPosition(point6);
                    point6.x = i12;
                    int i14 = (int) f12;
                    point6.y = i14;
                    Point point7 = new Point();
                    txtChar2.setTopRightPosition(point7);
                    float f13 = f;
                    int i15 = (int) charWidth2;
                    point7.x = i15;
                    point7.y = i13;
                    Point point8 = new Point();
                    txtChar2.setBottomRightPosition(point8);
                    point8.x = i15;
                    point8.y = i14;
                    i10++;
                    txtChar2.setIndex(i10);
                    desiredWidth2 = charWidth2;
                    f = f13;
                }
            }
            float f14 = f;
            f11 = str3.endsWith(IOUtils.LINE_SEPARATOR_UNIX) ? f11 + textSize2 : f11 + f14;
            i9 = 1;
            i11 = i2 + 1;
            canvas2 = canvas;
            textSize = f14;
        }
        if (this.f9617i) {
            I11li1(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.f28116LI11 = i;
        this.f28122LiL1 = i2;
        if (getContext() instanceof Activity) {
            LL1IL.ILil().Ilil((Activity) getContext());
            this.f28112ILI1Ll = LL1IL.ILil().f28006iIi1;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        IL1iLI iL1iLI;
        IL1iLI iL1iLI2;
        if (this.f28114L1ii1) {
            return true;
        }
        if (!this.f9615ILI && motionEvent.getAction() != 0) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        this.f28133li = ((int) motionEvent.getRawY()) - y;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f28118LIlLi = x;
            this.f28130lI1I1 = y;
            this.f9616IillIi = false;
            if (!m8072L1l(x, y) && (iL1iLI = this.f28127iIlL1) != null && iL1iLI.onTouch()) {
                postDelayed(this.f28121Li1l, 500L);
            }
            this.f9603iil1 = false;
            IL1iLI iL1iLI3 = this.f28127iIlL1;
            if (iL1iLI3 != null) {
                this.f9615ILI = iL1iLI3.onTouch();
            }
        } else if (action == 1) {
            if (this.f9616IillIi) {
                m8080llL1ii();
            } else {
                if (this.f9609lIIiIlL == null) {
                    int i = this.f28116LI11;
                    this.f9609lIIiIlL = new RectF(i / 3, 0.0f, (i * 2) / 3, this.f28122LiL1);
                }
                if (this.f9619i11LL == null) {
                    this.f9619i11LL = new RectF(0.0f, 0.0f, this.f28116LI11 / 3, this.f28122LiL1);
                }
                if (this.f9598iIl1il == null) {
                    this.f9598iIl1il = new RectF((r4 * 2) / 3, 0.0f, this.f28116LI11, this.f28122LiL1);
                }
                removeCallbacks(this.f28121Li1l);
                if (m8072L1l(this.f28118LIlLi, this.f28130lI1I1) && (iL1iLI2 = this.f28127iIlL1) != null) {
                    iL1iLI2.onIconClick(this.f9621llI11I, this.f96131.f9640L11);
                    return true;
                }
                float f = x;
                float f2 = y;
                if (this.f9609lIIiIlL.contains(f, f2)) {
                    if (!this.f9617i) {
                        IL1iLI iL1iLI4 = this.f28127iIlL1;
                        if (iL1iLI4 != null) {
                            iL1iLI4.center();
                        }
                    } else if (!this.f9603iil1) {
                        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Clear_High_Light).I1I("");
                    }
                    return true;
                }
                RectF rectF = this.f9619i11LL;
                if (rectF != null && rectF.contains(f, f2)) {
                    if (!this.f9603iil1) {
                        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Clear_High_Light).I1I("");
                    }
                    return true;
                }
                RectF rectF2 = this.f9598iIl1il;
                if (rectF2 != null && rectF2.contains(f, f2)) {
                    if (!this.f9603iil1) {
                        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Clear_High_Light).I1I("");
                    }
                    return true;
                }
            }
            if ((this.f28131lL != null || this.f28110I1IILIIL != null) && !this.f9616IillIi && !this.f9603iil1) {
                removeCallbacks(this.f28121Li1l);
                m8080llL1ii();
            }
        } else if (action == 2) {
            int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            if (!this.f9616IillIi) {
                float f3 = scaledTouchSlop;
                this.f9616IillIi = Math.abs(((float) this.f28118LIlLi) - motionEvent.getX()) > f3 || Math.abs(((float) this.f28130lI1I1) - motionEvent.getY()) > f3;
            }
            if (this.f9616IillIi) {
                this.f9603iil1 = false;
                LogUtil.INSTANCE.e(f9585I11IIi, "move clear select");
                m8080llL1ii();
            }
        } else if (action == 3) {
            removeCallbacks(this.f28121Li1l);
        }
        return true;
    }

    public void setCallBack(IL1iLI iL1iLI) {
        this.f28127iIlL1 = iL1iLI;
    }

    private void I11li1(Canvas canvas) {
        m80881(canvas);
    }

    private void llI() {
        this.f9622 = LL1IL.ILil().f9282IL;
        this.f9591L11 = LL1IL.ILil().f9301l;
        this.f9594LlIl = LL1IL.ILil().f93041;
        this.f9587IIiI = LL1IL.ILil().f9289LlLLL;
        this.f9611lliiI1 = LL1IL.ILil().f9294lIII;
        this.f28120LLL = LL1IL.ILil().f9283IiL;
        this.f9597iI1iI = LL1IL.ILil().f9288L11I;
        this.f9586I1L11L = LL1IL.ILil().f9299il;
        this.f9589ILLIi = LL1IL.ILil().f28000ILL;
        this.f9612li11 = LL1IL.ILil().f27998I1I;
        LL1IL.ILil();
        this.f28126iIilII1 = 30;
        this.f9595LlLiLL = LL1IL.ILil().f27997I11li1;
        this.f28124i1 = LL1IL.ILil().f9286Ll1;
        this.f9604ili11 = LL1IL.ILil().f28003LL1IL;
        this.f9592LIl = LL1IL.ILil().f9293lIiI;
        this.f28125iI = LL1IL.ILil().f27996I11L;
        this.f9590I = LL1IL.ILil().f28001ILil;
        this.f9602iiIIi11 = LL1IL.ILil().f27999IL1Iii;
        this.f28112ILI1Ll = LL1IL.ILil().f28006iIi1;
        this.f9596iI1L1Ll = LL1IL.ILil().f9303LLlI1;
        this.f9620ili = LL1IL.ILil().f28008llI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public /* synthetic */ void m8082iILLl(Object obj) {
        LlLI1();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    private void m80881(Canvas canvas) {
        m8084lL(canvas);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public Bitmap m8089L111(Context context, int i, int i2) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.75f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.75f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f28109I1 = intrinsicWidth;
        this.f9618i11i = intrinsicHeight;
        return bitmapCreateBitmap;
    }

    public Bitmap LL1IL(Context context, int i) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f9618i11i = intrinsicHeight;
        this.f28109I1 = intrinsicWidth;
        return bitmapCreateBitmap;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Lil(this.f96131);
        this.f9606ill.setCurrentState(Lifecycle.State.CREATED);
        m8076l1IIi1();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f9606ill.setCurrentState(Lifecycle.State.DESTROYED);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            this.f9606ill.handleLifecycleEvent(Lifecycle.Event.ON_START);
            this.f9606ill.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        } else {
            if (i != 8 && i != 4) {
                return;
            }
            this.f9606ill.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
            this.f9606ill.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m8092(float f, int i, int i2) {
        this.f28131lL = iILLL1.llliI().m8033lIlii(this.f96131);
        this.f28127iIlL1.onLongPress(false, f, ((r0.getBottomLeftPosition().y - i2) - ScreenUtils.dip2px(App.instance, ReadSettingUtil.INSTANCE.getFontSize())) - ScreenUtils.dip2px(App.instance, 5.0f), i, this.f96131.f9640L11);
    }

    public VerticalBookView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9606ill = new LifecycleRegistry(this);
        this.f28113L1iI1 = new ArrayList();
        this.f28131lL = null;
        this.f28129l1Lll = null;
        this.f28110I1IILIIL = null;
        this.f28128ill1LI1l = null;
        this.f9609lIIiIlL = null;
        this.f9619i11LL = null;
        this.f9598iIl1il = null;
        this.f28116LI11 = 0;
        this.f28122LiL1 = 0;
        this.f28123Liil1L1l = new Path();
        this.f28119LL = new ArrayList();
        this.f9607i1I1I1l = new ArrayList();
        this.f9599iI1LI = new ArrayList();
        this.f9608iILiiLl = 0.0f;
        this.f28118LIlLi = 0;
        this.f28130lI1I1 = 0;
        this.f28133li = 0;
        this.f9616IillIi = false;
        this.f9603iil1 = false;
        this.f9615ILI = true;
        this.f28132lLIL1 = new ArrayList();
        this.f9596iI1L1Ll = null;
        this.f9601iLiLI = null;
        this.f9620ili = null;
        this.f9593Li1IL1 = R$drawable.icon_check_start;
        this.f9605iliiL = R$drawable.icon_check_end;
        this.f28111IIi1II = "";
        this.f9617i = false;
        this.f28115L1li1 = false;
        this.f9588IL11L = false;
        this.f28121Li1l = new IL1Iii();
        this.f9621llI11I = -1;
        llI();
    }

    public VerticalBookView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9606ill = new LifecycleRegistry(this);
        this.f28113L1iI1 = new ArrayList();
        this.f28131lL = null;
        this.f28129l1Lll = null;
        this.f28110I1IILIIL = null;
        this.f28128ill1LI1l = null;
        this.f9609lIIiIlL = null;
        this.f9619i11LL = null;
        this.f9598iIl1il = null;
        this.f28116LI11 = 0;
        this.f28122LiL1 = 0;
        this.f28123Liil1L1l = new Path();
        this.f28119LL = new ArrayList();
        this.f9607i1I1I1l = new ArrayList();
        this.f9599iI1LI = new ArrayList();
        this.f9608iILiiLl = 0.0f;
        this.f28118LIlLi = 0;
        this.f28130lI1I1 = 0;
        this.f28133li = 0;
        this.f9616IillIi = false;
        this.f9603iil1 = false;
        this.f9615ILI = true;
        this.f28132lLIL1 = new ArrayList();
        this.f9596iI1L1Ll = null;
        this.f9601iLiLI = null;
        this.f9620ili = null;
        this.f9593Li1IL1 = R$drawable.icon_check_start;
        this.f9605iliiL = R$drawable.icon_check_end;
        this.f28111IIi1II = "";
        this.f9617i = false;
        this.f28115L1li1 = false;
        this.f9588IL11L = false;
        this.f28121Li1l = new IL1Iii();
        this.f9621llI11I = -1;
        llI();
    }
}
