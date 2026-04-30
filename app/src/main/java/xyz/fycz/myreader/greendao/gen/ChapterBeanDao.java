package xyz.fycz.myreader.greendao.gen;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.Paragraph;
import java.util.List;
import org.greenrobot.greendao.IL1Iii;
import org.greenrobot.greendao.iILLL1;
import p276LL1i1.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ChapterBeanDao extends IL1Iii {
    public static final String TABLENAME = "CHAPTER_BEAN";
    private final p013ILi.IL1Iii paragraphListConverter;

    public static class Properties {
        public static final iILLL1 ActivityTip;
        public static final iILLL1 AllowDownload;
        public static final iILLL1 BalanceGold;
        public static final iILLL1 BalanceGoldCustom;
        public static final iILLL1 ChapterNo;
        public static final iILLL1 ChapterTitle;
        public static final iILLL1 ChapterWords;
        public static final iILLL1 ChaptersNum;
        public static final iILLL1 CommentSwitch;
        public static final iILLL1 Content;
        public static final iILLL1 CorrectionState;
        public static final iILLL1 CreateTime;
        public static final iILLL1 DownloadType;
        public static final iILLL1 EvaluateNum;
        public static final iILLL1 FromChapterName;
        public static final iILLL1 FromnovelChapterId;
        public static final iILLL1 FullContent;
        public static final iILLL1 Gold;
        public static final iILLL1 IsCollect;
        public static final iILLL1 IsReaded;
        public static final iILLL1 LanguageCode;
        public static final iILLL1 NovelChapterId;
        public static final iILLL1 NovelId;
        public static final iILLL1 OldGold;
        public static final iILLL1 OpenState;
        public static final iILLL1 OpenTime;
        public static final iILLL1 ParagraphContent;
        public static final iILLL1 ParagraphList;
        public static final iILLL1 PopUps;
        public static final iILLL1 Secret;
        public static final iILLL1 ShowAutoPay;
        public static final iILLL1 ShowTipByVipPay;
        public static final iILLL1 Vip;
        public static final iILLL1 WhetherToReward;

        static {
            Class cls = Integer.TYPE;
            ChapterNo = new iILLL1(0, cls, "chapterNo", false, "CHAPTER_NO");
            ChapterTitle = new iILLL1(1, String.class, "chapterTitle", false, "CHAPTER_TITLE");
            ChapterWords = new iILLL1(2, cls, "chapterWords", false, "CHAPTER_WORDS");
            Class cls2 = Long.TYPE;
            CreateTime = new iILLL1(3, cls2, "createTime", false, "CREATE_TIME");
            FromnovelChapterId = new iILLL1(4, String.class, "fromnovelChapterId", false, "FROMNOVEL_CHAPTER_ID");
            FromChapterName = new iILLL1(5, String.class, "fromChapterName", false, "FROM_CHAPTER_NAME");
            Gold = new iILLL1(6, cls, "gold", false, "GOLD");
            NovelId = new iILLL1(7, cls2, "novelId", false, "NOVEL_ID");
            OpenState = new iILLL1(8, cls, "openState", false, "OPEN_STATE");
            OpenTime = new iILLL1(9, cls2, "openTime", false, "OPEN_TIME");
            Vip = new iILLL1(10, cls, "vip", false, "VIP");
            Content = new iILLL1(11, String.class, "content", false, "CONTENT");
            NovelChapterId = new iILLL1(12, cls2, "novelChapterId", true, "_id");
            FullContent = new iILLL1(13, String.class, "fullContent", false, "FULL_CONTENT");
            IsCollect = new iILLL1(14, cls, "isCollect", false, "IS_COLLECT");
            ActivityTip = new iILLL1(15, String.class, "activityTip", false, "ACTIVITY_TIP");
            BalanceGold = new iILLL1(16, cls2, "balanceGold", false, "BALANCE_GOLD");
            BalanceGoldCustom = new iILLL1(17, String.class, "balanceGoldCustom", false, "BALANCE_GOLD_CUSTOM");
            CorrectionState = new iILLL1(18, cls, "correctionState", false, "CORRECTION_STATE");
            WhetherToReward = new iILLL1(19, cls, "whetherToReward", false, "WHETHER_TO_REWARD");
            PopUps = new iILLL1(20, cls, "popUps", false, "POP_UPS");
            AllowDownload = new iILLL1(21, cls, "allowDownload", false, "ALLOW_DOWNLOAD");
            CommentSwitch = new iILLL1(22, cls, "commentSwitch", false, "COMMENT_SWITCH");
            EvaluateNum = new iILLL1(23, cls, "evaluateNum", false, "EVALUATE_NUM");
            ChaptersNum = new iILLL1(24, cls, "chaptersNum", false, "CHAPTERS_NUM");
            DownloadType = new iILLL1(25, cls, "downloadType", false, "DOWNLOAD_TYPE");
            LanguageCode = new iILLL1(26, String.class, "languageCode", false, "LANGUAGE_CODE");
            Secret = new iILLL1(27, String.class, "secret", false, "SECRET");
            ParagraphList = new iILLL1(28, String.class, "paragraphList", false, "PARAGRAPH_LIST");
            ParagraphContent = new iILLL1(29, String.class, "paragraphContent", false, "PARAGRAPH_CONTENT");
            ShowAutoPay = new iILLL1(30, cls, "showAutoPay", false, "SHOW_AUTO_PAY");
            ShowTipByVipPay = new iILLL1(31, String.class, "showTipByVipPay", false, "SHOW_TIP_BY_VIP_PAY");
            OldGold = new iILLL1(32, cls, "oldGold", false, "OLD_GOLD");
            IsReaded = new iILLL1(33, cls, "isReaded", false, "IS_READED");
        }
    }

    public ChapterBeanDao(p181ll1iI.IL1Iii iL1Iii) {
        super(iL1Iii);
        this.paragraphListConverter = new p013ILi.IL1Iii();
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public final boolean isEntityUpdateable() {
        return true;
    }

    public static void createTable(p276LL1i1.IL1Iii iL1Iii, boolean z) {
        iL1Iii.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"CHAPTER_BEAN\" (\"CHAPTER_NO\" INTEGER NOT NULL ,\"CHAPTER_TITLE\" TEXT,\"CHAPTER_WORDS\" INTEGER NOT NULL ,\"CREATE_TIME\" INTEGER NOT NULL ,\"FROMNOVEL_CHAPTER_ID\" TEXT,\"FROM_CHAPTER_NAME\" TEXT,\"GOLD\" INTEGER NOT NULL ,\"NOVEL_ID\" INTEGER NOT NULL ,\"OPEN_STATE\" INTEGER NOT NULL ,\"OPEN_TIME\" INTEGER NOT NULL ,\"VIP\" INTEGER NOT NULL ,\"CONTENT\" TEXT,\"_id\" INTEGER PRIMARY KEY NOT NULL ,\"FULL_CONTENT\" TEXT,\"IS_COLLECT\" INTEGER NOT NULL ,\"ACTIVITY_TIP\" TEXT,\"BALANCE_GOLD\" INTEGER NOT NULL ,\"BALANCE_GOLD_CUSTOM\" TEXT,\"CORRECTION_STATE\" INTEGER NOT NULL ,\"WHETHER_TO_REWARD\" INTEGER NOT NULL ,\"POP_UPS\" INTEGER NOT NULL ,\"ALLOW_DOWNLOAD\" INTEGER NOT NULL ,\"COMMENT_SWITCH\" INTEGER NOT NULL ,\"EVALUATE_NUM\" INTEGER NOT NULL ,\"CHAPTERS_NUM\" INTEGER NOT NULL ,\"DOWNLOAD_TYPE\" INTEGER NOT NULL ,\"LANGUAGE_CODE\" TEXT,\"SECRET\" TEXT,\"PARAGRAPH_LIST\" TEXT,\"PARAGRAPH_CONTENT\" TEXT,\"SHOW_AUTO_PAY\" INTEGER NOT NULL ,\"SHOW_TIP_BY_VIP_PAY\" TEXT,\"OLD_GOLD\" INTEGER NOT NULL ,\"IS_READED\" INTEGER NOT NULL );");
    }

    public static void dropTable(p276LL1i1.IL1Iii iL1Iii, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"CHAPTER_BEAN\"");
        iL1Iii.execSQL(sb.toString());
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public Long getKey(ChapterBean chapterBean) {
        if (chapterBean != null) {
            return Long.valueOf(chapterBean.getNovelChapterId());
        }
        return null;
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public boolean hasKey(ChapterBean chapterBean) {
        throw new UnsupportedOperationException("Unsupported for entities with a non-null key");
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public Long readKey(Cursor cursor, int i) {
        return Long.valueOf(cursor.getLong(i + 12));
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public final Long updateKeyAfterInsert(ChapterBean chapterBean, long j) {
        chapterBean.setNovelChapterId(j);
        return Long.valueOf(j);
    }

    public ChapterBeanDao(p181ll1iI.IL1Iii iL1Iii, DaoSession daoSession) {
        super(iL1Iii, daoSession);
        this.paragraphListConverter = new p013ILi.IL1Iii();
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public final void bindValues(I1I i1i, ChapterBean chapterBean) {
        i1i.clearBindings();
        i1i.bindLong(1, chapterBean.getChapterNo());
        String chapterTitle = chapterBean.getChapterTitle();
        if (chapterTitle != null) {
            i1i.bindString(2, chapterTitle);
        }
        i1i.bindLong(3, chapterBean.getChapterWords());
        i1i.bindLong(4, chapterBean.getCreateTime());
        String fromnovelChapterId = chapterBean.getFromnovelChapterId();
        if (fromnovelChapterId != null) {
            i1i.bindString(5, fromnovelChapterId);
        }
        String fromChapterName = chapterBean.getFromChapterName();
        if (fromChapterName != null) {
            i1i.bindString(6, fromChapterName);
        }
        i1i.bindLong(7, chapterBean.getGold());
        i1i.bindLong(8, chapterBean.getNovelId());
        i1i.bindLong(9, chapterBean.getOpenState());
        i1i.bindLong(10, chapterBean.getOpenTime());
        i1i.bindLong(11, chapterBean.getVip());
        String content = chapterBean.getContent();
        if (content != null) {
            i1i.bindString(12, content);
        }
        i1i.bindLong(13, chapterBean.getNovelChapterId());
        String fullContent = chapterBean.getFullContent();
        if (fullContent != null) {
            i1i.bindString(14, fullContent);
        }
        i1i.bindLong(15, chapterBean.getIsCollect());
        String activityTip = chapterBean.getActivityTip();
        if (activityTip != null) {
            i1i.bindString(16, activityTip);
        }
        i1i.bindLong(17, chapterBean.getBalanceGold());
        String balanceGoldCustom = chapterBean.getBalanceGoldCustom();
        if (balanceGoldCustom != null) {
            i1i.bindString(18, balanceGoldCustom);
        }
        i1i.bindLong(19, chapterBean.getCorrectionState());
        i1i.bindLong(20, chapterBean.getWhetherToReward());
        i1i.bindLong(21, chapterBean.getPopUps());
        i1i.bindLong(22, chapterBean.getAllowDownload());
        i1i.bindLong(23, chapterBean.getCommentSwitch());
        i1i.bindLong(24, chapterBean.getEvaluateNum());
        i1i.bindLong(25, chapterBean.getChaptersNum());
        i1i.bindLong(26, chapterBean.getDownloadType());
        String languageCode = chapterBean.getLanguageCode();
        if (languageCode != null) {
            i1i.bindString(27, languageCode);
        }
        String secret = chapterBean.getSecret();
        if (secret != null) {
            i1i.bindString(28, secret);
        }
        List<Paragraph> paragraphList = chapterBean.getParagraphList();
        if (paragraphList != null) {
            i1i.bindString(29, this.paragraphListConverter.IL1Iii(paragraphList));
        }
        String paragraphContent = chapterBean.getParagraphContent();
        if (paragraphContent != null) {
            i1i.bindString(30, paragraphContent);
        }
        i1i.bindLong(31, chapterBean.getShowAutoPay());
        String showTipByVipPay = chapterBean.getShowTipByVipPay();
        if (showTipByVipPay != null) {
            i1i.bindString(32, showTipByVipPay);
        }
        i1i.bindLong(33, chapterBean.getOldGold());
        i1i.bindLong(34, chapterBean.getIsReaded());
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 com.novelah.net.response.ChapterBean, still in use, count: 2, list:
          (r1v0 com.novelah.net.response.ChapterBean) from 0x0123: MOVE (r37v1 com.novelah.net.response.ChapterBean) = (r1v0 com.novelah.net.response.ChapterBean)
          (r1v0 com.novelah.net.response.ChapterBean) from 0x011b: MOVE (r37v4 com.novelah.net.response.ChapterBean) = (r1v0 com.novelah.net.response.ChapterBean)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @Override // org.greenrobot.greendao.IL1Iii
    public com.novelah.net.response.ChapterBean readEntity(android.database.Cursor r46, int r47) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xyz.fycz.myreader.greendao.gen.ChapterBeanDao.readEntity(android.database.Cursor, int):com.novelah.net.response.ChapterBean");
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public void readEntity(Cursor cursor, ChapterBean chapterBean, int i) {
        chapterBean.setChapterNo(cursor.getInt(i));
        int i2 = i + 1;
        chapterBean.setChapterTitle(cursor.isNull(i2) ? null : cursor.getString(i2));
        chapterBean.setChapterWords(cursor.getInt(i + 2));
        chapterBean.setCreateTime(cursor.getLong(i + 3));
        int i3 = i + 4;
        chapterBean.setFromnovelChapterId(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 5;
        chapterBean.setFromChapterName(cursor.isNull(i4) ? null : cursor.getString(i4));
        chapterBean.setGold(cursor.getInt(i + 6));
        chapterBean.setNovelId(cursor.getLong(i + 7));
        chapterBean.setOpenState(cursor.getInt(i + 8));
        chapterBean.setOpenTime(cursor.getLong(i + 9));
        chapterBean.setVip(cursor.getInt(i + 10));
        int i5 = i + 11;
        chapterBean.setContent(cursor.isNull(i5) ? null : cursor.getString(i5));
        chapterBean.setNovelChapterId(cursor.getLong(i + 12));
        int i6 = i + 13;
        chapterBean.setFullContent(cursor.isNull(i6) ? null : cursor.getString(i6));
        chapterBean.setIsCollect(cursor.getInt(i + 14));
        int i7 = i + 15;
        chapterBean.setActivityTip(cursor.isNull(i7) ? null : cursor.getString(i7));
        chapterBean.setBalanceGold(cursor.getLong(i + 16));
        int i8 = i + 17;
        chapterBean.setBalanceGoldCustom(cursor.isNull(i8) ? null : cursor.getString(i8));
        chapterBean.setCorrectionState(cursor.getInt(i + 18));
        chapterBean.setWhetherToReward(cursor.getInt(i + 19));
        chapterBean.setPopUps(cursor.getInt(i + 20));
        chapterBean.setAllowDownload(cursor.getInt(i + 21));
        chapterBean.setCommentSwitch(cursor.getInt(i + 22));
        chapterBean.setEvaluateNum(cursor.getInt(i + 23));
        chapterBean.setChaptersNum(cursor.getInt(i + 24));
        chapterBean.setDownloadType(cursor.getInt(i + 25));
        int i9 = i + 26;
        chapterBean.setLanguageCode(cursor.isNull(i9) ? null : cursor.getString(i9));
        int i10 = i + 27;
        chapterBean.setSecret(cursor.isNull(i10) ? null : cursor.getString(i10));
        int i11 = i + 28;
        chapterBean.setParagraphList(cursor.isNull(i11) ? null : this.paragraphListConverter.ILil(cursor.getString(i11)));
        int i12 = i + 29;
        chapterBean.setParagraphContent(cursor.isNull(i12) ? null : cursor.getString(i12));
        chapterBean.setShowAutoPay(cursor.getInt(i + 30));
        int i13 = i + 31;
        chapterBean.setShowTipByVipPay(cursor.isNull(i13) ? null : cursor.getString(i13));
        chapterBean.setOldGold(cursor.getInt(i + 32));
        chapterBean.setIsReaded(cursor.getInt(i + 33));
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public final void bindValues(SQLiteStatement sQLiteStatement, ChapterBean chapterBean) {
        sQLiteStatement.clearBindings();
        sQLiteStatement.bindLong(1, chapterBean.getChapterNo());
        String chapterTitle = chapterBean.getChapterTitle();
        if (chapterTitle != null) {
            sQLiteStatement.bindString(2, chapterTitle);
        }
        sQLiteStatement.bindLong(3, chapterBean.getChapterWords());
        sQLiteStatement.bindLong(4, chapterBean.getCreateTime());
        String fromnovelChapterId = chapterBean.getFromnovelChapterId();
        if (fromnovelChapterId != null) {
            sQLiteStatement.bindString(5, fromnovelChapterId);
        }
        String fromChapterName = chapterBean.getFromChapterName();
        if (fromChapterName != null) {
            sQLiteStatement.bindString(6, fromChapterName);
        }
        sQLiteStatement.bindLong(7, chapterBean.getGold());
        sQLiteStatement.bindLong(8, chapterBean.getNovelId());
        sQLiteStatement.bindLong(9, chapterBean.getOpenState());
        sQLiteStatement.bindLong(10, chapterBean.getOpenTime());
        sQLiteStatement.bindLong(11, chapterBean.getVip());
        String content = chapterBean.getContent();
        if (content != null) {
            sQLiteStatement.bindString(12, content);
        }
        sQLiteStatement.bindLong(13, chapterBean.getNovelChapterId());
        String fullContent = chapterBean.getFullContent();
        if (fullContent != null) {
            sQLiteStatement.bindString(14, fullContent);
        }
        sQLiteStatement.bindLong(15, chapterBean.getIsCollect());
        String activityTip = chapterBean.getActivityTip();
        if (activityTip != null) {
            sQLiteStatement.bindString(16, activityTip);
        }
        sQLiteStatement.bindLong(17, chapterBean.getBalanceGold());
        String balanceGoldCustom = chapterBean.getBalanceGoldCustom();
        if (balanceGoldCustom != null) {
            sQLiteStatement.bindString(18, balanceGoldCustom);
        }
        sQLiteStatement.bindLong(19, chapterBean.getCorrectionState());
        sQLiteStatement.bindLong(20, chapterBean.getWhetherToReward());
        sQLiteStatement.bindLong(21, chapterBean.getPopUps());
        sQLiteStatement.bindLong(22, chapterBean.getAllowDownload());
        sQLiteStatement.bindLong(23, chapterBean.getCommentSwitch());
        sQLiteStatement.bindLong(24, chapterBean.getEvaluateNum());
        sQLiteStatement.bindLong(25, chapterBean.getChaptersNum());
        sQLiteStatement.bindLong(26, chapterBean.getDownloadType());
        String languageCode = chapterBean.getLanguageCode();
        if (languageCode != null) {
            sQLiteStatement.bindString(27, languageCode);
        }
        String secret = chapterBean.getSecret();
        if (secret != null) {
            sQLiteStatement.bindString(28, secret);
        }
        List<Paragraph> paragraphList = chapterBean.getParagraphList();
        if (paragraphList != null) {
            sQLiteStatement.bindString(29, this.paragraphListConverter.IL1Iii(paragraphList));
        }
        String paragraphContent = chapterBean.getParagraphContent();
        if (paragraphContent != null) {
            sQLiteStatement.bindString(30, paragraphContent);
        }
        sQLiteStatement.bindLong(31, chapterBean.getShowAutoPay());
        String showTipByVipPay = chapterBean.getShowTipByVipPay();
        if (showTipByVipPay != null) {
            sQLiteStatement.bindString(32, showTipByVipPay);
        }
        sQLiteStatement.bindLong(33, chapterBean.getOldGold());
        sQLiteStatement.bindLong(34, chapterBean.getIsReaded());
    }
}
