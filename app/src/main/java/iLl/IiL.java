package iLl;

import android.text.TextUtils;
import com.example.mvvm.utils.MainConstant;
import com.google.android.gms.common.util.CollectionUtils;
import com.novelah.net.response.ChapterBean;
import com.ruite.ad.utils.SPUtils;
import java.util.List;
import p083LiI11.lLi1LL;
import xyz.fycz.myreader.greendao.gen.ChapterBeanDao;
import xyz.fycz.myreader.greendao.gen.DaoSession;

/* JADX INFO: renamed from: iLl.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IiL extends I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static volatile IiL f30153IL1Iii;

    /* JADX INFO: renamed from: iLl.I丨iL$IL1Iii */
    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ List f15464ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ ChapterBeanDao f15465;

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.f15464ill.size(); i++) {
                ChapterBean chapterBeanM10294IL = IiL.this.m10294IL(((ChapterBean) this.f15464ill.get(i)).getNovelChapterId());
                if (chapterBeanM10294IL != null) {
                    chapterBeanM10294IL.setVip(((ChapterBean) this.f15464ill.get(i)).getVip());
                    this.f15464ill.set(i, chapterBeanM10294IL);
                }
            }
            this.f15465.insertOrReplaceInTx(this.f15464ill);
        }

        public IL1Iii(List list, ChapterBeanDao chapterBeanDao) {
            this.f15464ill = list;
            this.f15465 = chapterBeanDao;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static IiL m10293IiL() {
        if (f30153IL1Iii == null) {
            synchronized (IiL.class) {
                try {
                    if (f30153IL1Iii == null) {
                        f30153IL1Iii = new IiL();
                    }
                } finally {
                }
            }
        }
        return f30153IL1Iii;
    }

    public void I1I(long j) {
        ChapterBeanDao chapterBeanDao = L11I.IL1Iii().ILil().getChapterBeanDao();
        List listM10296iILLL1 = m10296iILLL1(j);
        if (CollectionUtils.isEmpty(listM10296iILLL1)) {
            return;
        }
        chapterBeanDao.deleteInTx(listM10296iILLL1);
    }

    public ChapterBean Ilil(long j) {
        lLi1LL lli1llQueryBuilder = L11I.IL1Iii().ILil().getChapterBeanDao().queryBuilder();
        lli1llQueryBuilder.m2873ILl(ChapterBeanDao.Properties.NovelChapterId.IL1Iii(Long.valueOf(j)), new p083LiI11.IiL[0]);
        ChapterBean chapterBean = (ChapterBean) lli1llQueryBuilder.m2878lIiI();
        if (chapterBean != null && !TextUtils.isEmpty(chapterBean.getFullContent()) && "true".equals(chapterBean.getFullContent())) {
            int i = chapterBean.downloadType;
            if (i != 1 && i != 0) {
                String string = SPUtils.getString(MainConstant.KEY_VIPTIME, "");
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                try {
                    if (System.currentTimeMillis() < Long.parseLong(string)) {
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return chapterBean;
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ChapterBean m10294IL(long j) {
        lLi1LL lli1llQueryBuilder = L11I.IL1Iii().ILil().getChapterBeanDao().queryBuilder();
        lli1llQueryBuilder.m2873ILl(ChapterBeanDao.Properties.NovelChapterId.IL1Iii(Long.valueOf(j)), new p083LiI11.IiL[0]);
        return (ChapterBean) lli1llQueryBuilder.m2878lIiI();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m10295L11I(ChapterBean chapterBean) {
        L11I.IL1Iii().ILil().getChapterBeanDao().insertOrReplace(chapterBean);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List m10296iILLL1(long j) {
        DaoSession daoSessionILil = L11I.IL1Iii().ILil();
        daoSessionILil.clear();
        lLi1LL lli1llQueryBuilder = daoSessionILil.getChapterBeanDao().queryBuilder();
        lli1llQueryBuilder.m2873ILl(ChapterBeanDao.Properties.NovelId.IL1Iii(Long.valueOf(j)), new p083LiI11.IiL[0]);
        return lli1llQueryBuilder.m2880il();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ChapterBean m10297lLi1LL(long j) {
        lLi1LL lli1llQueryBuilder = L11I.IL1Iii().ILil().getChapterBeanDao().queryBuilder();
        lli1llQueryBuilder.m2873ILl(ChapterBeanDao.Properties.NovelChapterId.IL1Iii(Long.valueOf(j)), new p083LiI11.IiL[0]);
        ChapterBean chapterBean = (ChapterBean) lli1llQueryBuilder.m2878lIiI();
        if (chapterBean != null && chapterBean.isReaded == 1) {
            return chapterBean;
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m10298il(long j, final List list) {
        if (!CollectionUtils.isEmpty(list)) {
            final DaoSession daoSessionILil = L11I.IL1Iii().ILil();
            final ChapterBeanDao chapterBeanDao = daoSessionILil.getChapterBeanDao();
            List listM10296iILLL1 = m10296iILLL1(j);
            if (!CollectionUtils.isEmpty(listM10296iILLL1)) {
                if (listM10296iILLL1.size() == list.size()) {
                    return;
                }
                daoSessionILil.runInTx(new IL1Iii(list, chapterBeanDao));
                return;
            }
            daoSessionILil.runInTx(new Runnable() { // from class: iLl.l丨Li1LL
                @Override // java.lang.Runnable
                public final void run() {
                    daoSessionILil.runInTx(new Runnable() { // from class: iLl.iI丨LLL1
                        @Override // java.lang.Runnable
                        public final void run() {
                            chapterBeanDao.insertOrReplaceInTx(list);
                        }
                    });
                }
            });
        }
    }
}
