package iLl;

import com.novelah.net.response.NovelBean;
import java.util.List;
import java.util.regex.Pattern;
import p083LiI11.IiL;
import xyz.fycz.myreader.greendao.gen.NovelBeanDao;

/* JADX INFO: renamed from: iLl.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IL extends I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static Pattern f30151IL1Iii = Pattern.compile("^(.*?第([\\d零〇一二两三四五六七八九十百千万壹贰叁肆伍陆柒捌玖拾佰仟０-９\\s]+)[章节篇回集])[、，。\u3000：:.\\s]*");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static volatile IL f30152ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL m10291IL() {
        if (f30152ILil == null) {
            synchronized (IL.class) {
                try {
                    if (f30152ILil == null) {
                        f30152ILil = new IL();
                    }
                } finally {
                }
            }
        }
        return f30152ILil;
    }

    public void Ilil(NovelBean novelBean) {
        if (novelBean == null) {
            return;
        }
        NovelBeanDao novelBeanDao = L11I.IL1Iii().ILil().getNovelBeanDao();
        novelBean.setCreate_time(System.currentTimeMillis());
        NovelBean novelBeanI1I = I1I(novelBean.getNovelId());
        if (novelBeanI1I != null) {
            novelBean.downloaded = novelBeanI1I.downloaded;
        }
        novelBeanDao.insertOrReplace(novelBean);
    }

    public NovelBean I1I(long j) {
        try {
            return (NovelBean) L11I.IL1Iii().ILil().getNovelBeanDao().load(Long.valueOf(j));
        } catch (Exception unused) {
            return null;
        }
    }

    public void IL1Iii(long j) {
        L11I.IL1Iii().ILil().getNovelBeanDao().deleteByKey(Long.valueOf(j));
    }

    public List ILil() {
        return L11I.IL1Iii().ILil().getNovelBeanDao().queryBuilder().m2873ILl(NovelBeanDao.Properties.HistoryChapterId.ILil("0"), new IiL[0]).m2876Ll1(NovelBeanDao.Properties.Create_time).m2880il();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m10292lLi1LL(long j) {
        NovelBeanDao novelBeanDao = L11I.IL1Iii().ILil().getNovelBeanDao();
        NovelBean novelBeanI1I = I1I(j);
        if (novelBeanI1I != null) {
            novelBeanI1I.downloaded = 1;
            novelBeanDao.insertOrReplace(novelBeanI1I);
        }
    }
}
