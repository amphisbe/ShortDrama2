package com.novelah.page.read;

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
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.NovelBean;
import com.novelah.storyon.R$drawable;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.util.AbstractC3170LLlI1;
import com.novelah.util.ILLIi;
import com.ruite.ad.utils.ReadUtils;
import com.ruite.ad.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class BookView extends View implements LifecycleOwner {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f27930I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public TxtChar f27931I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f9185I1L11L;

    /* JADX INFO: renamed from: IIi1II, reason: collision with root package name */
    public ChapterBean f27932IIi1II;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f9186IIiI;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public NovelBean f27933ILI1Ll;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public float f9187ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public TextPaint f9188I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f9189L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public List f27934L1iI1;

    /* JADX INFO: renamed from: L1li1, reason: collision with root package name */
    public int f27935L1li1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int f27936LI11;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public int f27937LII;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public boolean f27938LIlLi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public TextPaint f9190LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public List f27939LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f27940LLL;

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public boolean f9191Li1IL1;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public Path f27941LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public List f27942Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f9192LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f9193LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f27943i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f27944iI;

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public int f9194iI1L1Ll;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f9195iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f27945iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public int f9196iIl1il;

    /* JADX INFO: renamed from: iIlL1, reason: collision with root package name */
    public Paint f27946iIlL1;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public li1Ii1i f9197iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public String f9198iILilI;

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public int f9199iLiLI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public Paint f9200iiIIi11;

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public List f9201iil1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f9202ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public RectF f27947ill1LI1l;

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public Rect f9203iliiL;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LifecycleRegistry f9204ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public List f9205i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public int f9206iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public TxtChar f27948l1Lll;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public boolean f27949lI1I1;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public RectF f9207lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public int f27950lL;

    /* JADX INFO: renamed from: lLIL1, reason: collision with root package name */
    public Paint f27951lLIL1;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public IL1iLI f27952li;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public TxtChapter f9208l;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f9209lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public TextPaint f9210li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public float f92111;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public int f92121iIl;

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public List f9213ILI;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public boolean f9214IillIi;

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public Runnable f9215i;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f9216i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public RectF f9217i11LL;

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public String f9218ili;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextPaint f9219;

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BookView.this.f27948l1Lll == null && BookView.this.f9197iI1LI != null && BookView.this.f9197iI1LI.f9640L11 == ReadActivity.INSTANCE.getChapterPos()) {
                if ((!(BookView.this.getContext() instanceof ReadActivity) || ((ReadActivity) BookView.this.getContext()).getTxtPagePosition() == BookView.this.f9197iI1LI.f9648ill) && BookView.this.f92121iIl > 0 && BookView.this.f27937LII > 0) {
                    BookView.this.f27949lI1I1 = true;
                    TxtChar txtCharLil = iILLL1.llliI().Lil(BookView.this.f9197iI1LI, BookView.this.f92121iIl, BookView.this.f27937LII);
                    TxtLine txtLineLlLI1 = iILLL1.llliI().LlLI1(BookView.this.f9197iI1LI, BookView.this.f92121iIl, BookView.this.f27937LII);
                    if (txtCharLil == null || txtLineLlLI1 == null) {
                        return;
                    }
                    String lineData = txtLineLlLI1.getLineData();
                    BookView.this.f27948l1Lll = iILLL1.llliI().iIi1(BookView.this.f9197iI1LI, txtCharLil);
                    BookView.this.f27931I1IILIIL = iILLL1.llliI().m8034llL1ii(BookView.this.f9197iI1LI, txtCharLil);
                    String strM8100lIiI = BookView.this.f9197iI1LI.m8100lIiI(0);
                    if (BookView.this.f9208l.f28037ILil == 0 && strM8100lIiI.charAt(0) == BookView.this.f27948l1Lll.getChardata() && (BookView.this.f9197iI1LI.f9652.startsWith(lineData) || BookView.this.f9197iI1LI.f9652.endsWith(lineData))) {
                        BookView.this.f27949lI1I1 = false;
                        return;
                    }
                    int i = BookView.this.f27948l1Lll.getTopLeftPosition().x;
                    int i2 = BookView.this.f27931I1IILIIL.getTopLeftPosition().x;
                    int i3 = BookView.this.f27948l1Lll.getBottomLeftPosition().y;
                    int i4 = BookView.this.f27931I1IILIIL.getBottomLeftPosition().y;
                    BookView bookView = BookView.this;
                    Bitmap bitmapM7872l1IIi1 = bookView.m7872l1IIi1(bookView.getContext(), BookView.this.f9194iI1L1Ll);
                    float fDip2px = i - i2 > 0 ? i2 + ((i3 - i2) / 2) + ScreenUtils.dip2px(App.instance, 12.0f) : i + ((i2 - i) / 2) + ScreenUtils.dip2px(App.instance, 12.0f);
                    float height = (i3 - ScreenUtils.dip2px(App.instance, (float) ReadSettingUtil.INSTANCE.getFontSize())) - ScreenUtils.dip2px(App.instance, 60.0f) < 0 ? i3 + ((bitmapM7872l1IIi1.getHeight() * 3) / 5) : (i3 - ScreenUtils.dip2px(App.instance, r5.getFontSize())) - ScreenUtils.dip2px(App.instance, 5.0f);
                    if (BookView.this.f9197iI1LI.f28140I1.size() <= 1 || strM8100lIiI.charAt(0) != BookView.this.f27948l1Lll.getChardata()) {
                        BookView.this.f27952li.onLongPress(false, fDip2px, height, txtLineLlLI1.getParagraphIndex(), BookView.this.f9197iI1LI.f9640L11);
                    } else {
                        BookView.this.f27952li.onLongPress(true, fDip2px, i4, txtLineLlLI1.getParagraphIndex(), BookView.this.f9197iI1LI.f9640L11);
                    }
                    BookView.this.iIi1();
                    BookView.this.f9191Li1IL1 = true;
                    BookView.this.getSelectData();
                    BookView.this.m7867L111();
                }
            }
        }
    }

    public enum SelectMode {
        Normal,
        PressSelectText,
        SelectMoveForward,
        SelectMoveBack
    }

    public BookView(Context context) {
        super(context);
        this.f9204ill = new LifecycleRegistry(this);
        this.f27934L1iI1 = new ArrayList();
        this.f27950lL = R$drawable.icon_tag_number_day;
        this.f27948l1Lll = null;
        this.f27931I1IILIIL = null;
        this.f27947ill1LI1l = null;
        this.f9207lIIiIlL = null;
        this.f9217i11LL = null;
        this.f9196iIl1il = 0;
        this.f27936LI11 = 0;
        this.f27941LiL1 = new Path();
        this.f27942Liil1L1l = new ArrayList();
        this.f27939LL = new ArrayList();
        this.f9205i1I1I1l = new ArrayList();
        this.f92111 = 0.0f;
        this.f92121iIl = 0;
        this.f27937LII = 0;
        this.f27938LIlLi = false;
        this.f27949lI1I1 = false;
        this.f9214IillIi = true;
        this.f9201iil1 = new ArrayList();
        this.f27946iIlL1 = null;
        this.f9213ILI = null;
        this.f27951lLIL1 = null;
        this.f9194iI1L1Ll = R$drawable.icon_check_start;
        this.f9199iLiLI = R$drawable.icon_check_end;
        this.f9218ili = "";
        this.f9191Li1IL1 = false;
        this.f9215i = new IL1Iii();
        this.f27935L1li1 = -1;
        m7857LIll();
    }

    public final synchronized void I11L(Canvas canvas) {
        canvas.drawColor(LL1IL.ILil().f9280ILl);
        llliI(canvas);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final TextPaint m7866IIi(SelectMode selectMode, int i) {
        if (i == 1) {
            this.f9219.setTypeface(Typeface.defaultFromStyle(1));
            return this.f9219;
        }
        if (i == 2) {
            this.f9219.setTypeface(Typeface.defaultFromStyle(2));
            return this.f9219;
        }
        if (i == 3) {
            this.f9219.setTypeface(Typeface.defaultFromStyle(3));
            return this.f9219;
        }
        this.f9219.setTypeface(Typeface.defaultFromStyle(0));
        return this.f9219;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final int m7878(Canvas canvas) {
        int i = 0;
        while (true) {
            if (i >= this.f9201iil1.size()) {
                i = 0;
                break;
            }
            TxtLine txtLine = (TxtLine) this.f9201iil1.get(i);
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                break;
            }
            i++;
        }
        if (((TxtLine) this.f9201iil1.get(i)).getCharsData() != null && !((TxtLine) this.f9201iil1.get(i)).getCharsData().isEmpty()) {
            TxtChar txtChar = ((TxtLine) this.f9201iil1.get(i)).getCharsData().get(0);
            Bitmap bitmapM7872l1IIi1 = m7872l1IIi1(getContext(), this.f9194iI1L1Ll);
            float fDip2px = txtChar.getTopLeftPosition().x - ScreenUtils.dip2px(App.instance, 7.0f);
            int i2 = ((TxtLine) this.f9201iil1.get(i)).getCharsData().get(((TxtLine) this.f9201iil1.get(i)).getCharsData().size() - 1).getBottomRightPosition().y;
            int i3 = ((TxtLine) this.f9201iil1.get(i)).getCharsData().get(0).getTopLeftPosition().y;
            canvas.drawBitmap(bitmapM7872l1IIi1, fDip2px, txtChar.getBottomRightPosition().y - this.f9216i11i, this.f27951lLIL1);
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSelectData() {
        li1Ii1i li1ii1i = this.f9197iI1LI;
        if (li1ii1i != null) {
            this.f9213ILI = li1ii1i.f28146l1Lll;
            Boolean bool = Boolean.FALSE;
            this.f9201iil1.clear();
            Boolean bool2 = bool;
            for (TxtLine txtLine : this.f9213ILI) {
                TxtLine txtLine2 = new TxtLine();
                txtLine2.setCharsData(new ArrayList());
                Iterator<TxtChar> it = txtLine.getCharsData().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TxtChar next = it.next();
                    if (bool.booleanValue()) {
                        if (next.getIndex() == this.f27931I1IILIIL.getIndex()) {
                            bool2 = Boolean.TRUE;
                            if (!txtLine2.getCharsData().contains(next)) {
                                next.setSelectionMode(SelectMode.PressSelectText);
                                txtLine2.getCharsData().add(next);
                            }
                        } else {
                            next.setSelectionMode(SelectMode.PressSelectText);
                            txtLine2.getCharsData().add(next);
                        }
                    } else if (next.getIndex() == this.f27948l1Lll.getIndex()) {
                        bool = Boolean.TRUE;
                        next.setSelectionMode(SelectMode.PressSelectText);
                        txtLine2.getCharsData().add(next);
                        if (next.getIndex() == this.f27931I1IILIIL.getIndex()) {
                            bool2 = bool;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                this.f9201iil1.add(txtLine2);
                if (bool.booleanValue() && bool2.booleanValue()) {
                    return;
                }
            }
        }
    }

    public final void I11li1() {
        try {
            if (this.f27941LiL1 == null || this.f27949lI1I1) {
                return;
            }
            this.f27949lI1I1 = false;
            removeCallbacks(this.f9215i);
            this.f27948l1Lll = null;
            this.f27941LiL1.reset();
            this.f27952li.onTouchClearCursor();
            this.f9191Li1IL1 = false;
            m7867L111();
            this.f9201iil1.clear();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m7867L111() {
        List<TxtLine> list = this.f9201iil1;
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

    public final void LL1IL(Canvas canvas, String str, float f, TextPaint textPaint, float f2, int i, List list) {
        TxtLine txtLine;
        float desiredWidth = this.f9186IIiI;
        SelectMode selectionMode = SelectMode.Normal;
        if (list == null || i >= list.size() || i <= -1) {
            txtLine = null;
        } else {
            selectionMode = ((TxtLine) list.get(i)).getSelectionMode();
            txtLine = (TxtLine) list.get(i);
        }
        if (iILLL1.m8015l1IIi1(str)) {
            canvas.drawText(this.f9202ili11, desiredWidth, f2, m7875iILLl(selectionMode));
            desiredWidth += Layout.getDesiredWidth(this.f9202ili11, textPaint);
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
                    canvas.drawText(strValueOf, desiredWidth, f2, m7866IIi(selectionMode, txtLine.getCharsData().get(i2).getCharType()));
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

    public void LLL(NovelBean novelBean, TxtChapter txtChapter, li1Ii1i li1ii1i, ChapterBean chapterBean) {
        this.f27932IIi1II = chapterBean;
        this.f27933ILI1Ll = novelBean;
        this.f9208l = txtChapter;
        this.f9197iI1LI = li1ii1i;
        if (txtChapter != null) {
            this.f9198iILilI = txtChapter.f28035I1I;
        }
        this.f9206iILiiLl = LL1IL.ILil().f28006iIi1;
        m7857LIll();
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final /* synthetic */ void m7868LlIl(Integer num) {
        if (this.f9208l == null) {
            return;
        }
        for (TxtLine txtLine : this.f9197iI1LI.f28146l1Lll) {
            if (txtLine.getParagraphId() == num.intValue()) {
                this.f9201iil1.add(txtLine);
            }
        }
        if (AbstractC3165ILl.IL1Iii(this.f9201iil1)) {
            return;
        }
        this.f9191Li1IL1 = true;
        this.f27949lI1I1 = true;
        m7867L111();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f9204ill;
    }

    public final void iIi1() {
        this.f9218ili = "";
        List list = this.f9197iI1LI.f28140I1;
        if (list == null || list.isEmpty()) {
            return;
        }
        String strM8100lIiI = this.f9197iI1LI.m8100lIiI(r0.f28140I1.size() - 1);
        String strM8100lIiI2 = this.f9197iI1LI.m8100lIiI(0);
        if (this.f27931I1IILIIL != null && !TextUtils.isEmpty(this.f9197iI1LI.ILL()) && !TextUtils.isEmpty(strM8100lIiI) && strM8100lIiI.charAt(strM8100lIiI.length() - 1) == this.f27931I1IILIIL.getChardata()) {
            this.f9218ili = this.f9197iI1LI.f9639I;
            return;
        }
        if (this.f27948l1Lll == null || TextUtils.isEmpty(this.f9197iI1LI.m8098Ll1()) || TextUtils.isEmpty(strM8100lIiI2) || strM8100lIiI2.charAt(0) != this.f27948l1Lll.getChardata() || this.f27948l1Lll.getChardata() == 12288) {
            return;
        }
        this.f9218ili = this.f9197iI1LI.f9646iiIIi11;
    }

    public final void iIlLiL(li1Ii1i li1ii1i) {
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

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m7871ill() {
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Clear_High_Light).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.LlLI1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28015IL1Iii.m7856L11(obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Go_High_Light_Event, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.ll丨L1ii
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28089IL1Iii.m7868LlIl((Integer) obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Invalid_System_UI).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.lI丨lii
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28086IL1Iii.m7852IIiI(obj);
            }
        });
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m7873lIII(Canvas canvas, String str, float f, TextPaint textPaint, float f2, int i, List list) {
        TxtLine txtLine;
        float desiredWidth = this.f9186IIiI;
        SelectMode selectionMode = SelectMode.Normal;
        if (list == null || i >= list.size() || i <= -1) {
            txtLine = null;
        } else {
            selectionMode = ((TxtLine) list.get(i)).getSelectionMode();
            txtLine = (TxtLine) list.get(i);
        }
        if (iILLL1.m8015l1IIi1(str)) {
            canvas.drawText(this.f9202ili11, desiredWidth, f2, m7875iILLl(selectionMode));
            desiredWidth += Layout.getDesiredWidth(this.f9202ili11, textPaint);
            str = str.substring(ReadSettingUtil.INSTANCE.intent());
        }
        int length = str.length() - 1;
        if (list != null) {
            txtLine.setParagraphIndex(((TxtLine) list.get(i)).getParagraphIndex());
            txtLine.setParagraphId(((TxtLine) list.get(i)).getParagraphId());
            float f3 = ((this.f9193LlLiLL - (this.f9186IIiI + this.f9209lliiI1)) - f) / length;
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                for (int i2 = 0; i2 < txtLine.getCharsData().size(); i2++) {
                    String strValueOf = String.valueOf(txtLine.getCharsData().get(i2).getChardata());
                    float desiredWidth2 = Layout.getDesiredWidth(strValueOf, textPaint);
                    canvas.drawText(strValueOf, desiredWidth, f2, m7866IIi(selectionMode, txtLine.getCharsData().get(i2).getCharType()));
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

    public final float llI(Canvas canvas, float f, float f2, String str, int i, int i2) {
        int desiredWidth = (int) (this.f9186IIiI + Layout.getDesiredWidth(str + " ", this.f9219));
        float fDip2px = f - ((float) ScreenUtils.dip2px(App.instance, 5.0f));
        Bitmap bitmapM7869L1l = m7869L1l(getContext(), LL1IL.ILil().f9295lIlii, desiredWidth);
        float desiredWidth2 = ((float) this.f9186IIiI) + Layout.getDesiredWidth(str + " ", this.f9219) + ScreenUtils.dip2px(App.instance, 1.0f);
        int desiredWidth3 = (int) (((float) this.f9186IIiI) + Layout.getDesiredWidth(str, this.f9219));
        int i3 = (int) (fDip2px - ((float) ((this.f9216i11i * 2) / 3)));
        int desiredWidth4 = (int) (((float) this.f9186IIiI) + Layout.getDesiredWidth(str, this.f9219) + ((float) (this.f27930I1 * 2)));
        int i4 = this.f9216i11i;
        Rect rect = new Rect(desiredWidth3, i3, desiredWidth4, (int) ((fDip2px - ((i4 * 2) / 3)) + (i4 * 2)));
        this.f27934L1iI1.add(new C2957ill((int) (this.f9186IIiI + Layout.getDesiredWidth(str, this.f9219) + (this.f27930I1 / 2)), (int) ((fDip2px - ((r5 * 2) / 3)) + this.f9216i11i), i2));
        this.f27939LL.add(rect);
        this.f9205i1I1I1l.add(Integer.valueOf(i2));
        this.f27942Liil1L1l.add(new C2958lIII(i2, rect));
        canvas.drawBitmap(bitmapM7869L1l, desiredWidth2, fDip2px - ((this.f9216i11i * 2) / 3), this.f9190LIl);
        String strILil = AbstractC3170LLlI1.ILil(i);
        canvas.drawText(strILil, desiredWidth2 + (((this.f27930I1 - Layout.getDesiredWidth(strILil, this.f9190LIl)) * 2.0f) / 4.0f), ScreenUtils.dip2px(App.instance, 1.0f) + fDip2px, this.f9190LIl);
        return fDip2px;
    }

    public final void llliI(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        int iDip2px = ScreenUtils.dip2px(App.instance, 10.0f);
        if (this.f27933ILI1Ll.getChapterTotalNum() > 0) {
            float f = iDip2px;
            float fIL1Iii = (f - this.f9188I.getFontMetrics().top) + lLi1LL.IL1Iii();
            String str = this.f9197iI1LI.f9652;
            if (!TextUtils.isEmpty(str)) {
                TextPaint textPaint = this.f9188I;
                canvas.drawText(TextUtils.ellipsize(str, textPaint, ((this.f9193LlLiLL - this.f9186IIiI) - this.f9209lliiI1) - textPaint.measureText("0"), TextUtils.TruncateAt.END).toString(), this.f9186IIiI, fIL1Iii, this.f9188I);
            }
            canvas.drawText((this.f9197iI1LI.f9648ill + 1) + "/" + this.f9208l.m7958iILLL1(), this.f9186IIiI, (this.f27944iI - this.f9188I.getFontMetrics().bottom) - f, this.f9188I);
            this.f9188I.measureText("0");
        }
        int i = this.f9193LlLiLL - this.f9209lliiI1;
        int i2 = this.f27944iI - iDip2px;
        int iMeasureText = (int) this.f9188I.measureText("xxx");
        int textSize = (int) this.f9188I.getTextSize();
        int iDip2px2 = ScreenUtils.dip2px(App.instance, 6.0f);
        int iDip2px3 = i - ScreenUtils.dip2px(App.instance, 2.0f);
        int i3 = i2 - ((textSize + iDip2px2) / 2);
        Rect rect = new Rect(iDip2px3, i3, i, (iDip2px2 + i3) - ScreenUtils.dip2px(App.instance, 2.0f));
        Paint paint = this.f9200iiIIi11;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        canvas.drawRect(rect, this.f9200iiIIi11);
        int i4 = iDip2px3 - iMeasureText;
        Rect rect2 = new Rect(i4, i2 - textSize, iDip2px3, i2 - ScreenUtils.dip2px(App.instance, 2.0f));
        this.f9200iiIIi11.setStyle(Paint.Style.STROKE);
        this.f9200iiIIi11.setStrokeWidth(1);
        canvas.drawRect(rect2, this.f9200iiIIi11);
        this.f9200iiIIi11.setStyle(style);
        Paint.FontMetrics fontMetrics = this.f9200iiIIi11.getFontMetrics();
        String strValueOf = String.valueOf(LL1IL.ILil().f9284L111);
        canvas.drawText(strValueOf, (i4 + ((iMeasureText - this.f9200iiIIi11.measureText(strValueOf)) / 2.0f)) - (ScreenUtils.dip2px(App.instance, 1.0f) / 2.0f), (((i2 - (textSize / 2.0f)) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f)) - ScreenUtils.dip2px(App.instance, 1.0f), this.f9200iiIIi11);
        float f2 = (this.f27944iI - this.f9188I.getFontMetrics().bottom) - iDip2px;
        String strIL1Iii = I11IIi.IL1Iii(System.currentTimeMillis(), "HH:mm");
        canvas.drawText(strIL1Iii, (this.f9193LlLiLL - this.f9188I.measureText(strIL1Iii)) / 2.0f, f2, this.f9188I);
        this.f9203iliiL = new Rect(0, this.f27936LI11 - ScreenUtils.dip2px(App.instance, 50.0f), this.f9196iIl1il, this.f27936LI11);
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m7874lliiI1(NovelBean novelBean, TxtChapter txtChapter, li1Ii1i li1ii1i) {
        this.f27933ILI1Ll = novelBean;
        this.f9208l = txtChapter;
        this.f9197iI1LI = li1ii1i;
        if (txtChapter != null) {
            this.f9198iILilI = txtChapter.f28035I1I;
        }
        this.f9206iILiiLl = LL1IL.ILil().f28006iIi1;
        m7857LIll();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        String str;
        float f2;
        super.onDraw(canvas);
        if (this.f9197iI1LI == null || this.f27933ILI1Ll == null || this.f9208l == null || this.f9206iILiiLl <= 0) {
            return;
        }
        I11L(canvas);
        if (this.f9197iI1LI.f9642LlIl != 0) {
            return;
        }
        float fIL1Iii = (this.f9189L11 - this.f9219.getFontMetrics().top) + lLi1LL.IL1Iii();
        Paint.FontMetrics fontMetrics = this.f9210li11.getFontMetrics();
        Paint.FontMetrics fontMetrics2 = this.f9219.getFontMetrics();
        float textSize = this.f27940LLL + this.f9219.getTextSize();
        float textSize2 = this.f9185I1L11L + this.f9219.getTextSize();
        float textSize3 = this.f9195iI1iI + this.f9210li11.getTextSize();
        float textSize4 = this.f9187ILLIi + this.f9219.getTextSize();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            li1Ii1i li1ii1i = this.f9197iI1LI;
            i = li1ii1i.f9645iILilI;
            if (i3 >= i) {
                break;
            }
            String str2 = (String) li1ii1i.f28140I1.get(i3);
            str2.length();
            this.f9210li11.setColor(this.f27943i1);
            if (i3 == 0) {
                fIL1Iii += this.f27945iIilII1;
            }
            float fMeasureText = ((int) (this.f9193LlLiLL - this.f9210li11.measureText(str2))) / 2;
            canvas.drawText(str2, fMeasureText, fIL1Iii, this.f9210li11);
            float f3 = this.f9210li11.getFontMetrics().descent + fIL1Iii;
            float fAbs = Math.abs(fontMetrics.ascent) + Math.abs(fontMetrics.descent);
            List list = this.f9197iI1LI.f28146l1Lll;
            if (list != null) {
                for (TxtChar txtChar : ((TxtLine) list.get(i3)).getCharsData()) {
                    Paint.FontMetrics fontMetrics3 = fontMetrics;
                    float charWidth = fMeasureText + txtChar.getCharWidth();
                    float f4 = textSize3;
                    Point point = new Point();
                    txtChar.setTopLeftPosition(point);
                    int i5 = (int) fMeasureText;
                    point.x = i5;
                    float f5 = textSize4;
                    point.y = (int) fIL1Iii;
                    Point point2 = new Point();
                    txtChar.setBottomLeftPosition(point2);
                    point2.x = i5;
                    int i6 = (int) f3;
                    point2.y = i6;
                    float f6 = fIL1Iii;
                    Point point3 = new Point();
                    txtChar.setTopRightPosition(point3);
                    int i7 = i4;
                    int i8 = (int) charWidth;
                    point3.x = i8;
                    point3.y = (int) (f3 - fAbs);
                    Point point4 = new Point();
                    txtChar.setBottomRightPosition(point4);
                    point4.x = i8;
                    point4.y = i6;
                    i4 = i7 + 1;
                    txtChar.setIndex(i4);
                    txtChar.setRect(new Rect(point.x, point3.x, point2.x, point4.y));
                    textSize3 = f4;
                    fontMetrics = fontMetrics3;
                    textSize4 = f5;
                    fIL1Iii = f6;
                    fMeasureText = charWidth;
                }
            }
            float f7 = fIL1Iii;
            Paint.FontMetrics fontMetrics4 = fontMetrics;
            float f8 = textSize3;
            float f9 = textSize4;
            fIL1Iii = i3 == this.f9197iI1LI.f9645iILilI + (-1) ? f7 + f9 : f7 + f8;
            i3++;
            textSize3 = f8;
            fontMetrics = fontMetrics4;
            textSize4 = f9;
        }
        Canvas canvas2 = canvas;
        int i9 = 1;
        SelectMode selectMode = SelectMode.Normal;
        float f10 = fIL1Iii;
        int i10 = i4;
        int i11 = i;
        while (i11 < this.f9197iI1LI.f28140I1.size()) {
            String str3 = (String) this.f9197iI1LI.f28140I1.get(i11);
            if (i11 < this.f9197iI1LI.f28146l1Lll.size() && this.f9197iI1LI.f28146l1Lll.get(i11) != null) {
                ((TxtLine) this.f9197iI1LI.f28146l1Lll.get(i11)).getSelectionMode();
            }
            int iIntValue = ((Integer) this.f9197iI1LI.f28147lL.get(i11)).intValue();
            int iIntValue2 = ((Integer) this.f9197iI1LI.f28141L1iI1.get(i11)).intValue();
            str3.length();
            this.f9219.setColor(this.f27943i1);
            this.f92111 = 0.0f;
            StaticLayout staticLayout = new StaticLayout(str3, this.f9219, this.f9206iILiiLl, Layout.Alignment.ALIGN_NORMAL, 0.0f, 0.0f, false);
            float desiredWidth = Layout.getDesiredWidth(str3, staticLayout.getLineStart(0), staticLayout.getLineEnd(0), this.f9219);
            if (!iILLL1.m8013LlIl(str3)) {
                LL1IL(canvas, str3, desiredWidth, this.f9219, f10, i11, this.f9197iI1LI.f28146l1Lll);
                i2 = i11;
                if (iIntValue <= 0) {
                    f = textSize;
                    Iterator it = this.f27942Liil1L1l.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C2958lIII c2958lIII = (C2958lIII) it.next();
                        if (c2958lIII.IL1Iii() == iIntValue2) {
                            this.f27942Liil1L1l.remove(c2958lIII);
                            break;
                        }
                    }
                } else {
                    ChapterBean chapterBean = this.f27932IIi1II;
                    if (chapterBean == null) {
                        str = str3;
                        f2 = f10;
                        f = textSize;
                        llI(canvas, f2, f, str, iIntValue, iIntValue2);
                    } else if (chapterBean.commentSwitch != i9) {
                        f = textSize;
                        Iterator it2 = this.f27942Liil1L1l.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            C2958lIII c2958lIII2 = (C2958lIII) it2.next();
                            if (c2958lIII2.IL1Iii() == iIntValue2) {
                                this.f27942Liil1L1l.remove(c2958lIII2);
                                break;
                            }
                        }
                    } else {
                        str = str3;
                        f2 = f10;
                        f = textSize;
                        llI(canvas, f2, f, str, iIntValue, iIntValue2);
                    }
                    f10 = f2;
                    str3 = str;
                }
            } else {
                if (TextUtils.isEmpty(this.f9198iILilI) || !MainConstant.zh_CN.equals(this.f9198iILilI)) {
                    LL1IL(canvas, str3, desiredWidth, this.f9219, f10, i11, this.f9197iI1LI.f28146l1Lll);
                } else {
                    m7873lIII(canvas2, str3, desiredWidth, this.f9219, f10, i11, this.f9197iI1LI.f28146l1Lll);
                }
                i2 = i11;
                f = textSize;
            }
            float desiredWidth2 = this.f9186IIiI;
            if (iILLL1.m8015l1IIi1(str3)) {
                desiredWidth2 += Layout.getDesiredWidth(this.f9202ili11, this.f9219);
            }
            float f11 = (f10 - this.f92111) + this.f9219.getFontMetrics().descent;
            float fAbs2 = Math.abs(fontMetrics2.ascent) + Math.abs(fontMetrics2.descent);
            List list2 = this.f9197iI1LI.f28146l1Lll;
            if (list2 != null) {
                for (TxtChar txtChar2 : ((TxtLine) list2.get(i2)).getCharsData()) {
                    float charWidth2 = txtChar2.getCharWidth() + desiredWidth2;
                    Point point5 = new Point();
                    txtChar2.setTopLeftPosition(point5);
                    int i12 = (int) desiredWidth2;
                    point5.x = i12;
                    int i13 = (int) (f11 - fAbs2);
                    point5.y = i13;
                    Point point6 = new Point();
                    txtChar2.setBottomLeftPosition(point6);
                    point6.x = i12;
                    int i14 = (int) f11;
                    point6.y = i14;
                    Point point7 = new Point();
                    txtChar2.setTopRightPosition(point7);
                    float f12 = f;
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
                    f = f12;
                }
            }
            float f13 = f;
            f10 = str3.endsWith(IOUtils.LINE_SEPARATOR_UNIX) ? f10 + textSize2 : f10 + f13;
            i9 = 1;
            i11 = i2 + 1;
            canvas2 = canvas;
            textSize = f13;
        }
        if (this.f9191Li1IL1) {
            m78801(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.f9196iIl1il = i;
        this.f27936LI11 = i2;
        if (getContext() instanceof Activity) {
            LL1IL.ILil().Ilil((Activity) getContext());
            this.f9206iILiiLl = LL1IL.ILil().f28006iIi1;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        IL1iLI iL1iLI;
        li1Ii1i li1ii1i = this.f9197iI1LI;
        if (li1ii1i != null && li1ii1i.f9642LlIl != 0) {
            return true;
        }
        if (!this.f9214IillIi && motionEvent.getAction() != 0) {
            return true;
        }
        int x = (int) motionEvent.getX();
        motionEvent.getRawX();
        int y = (int) motionEvent.getY();
        motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f92121iIl = x;
            this.f27937LII = y;
            this.f27938LIlLi = false;
            if (!m7881(x, y)) {
                postDelayed(this.f9215i, 500L);
            }
            this.f27949lI1I1 = false;
            IL1iLI iL1iLI2 = this.f27952li;
            if (iL1iLI2 != null) {
                this.f9214IillIi = iL1iLI2.onTouch();
            }
        } else if (action == 1) {
            if (this.f27938LIlLi) {
                I11li1();
            } else {
                if (this.f27947ill1LI1l == null) {
                    int i = this.f9196iIl1il;
                    this.f27947ill1LI1l = new RectF(i / 3, 0.0f, (i * 2) / 3, this.f27936LI11);
                }
                if (this.f9207lIIiIlL == null) {
                    this.f9207lIIiIlL = new RectF(0.0f, 0.0f, this.f9196iIl1il / 3, this.f27936LI11);
                }
                if (this.f9217i11LL == null) {
                    this.f9217i11LL = new RectF((r4 * 2) / 3, 0.0f, this.f9196iIl1il, this.f27936LI11);
                }
                removeCallbacks(this.f9215i);
                if (m7881(this.f92121iIl, this.f27937LII) && (iL1iLI = this.f27952li) != null) {
                    iL1iLI.onIconClick(this.f27935L1li1, this.f9197iI1LI.f9640L11);
                    return true;
                }
                float f = x;
                float f2 = y;
                if (this.f27947ill1LI1l.contains(f, f2)) {
                    if (this.f27948l1Lll == null) {
                        IL1iLI iL1iLI3 = this.f27952li;
                        if (iL1iLI3 != null) {
                            iL1iLI3.center();
                        }
                    } else {
                        I11li1();
                    }
                    return true;
                }
                RectF rectF = this.f9207lIIiIlL;
                if (rectF != null && rectF.contains(f, f2)) {
                    if (this.f27948l1Lll == null) {
                        IL1iLI iL1iLI4 = this.f27952li;
                        if (iL1iLI4 != null) {
                            iL1iLI4.prePage();
                        }
                    } else {
                        I11li1();
                    }
                    return true;
                }
                RectF rectF2 = this.f9217i11LL;
                if (rectF2 != null && rectF2.contains(f, f2)) {
                    if (this.f27948l1Lll == null) {
                        IL1iLI iL1iLI5 = this.f27952li;
                        if (iL1iLI5 != null) {
                            iL1iLI5.nextPage();
                        }
                    } else {
                        I11li1();
                    }
                    return true;
                }
            }
            if (this.f27948l1Lll != null && !this.f27938LIlLi && !this.f27949lI1I1) {
                removeCallbacks(this.f9215i);
                I11li1();
            }
        } else if (action == 2) {
            int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            if (!this.f27938LIlLi) {
                float f3 = scaledTouchSlop;
                this.f27938LIlLi = Math.abs(((float) this.f92121iIl) - motionEvent.getX()) > f3 || Math.abs(((float) this.f27937LII) - motionEvent.getY()) > f3;
            }
            if (this.f27938LIlLi) {
                this.f27949lI1I1 = false;
                I11li1();
            }
        } else if (action == 3) {
            removeCallbacks(this.f9215i);
        }
        return true;
    }

    public void setCallBack(IL1iLI iL1iLI) {
        this.f27952li = iL1iLI;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final TextPaint m7875iILLl(SelectMode selectMode) {
        this.f9219.setTypeface(Typeface.defaultFromStyle(0));
        return this.f9219;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m7876lL() {
        try {
            if (this.f27941LiL1 != null) {
                removeCallbacks(this.f9215i);
                this.f27948l1Lll = null;
                this.f27941LiL1.reset();
                this.f9191Li1IL1 = false;
                m7867L111();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m7877l(Canvas canvas) {
        int size = this.f9201iil1.size();
        while (true) {
            size--;
            if (size < 0) {
                size = 0;
                break;
            }
            TxtLine txtLine = (TxtLine) this.f9201iil1.get(size);
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                break;
            }
        }
        if (((TxtLine) this.f9201iil1.get(size)).getCharsData() == null || ((TxtLine) this.f9201iil1.get(size)).getCharsData().isEmpty()) {
            return;
        }
        TxtChar txtChar = ((TxtLine) this.f9201iil1.get(size)).getCharsData().get(((TxtLine) this.f9201iil1.get(size)).getCharsData().size() - 1);
        Bitmap bitmapM7872l1IIi1 = m7872l1IIi1(getContext(), this.f9199iLiLI);
        int i = txtChar.getBottomRightPosition().x - ((this.f27930I1 * 3) / 5);
        int i2 = ((TxtLine) this.f9201iil1.get(size)).getCharsData().get(((TxtLine) this.f9201iil1.get(size)).getCharsData().size() - 1).getBottomRightPosition().y;
        int i3 = ((TxtLine) this.f9201iil1.get(size)).getCharsData().get(0).getTopLeftPosition().y;
        canvas.drawBitmap(bitmapM7872l1IIi1, i, txtChar.getTopRightPosition().y, this.f27951lLIL1);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean m7881(int i, int i2) {
        for (C2958lIII c2958lIII : this.f27942Liil1L1l) {
            if (c2958lIII != null && c2958lIII.ILil() != null && c2958lIII.ILil().contains(i, i2)) {
                this.f27935L1li1 = c2958lIII.IL1Iii();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public /* synthetic */ void m7852IIiI(Object obj) {
        if (ReadUtils.isHorizontal() && this.f9203iliiL != null) {
            invalidate(new Rect(0, this.f27936LI11 - ScreenUtils.dip2px(App.instance, 50.0f), this.f9196iIl1il, this.f27936LI11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public /* synthetic */ void m7856L11(Object obj) {
        m7876lL();
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    private void m7857LIll() {
        this.f9219 = LL1IL.ILil().f9282IL;
        this.f9189L11 = LL1IL.ILil().f9301l;
        this.f9192LlIl = LL1IL.ILil().f93041;
        this.f9186IIiI = LL1IL.ILil().f9289LlLLL;
        this.f9209lliiI1 = LL1IL.ILil().f9294lIII;
        this.f27940LLL = LL1IL.ILil().f9283IiL;
        this.f9195iI1iI = LL1IL.ILil().f9288L11I;
        this.f9185I1L11L = LL1IL.ILil().f9299il;
        this.f9187ILLIi = LL1IL.ILil().f28000ILL;
        this.f9210li11 = LL1IL.ILil().f27998I1I;
        LL1IL.ILil();
        this.f27945iIilII1 = 30;
        this.f9193LlLiLL = LL1IL.ILil().f27997I11li1;
        this.f27943i1 = LL1IL.ILil().f9286Ll1;
        this.f9202ili11 = LL1IL.ILil().f28003LL1IL;
        this.f9190LIl = LL1IL.ILil().f9293lIiI;
        this.f27944iI = LL1IL.ILil().f27996I11L;
        this.f9188I = LL1IL.ILil().f28001ILil;
        this.f9200iiIIi11 = LL1IL.ILil().f27999IL1Iii;
        this.f9206iILiiLl = LL1IL.ILil().f28006iIi1;
        this.f27946iIlL1 = LL1IL.ILil().f9303LLlI1;
        this.f27951lLIL1 = LL1IL.ILil().f28008llI;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public Bitmap m7869L1l(Context context, int i, int i2) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.75f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.75f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f27930I1 = intrinsicWidth;
        this.f9216i11i = intrinsicHeight;
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m7870LlLLL(Canvas canvas) {
        m7878(canvas);
        for (TxtLine txtLine : this.f9201iil1) {
            if (txtLine.getCharsData() != null && txtLine.getCharsData().size() > 0) {
                TxtChar txtChar = txtLine.getCharsData().get(0);
                TxtChar txtChar2 = txtLine.getCharsData().get(txtLine.getCharsData().size() - 1);
                canvas.drawRect(new RectF(txtChar.getTopLeftPosition().x, txtChar.getTopLeftPosition().y, txtChar2.getTopRightPosition().x, txtChar2.getBottomRightPosition().y), this.f27946iIlL1);
            }
        }
        m7877l(canvas);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public Bitmap m7872l1IIi1(Context context, int i) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f9216i11i = intrinsicHeight;
        this.f27930I1 = intrinsicWidth;
        return bitmapCreateBitmap;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        iIlLiL(this.f9197iI1LI);
        this.f9204ill.setCurrentState(Lifecycle.State.CREATED);
        m7871ill();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f9204ill.setCurrentState(Lifecycle.State.DESTROYED);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            this.f9204ill.handleLifecycleEvent(Lifecycle.Event.ON_START);
            this.f9204ill.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        } else {
            if (i != 8 && i != 4) {
                return;
            }
            this.f9204ill.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
            this.f9204ill.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m7879LLlI1(Canvas canvas) {
        m7870LlLLL(canvas);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m78801(Canvas canvas) {
        m7879LLlI1(canvas);
    }

    public BookView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9204ill = new LifecycleRegistry(this);
        this.f27934L1iI1 = new ArrayList();
        this.f27950lL = R$drawable.icon_tag_number_day;
        this.f27948l1Lll = null;
        this.f27931I1IILIIL = null;
        this.f27947ill1LI1l = null;
        this.f9207lIIiIlL = null;
        this.f9217i11LL = null;
        this.f9196iIl1il = 0;
        this.f27936LI11 = 0;
        this.f27941LiL1 = new Path();
        this.f27942Liil1L1l = new ArrayList();
        this.f27939LL = new ArrayList();
        this.f9205i1I1I1l = new ArrayList();
        this.f92111 = 0.0f;
        this.f92121iIl = 0;
        this.f27937LII = 0;
        this.f27938LIlLi = false;
        this.f27949lI1I1 = false;
        this.f9214IillIi = true;
        this.f9201iil1 = new ArrayList();
        this.f27946iIlL1 = null;
        this.f9213ILI = null;
        this.f27951lLIL1 = null;
        this.f9194iI1L1Ll = R$drawable.icon_check_start;
        this.f9199iLiLI = R$drawable.icon_check_end;
        this.f9218ili = "";
        this.f9191Li1IL1 = false;
        this.f9215i = new IL1Iii();
        this.f27935L1li1 = -1;
        m7857LIll();
    }

    public BookView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9204ill = new LifecycleRegistry(this);
        this.f27934L1iI1 = new ArrayList();
        this.f27950lL = R$drawable.icon_tag_number_day;
        this.f27948l1Lll = null;
        this.f27931I1IILIIL = null;
        this.f27947ill1LI1l = null;
        this.f9207lIIiIlL = null;
        this.f9217i11LL = null;
        this.f9196iIl1il = 0;
        this.f27936LI11 = 0;
        this.f27941LiL1 = new Path();
        this.f27942Liil1L1l = new ArrayList();
        this.f27939LL = new ArrayList();
        this.f9205i1I1I1l = new ArrayList();
        this.f92111 = 0.0f;
        this.f92121iIl = 0;
        this.f27937LII = 0;
        this.f27938LIlLi = false;
        this.f27949lI1I1 = false;
        this.f9214IillIi = true;
        this.f9201iil1 = new ArrayList();
        this.f27946iIlL1 = null;
        this.f9213ILI = null;
        this.f27951lLIL1 = null;
        this.f9194iI1L1Ll = R$drawable.icon_check_start;
        this.f9199iLiLI = R$drawable.icon_check_end;
        this.f9218ili = "";
        this.f9191Li1IL1 = false;
        this.f9215i = new IL1Iii();
        this.f27935L1li1 = -1;
        m7857LIll();
    }
}
