package p052LLIl11l;

import LIIiL.ILL;
import LIIiL.Ll1;
import LIIiL.LlLI1;
import LIIiL.iIlLiL;
import LIIiL.lIiI;
import LliLiLl.IiL;
import LliLiLl.iILLL1;
import LliLiLl.lLi1LL;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import liliiL1.IL1Iii;

/* JADX INFO: renamed from: LLI丨l11l.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IL extends p052LLIl11l.IL1Iii {

    /* JADX INFO: renamed from: LLI丨l11l.I丨L$I1I */
    public class I1I extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ iILLL1 f1530lliiI1;

        public I1I(iILLL1 iilll1) {
            this.f1530lliiI1 = iilll1;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public List mo1902IL() {
            int iM7264il;
            String string;
            Context contextILil;
            int i;
            Cursor cursorQuery = IL.this.ILil().getContentResolver().query(p052LLIl11l.IL1Iii.f22700I1I, IL.this.m2212() ? p052LLIl11l.IL1Iii.f1527IL : p052LLIl11l.IL1Iii.f22701Ilil, IL.this.llliI(), IL.this.m2211l(), IL.this.m2213LLlI1());
            try {
                if (cursorQuery != null) {
                    try {
                        int count = cursorQuery.getCount();
                        ArrayList<LocalMediaFolder> arrayList = new ArrayList();
                        if (count > 0) {
                            if (IL.this.m2212()) {
                                HashMap map = new HashMap();
                                HashSet hashSet = new HashSet();
                                while (cursorQuery.moveToNext()) {
                                    if (IL.this.IL1Iii().f21891li) {
                                        LocalMedia localMediaLlI = IL.this.llI(cursorQuery, true);
                                        if (localMediaLlI != null) {
                                            localMediaLlI.m7233ili11();
                                        }
                                    }
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("bucket_id"));
                                    Long l = (Long) map.get(Long.valueOf(j));
                                    map.put(Long.valueOf(j), l == null ? 1L : Long.valueOf(l.longValue() + 1));
                                    if (!hashSet.contains(Long.valueOf(j))) {
                                        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                                        localMediaFolder.m7261lIiI(j);
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                        if (map.containsKey(Long.valueOf(j))) {
                                            Long l2 = (Long) map.get(Long.valueOf(j));
                                            l2.longValue();
                                            long j2 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                                            localMediaFolder.iIlLiL(string2);
                                            localMediaFolder.m7265lL(iIlLiL.I1I(l2));
                                            localMediaFolder.m7263llL1ii(ILL.ILL(j2, string3));
                                            localMediaFolder.m7262lIlii(string3);
                                            arrayList.add(localMediaFolder);
                                            hashSet = hashSet;
                                            hashSet.add(Long.valueOf(j));
                                        }
                                    }
                                }
                                iM7264il = 0;
                                for (LocalMediaFolder localMediaFolder2 : arrayList) {
                                    int iI1I = iIlLiL.I1I(map.get(Long.valueOf(localMediaFolder2.IL1Iii())));
                                    localMediaFolder2.m7265lL(iI1I);
                                    iM7264il += iI1I;
                                }
                            } else {
                                cursorQuery.moveToFirst();
                                int i2 = 0;
                                do {
                                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                    String string5 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                    String string6 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                    long j3 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("bucket_id"));
                                    int i3 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("count"));
                                    LocalMediaFolder localMediaFolder3 = new LocalMediaFolder();
                                    localMediaFolder3.m7261lIiI(j3);
                                    localMediaFolder3.m7263llL1ii(string4);
                                    localMediaFolder3.iIlLiL(string5);
                                    localMediaFolder3.m7262lIlii(string6);
                                    localMediaFolder3.m7265lL(i3);
                                    arrayList.add(localMediaFolder3);
                                    i2 += i3;
                                } while (cursorQuery.moveToNext());
                                iM7264il = i2;
                            }
                            LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
                            LocalMediaFolder localMediaFolderILil = lLi1LL.ILil(IL.this.ILil(), IL.this.IL1Iii().f21880i1);
                            if (localMediaFolderILil != null) {
                                arrayList.add(localMediaFolderILil);
                                long jLastModified = new File(localMediaFolderILil.m7260iILLL1()).lastModified();
                                iM7264il += localMediaFolderILil.m7264il();
                                localMediaFolder4.LlLI1(new ArrayList());
                                if (cursorQuery.moveToFirst()) {
                                    localMediaFolder4.m7263llL1ii(lIiI.m1928lLi1LL() ? IL.LlLI1(cursorQuery) : IL.m2204llL1ii(cursorQuery));
                                    localMediaFolder4.m7262lIlii(IL.Lil(cursorQuery));
                                    if (jLastModified > (p026I1L.I1I.I1I(localMediaFolder4.m7260iILLL1()) ? new File(Ll1.m1914IiL(IL.this.ILil(), Uri.parse(localMediaFolder4.m7260iILLL1()))).lastModified() : new File(localMediaFolder4.m7260iILLL1()).lastModified())) {
                                        localMediaFolder4.m7263llL1ii(localMediaFolderILil.m7260iILLL1());
                                        localMediaFolder4.m7262lIlii(localMediaFolderILil.m7257IiL());
                                    }
                                }
                            } else if (cursorQuery.moveToFirst()) {
                                localMediaFolder4.m7263llL1ii(lIiI.m1928lLi1LL() ? IL.LlLI1(cursorQuery) : IL.m2204llL1ii(cursorQuery));
                                localMediaFolder4.m7262lIlii(IL.Lil(cursorQuery));
                            }
                            if (iM7264il != 0) {
                                LlLI1.I1I(arrayList);
                                localMediaFolder4.m7265lL(iM7264il);
                                localMediaFolder4.m7261lIiI(-1L);
                                if (TextUtils.isEmpty(IL.this.IL1Iii().f660LlLiLL)) {
                                    if (IL.this.IL1Iii().f21862IL1Iii == p026I1L.IL.ILil()) {
                                        contextILil = IL.this.ILil();
                                        i = R$string.ps_all_audio;
                                    } else {
                                        contextILil = IL.this.ILil();
                                        i = R$string.ps_camera_roll;
                                    }
                                    string = contextILil.getString(i);
                                } else {
                                    string = IL.this.IL1Iii().f660LlLiLL;
                                }
                                localMediaFolder4.iIlLiL(string);
                                arrayList.add(0, localMediaFolder4);
                                if (IL.this.IL1Iii().f21886ill1LI1l && IL.this.IL1Iii().f21862IL1Iii == p026I1L.IL.IL1Iii()) {
                                    IL.this.m2209l1IIi1(arrayList);
                                }
                                if (!cursorQuery.isClosed()) {
                                    cursorQuery.close();
                                }
                            } else if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            return arrayList;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Uri uri = p052LLIl11l.IL1Iii.f22700I1I;
                        e.getMessage();
                        if (!cursorQuery.isClosed()) {
                        }
                        return new ArrayList();
                    }
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                } else if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return new ArrayList();
            } catch (Throwable th) {
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                throw th;
            }
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1904L11I(List list) {
            liliiL1.IL1Iii.Ilil(this);
            LocalMedia.I1I();
            iILLL1 iilll1 = this.f1530lliiI1;
            if (iilll1 != null) {
                iilll1.IL1Iii(list);
            }
        }
    }

    /* JADX INFO: renamed from: LLI丨l11l.I丨L$IL1Iii */
    public class IL1Iii extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public final /* synthetic */ IiL f1531I1L11L;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ int f22707LLL;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final /* synthetic */ int f1533iI1iI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ long f1534lliiI1;

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public p095iIlI.IL1Iii mo1902IL() {
            String strM2213LLlI1;
            Cursor cursorQuery;
            ArrayList arrayListIL1Iii;
            Cursor cursor = null;
            try {
                try {
                    boolean z = true;
                    if (lIiI.m1927iILLL1()) {
                        String strM2210lIlii = IL.this.m2210lIlii(this.f1534lliiI1);
                        String[] strArrIIi1 = IL.this.iIi1(this.f1534lliiI1);
                        int i = this.f22707LLL;
                        cursorQuery = IL.this.ILil().getContentResolver().query(p052LLIl11l.IL1Iii.f22700I1I, p052LLIl11l.IL1Iii.f1527IL, ILL.IL1Iii(strM2210lIlii, strArrIIi1, i, (this.f1533iI1iI - 1) * i, IL.this.m2213LLlI1()), null);
                    } else {
                        if (this.f1533iI1iI == -1) {
                            strM2213LLlI1 = IL.this.m2213LLlI1();
                        } else {
                            strM2213LLlI1 = IL.this.m2213LLlI1() + " limit " + this.f22707LLL + " offset " + ((this.f1533iI1iI - 1) * this.f22707LLL);
                        }
                        cursorQuery = IL.this.ILil().getContentResolver().query(p052LLIl11l.IL1Iii.f22700I1I, p052LLIl11l.IL1Iii.f1527IL, IL.this.m2210lIlii(this.f1534lliiI1), IL.this.iIi1(this.f1534lliiI1), strM2213LLlI1);
                    }
                    cursor = cursorQuery;
                    if (cursor == null) {
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                        return new p095iIlI.IL1Iii();
                    }
                    ArrayList arrayList = new ArrayList();
                    if (cursor.getCount() > 0) {
                        cursor.moveToFirst();
                        do {
                            LocalMedia localMediaLlI = IL.this.llI(cursor, false);
                            if (localMediaLlI != null) {
                                arrayList.add(localMediaLlI);
                            }
                        } while (cursor.moveToNext());
                    }
                    if (this.f1534lliiI1 == -1 && this.f1533iI1iI == 1 && (arrayListIL1Iii = lLi1LL.IL1Iii(IL.this.ILil(), IL.this.IL1Iii().f21880i1)) != null) {
                        arrayList.addAll(arrayListIL1Iii);
                        LlLI1.m1911IL(arrayList);
                    }
                    if (cursor.getCount() <= 0) {
                        z = false;
                    }
                    p095iIlI.IL1Iii iL1Iii = new p095iIlI.IL1Iii(z, arrayList);
                    if (!cursor.isClosed()) {
                        cursor.close();
                    }
                    return iL1Iii;
                } catch (Exception e) {
                    e.printStackTrace();
                    Uri uri = p052LLIl11l.IL1Iii.f22700I1I;
                    e.getMessage();
                    p095iIlI.IL1Iii iL1Iii2 = new p095iIlI.IL1Iii();
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return iL1Iii2;
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            throw th;
        }

        public IL1Iii(long j, int i, int i2, IiL iiL) {
            this.f1534lliiI1 = j;
            this.f22707LLL = i;
            this.f1533iI1iI = i2;
            this.f1531I1L11L = iiL;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1904L11I(p095iIlI.IL1Iii iL1Iii) {
            liliiL1.IL1Iii.Ilil(this);
            IiL iiL = this.f1531I1L11L;
            if (iiL != null) {
                ArrayList arrayList = iL1Iii.f30021ILil;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                iiL.IL1Iii(arrayList, iL1Iii.f30020IL1Iii);
            }
        }
    }

    /* JADX INFO: renamed from: LLI丨l11l.I丨L$ILil */
    public class ILil extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ lLi1LL f1535lliiI1;

        public ILil(lLi1LL lli1ll) {
            this.f1535lliiI1 = lli1ll;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public LocalMediaFolder mo1902IL() {
            return lLi1LL.ILil(IL.this.ILil(), IL.this.IL1Iii().f21880i1);
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1904L11I(LocalMediaFolder localMediaFolder) {
            liliiL1.IL1Iii.Ilil(this);
            lLi1LL lli1ll = this.f1535lliiI1;
            if (lli1ll != null) {
                lli1ll.onComplete(localMediaFolder);
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String m2208ILl(long j) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        try {
            if (lIiI.m1927iILLL1()) {
                cursorQuery = ILil().getContentResolver().query(p052LLIl11l.IL1Iii.f22700I1I, new String[]{"_id", "mime_type", "_data"}, ILL.IL1Iii(m2210lIlii(j), iIi1(j), 1, 0, m2213LLlI1()), null);
            } else {
                cursorQuery = ILil().getContentResolver().query(p052LLIl11l.IL1Iii.f22700I1I, new String[]{"_id", "mime_type", "_data"}, m2210lIlii(j), iIi1(j), m2213LLlI1() + " limit 1 offset 0");
            }
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        if (!cursorQuery.moveToFirst()) {
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                        String strILL = lIiI.m1928lLi1LL() ? ILL.ILL(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"))) : cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return strILL;
                    }
                } catch (Exception e) {
                    cursor = cursorQuery;
                    exc = e;
                    try {
                        exc.printStackTrace();
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursor;
                        if (cursor2 != null || cursor2.isClosed()) {
                            throw th;
                        }
                        cursor2.close();
                        throw th;
                    }
                } catch (Throwable th3) {
                    cursor2 = cursorQuery;
                    th = th3;
                    if (cursor2 != null) {
                        throw th;
                    }
                    throw th;
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            exc = e2;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
        return null;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m2209l1IIi1(List list) throws Throwable {
        for (int i = 0; i < list.size(); i++) {
            LocalMediaFolder localMediaFolder = (LocalMediaFolder) list.get(i);
            if (localMediaFolder != null) {
                String strM2208ILl = m2208ILl(localMediaFolder.IL1Iii());
                if (!TextUtils.isEmpty(strM2208ILl)) {
                    localMediaFolder.m7263llL1ii(strM2208ILl);
                }
            }
        }
    }

    public static String I11L(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    public static String I11li1(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    private String m2197L111(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (m2212()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public static String[] LL1IL(int i, long j) {
        return j == -1 ? new String[]{String.valueOf(i)} : new String[]{String.valueOf(i), iIlLiL.m1923iILLL1(Long.valueOf(j))};
    }

    public static String Lil(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
    }

    public static String LlLI1(Cursor cursor) {
        return ILL.ILL(cursor.getLong(cursor.getColumnIndexOrThrow("_id")), cursor.getString(cursor.getColumnIndexOrThrow("mime_type")));
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    private String m2200LlLLL(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (m2212()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public static String iIlLiL(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=? AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    private String m2203lIII(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (m2212()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static String m2204llL1ii(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("_data"));
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static String m2206lL(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        if (j == -1) {
            sb.append(str);
            sb.append(") AND ");
            sb.append(str2);
            return sb.toString();
        }
        sb.append(str);
        sb.append(") AND ");
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    private String m22071(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str3);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=? AND ");
        sb.append(str);
        sb.append(") AND ");
        sb.append(str2);
        if (m2212()) {
            return sb.toString();
        }
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public LocalMedia llI(Cursor cursor, boolean z) {
        int i;
        long j;
        String[] strArr = p052LLIl11l.IL1Iii.f1527IL;
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(strArr[0]);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(strArr[1]);
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(strArr[2]);
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow(strArr[3]);
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow(strArr[4]);
        int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(strArr[5]);
        int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(strArr[6]);
        int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow(strArr[7]);
        int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow(strArr[8]);
        int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow(strArr[9]);
        int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow(strArr[10]);
        int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow(strArr[11]);
        long j2 = cursor.getLong(columnIndexOrThrow);
        String string = cursor.getString(columnIndexOrThrow3);
        String string2 = cursor.getString(columnIndexOrThrow2);
        String strILL = lIiI.m1928lLi1LL() ? ILL.ILL(j2, string) : string2;
        if (TextUtils.isEmpty(string)) {
            string = p026I1L.I1I.LlLI1();
        }
        if (IL1Iii().f670iILilI) {
            if (p026I1L.I1I.m1089IiL(string)) {
                if (!TextUtils.isEmpty(string2) && !Ll1.m1912ILl(string2)) {
                    return null;
                }
            } else if (!Ll1.m1915Ll1(string2)) {
                return null;
            }
        }
        if (string.endsWith("image/*")) {
            String strM1897L11I = ILL.m1897L11I(string2);
            if (!IL1Iii().f702LLlI1 && p026I1L.I1I.m1096lLi1LL(strM1897L11I)) {
                return null;
            }
            string = strM1897L11I;
        }
        if (string.endsWith("image/*")) {
            return null;
        }
        if (!IL1Iii().f701 && string.startsWith(p026I1L.I1I.m1095llL1ii())) {
            return null;
        }
        if (!IL1Iii().f21892llI && p026I1L.I1I.Ilil(string)) {
            return null;
        }
        int i2 = cursor.getInt(columnIndexOrThrow4);
        int i3 = cursor.getInt(columnIndexOrThrow5);
        int i4 = cursor.getInt(columnIndexOrThrow12);
        if (i4 == 90 || i4 == 270) {
            i = cursor.getInt(columnIndexOrThrow5);
            i3 = cursor.getInt(columnIndexOrThrow4);
        } else {
            i = i2;
        }
        int i5 = i3;
        long j3 = cursor.getLong(columnIndexOrThrow6);
        long j4 = cursor.getLong(columnIndexOrThrow7);
        String string3 = cursor.getString(columnIndexOrThrow8);
        String string4 = cursor.getString(columnIndexOrThrow9);
        long j5 = cursor.getLong(columnIndexOrThrow10);
        long j6 = cursor.getLong(columnIndexOrThrow11);
        String strILil = TextUtils.isEmpty(string4) ? p026I1L.I1I.ILil(string2) : string4;
        if (IL1Iii().f21888lI1I1 && j4 > 0 && j4 < 1024) {
            return null;
        }
        if (p026I1L.I1I.m1091L11I(string) || p026I1L.I1I.m1088IL(string)) {
            if (IL1Iii().f683lIlii > 0) {
                j = j6;
                if (j3 < IL1Iii().f683lIlii) {
                    return null;
                }
            } else {
                j = j6;
            }
            if (IL1Iii().f684llL1ii > 0 && j3 > IL1Iii().f684llL1ii) {
                return null;
            }
            if (IL1Iii().f21888lI1I1 && j3 <= 0) {
                return null;
            }
        } else {
            j = j6;
        }
        LocalMedia localMediaI1 = z ? LocalMedia.i1() : LocalMedia.IL1Iii();
        localMediaI1.m7235i1I1I1l(j2);
        localMediaI1.m7220LIl(j5);
        localMediaI1.LII(strILL);
        localMediaI1.lI1I1(string2);
        localMediaI1.LiL1(strILil);
        localMediaI1.m72461iIl(string3);
        localMediaI1.m7227iIl1il(j3);
        localMediaI1.m7217I(IL1Iii().f21862IL1Iii);
        localMediaI1.m72451(string);
        localMediaI1.m7232iil1(i);
        localMediaI1.LL(i5);
        localMediaI1.m7247IillIi(j4);
        localMediaI1.m7249i11LL(j);
        this.f22703ILil.getClass();
        return localMediaI1;
    }

    @Override // p052LLIl11l.IL1Iii
    public void loadAllAlbum(iILLL1 iilll1) {
        liliiL1.IL1Iii.m13196IiL(new I1I(iilll1));
    }

    @Override // p052LLIl11l.IL1Iii
    public void loadOnlyInAppDirAllMedia(lLi1LL lli1ll) {
        liliiL1.IL1Iii.m13196IiL(new ILil(lli1ll));
    }

    @Override // p052LLIl11l.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2186lLi1LL(long j, int i, int i2, IiL iiL) {
        liliiL1.IL1Iii.m13196IiL(new IL1Iii(j, i2, i, iiL));
    }

    public IL(Context context, p026I1L.lLi1LL lli1ll) {
        super(context, lli1ll);
    }

    public final String[] iIi1(long j) {
        int i = IL1Iii().f21862IL1Iii;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return LL1IL(2, j);
                }
                return LL1IL(3, j);
            }
            return LL1IL(1, j);
        }
        if (j == -1) {
            return new String[]{String.valueOf(1), String.valueOf(3)};
        }
        return new String[]{String.valueOf(1), String.valueOf(3), iIlLiL.m1923iILLL1(Long.valueOf(j))};
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final String m2210lIlii(long j) {
        String strI1I = I1I();
        String strM2185IL = m2185IL();
        String strIlil = Ilil();
        int i = IL1Iii().f21862IL1Iii;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return I11li1(j, strIlil, strI1I, strM2185IL);
                }
                return I11L(j, strIlil, strI1I, strM2185IL);
            }
            return m2206lL(j, strIlil, strM2185IL);
        }
        return iIlLiL(j, strIlil, strI1I, strM2185IL);
    }

    public String llliI() {
        String strI1I = I1I();
        String strM2185IL = m2185IL();
        String strIlil = Ilil();
        int i = IL1Iii().f21862IL1Iii;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return m2200LlLLL(strI1I, strIlil);
                }
                return m2197L111(strI1I, strIlil);
            }
            return m2203lIII(strM2185IL, strIlil);
        }
        return m22071(strI1I, strM2185IL, strIlil);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public String[] m2211l() {
        int i = IL1Iii().f21862IL1Iii;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return new String[]{String.valueOf(2)};
                }
                return new String[]{String.valueOf(3)};
            }
            return new String[]{String.valueOf(1)};
        }
        return new String[]{String.valueOf(1), String.valueOf(3)};
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final boolean m2212() {
        if (lIiI.m1928lLi1LL()) {
            return true;
        }
        return IL1Iii().f21891li;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public String m2213LLlI1() {
        if (TextUtils.isEmpty(IL1Iii().f21881iI)) {
            return "date_modified DESC";
        }
        return IL1Iii().f21881iI;
    }
}
