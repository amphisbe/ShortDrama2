package xyz.fycz.myreader.greendao.gen;

import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.ShortVideoBean;
import java.util.Map;
import org.greenrobot.greendao.I1I;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import p181ll1iI.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class DaoSession extends I1I {
    private final ChapterBeanDao chapterBeanDao;
    private final IL1Iii chapterBeanDaoConfig;
    private final NovelBeanDao novelBeanDao;
    private final IL1Iii novelBeanDaoConfig;
    private final ShortVideoBeanDao shortVideoBeanDao;
    private final IL1Iii shortVideoBeanDaoConfig;

    public void clear() {
        this.chapterBeanDaoConfig.IL1Iii();
        this.novelBeanDaoConfig.IL1Iii();
        this.shortVideoBeanDaoConfig.IL1Iii();
    }

    public ChapterBeanDao getChapterBeanDao() {
        return this.chapterBeanDao;
    }

    public NovelBeanDao getNovelBeanDao() {
        return this.novelBeanDao;
    }

    public ShortVideoBeanDao getShortVideoBeanDao() {
        return this.shortVideoBeanDao;
    }

    public DaoSession(p276LL1i1.IL1Iii iL1Iii, IdentityScopeType identityScopeType, Map<Class<? extends org.greenrobot.greendao.IL1Iii>, IL1Iii> map) {
        super(iL1Iii);
        IL1Iii iL1IiiClone = map.get(ChapterBeanDao.class).clone();
        this.chapterBeanDaoConfig = iL1IiiClone;
        iL1IiiClone.m13953IL(identityScopeType);
        IL1Iii iL1IiiClone2 = map.get(NovelBeanDao.class).clone();
        this.novelBeanDaoConfig = iL1IiiClone2;
        iL1IiiClone2.m13953IL(identityScopeType);
        IL1Iii iL1IiiClone3 = map.get(ShortVideoBeanDao.class).clone();
        this.shortVideoBeanDaoConfig = iL1IiiClone3;
        iL1IiiClone3.m13953IL(identityScopeType);
        ChapterBeanDao chapterBeanDao = new ChapterBeanDao(iL1IiiClone, this);
        this.chapterBeanDao = chapterBeanDao;
        NovelBeanDao novelBeanDao = new NovelBeanDao(iL1IiiClone2, this);
        this.novelBeanDao = novelBeanDao;
        ShortVideoBeanDao shortVideoBeanDao = new ShortVideoBeanDao(iL1IiiClone3, this);
        this.shortVideoBeanDao = shortVideoBeanDao;
        registerDao(ChapterBean.class, chapterBeanDao);
        registerDao(NovelBean.class, novelBeanDao);
        registerDao(ShortVideoBean.class, shortVideoBeanDao);
    }
}
