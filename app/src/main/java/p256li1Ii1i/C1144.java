package p256li1Ii1i;

import L1li1.AbstractC1233il;
import L1li1.L11I;
import L1li1.llL1ii;
import Li1l.IL1Iii;
import Li1l.lLi1LL;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.bolts.AppLinks;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.safedk.android.analytics.events.CrashEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lI11lLL.IL1Iii;

/* JADX INFO: renamed from: 丨li1Ii1i.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class C1144 implements p256li1Ii1i.IL, lI11lLL.IL1Iii, p256li1Ii1i.I1I, AutoCloseable {

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final p123iliiL.I1I f19944lliiI1 = p123iliiL.I1I.ILil("proto");

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final p176lIli1lL.IL1Iii f19945IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final p133iLI.IL1Iii f19946L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final lLi1LL f19947LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final li11 f19948ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final p133iLI.IL1Iii f19949;

    /* JADX INFO: renamed from: 丨li1Ii1i.丨丨丨丨$I1I */
    public static class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f33728IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f33729ILil;

        public I1I(String str, String str2) {
            this.f33728IL1Iii = str;
            this.f33729ILil = str2;
        }
    }

    /* JADX INFO: renamed from: 丨li1Ii1i.丨丨丨丨$ILil */
    public interface ILil {
        Object apply(Object obj);
    }

    /* JADX INFO: renamed from: 丨li1Ii1i.丨丨丨丨$I丨L, reason: invalid class name */
    public interface IL {
        Object IL1Iii();
    }

    public static /* synthetic */ List iIlLiL(SQLiteDatabase sQLiteDatabase) {
        return (List) L1iI1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new ILil() { // from class: 丨li1Ii1i.LI丨丨l丨l
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16469IiL((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static /* synthetic */ lLi1LL m16477ill(final long j, SQLiteDatabase sQLiteDatabase) {
        return (lLi1LL) L1iI1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new ILil() { // from class: 丨li1Ii1i.丨丨LLlI1
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16480lLi1LL(j, (Cursor) obj);
            }
        });
    }

    public static p123iliiL.I1I I1(String str) {
        return str == null ? f19944lliiI1 : p123iliiL.I1I.ILil(str);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ List m16469IiL(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(llL1ii.IL1Iii().ILil(cursor.getString(1)).mo1667IL(p069LllI11.IL1Iii.ILil(cursor.getInt(2))).I1I(m16472LlLiLL(cursor.getString(3))).IL1Iii());
        }
        return arrayList;
    }

    public static /* synthetic */ Object LL1IL(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static byte[] m16472LlLiLL(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static /* synthetic */ SQLiteDatabase m16473Ll1(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ byte[] iIi1(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ List m16476iILLL1(C1144 c1144, llL1ii lll1ii, SQLiteDatabase sQLiteDatabase) {
        List listM16491LIl = c1144.m16491LIl(sQLiteDatabase, lll1ii, c1144.f19947LlIl.mo16447IL());
        for (Priority priority : Priority.values()) {
            if (priority != lll1ii.mo1666IL()) {
                int iMo16447IL = c1144.f19947LlIl.mo16447IL() - listM16491LIl.size();
                if (iMo16447IL <= 0) {
                    break;
                }
                listM16491LIl.addAll(c1144.m16491LIl(sQLiteDatabase, lll1ii.m1670lLi1LL(priority), iMo16447IL));
            }
        }
        return c1144.m16495ili11(listM16491LIl, c1144.iI(sQLiteDatabase, listM16491LIl));
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static /* synthetic */ Object m16479lIlii(long j, llL1ii lll1ii, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{lll1ii.ILil(), String.valueOf(p069LllI11.IL1Iii.IL1Iii(lll1ii.mo1666IL()))}) < 1) {
            contentValues.put("backend_name", lll1ii.ILil());
            contentValues.put("priority", Integer.valueOf(p069LllI11.IL1Iii.IL1Iii(lll1ii.mo1666IL())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static String m16481i11i(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((Ll1) it.next()).I1I());
            if (it.hasNext()) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // p256li1Ii1i.IL
    public int IL1Iii() {
        final long jIL1Iii = this.f19949.IL1Iii() - this.f19947LlIl.I1I();
        return ((Integer) iIilII1(new ILil() { // from class: 丨li1Ii1i.I丨Ii
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16483(this.f33687IL1Iii, jIL1Iii, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final lLi1LL m16488ILLIi() {
        final long jIL1Iii = this.f19949.IL1Iii();
        return (lLi1LL) iIilII1(new ILil() { // from class: 丨li1Ii1i.L11丨丨丨1
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16477ill(jIL1Iii, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p256li1Ii1i.I1I
    public void ILil() {
        iIilII1(new ILil() { // from class: 丨li1Ii1i.lI丨lii
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16474L1l(this.f33713IL1Iii, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p256li1Ii1i.I1I
    /* JADX INFO: renamed from: I丨L */
    public void mo16446IL(final long j, final LogEventDropped.Reason reason, final String str) {
        iIilII1(new ILil() { // from class: 丨li1Ii1i.iIi1
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16470L111(str, reason, j, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m16490L11(final SQLiteDatabase sQLiteDatabase) {
        m16493iILilI(new IL() { // from class: 丨li1Ii1i.lIi丨I
            @Override // p256li1Ii1i.C1144.IL
            public final Object IL1Iii() {
                return C1144.m16475LlLLL(sQLiteDatabase);
            }
        }, new ILil() { // from class: 丨li1Ii1i.llliI
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.LL1IL((Throwable) obj);
            }
        });
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final List m16491LIl(SQLiteDatabase sQLiteDatabase, final llL1ii lll1ii, int i) {
        final ArrayList arrayList = new ArrayList();
        Long lM16497li11 = m16497li11(sQLiteDatabase, lll1ii);
        if (lM16497li11 == null) {
            return arrayList;
        }
        L1iI1(sQLiteDatabase.query(CrashEvent.f, new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lM16497li11.toString()}, null, null, null, String.valueOf(i)), new ILil() { // from class: 丨li1Ii1i.丨l丨
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.llI(this.f33724IL1Iii, arrayList, lll1ii, (Cursor) obj);
            }
        });
        return arrayList;
    }

    @Override // p256li1Ii1i.IL
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public boolean mo16452L11I(final llL1ii lll1ii) {
        return ((Boolean) iIilII1(new ILil() { // from class: 丨li1Ii1i.LlLI1
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.LlLI1(this.f33695IL1Iii, lll1ii, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f19948ill.close();
    }

    public final Map iI(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(((Ll1) list.get(i)).I1I());
            if (i < list.size() - 1) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        sb.append(')');
        L1iI1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new ILil() { // from class: 丨li1Ii1i.L丨lLLL
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16484LLlI1(map, (Cursor) obj);
            }
        });
        return map;
    }

    @Override // p256li1Ii1i.IL
    /* JADX INFO: renamed from: iI1i丨I */
    public void mo16453iI1iI(final llL1ii lll1ii, final long j) {
        iIilII1(new ILil() { // from class: 丨li1Ii1i.ll丨L1ii
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16479lIlii(j, lll1ii, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final Object m16493iILilI(IL il2, ILil iLil) {
        long jIL1Iii = this.f19946L11.IL1Iii();
        while (true) {
            try {
                return il2.IL1Iii();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.f19946L11.IL1Iii() >= ((long) this.f19947LlIl.ILil()) + jIL1Iii) {
                    return iLil.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // p256li1Ii1i.IL
    /* JADX INFO: renamed from: lIi丨I */
    public Iterable mo16455lIiI(final llL1ii lll1ii) {
        return (Iterable) iIilII1(new ILil() { // from class: 丨li1Ii1i.IL丨丨l
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16476iILLL1(this.f33685IL1Iii, lll1ii, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public SQLiteDatabase m16496lliiI1() {
        final li11 li11Var = this.f19948ill;
        Objects.requireNonNull(li11Var);
        return (SQLiteDatabase) m16493iILilI(new IL() { // from class: 丨li1Ii1i.丨丨
            @Override // p256li1Ii1i.C1144.IL
            public final Object IL1Iii() {
                return li11Var.getWritableDatabase();
            }
        }, new ILil() { // from class: 丨li1Ii1i.llI
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16473Ll1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final Long m16497li11(SQLiteDatabase sQLiteDatabase, llL1ii lll1ii) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(lll1ii.ILil(), String.valueOf(p069LllI11.IL1Iii.IL1Iii(lll1ii.mo1666IL()))));
        if (lll1ii.I1I() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(lll1ii.I1I(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) L1iI1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new ILil() { // from class: 丨li1Ii1i.Lil
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16478lIII((Cursor) obj);
            }
        });
    }

    @Override // p256li1Ii1i.IL
    /* JADX INFO: renamed from: 丨lL */
    public Iterable mo16459lL() {
        return (Iterable) iIilII1(new ILil() { // from class: 丨li1Ii1i.l1IIi1丨
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.iIlLiL((SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LogEventDropped.Reason m16498(int i) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i == reason7.getNumber()) {
            return reason7;
        }
        p260llI11I.IL1Iii.ILil("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return reason;
    }

    public C1144(p133iLI.IL1Iii iL1Iii, p133iLI.IL1Iii iL1Iii2, lLi1LL lli1ll, li11 li11Var, p176lIli1lL.IL1Iii iL1Iii3) {
        this.f19948ill = li11Var;
        this.f19949 = iL1Iii;
        this.f19946L11 = iL1Iii2;
        this.f19947LlIl = lli1ll;
        this.f19945IIiI = iL1Iii3;
    }

    public static /* synthetic */ Li1l.IL1Iii I11li1(C1144 c1144, Map map, IL1Iii.C0060IL1Iii c0060IL1Iii, Cursor cursor) {
        c1144.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason reasonM16498 = c1144.m16498(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.I1I().I1I(reasonM16498).ILil(j).IL1Iii());
        }
        c1144.m16489I(c0060IL1Iii, map);
        return c0060IL1Iii.Ilil(c1144.m16488ILLIi()).m2300IL(c1144.LLL()).I1I((String) c1144.f19945IIiI.get()).ILil();
    }

    public static /* synthetic */ Object ILL(C1144 c1144, Cursor cursor) {
        c1144.getClass();
        while (cursor.moveToNext()) {
            c1144.mo16446IL(cursor.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static /* synthetic */ Object m16467ILl(C1144 c1144, Cursor cursor) {
        c1144.getClass();
        while (cursor.moveToNext()) {
            c1144.mo16446IL(cursor.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static /* synthetic */ Li1l.IL1Iii m16468IIi(final C1144 c1144, String str, final Map map, final IL1Iii.C0060IL1Iii c0060IL1Iii, SQLiteDatabase sQLiteDatabase) {
        c1144.getClass();
        return (Li1l.IL1Iii) L1iI1(sQLiteDatabase.rawQuery(str, new String[0]), new ILil() { // from class: 丨li1Ii1i.lI丨II
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.I11li1(this.f33711IL1Iii, map, c0060IL1Iii, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static /* synthetic */ Object m16470L111(String str, LogEventDropped.Reason reason, long j, SQLiteDatabase sQLiteDatabase) {
        if (!((Boolean) L1iI1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new ILil() { // from class: 丨li1Ii1i.丨丨丨1丨
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16482l((Cursor) obj);
            }
        })).booleanValue()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        }
        sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
        return null;
    }

    public static Object L1iI1(Cursor cursor, ILil iLil) {
        try {
            return iLil.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static /* synthetic */ Long m16471LIll(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ Object Lil(final C1144 c1144, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        c1144.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        L1iI1(sQLiteDatabase.rawQuery(str2, null), new ILil() { // from class: 丨li1Ii1i.I11L
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.ILL(this.f33670IL1Iii, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Boolean LlLI1(C1144 c1144, llL1ii lll1ii, SQLiteDatabase sQLiteDatabase) {
        Long lM16497li11 = c1144.m16497li11(sQLiteDatabase, lll1ii);
        if (lM16497li11 == null) {
            return Boolean.FALSE;
        }
        return (Boolean) L1iI1(c1144.m16496lliiI1().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM16497li11.toString()}), new ILil() { // from class: 丨li1Ii1i.丨lL
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static /* synthetic */ Object m16474L1l(C1144 c1144, SQLiteDatabase sQLiteDatabase) {
        c1144.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c1144.f19949.IL1Iii()).execute();
        return null;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static /* synthetic */ Object m16475LlLLL(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static /* synthetic */ Long m16478lIII(Cursor cursor) {
        if (!cursor.moveToNext()) {
            return null;
        }
        return Long.valueOf(cursor.getLong(0));
    }

    public static /* synthetic */ Object llI(C1144 c1144, List list, llL1ii lll1ii, Cursor cursor) {
        c1144.getClass();
        while (cursor.moveToNext()) {
            boolean z = false;
            long j = cursor.getLong(0);
            if (cursor.getInt(7) != 0) {
                z = true;
            }
            AbstractC1233il.IL1Iii iL1IiiLil = AbstractC1233il.IL1Iii().mo1657ILl(cursor.getString(1)).mo1661L11I(cursor.getLong(2)).Lil(cursor.getLong(3));
            if (z) {
                iL1IiiLil.mo1659IiL(new L11I(I1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                iL1IiiLil.mo1659IiL(new L11I(I1(cursor.getString(4)), c1144.m16494iiIIi11(j)));
            }
            if (!cursor.isNull(6)) {
                iL1IiiLil.mo1662iILLL1(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                iL1IiiLil.mo1660Ll1(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                iL1IiiLil.mo1663lIiI(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                iL1IiiLil.mo1665il(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                iL1IiiLil.ILL(cursor.getBlob(11));
            }
            list.add(Ll1.IL1Iii(j, lll1ii, iL1IiiLil.mo1658IL()));
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ lLi1LL m16480lLi1LL(long j, Cursor cursor) {
        cursor.moveToNext();
        return lLi1LL.I1I().I1I(cursor.getLong(0)).ILil(j).IL1Iii();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static /* synthetic */ Boolean m16482l(Cursor cursor) {
        boolean z;
        if (cursor.getCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static /* synthetic */ Integer m16483(final C1144 c1144, long j, SQLiteDatabase sQLiteDatabase) {
        c1144.getClass();
        String[] strArr = {String.valueOf(j)};
        L1iI1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new ILil() { // from class: 丨li1Ii1i.iIlLiL
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16467ILl(this.f33705IL1Iii, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete(CrashEvent.f, "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static /* synthetic */ Object m16484LLlI1(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new I1I(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static /* synthetic */ Long m164851(C1144 c1144, AbstractC1233il abstractC1233il, llL1ii lll1ii, SQLiteDatabase sQLiteDatabase) {
        boolean z;
        byte[] bArr;
        if (c1144.i1()) {
            c1144.mo16446IL(1L, LogEventDropped.Reason.CACHE_FULL, abstractC1233il.mo1650ILl());
            return -1L;
        }
        long jM16492LlIl = c1144.m16492LlIl(sQLiteDatabase, lll1ii);
        int iIlil = c1144.f19947LlIl.Ilil();
        byte[] bArrIL1Iii = abstractC1233il.Ilil().IL1Iii();
        if (bArrIL1Iii.length <= iIlil) {
            z = true;
        } else {
            z = false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM16492LlIl));
        contentValues.put("transport_name", abstractC1233il.mo1650ILl());
        contentValues.put("timestamp_ms", Long.valueOf(abstractC1233il.mo1656lLi1LL()));
        contentValues.put("uptime_ms", Long.valueOf(abstractC1233il.Lil()));
        contentValues.put("payload_encoding", abstractC1233il.Ilil().ILil().IL1Iii());
        contentValues.put("code", abstractC1233il.mo1651IL());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        if (z) {
            bArr = bArrIL1Iii;
        } else {
            bArr = new byte[0];
        }
        contentValues.put("payload", bArr);
        contentValues.put("product_id", abstractC1233il.mo1653Ll1());
        contentValues.put("pseudonymous_id", abstractC1233il.mo1655lIiI());
        contentValues.put("experiment_ids_clear_blob", abstractC1233il.mo1654iILLL1());
        contentValues.put("experiment_ids_encrypted_blob", abstractC1233il.mo1652IiL());
        long jInsert = sQLiteDatabase.insert(CrashEvent.f, null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(((double) bArrIL1Iii.length) / ((double) iIlil));
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrIL1Iii, (i - 1) * iIlil, Math.min(i * iIlil, bArrIL1Iii.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : abstractC1233il.ILL().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    @Override // p256li1Ii1i.I1I
    public Li1l.IL1Iii I1I() {
        final IL1Iii.C0060IL1Iii c0060IL1IiiIlil = Li1l.IL1Iii.Ilil();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (Li1l.IL1Iii) iIilII1(new ILil() { // from class: 丨li1Ii1i.I11li1
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16468IIi(this.f33672IL1Iii, str, map, c0060IL1IiiIlil, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final long m16486I1L11L() {
        return m16496lliiI1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long m16487IIiI() {
        return m16486I1L11L() * getPageSize();
    }

    @Override // lI11lLL.IL1Iii
    public Object Ilil(IL1Iii.InterfaceC1092IL1Iii interfaceC1092IL1Iii) {
        SQLiteDatabase sQLiteDatabaseM16496lliiI1 = m16496lliiI1();
        m16490L11(sQLiteDatabaseM16496lliiI1);
        try {
            Object objExecute = interfaceC1092IL1Iii.execute();
            sQLiteDatabaseM16496lliiI1.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseM16496lliiI1.endTransaction();
        }
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final void m16489I(IL1Iii.C0060IL1Iii c0060IL1Iii, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c0060IL1Iii.IL1Iii(Li1l.I1I.I1I().I1I((String) entry.getKey()).ILil((List) entry.getValue()).IL1Iii());
        }
    }

    public final Li1l.ILil LLL() {
        return Li1l.ILil.ILil().ILil(Li1l.IL.I1I().ILil(m16487IIiI()).I1I(lLi1LL.f33716IL1Iii.mo16448lLi1LL()).IL1Iii()).IL1Iii();
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final long m16492LlIl(SQLiteDatabase sQLiteDatabase, llL1ii lll1ii) {
        Long lM16497li11 = m16497li11(sQLiteDatabase, lll1ii);
        if (lM16497li11 != null) {
            return lM16497li11.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", lll1ii.ILil());
        contentValues.put("priority", Integer.valueOf(p069LllI11.IL1Iii.IL1Iii(lll1ii.mo1666IL())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (lll1ii.I1I() != null) {
            contentValues.put(AppLinks.KEY_NAME_EXTRAS, Base64.encodeToString(lll1ii.I1I(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public final long getPageSize() {
        return m16496lliiI1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public final boolean i1() {
        if (m16486I1L11L() * getPageSize() >= this.f19947LlIl.mo16448lLi1LL()) {
            return true;
        }
        return false;
    }

    public Object iIilII1(ILil iLil) {
        SQLiteDatabase sQLiteDatabaseM16496lliiI1 = m16496lliiI1();
        sQLiteDatabaseM16496lliiI1.beginTransaction();
        try {
            Object objApply = iLil.apply(sQLiteDatabaseM16496lliiI1);
            sQLiteDatabaseM16496lliiI1.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM16496lliiI1.endTransaction();
        }
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final byte[] m16494iiIIi11(long j) {
        return (byte[]) L1iI1(m16496lliiI1().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new ILil() { // from class: 丨li1Ii1i.LL1IL
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.iIi1((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final List m16495ili11(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            Ll1 ll1 = (Ll1) listIterator.next();
            if (map.containsKey(Long.valueOf(ll1.I1I()))) {
                AbstractC1233il.IL1Iii iL1IiiLlLI1 = ll1.ILil().LlLI1();
                for (I1I i1i : (Set) map.get(Long.valueOf(ll1.I1I()))) {
                    iL1IiiLlLI1.I1I(i1i.f33728IL1Iii, i1i.f33729ILil);
                }
                listIterator.set(Ll1.IL1Iii(ll1.I1I(), ll1.mo16451IL(), iL1IiiLlLI1.mo1658IL()));
            }
        }
        return list;
    }

    @Override // p256li1Ii1i.IL
    /* JADX INFO: renamed from: l1IIi1丨 */
    public Ll1 mo16454l1IIi1(final llL1ii lll1ii, final AbstractC1233il abstractC1233il) {
        p260llI11I.IL1Iii.I1I("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", lll1ii.mo1666IL(), abstractC1233il.mo1650ILl(), lll1ii.ILil());
        long jLongValue = ((Long) iIilII1(new ILil() { // from class: 丨li1Ii1i.丨iI丨丨LLl
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m164851(this.f33720IL1Iii, abstractC1233il, lll1ii, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return Ll1.IL1Iii(jLongValue, lll1ii, abstractC1233il);
    }

    @Override // p256li1Ii1i.IL
    /* JADX INFO: renamed from: ll丨L1ii */
    public void mo16456llL1ii(Iterable iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        m16496lliiI1().compileStatement("DELETE FROM events WHERE _id in " + m16481i11i(iterable)).execute();
    }

    @Override // p256li1Ii1i.IL
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public void mo16457iILLl(Iterable iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m16481i11i(iterable);
        final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
        iIilII1(new ILil() { // from class: 丨li1Ii1i.il丨l丨
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.Lil(this.f33707IL1Iii, str, str2, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p256li1Ii1i.IL
    /* JADX INFO: renamed from: 丨il */
    public long mo16458il(llL1ii lll1ii) {
        return ((Long) L1iI1(m16496lliiI1().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{lll1ii.ILil(), String.valueOf(p069LllI11.IL1Iii.IL1Iii(lll1ii.mo1666IL()))}), new ILil() { // from class: 丨li1Ii1i.L丨1l
            @Override // p256li1Ii1i.C1144.ILil
            public final Object apply(Object obj) {
                return C1144.m16471LIll((Cursor) obj);
            }
        })).longValue();
    }
}
