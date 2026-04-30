package p052LLIl11l;

import LIIiL.ILL;
import LIIiL.LlLI1;
import LIIiL.lIiI;
import LliLiLl.IiL;
import LliLiLl.iILLL1;
import LliLiLl.lLi1LL;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import liliiL1.IL1Iii;
import p026I1L.I1I;
import p026I1L.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ILil extends p052LLIl11l.IL1Iii {

    public class IL1Iii extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ iILLL1 f1528lliiI1;

        public IL1Iii(iILLL1 iilll1) {
            this.f1528lliiI1 = iilll1;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public List mo1902IL() {
            String string;
            Context contextILil;
            int i;
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = ILil.this.ILil().getContentResolver().query(p052LLIl11l.IL1Iii.f22700I1I, p052LLIl11l.IL1Iii.f1527IL, ILil.this.m2192L11I(), ILil.this.m2193il(), ILil.this.Lil());
            try {
                if (cursorQuery != null) {
                    try {
                        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                        ArrayList arrayList2 = new ArrayList();
                        if (cursorQuery.getCount() > 0) {
                            cursorQuery.moveToFirst();
                            do {
                                LocalMedia localMediaLlLI1 = ILil.this.LlLI1(cursorQuery, false);
                                if (localMediaLlLI1 != null) {
                                    LocalMediaFolder localMediaFolderM2191IiL = ILil.this.m2191IiL(localMediaLlLI1.m7240lIII(), localMediaLlLI1.m7252lL(), localMediaLlLI1.m72551(), arrayList);
                                    localMediaFolderM2191IiL.m7261lIiI(localMediaLlLI1.m7218IiL());
                                    localMediaFolderM2191IiL.Ilil().add(localMediaLlLI1);
                                    localMediaFolderM2191IiL.m7265lL(localMediaFolderM2191IiL.m7264il() + 1);
                                    localMediaFolderM2191IiL.m7261lIiI(localMediaLlLI1.m7218IiL());
                                    arrayList2.add(localMediaLlLI1);
                                    localMediaFolder.m7265lL(localMediaFolder.m7264il() + 1);
                                }
                            } while (cursorQuery.moveToNext());
                            LocalMediaFolder localMediaFolderILil = lLi1LL.ILil(ILil.this.ILil(), ILil.this.IL1Iii().f21880i1);
                            if (localMediaFolderILil != null) {
                                arrayList.add(localMediaFolderILil);
                                localMediaFolder.m7265lL(localMediaFolder.m7264il() + localMediaFolderILil.m7264il());
                                localMediaFolder.LlLI1(localMediaFolderILil.Ilil());
                                arrayList2.addAll(0, localMediaFolderILil.Ilil());
                                if (60 > localMediaFolderILil.m7264il()) {
                                    if (arrayList2.size() > 60) {
                                        LlLI1.m1911IL(arrayList2.subList(0, 60));
                                    } else {
                                        LlLI1.m1911IL(arrayList2);
                                    }
                                }
                            }
                            if (arrayList2.size() > 0) {
                                LlLI1.I1I(arrayList);
                                arrayList.add(0, localMediaFolder);
                                localMediaFolder.m7263llL1ii(((LocalMedia) arrayList2.get(0)).m7240lIII());
                                localMediaFolder.m7262lIlii(((LocalMedia) arrayList2.get(0)).m7252lL());
                                if (TextUtils.isEmpty(ILil.this.IL1Iii().f660LlLiLL)) {
                                    if (ILil.this.IL1Iii().f21862IL1Iii == IL.ILil()) {
                                        contextILil = ILil.this.ILil();
                                        i = R$string.ps_all_audio;
                                    } else {
                                        contextILil = ILil.this.ILil();
                                        i = R$string.ps_camera_roll;
                                    }
                                    string = contextILil.getString(i);
                                } else {
                                    string = ILil.this.IL1Iii().f660LlLiLL;
                                }
                                localMediaFolder.iIlLiL(string);
                                localMediaFolder.m7261lIiI(-1L);
                                localMediaFolder.LlLI1(arrayList2);
                            }
                        }
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    }
                } else if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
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
            iILLL1 iilll1 = this.f1528lliiI1;
            if (iilll1 != null) {
                iilll1.IL1Iii(list);
            }
        }
    }

    /* JADX INFO: renamed from: LLI丨l11l.ILil$ILil, reason: collision with other inner class name */
    public class C0054ILil extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ lLi1LL f1529lliiI1;

        public C0054ILil(lLi1LL lli1ll) {
            this.f1529lliiI1 = lli1ll;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public LocalMediaFolder mo1902IL() {
            return lLi1LL.ILil(ILil.this.ILil(), ILil.this.IL1Iii().f21880i1);
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1904L11I(LocalMediaFolder localMediaFolder) {
            liliiL1.IL1Iii.Ilil(this);
            lLi1LL lli1ll = this.f1529lliiI1;
            if (lli1ll != null) {
                lli1ll.onComplete(localMediaFolder);
            }
        }
    }

    @Override // p052LLIl11l.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2186lLi1LL(long j, int i, int i2, IiL iiL) {
    }

    public static String ILL(String str, String str2, String str3) {
        return "(media_type=?" + str3 + " OR media_type=? AND " + str + ") AND " + str2;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m2187ILl(String str, String str2) {
        return "media_type=?" + str2 + " AND " + str;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m2188Ll1(String str, String str2) {
        return "media_type=?" + str2 + " AND " + str;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m2190lIiI(String str, String str2) {
        return "media_type=?" + str2 + " AND " + str;
    }

    public LocalMedia LlLI1(Cursor cursor, boolean z) {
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
        long j3 = cursor.getLong(columnIndexOrThrow11);
        String string = cursor.getString(columnIndexOrThrow3);
        String string2 = cursor.getString(columnIndexOrThrow2);
        String strILL = lIiI.m1928lLi1LL() ? ILL.ILL(j2, string) : string2;
        if (TextUtils.isEmpty(string)) {
            string = I1I.LlLI1();
        }
        if (string.endsWith("image/*")) {
            String strM1897L11I = ILL.m1897L11I(string2);
            if (!IL1Iii().f702LLlI1 && I1I.m1096lLi1LL(strM1897L11I)) {
                return null;
            }
            string = strM1897L11I;
        }
        if (string.endsWith("image/*")) {
            return null;
        }
        if (!IL1Iii().f701 && string.startsWith(I1I.m1095llL1ii())) {
            return null;
        }
        if (!IL1Iii().f21892llI && I1I.Ilil(string)) {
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
        long j4 = cursor.getLong(columnIndexOrThrow6);
        long j5 = cursor.getLong(columnIndexOrThrow7);
        String string3 = cursor.getString(columnIndexOrThrow8);
        String string4 = cursor.getString(columnIndexOrThrow9);
        long j6 = cursor.getLong(columnIndexOrThrow10);
        String strILil = TextUtils.isEmpty(string4) ? I1I.ILil(string2) : string4;
        if (IL1Iii().f21888lI1I1 && j5 > 0 && j5 < 1024) {
            return null;
        }
        if (I1I.m1091L11I(string) || I1I.m1088IL(string)) {
            if (IL1Iii().f683lIlii > 0) {
                j = j5;
                if (j4 < IL1Iii().f683lIlii) {
                    return null;
                }
            } else {
                j = j5;
            }
            if (IL1Iii().f684llL1ii > 0 && j4 > IL1Iii().f684llL1ii) {
                return null;
            }
            if (IL1Iii().f21888lI1I1 && j4 <= 0) {
                return null;
            }
        } else {
            j = j5;
        }
        LocalMedia localMediaIL1Iii = LocalMedia.IL1Iii();
        localMediaIL1Iii.m7235i1I1I1l(j2);
        localMediaIL1Iii.m7220LIl(j6);
        localMediaIL1Iii.LII(strILL);
        localMediaIL1Iii.lI1I1(string2);
        localMediaIL1Iii.LiL1(strILil);
        localMediaIL1Iii.m72461iIl(string3);
        localMediaIL1Iii.m7227iIl1il(j4);
        localMediaIL1Iii.m7217I(IL1Iii().f21862IL1Iii);
        localMediaIL1Iii.m72451(string);
        localMediaIL1Iii.m7232iil1(i);
        localMediaIL1Iii.LL(i5);
        localMediaIL1Iii.m7247IillIi(j);
        localMediaIL1Iii.m7249i11LL(j3);
        this.f22703ILil.getClass();
        return localMediaIL1Iii;
    }

    @Override // p052LLIl11l.IL1Iii
    public void loadAllAlbum(iILLL1 iilll1) {
        liliiL1.IL1Iii.m13196IiL(new IL1Iii(iilll1));
    }

    @Override // p052LLIl11l.IL1Iii
    public void loadOnlyInAppDirAllMedia(lLi1LL lli1ll) {
        liliiL1.IL1Iii.m13196IiL(new C0054ILil(lli1ll));
    }

    public ILil(Context context, p026I1L.lLi1LL lli1ll) {
        super(context, lli1ll);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final LocalMediaFolder m2191IiL(String str, String str2, String str3, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LocalMediaFolder localMediaFolder = (LocalMediaFolder) it.next();
            String strM7259L11I = localMediaFolder.m7259L11I();
            if (!TextUtils.isEmpty(strM7259L11I) && TextUtils.equals(strM7259L11I, str3)) {
                return localMediaFolder;
            }
        }
        LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
        localMediaFolder2.iIlLiL(str3);
        localMediaFolder2.m7263llL1ii(str);
        localMediaFolder2.m7262lIlii(str2);
        list.add(localMediaFolder2);
        return localMediaFolder2;
    }

    public String Lil() {
        if (TextUtils.isEmpty(IL1Iii().f21881iI)) {
            return "date_modified DESC";
        }
        return IL1Iii().f21881iI;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m2192L11I() {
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
                    return m2188Ll1(strI1I, strIlil);
                }
                return m2187ILl(strI1I, strIlil);
            }
            return m2190lIiI(strM2185IL, strIlil);
        }
        return ILL(strI1I, strM2185IL, strIlil);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String[] m2193il() {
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
}
