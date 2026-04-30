package com.novelah.page.read;

import android.app.Activity;
import android.graphics.Point;
import android.text.TextPaint;
import android.text.TextUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.AdVideoCallbackReq;
import com.novelah.net.request.ReadCurrentChapterReq;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.Paragraph;
import com.novelah.util.AbstractC3165ILl;
import com.ruite.ad.utils.SPUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function3;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: com.novelah.page.read.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static iILLL1 f28061iIi1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f28062I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public List f28063IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public float f28064ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public NovelBean f28065ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public float f9482ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public TextPaint f28066Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f9483IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public TextPaint f9484IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public IL f28067Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public float f9485Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String f9486L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public TextPaint f9487iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public float f9488lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f9489lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public ReadActivity f9490llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public TextPaint f9491lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f9492il = 1;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final HashMap f28068LlLI1 = new HashMap();

    /* JADX INFO: renamed from: com.novelah.page.read.iI丨LLL1$I1I */
    public class I1I implements ObservableOnSubscribe {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f28069I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ChapterBean f28070IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f28071ILil;

        public I1I(ChapterBean chapterBean, int i, int i2) {
            this.f28070IL1Iii = chapterBean;
            this.f28071ILil = i;
            this.f28069I1I = i2;
        }

        public final /* synthetic */ void ILil(ObservableEmitter observableEmitter, int i, ChapterBean chapterBean) {
            if (chapterBean == null) {
                observableEmitter.onNext(new TxtChapter(-10000));
                return;
            }
            if (iILLL1.this.f9490llL1ii == null || iILLL1.this.f9490llL1ii.isFinishing()) {
                return;
            }
            List list = iILLL1.this.f28063IL1Iii;
            if (list == null || list.size() == 0) {
                observableEmitter.onNext(new TxtChapter(-10000));
                return;
            }
            if (TextUtils.isEmpty(chapterBean.getContent())) {
                observableEmitter.onNext(new TxtChapter(-10000));
                return;
            }
            try {
                if (chapterBean.isUnLock == 1) {
                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.LockChapterStateChange).I1I(Integer.valueOf(i));
                }
                iILLL1.this.ILL(chapterBean);
                iILLL1.this.f28063IL1Iii.set(i, chapterBean);
                Iterator it = iILLL1.this.f28063IL1Iii.iterator();
                while (it.hasNext()) {
                    ((ChapterBean) it.next()).whetherToReward = chapterBean.whetherToReward;
                }
                TxtChapter txtChapterM8020ILl = iILLL1.llliI().m8020ILl(i);
                iILLL1.this.f28068LlLI1.put(Integer.valueOf(i), txtChapterM8020ILl);
                observableEmitter.onNext(txtChapterM8020ILl);
            } catch (Exception e) {
                e.printStackTrace();
                observableEmitter.onNext(new TxtChapter(-10000));
            }
        }

        @Override // io.reactivex.ObservableOnSubscribe
        public void subscribe(final ObservableEmitter observableEmitter) {
            AdVideoCallbackReq adVideoCallbackReq = new AdVideoCallbackReq(this.f28070IL1Iii.getNovelId() + "", this.f28070IL1Iii.getChapterNo() + "", this.f28071ILil, "read");
            JavaToKotlinNet javaToKotlinNet = JavaToKotlinNet.INSTANCE;
            final int i = this.f28069I1I;
            javaToKotlinNet.adVideoCallback(adVideoCallbackReq, new J2KCallBackWithT() { // from class: com.novelah.page.read.I丨iL
                @Override // com.novelah.net.J2KCallBackWithT
                public final void backT(Object obj) {
                    this.f27991IL1Iii.ILil(observableEmitter, i, (ChapterBean) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.iI丨LLL1$IL1Iii */
    public class IL1Iii extends LIll {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f9494ill;

        @Override // com.novelah.page.read.LIll, io.reactivex.Observer
        public void onError(Throwable th) {
        }

        public IL1Iii(int i) {
            this.f9494ill = i;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onNext(List list) {
            IL il2 = iILLL1.this.f28067Lil;
            if (il2 != null) {
                il2.IL1Iii(list);
            }
            iILLL1.this.f28063IL1Iii.size();
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.iI丨LLL1$ILil */
    public class ILil implements llI11I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ObservableEmitter f28073IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f28074ILil;

        public ILil(ObservableEmitter observableEmitter, int i) {
            this.f28073IL1Iii = observableEmitter;
            this.f28074ILil = i;
        }

        @Override // com.novelah.page.read.llI11I
        public void IL1Iii(Object obj, int i) {
            if (obj == null || iILLL1.this.f9490llL1ii == null || iILLL1.this.f9490llL1ii.isFinishing() || (obj instanceof String) || !(obj instanceof ChapterBean)) {
                return;
            }
            ChapterBean chapterBean = (ChapterBean) obj;
            List list = iILLL1.this.f28063IL1Iii;
            if (list == null || list.size() == 0) {
                this.f28073IL1Iii.onNext(new TxtChapter(-10000));
                return;
            }
            if (chapterBean.getVip() == 1) {
                String fullContent = chapterBean.getFullContent();
                if (fullContent != null && !fullContent.equals("true")) {
                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.RequestRewardAdEvent).I1I(new p168lilIL.I1I(p168lilIL.I1I.f31383I1I, "rewarded_video".equals(chapterBean.unlock_ad_type) ? 1 : 0));
                }
                if (chapterBean.isUnLock == 1) {
                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.LockChapterStateChange).I1I(Integer.valueOf(this.f28074ILil));
                }
            }
            if (TextUtils.isEmpty(chapterBean.getContent())) {
                this.f28073IL1Iii.onNext(new TxtChapter(-10000));
                return;
            }
            try {
                iILLL1.this.ILL(chapterBean);
                iILLL1.this.f28063IL1Iii.set(this.f28074ILil, chapterBean);
                Iterator it = iILLL1.this.f28063IL1Iii.iterator();
                while (it.hasNext()) {
                    ((ChapterBean) it.next()).whetherToReward = chapterBean.whetherToReward;
                }
                TxtChapter txtChapterM8020ILl = iILLL1.llliI().m8020ILl(this.f28074ILil);
                iILLL1.this.f28068LlLI1.put(Integer.valueOf(this.f28074ILil), txtChapterM8020ILl);
                this.f28073IL1Iii.onNext(txtChapterM8020ILl);
            } catch (Exception e) {
                e.printStackTrace();
                this.f28073IL1Iii.onNext(new TxtChapter(-10000));
            }
        }

        @Override // com.novelah.page.read.llI11I
        public void onError(Exception exc) {
            this.f28073IL1Iii.onNext(new TxtChapter(-10000));
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.iI丨LLL1$I丨L, reason: invalid class name */
    public interface IL {
        void IL1Iii(List<li1Ii1i> list);
    }

    public final int ILL(ChapterBean chapterBean) {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                if (i2 >= this.f28063IL1Iii.size()) {
                    break;
                }
                if (((ChapterBean) this.f28063IL1Iii.get(i2)).getChapterNo() == chapterBean.getChapterNo()) {
                    i = i2;
                    break;
                }
                i2++;
            } catch (Exception e) {
                e.printStackTrace();
                return i;
            }
        }
        if (i >= 0 && i < this.f28063IL1Iii.size()) {
            this.f28063IL1Iii.set(i, chapterBean);
        }
        return i;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public TxtChapter m8020ILl(int i) {
        TxtChapter txtChapterM8044;
        List listM7960il;
        List listM7960il2;
        List listM7960il3;
        try {
            txtChapterM8044 = m8044(i);
            if (txtChapterM8044 == null) {
                this.f9492il = 1;
            } else if (txtChapterM8044.m7960il().isEmpty()) {
                this.f9492il = 1;
                li1Ii1i li1ii1i = new li1Ii1i();
                li1ii1i.f28140I1 = new ArrayList(1);
                txtChapterM8044.IL1Iii(li1ii1i);
            } else {
                this.f9492il = 2;
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.f9492il = 3;
            txtChapterM8044 = null;
        }
        if (txtChapterM8044 == null || txtChapterM8044.Ilil() != 1) {
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Correction_State_No).I1I("");
        } else {
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Correction_State_Yes).I1I("");
        }
        if (!AbstractC3165ILl.IL1Iii(this.f28063IL1Iii)) {
            ChapterBean chapterBean = (ChapterBean) this.f28063IL1Iii.get(i);
            if ((chapterBean == null || (!TextUtils.isEmpty(chapterBean.getFullContent()) && chapterBean.getFullContent().equals("true"))) && chapterBean != null && txtChapterM8044 != null) {
                if (chapterBean.showAdvertiseCard == 1 && (listM7960il2 = txtChapterM8044.m7960il()) != null && listM7960il2.size() > 0) {
                    li1Ii1i li1ii1i2 = (li1Ii1i) listM7960il2.get(listM7960il2.size() - 1);
                    li1ii1i2.f9643LlLiLL = false;
                    txtChapterM8044.m7960il().add(li1Ii1i.I1I(li1ii1i2.f9640L11, li1ii1i2.f9648ill, li1ii1i2.f9652, chapterBean.taskTitle));
                }
                if (chapterBean.questionId != 0 && !TextUtils.isEmpty(chapterBean.questionContent) && !AbstractC3165ILl.IL1Iii(chapterBean.answerList)) {
                    List listM7960il4 = txtChapterM8044.m7960il();
                    if (listM7960il4 != null && listM7960il4.size() > 0) {
                        li1Ii1i li1ii1i3 = (li1Ii1i) listM7960il4.get(listM7960il4.size() - 1);
                        li1ii1i3.f9643LlLiLL = false;
                        txtChapterM8044.m7960il().add(li1Ii1i.m8093IL(li1ii1i3.f9640L11, li1ii1i3.f9648ill, li1ii1i3.f9652, chapterBean.questionContent, chapterBean.answerList));
                    }
                } else if (chapterBean.translateScoreId != 0 && (listM7960il = txtChapterM8044.m7960il()) != null && listM7960il.size() > 0) {
                    li1Ii1i li1ii1i4 = (li1Ii1i) listM7960il.get(listM7960il.size() - 1);
                    li1ii1i4.f9643LlLiLL = false;
                    txtChapterM8044.m7960il().add(li1Ii1i.m8096lLi1LL(li1ii1i4.f9640L11, li1ii1i4.f9648ill, li1ii1i4.f9652, chapterBean.translateScoreRewardGold, chapterBean.translateScoreTitle, chapterBean.translateScoreId));
                }
            }
            if (chapterBean != null && txtChapterM8044 != null && i == this.f28063IL1Iii.size() - 1 && (listM7960il3 = txtChapterM8044.m7960il()) != null && listM7960il3.size() > 0) {
                li1Ii1i li1ii1i5 = (li1Ii1i) listM7960il3.get(listM7960il3.size() - 1);
                txtChapterM8044.m7960il().add(li1Ii1i.Ilil(li1ii1i5.f9640L11, li1ii1i5.f9648ill, li1ii1i5.f9652));
            }
        }
        return txtChapterM8044;
    }

    public int LL1IL(List list, int i) {
        List list2;
        if (list != null && list.size() != 0) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (((li1Ii1i) list.get(i2)).f9642LlIl == 0 && (list2 = ((li1Ii1i) list.get(i2)).f28146l1Lll) != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((TxtLine) it.next()).getParagraphId() == i) {
                            return i2;
                        }
                    }
                }
            }
        }
        return 0;
    }

    public TxtChar Lil(li1Ii1i li1ii1i, float f, float f2) {
        List<TxtLine> list;
        if (li1ii1i == null || (list = li1ii1i.f28146l1Lll) == null) {
            return null;
        }
        for (TxtLine txtLine : list) {
            List<TxtChar> charsData = txtLine.getCharsData();
            if (charsData != null) {
                for (TxtChar txtChar : charsData) {
                    Point bottomLeftPosition = txtChar.getBottomLeftPosition();
                    Point bottomRightPosition = txtChar.getBottomRightPosition();
                    txtChar.getTopLeftPosition();
                    if (bottomLeftPosition == null || f2 <= bottomLeftPosition.y) {
                        if (bottomLeftPosition != null && bottomRightPosition != null && f >= bottomLeftPosition.x && f <= bottomRightPosition.x) {
                            this.f9489lIlii = txtLine.getParagraphIndex();
                            return txtChar;
                        }
                    }
                }
            }
        }
        return null;
    }

    public TxtLine LlLI1(li1Ii1i li1ii1i, float f, float f2) {
        List<TxtLine> list;
        if (li1ii1i == null || (list = li1ii1i.f28146l1Lll) == null) {
            return null;
        }
        for (TxtLine txtLine : list) {
            List<TxtChar> charsData = txtLine.getCharsData();
            if (charsData != null) {
                for (TxtChar txtChar : charsData) {
                    Point bottomLeftPosition = txtChar.getBottomLeftPosition();
                    Point bottomRightPosition = txtChar.getBottomRightPosition();
                    txtChar.getTopLeftPosition();
                    if (bottomLeftPosition == null || f2 <= bottomLeftPosition.y) {
                        if (bottomLeftPosition != null && bottomRightPosition != null && f >= bottomLeftPosition.x && f <= bottomRightPosition.x) {
                            return txtLine;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m8025Ll1(TxtChapter txtChapter) {
        for (int i = 0; i < txtChapter.m7960il().size() - 2; i++) {
            if (txtChapter.m7960il() != null) {
                List listM7960il = txtChapter.m7960il();
                if (listM7960il.get(i) != null) {
                    int i2 = i + 1;
                    if (listM7960il.get(i2) != null) {
                        List list = ((li1Ii1i) txtChapter.m7960il().get(i)).f28140I1;
                        List list2 = ((li1Ii1i) txtChapter.m7960il().get(i2)).f28140I1;
                        if (list != null && !list.isEmpty() && ((String) list.get(list.size() - 1)).endsWith(IOUtils.LINE_SEPARATOR_UNIX) && list2 != null && !list2.isEmpty() && m8015l1IIi1((String) list2.get(0))) {
                            li1Ii1i li1ii1i = (li1Ii1i) listM7960il.get(i);
                            List listM8097ILl = li1ii1i.m8097ILl();
                            if (!listM8097ILl.isEmpty()) {
                                Paragraph paragraph = (Paragraph) listM8097ILl.remove(listM8097ILl.size() - 1);
                                li1ii1i.f9651i11i = new ArrayList(listM8097ILl);
                                li1Ii1i li1ii1i2 = (li1Ii1i) listM7960il.get(i2);
                                List listM8097ILl2 = li1ii1i2.m8097ILl();
                                listM8097ILl2.add(0, paragraph);
                                li1ii1i2.f9651i11i = new ArrayList(listM8097ILl2);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int m8028LlLLL(List list, int i, int i2) {
        if (list == null || list.size() == 0) {
            return 0;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((li1Ii1i) list.get(i3)).f9640L11 == i) {
                int i4 = i2 + i3;
                return i4 < list.size() ? i4 : i3;
            }
        }
        return -1;
    }

    public TxtChar iIi1(li1Ii1i li1ii1i, TxtChar txtChar) {
        List list;
        if (li1ii1i == null || (list = li1ii1i.f28146l1Lll) == null || list.isEmpty()) {
            return null;
        }
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            List<TxtChar> charsData = ((TxtLine) list.get(size)).getCharsData();
            if (charsData.contains(txtChar)) {
                z = true;
            }
            if (z && m8015l1IIi1((String) li1ii1i.f28140I1.get(size))) {
                return charsData.get(0);
            }
        }
        return ((TxtLine) list.get(0)).getCharsData().get(0);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public int m8032lIII(List list, int i) {
        if (list == null || list.size() == 0) {
            return 0;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((li1Ii1i) list.get(i2)).f9640L11 == i) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public TxtChar m8033lIlii(li1Ii1i li1ii1i) {
        List list;
        List<TxtChar> charsData;
        if (li1ii1i == null || (list = li1ii1i.f28146l1Lll) == null) {
            return null;
        }
        int size = list.size();
        do {
            size--;
            if (size < 0) {
                return ((TxtLine) list.get(0)).getCharsData().get(0);
            }
            charsData = ((TxtLine) list.get(size)).getCharsData();
        } while (!m8015l1IIi1((String) li1ii1i.f28140I1.get(size)));
        return charsData.get(0);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public TxtChar m8034llL1ii(li1Ii1i li1ii1i, TxtChar txtChar) {
        List list;
        if (li1ii1i == null || (list = li1ii1i.f28146l1Lll) == null) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((TxtLine) list.get(i2)).getCharsData().contains(txtChar)) {
                i = i2;
            }
        }
        if (i == list.size() - 1) {
            return ((TxtLine) list.get(list.size() - 1)).getCharsData().get(((TxtLine) list.get(list.size() - 1)).getCharsData().size() - 1);
        }
        do {
            i++;
            if (i >= list.size()) {
                return ((TxtLine) list.get(list.size() - 1)).getCharsData().get(((TxtLine) list.get(list.size() - 1)).getCharsData().size() - 1);
            }
        } while (!m8015l1IIi1((String) li1ii1i.f28140I1.get(i)));
        return ((TxtLine) list.get(i - 1)).getCharsData().get(((TxtLine) list.get(r2)).getCharsData().size() - 1);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int m80431(List list, int i, int i2) {
        if (list != null && list.size() != 0) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (((li1Ii1i) list.get(i3)).f9640L11 == i) {
                    int i4 = i2 + i3;
                    return i4 < list.size() ? i4 : i3;
                }
            }
        }
        return 0;
    }

    public static /* synthetic */ List I1I(TxtChapter txtChapter, TxtChapter txtChapter2, TxtChapter txtChapter3) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(txtChapter.m7960il());
        arrayList.addAll(txtChapter2.m7960il());
        arrayList.addAll(txtChapter3.m7960il());
        return arrayList;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static boolean m8013LlIl(String str) {
        return (str == null || str.length() == 0 || str.charAt(str.length() - 1) == '\n') ? false : true;
    }

    public static iILLL1 llliI() {
        if (f28061iIi1 == null) {
            synchronized (iILLL1.class) {
                try {
                    if (f28061iIi1 == null) {
                        f28061iIi1 = new iILLL1();
                    }
                } finally {
                }
            }
        }
        return f28061iIi1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (new java.util.Random().nextInt(100) < r0) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int I11L(com.novelah.page.read.li1Ii1i r6) {
        /*
            r5 = this;
            java.lang.String r0 = "app_config_correction_vote_show_percent"
            r1 = 0
            int r0 = com.ruite.ad.utils.SPUtils.getInt(r0, r1)
            r2 = -1
            if (r0 == 0) goto L66
            if (r6 != 0) goto Ld
            goto L66
        Ld:
            r3 = 100
            if (r0 == r3) goto L1c
            java.util.Random r4 = new java.util.Random     // Catch: java.lang.Exception -> L66
            r4.<init>()     // Catch: java.lang.Exception -> L66
            int r3 = r4.nextInt(r3)     // Catch: java.lang.Exception -> L66
            if (r3 >= r0) goto L66
        L1c:
            java.util.List r0 = r6.Lil()     // Catch: java.lang.Exception -> L66
            java.util.List r6 = r6.m8101il()     // Catch: java.lang.Exception -> L66
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L66
            r3.<init>()     // Catch: java.lang.Exception -> L66
        L29:
            int r4 = r6.size()     // Catch: java.lang.Exception -> L66
            if (r1 >= r4) goto L47
            java.lang.Object r4 = r6.get(r1)     // Catch: java.lang.Exception -> L66
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Exception -> L66
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L66
            if (r4 == 0) goto L44
            java.lang.Object r4 = r0.get(r1)     // Catch: java.lang.Exception -> L66
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Exception -> L66
            r3.add(r4)     // Catch: java.lang.Exception -> L66
        L44:
            int r1 = r1 + 1
            goto L29
        L47:
            int r6 = r3.size()     // Catch: java.lang.Exception -> L66
            if (r6 != 0) goto L4e
            return r2
        L4e:
            java.util.Random r6 = new java.util.Random     // Catch: java.lang.Exception -> L66
            r6.<init>()     // Catch: java.lang.Exception -> L66
            int r0 = r3.size()     // Catch: java.lang.Exception -> L66
            int r6 = r6.nextInt(r0)     // Catch: java.lang.Exception -> L66
            java.lang.Object r6 = r3.get(r6)     // Catch: java.lang.Exception -> L66
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: java.lang.Exception -> L66
            int r6 = r6.intValue()     // Catch: java.lang.Exception -> L66
            return r6
        L66:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.iILLL1.I11L(com.novelah.page.read.丨li1Ii1i):int");
    }

    public final void I11li1(ChapterBean chapterBean, boolean z, String str, String str2, final llI11I lli11i) {
        if (TextUtils.isEmpty(chapterBean.getNovelId() + "")) {
            chapterBean.setNovelId(this.f28065ILil.getNovelId());
        }
        int i = System.currentTimeMillis() - SPUtils.getLong(MainConstant.ANSWER_TIME, 0L) > ((long) (SPUtils.getInt(MainConstant.GET_ANSWER_INTERVAL_TIME, 0) * 60000)) ? 1 : 0;
        ReadCurrentChapterReq readCurrentChapterReq = new ReadCurrentChapterReq(chapterBean.getNovelId() + "", chapterBean.getChapterNo() + "", chapterBean.getNovelChapterId() + "", i, "read");
        readCurrentChapterReq.setThisChapter(str);
        readCurrentChapterReq.setAllChapter(str2);
        JavaToKotlinNet.INSTANCE.readCurrentChapter(readCurrentChapterReq, new J2KCallBackWithT() { // from class: com.novelah.page.read.I丨L
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f27988IL1Iii.m8026L1l(lli11i, (ChapterBean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m8017I1L11L(ReadActivity readActivity) {
        this.f9490llL1ii = readActivity;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m8018IIiI(int i) {
        if (i < 0) {
            return;
        }
        Observable.combineLatest(Observable.just(new TxtChapter(-10000)), m8042LLlI1(i), Observable.just(new TxtChapter(-10000)), new Function3() { // from class: com.novelah.page.read.l丨Li1LL
            @Override // io.reactivex.functions.Function3
            public final Object apply(Object obj, Object obj2, Object obj3) {
                return iILLL1.I1I((TxtChapter) obj, (TxtChapter) obj2, (TxtChapter) obj3);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new IL1Iii(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x018d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.novelah.page.read.TxtChapter m8022L11(com.novelah.net.response.ChapterBean r36, int r37) {
        /*
            Method dump skipped, instruction units count: 1148
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.iILLL1.m8022L11(com.novelah.net.response.ChapterBean, int):com.novelah.page.read.TxtChapter");
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public TxtChapter m8023L111(int i) {
        return (TxtChapter) this.f28068LlLI1.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final /* synthetic */ void m8026L1l(llI11I lli11i, ChapterBean chapterBean) {
        if (chapterBean == null) {
            if (lli11i != null) {
                lli11i.onError(new BizException());
            }
        } else if (lli11i == null) {
            ILL(chapterBean);
        } else {
            SPUtils.putInt(MainConstant.GET_ANSWER_INTERVAL_TIME, chapterBean.answerInterval);
            lli11i.IL1Iii(chapterBean, 1000);
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m8029iI1iI(int i) {
        this.f28063IL1Iii.size();
    }

    public ChapterBean iIlLiL(int i) {
        List list = this.f28063IL1Iii;
        if (list == null || list.size() == 0 || i < 0 || i >= this.f28063IL1Iii.size()) {
            return null;
        }
        return (ChapterBean) this.f28063IL1Iii.get(i);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m8030ill(NovelBean novelBean, List list, int i, IL il2) {
        this.f28063IL1Iii = list;
        this.f28065ILil = novelBean;
        this.f28067Lil = il2;
        this.f28068LlLI1.clear();
        this.f9486L11I = ReadSettingUtil.INSTANCE.indent();
        m8035lliiI1();
        m8019ILLIi();
        llI();
        m8018IIiI(i);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m8031lIiI(int i) {
        try {
            for (Map.Entry entry : this.f28068LlLI1.entrySet()) {
                if (((Integer) entry.getKey()).intValue() != i) {
                    this.f28068LlLI1.put((Integer) entry.getKey(), null);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Observable m8036li11(int i) {
        return m8041(i, "true", "");
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final /* synthetic */ void m8037iILLl(ChapterBean chapterBean, String str, String str2, int i, ObservableEmitter observableEmitter) {
        I11li1(chapterBean, false, str, str2, new ILil(observableEmitter, i));
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public TxtChapter m8039lL(int i) {
        return (TxtChapter) this.f28068LlLI1.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public Observable m8040l(int i, int i2) {
        List list = this.f28063IL1Iii;
        return (list == null || list.size() == 0 || i >= this.f28063IL1Iii.size() || i < 0) ? Observable.just(new TxtChapter(-10000)) : Observable.create(new I1I((ChapterBean) this.f28063IL1Iii.get(i), i2, i));
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public Observable m8041(final int i, final String str, final String str2) {
        List list = this.f28063IL1Iii;
        if (list == null || list.size() == 0 || i >= this.f28063IL1Iii.size() || i < 0) {
            return Observable.just(new TxtChapter(-10000));
        }
        final ChapterBean chapterBean = (ChapterBean) this.f28063IL1Iii.get(i);
        if (chapterBean != null && (TextUtils.isEmpty(chapterBean.getFullContent()) || !chapterBean.getFullContent().equals("true"))) {
            return Observable.create(new ObservableOnSubscribe() { // from class: com.novelah.page.read.IL1Iii
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter observableEmitter) {
                    this.f27981IL1Iii.m8037iILLl(chapterBean, str, str2, i, observableEmitter);
                }
            });
        }
        TxtChapter txtChapter = (TxtChapter) this.f28068LlLI1.get(Integer.valueOf(i));
        return txtChapter == null ? Observable.defer(new Callable() { // from class: com.novelah.page.read.ILil
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f9270ill.m8021IIi(i);
            }
        }) : Observable.just(txtChapter);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public Observable m8042LLlI1(int i) {
        return m8041(i, "", "");
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TxtChapter m8044(int i) {
        ChapterBean chapterBean = (ChapterBean) this.f28063IL1Iii.get(i);
        TxtChapter txtChapterM8022L11 = m8022L11(chapterBean, i);
        txtChapterM8022L11.f28037ILil = i;
        if (TextUtils.isEmpty(chapterBean.getLanguageCode())) {
            txtChapterM8022L11.f28035I1I = "";
            return txtChapterM8022L11;
        }
        txtChapterM8022L11.f28035I1I = chapterBean.getLanguageCode();
        return txtChapterM8022L11;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static boolean m8015l1IIi1(String str) {
        if (str.length() <= 3 || str.charAt(0) != 12288 || str.charAt(1) != 12288) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m8019ILLIi() {
        this.f28064ILL = LL1IL.ILil().f9283IiL;
        this.f9485Ll1 = LL1IL.ILil().f9288L11I;
        this.f9488lIiI = LL1IL.ILil().f9299il;
        this.f9482ILl = LL1IL.ILil().f28000ILL;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final /* synthetic */ ObservableSource m8021IIi(int i) {
        TxtChapter txtChapterM8020ILl = llliI().m8020ILl(i);
        this.f28068LlLI1.put(Integer.valueOf(i), txtChapterM8020ILl);
        return Observable.just(txtChapterM8020ILl);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final /* synthetic */ void m8024LIll(int i, ObservableEmitter observableEmitter) {
        TxtChapter txtChapterM8020ILl = llliI().m8020ILl(i);
        this.f28068LlLI1.put(Integer.valueOf(i), txtChapterM8020ILl);
        observableEmitter.onNext(txtChapterM8020ILl);
    }

    public Observable LLL(Activity activity, final int i) {
        LL1IL.ILil().I1I(activity);
        m8035lliiI1();
        m8019ILLIi();
        llI();
        this.f28068LlLI1.clear();
        ChapterBean chapterBean = (ChapterBean) this.f28063IL1Iii.get(i);
        if (chapterBean != null && (TextUtils.isEmpty(chapterBean.getFullContent()) || !chapterBean.getFullContent().equals("true"))) {
            return m8042LLlI1(i);
        }
        return Observable.create(new ObservableOnSubscribe() { // from class: com.novelah.page.read.I1I
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                this.f27977IL1Iii.m8024LIll(i, observableEmitter);
            }
        });
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m8027L11I(TxtChapter txtChapter, int i) {
        if (txtChapter.m7956IiL().isEmpty()) {
            txtChapter.ILil(i);
        } else {
            txtChapter.ILil(((Integer) txtChapter.m7956IiL().get(txtChapter.m7956IiL().size() - 1)).intValue() + i);
        }
    }

    public final void llI() {
        this.f9484IiL = LL1IL.ILil().f9293lIiI;
        this.f9491lLi1LL = LL1IL.ILil().f9282IL;
        this.f9487iILLL1 = LL1IL.ILil().f28002Ilil;
        this.f28066Ilil = LL1IL.ILil().f27998I1I;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m8035lliiI1() {
        this.f28062I1I = LL1IL.ILil().f28006iIi1;
        this.f9483IL = LL1IL.ILil().f28007iIlLiL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m8038il(TxtChapter txtChapter, int i) {
        if (txtChapter.m7957L11I().isEmpty()) {
            txtChapter.m7955IL(i);
        } else {
            txtChapter.m7955IL(((Integer) txtChapter.m7957L11I().get(txtChapter.m7957L11I().size() - 1)).intValue() + i);
        }
    }
}
