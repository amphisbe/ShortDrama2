package io.adjoe.sdk.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p034Il.AbstractC1215lL;
import p034Il.L1li1;
import p034Il.LlIl;
import p034Il.iI1iI;
import p034Il.iILiiLl;
import p034Il.iIlL1;
import p034Il.lliiI1;
import p139il1Li.L111;
import p139il1Li.l;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class C3403lIII {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static volatile C3403lIII f30628I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final IL1Iii f30629ILil = new IL1Iii(null);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Lazy f30630IL1Iii;

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨II$I1I */
    public static final class I1I extends Lambda implements Function0 {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ String f15966L11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f15968;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I1I(int i, String str) {
            super(0);
            this.f15968 = i;
            this.f15966L11 = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SQLiteDatabase writableDatabase = C3403lIII.this.m10892L111().getWritableDatabase();
            StringBuilder sbIL1Iii = L111.IL1Iii("package_name = ? AND level > ");
            sbIL1Iii.append(this.f15968);
            writableDatabase.delete("RewardLevel", sbIL1Iii.toString(), new String[]{this.f15966L11});
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨II$IL1Iii */
    public static final class IL1Iii {
        public IL1Iii() {
        }

        public /* synthetic */ IL1Iii(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C3403lIII IL1Iii(Context context) {
            C3403lIII c3403lIII;
            Intrinsics.checkNotNullParameter(context, "context");
            C3403lIII c3403lIII2 = C3403lIII.f30628I1I;
            if (c3403lIII2 != null) {
                return c3403lIII2;
            }
            synchronized (this) {
                c3403lIII = C3403lIII.f30628I1I;
                if (c3403lIII == null) {
                    c3403lIII = new C3403lIII(context, null);
                    C3403lIII.f30628I1I = c3403lIII;
                }
            }
            return c3403lIII;
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨II$ILil */
    public static final class ILil extends Lambda implements Function0 {
        public ILil() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SQLiteDatabase writableDatabase = C3403lIII.this.m10892L111().getWritableDatabase();
            writableDatabase.beginTransaction();
            iIlL1.m1228L11I("SQLiteRepository", "Deleted " + writableDatabase.delete("AppActivityLog", null, null) + " records from AppActivityLog");
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨II$I丨L, reason: invalid class name */
    public static final class IL extends Lambda implements Function0 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Collection f15971;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL(Collection collection) {
            super(0);
            this.f15971 = collection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SQLiteDatabase writableDatabase = C3403lIII.this.m10892L111().getWritableDatabase();
            writableDatabase.beginTransaction();
            for (lliiI1 lliii1 : this.f15971) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("package_name", lliii1.m1235L11I());
                contentValues.put("installed_at", Long.valueOf(lliii1.m1237lLi1LL()));
                contentValues.put("flags", Integer.valueOf(lliii1.IL1Iii()));
                contentValues.put("seconds_sum", Long.valueOf(lliii1.m1234IiL()));
                if (writableDatabase.insertWithOnConflict("AppList", null, contentValues, 4) == -1) {
                    writableDatabase.update("AppList", contentValues, "package_name = ?", new String[]{lliii1.m1235L11I()});
                }
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨II$I丨iL, reason: invalid class name */
    public static final class IiL extends Lambda implements Function0 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Collection f15973;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IiL(Collection collection) {
            super(0);
            this.f15973 = collection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SQLiteDatabase writableDatabase = C3403lIII.this.m10892L111().getWritableDatabase();
            writableDatabase.beginTransaction();
            for (iI1iI ii1ii : this.f15973) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(ii1ii.Ilil()));
                contentValues.put("package_name", ii1ii.m1220IiL());
                contentValues.put("seconds", Long.valueOf(ii1ii.m1221L11I()));
                contentValues.put("value", Long.valueOf(ii1ii.m1224il()));
                contentValues.put("currency", ii1ii.IL1Iii());
                if (writableDatabase.insertWithOnConflict("RewardLevel", null, contentValues, 4) == -1) {
                    String strM1220IiL = ii1ii.m1220IiL();
                    Intrinsics.checkNotNullExpressionValue(strM1220IiL, "getPackageName(...)");
                    writableDatabase.update("RewardLevel", contentValues, "package_name = ? AND level = ?", new String[]{strM1220IiL, String.valueOf(ii1ii.Ilil())});
                }
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨II$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I extends Lambda implements Function0 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Context f15974ill;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public L11I(Context context) {
            super(0);
            this.f15974ill = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new iILiiLl(this.f15974ill);
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨II$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 extends Lambda implements Function0 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Collection f15976;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public iILLL1(Collection collection) {
            super(0);
            this.f15976 = collection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SQLiteDatabase writableDatabase = C3403lIII.this.m10892L111().getWritableDatabase();
            writableDatabase.beginTransaction();
            for (L1li1 l1li1 : this.f15976) {
                ContentValues contentValues = new ContentValues(14);
                contentValues.put("package_name", l1li1.m12061());
                contentValues.put("install_clicked", Long.valueOf(l1li1.m1198lIlii()));
                contentValues.put("installed", Boolean.valueOf(l1li1.m1195l1IIi1()));
                contentValues.put("click_uuid", l1li1.m1196lIiI());
                contentValues.put("view_uuid", l1li1.m1204());
                contentValues.put("creative_set_uuid", l1li1.LlLI1());
                contentValues.put("targeting_group_uuid", l1li1.LL1IL());
                contentValues.put("click_url", l1li1.m1201il());
                contentValues.put("view_url", l1li1.m1205LLlI1());
                contentValues.put("campaign_uuid", l1li1.m1200lLi1LL());
                contentValues.put("usage", Long.valueOf(l1li1.m1190L111()));
                contentValues.put("last_reward_time", Long.valueOf(l1li1.m1202lL()));
                contentValues.put("app_name", l1li1.llliI());
                contentValues.put("installed_at", Long.valueOf(l1li1.iIlLiL()));
                contentValues.put("post_install_reward_coins", Integer.valueOf(l1li1.m1197lIII()));
                contentValues.put("hide_engagement_notif", Boolean.valueOf(l1li1.llI()));
                contentValues.put("campaign_type", l1li1.IL1Iii());
                if (writableDatabase.insertWithOnConflict("PartnerApp", null, contentValues, 4) == -1) {
                    writableDatabase.update("PartnerApp", contentValues, "package_name = ?", new String[]{l1li1.m12061()});
                }
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.lI丨II$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL extends Lambda implements Function0 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ List f15978;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public lLi1LL(List list) {
            super(0);
            this.f15978 = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SQLiteDatabase writableDatabase = C3403lIII.this.m10892L111().getWritableDatabase();
            writableDatabase.beginTransaction();
            for (LlIl llIl2 : this.f15978) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("package_name", llIl2.m1212L11I());
                contentValues.put("start", Long.valueOf(llIl2.ILL()));
                contentValues.put("stop", Long.valueOf(llIl2.m1211Ll1()));
                contentValues.put("is_partner_app", Boolean.valueOf(llIl2.Lil()));
                contentValues.put("is_sending", Boolean.valueOf(llIl2.LlLI1()));
                contentValues.put(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, llIl2.m1214lIiI());
                contentValues.put("updated_at", Long.valueOf(llIl2.m1208ILl()));
                if (writableDatabase.insertWithOnConflict("AppActivityLog", null, contentValues, 4) == -1) {
                    writableDatabase.update("AppActivityLog", contentValues, "package_name = ? AND start = ?", new String[]{llIl2.m1212L11I(), String.valueOf(llIl2.ILL())});
                }
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C3403lIII(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] I11L(java.lang.String r11) {
        /*
            r10 = this;
            r1 = 0
            if (r11 != 0) goto L4
            return r1
        L4:
            I丨l.i丨ILiiLl r0 = r10.m10892L111()     // Catch: java.lang.Exception -> L37
            android.database.sqlite.SQLiteDatabase r2 = r0.getReadableDatabase()     // Catch: java.lang.Exception -> L37
            java.lang.String r3 = "PartnerAppIcon"
            java.lang.String r0 = "image_data"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L37
            java.lang.String r5 = "package_name = ?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch: java.lang.Exception -> L37
            r8 = 0
            r9 = 0
            r7 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L37
            if (r11 == 0) goto L3a
            boolean r0 = r11.moveToNext()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L3a
            r0 = 0
            byte[] r0 = r11.getBlob(r0)     // Catch: java.lang.Throwable -> L2f
            goto L3b
        L2f:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch: java.lang.Throwable -> L32
        L32:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r11, r2)     // Catch: java.lang.Exception -> L37
            throw r0     // Catch: java.lang.Exception -> L37
        L37:
            r0 = move-exception
            r11 = r0
            goto L3f
        L3a:
            r0 = r1
        L3b:
            kotlin.io.CloseableKt.closeFinally(r11, r1)     // Catch: java.lang.Exception -> L37
            return r0
        L3f:
            java.lang.String r0 = "SQLiteRepository"
            p034Il.iIlL1.m1230lLi1LL(r0, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.C3403lIII.I11L(java.lang.String):byte[]");
    }

    public final iI1iI ILil(String str, long j) {
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("RewardLevel rlo", new String[]{"rlo.*", "(SELECT SUM(rl.seconds) FROM RewardLevel rl WHERE rl.level <= rlo.level AND rl.package_name = rlo.package_name) AS cum_seconds"}, "rlo.package_name = ? AND cum_seconds <= " + j, new String[]{str}, null, null, "rlo.level DESC LIMIT 1");
            try {
                iI1iI ii1ii = (iI1iI) CollectionsKt.firstOrNull(I11li1(cursorQuery));
                CloseableKt.closeFinally(cursorQuery, null);
                return ii1ii;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final iI1iI m10893Ll1(String str) {
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("RewardLevel rlo", new String[]{"rlo.*"}, "rlo.package_name = ? AND rlo.level = (SELECT MAX(level) FROM RewardLevel WHERE package_name = ?)", new String[]{str, str}, null, null, "rlo.level DESC LIMIT 1");
            try {
                iI1iI ii1ii = (iI1iI) CollectionsKt.firstOrNull(I11li1(cursorQuery));
                CloseableKt.closeFinally(cursorQuery, null);
                return ii1ii;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return null;
        }
    }

    public final L1li1 llliI(String str) {
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("PartnerApp", null, "package_name = ? AND installed = 1 AND post_install_reward_coins = 0", new String[]{str}, null, null, null);
            try {
                L1li1 l1li1 = (L1li1) CollectionsKt.firstOrNull(iIi1(cursorQuery).values());
                CloseableKt.closeFinally(cursorQuery, null);
                return l1li1;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final L1li1 m10900llL1ii(String str) {
        L1li1 l1li1;
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("PartnerApp", null, "package_name = ?", new String[]{str}, null, null, null);
            try {
                Iterator it = iIi1(cursorQuery).entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        l1li1 = null;
                        break;
                    }
                    l1li1 = (L1li1) ((Map.Entry) it.next()).getValue();
                    if (l1li1 != null) {
                        break;
                    }
                }
                CloseableKt.closeFinally(cursorQuery, null);
                return l1li1;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return null;
        }
    }

    public C3403lIII(Context context) {
        this.f30630IL1Iii = LazyKt.lazy(new L11I(context));
        iIi1.f15931iILLL1.IL1Iii();
    }

    public final List I11li1(Cursor cursor) {
        if (cursor == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(AppLovinEventTypes.USER_COMPLETED_LEVEL);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("package_name");
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("seconds");
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("value");
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("currency");
        while (cursor.moveToNext()) {
            iI1iI ii1ii = new iI1iI();
            ii1ii.ILil(cursor.getInt(columnIndexOrThrow));
            ii1ii.m1222iILLL1(cursor.getString(columnIndexOrThrow2));
            ii1ii.I1I(cursor.getLong(columnIndexOrThrow3));
            ii1ii.m1223lLi1LL(cursor.getLong(columnIndexOrThrow4));
            ii1ii.m1219IL(cursor.getString(columnIndexOrThrow5));
            arrayList.add(ii1ii);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long IL1Iii(java.lang.String r12, int r13, int r14) {
        /*
            r11 = this;
            r1 = 0
            if (r12 != 0) goto L5
            return r1
        L5:
            I丨l.i丨ILiiLl r0 = r11.m10892L111()     // Catch: java.lang.Exception -> L50
            android.database.sqlite.SQLiteDatabase r3 = r0.getReadableDatabase()     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = "SUM(value)"
            java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L50
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L50
            r0.<init>()     // Catch: java.lang.Exception -> L50
            java.lang.String r4 = "package_name = ? AND level > "
            r0.append(r4)     // Catch: java.lang.Exception -> L50
            r0.append(r13)     // Catch: java.lang.Exception -> L50
            java.lang.String r13 = " AND level <= "
            r0.append(r13)     // Catch: java.lang.Exception -> L50
            r0.append(r14)     // Catch: java.lang.Exception -> L50
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Exception -> L50
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Exception -> L50
            java.lang.String r4 = "RewardLevel"
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r12 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L50
            if (r12 == 0) goto L53
            boolean r13 = r12.moveToNext()     // Catch: java.lang.Throwable -> L47
            if (r13 == 0) goto L53
            r13 = 0
            long r13 = r12.getLong(r13)     // Catch: java.lang.Throwable -> L47
            goto L54
        L47:
            r0 = move-exception
            r13 = r0
            throw r13     // Catch: java.lang.Throwable -> L4a
        L4a:
            r0 = move-exception
            r14 = r0
            kotlin.io.CloseableKt.closeFinally(r12, r13)     // Catch: java.lang.Exception -> L50
            throw r14     // Catch: java.lang.Exception -> L50
        L50:
            r0 = move-exception
            r12 = r0
            goto L59
        L53:
            r13 = r1
        L54:
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r12, r0)     // Catch: java.lang.Exception -> L50
            return r13
        L59:
            java.lang.String r13 = "SQLiteRepository"
            p034Il.iIlL1.m1230lLi1LL(r13, r12)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.C3403lIII.IL1Iii(java.lang.String, int, int):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long ILL(java.lang.String r12, int r13) {
        /*
            r11 = this;
            r1 = -1
            if (r12 != 0) goto L5
            return r1
        L5:
            I丨l.i丨ILiiLl r0 = r11.m10892L111()     // Catch: java.lang.Exception -> L47
            android.database.sqlite.SQLiteDatabase r3 = r0.getReadableDatabase()     // Catch: java.lang.Exception -> L47
            java.lang.String r4 = "RewardLevel"
            java.lang.String r0 = "SUM(seconds)"
            java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L47
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L47
            r0.<init>()     // Catch: java.lang.Exception -> L47
            java.lang.String r6 = "package_name = ? AND level <= "
            r0.append(r6)     // Catch: java.lang.Exception -> L47
            r0.append(r13)     // Catch: java.lang.Exception -> L47
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Exception -> L47
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Exception -> L47
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r12 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L47
            if (r12 == 0) goto L4a
            boolean r13 = r12.moveToNext()     // Catch: java.lang.Throwable -> L3f
            if (r13 == 0) goto L4a
            r13 = 0
            long r3 = r12.getLong(r13)     // Catch: java.lang.Throwable -> L3f
            goto L4b
        L3f:
            r0 = move-exception
            r13 = r0
            throw r13     // Catch: java.lang.Throwable -> L42
        L42:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r12, r13)     // Catch: java.lang.Exception -> L47
            throw r0     // Catch: java.lang.Exception -> L47
        L47:
            r0 = move-exception
            r12 = r0
            goto L50
        L4a:
            r3 = r1
        L4b:
            r13 = 0
            kotlin.io.CloseableKt.closeFinally(r12, r13)     // Catch: java.lang.Exception -> L47
            return r3
        L50:
            java.lang.String r13 = "SQLiteRepository"
            p034Il.iIlL1.m1230lLi1LL(r13, r12)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.C3403lIII.ILL(java.lang.String, int):long");
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m10890ILl() {
        try {
            l.I1I(new ILil());
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
        }
    }

    public final SortedSet Ilil(Cursor cursor) {
        TreeSet treeSet = new TreeSet();
        if (cursor != null) {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("package_name");
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("start");
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("stop");
            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("is_partner_app");
            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("is_sending");
            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER);
            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow("updated_at");
            while (cursor.moveToNext()) {
                LlIl llIl2 = new LlIl();
                llIl2.I1I(cursor.getString(columnIndexOrThrow));
                llIl2.ILil(cursor.getLong(columnIndexOrThrow2));
                llIl2.m1216lLi1LL(cursor.getLong(columnIndexOrThrow3));
                boolean z = false;
                llIl2.m1209IL(cursor.getInt(columnIndexOrThrow4) == 1);
                if (cursor.getInt(columnIndexOrThrow5) == 1) {
                    z = true;
                }
                llIl2.m1210IiL(z);
                llIl2.m1213iILLL1(cursor.getString(columnIndexOrThrow6));
                llIl2.m1217il(cursor.getLong(columnIndexOrThrow7));
                treeSet.add(llIl2);
            }
        }
        return treeSet;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m10891IiL(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        try {
            l.I1I(new IL(collection));
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final iILiiLl m10892L111() {
        return (iILiiLl) this.f30630IL1Iii.getValue();
    }

    public final void LlLI1(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        try {
            l.I1I(new iILLL1(collection));
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m10894L11I(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            l.I1I(new lLi1LL(list));
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
        }
    }

    public final Map iIi1(Cursor cursor) {
        int i;
        Cursor cursor2 = cursor;
        if (cursor2 == null) {
            return MapsKt.emptyMap();
        }
        HashMap map = new HashMap(cursor2.getCount());
        int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("package_name");
        int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("install_clicked");
        int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("installed");
        int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("click_uuid");
        int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("view_uuid");
        int columnIndexOrThrow6 = cursor2.getColumnIndexOrThrow("creative_set_uuid");
        int columnIndexOrThrow7 = cursor2.getColumnIndexOrThrow("targeting_group_uuid");
        int columnIndexOrThrow8 = cursor2.getColumnIndexOrThrow("click_url");
        int columnIndexOrThrow9 = cursor2.getColumnIndexOrThrow("view_url");
        int columnIndexOrThrow10 = cursor2.getColumnIndexOrThrow("campaign_uuid");
        int columnIndexOrThrow11 = cursor2.getColumnIndexOrThrow("usage");
        int columnIndexOrThrow12 = cursor2.getColumnIndexOrThrow("last_reward_time");
        int columnIndexOrThrow13 = cursor2.getColumnIndexOrThrow("app_name");
        int columnIndexOrThrow14 = cursor2.getColumnIndexOrThrow("installed_at");
        int columnIndexOrThrow15 = cursor2.getColumnIndexOrThrow("post_install_reward_coins");
        int columnIndexOrThrow16 = cursor2.getColumnIndexOrThrow("hide_engagement_notif");
        int columnIndexOrThrow17 = cursor2.getColumnIndexOrThrow("campaign_type");
        while (cursor2.moveToNext()) {
            int i2 = columnIndexOrThrow17;
            L1li1 l1li1 = new L1li1();
            int i3 = columnIndexOrThrow14;
            l1li1.I11li1(cursor2.getString(columnIndexOrThrow));
            int i4 = columnIndexOrThrow13;
            l1li1.I1I(cursor2.getLong(columnIndexOrThrow2));
            l1li1.m1192L11I(cursor2.getInt(columnIndexOrThrow3) == 1);
            l1li1.Lil(cursor2.getString(columnIndexOrThrow4));
            l1li1.m1193LlLLL(cursor2.getString(columnIndexOrThrow5));
            l1li1.m1199llL1ii(cursor2.getString(columnIndexOrThrow6));
            l1li1.I11L(cursor2.getString(columnIndexOrThrow7));
            l1li1.m1191Ll1(cursor2.getString(columnIndexOrThrow8));
            l1li1.m1203l(cursor2.getString(columnIndexOrThrow9));
            l1li1.m1189IiL(cursor2.getString(columnIndexOrThrow10));
            int i5 = columnIndexOrThrow;
            int i6 = columnIndexOrThrow2;
            l1li1.m1187ILl(cursor2.getLong(columnIndexOrThrow11));
            l1li1.ILL(cursor2.getLong(columnIndexOrThrow12));
            l1li1.iIi1(cursor2.getString(i4));
            if (l1li1.llliI() == null) {
                i = i4;
                iIlL1.m1231il("SQLiteRepository", p139il1Li.lLi1LL.IL1Iii(L111.IL1Iii("Partner App name is null ("), l1li1.m12061(), "). This is used in user notification."), new Exception("Partner App name is null"));
            } else {
                i = i4;
            }
            int i7 = columnIndexOrThrow3;
            l1li1.m1194iILLL1(cursor2.getLong(i3));
            l1li1.ILil(cursor2.getInt(columnIndexOrThrow15));
            int i8 = columnIndexOrThrow16;
            boolean z = true;
            if (cursor2.getInt(i8) != 1) {
                z = false;
            }
            l1li1.Ilil(z);
            l1li1.m1188IL(AbstractC1215lL.ILil(cursor2.getString(i2), "offerwall"));
            String strM12061 = l1li1.m12061();
            Intrinsics.checkNotNullExpressionValue(strM12061, "getPackageName(...)");
            map.put(strM12061, l1li1);
            cursor2 = cursor;
            columnIndexOrThrow17 = i2;
            columnIndexOrThrow16 = i8;
            columnIndexOrThrow = i5;
            columnIndexOrThrow3 = i7;
            columnIndexOrThrow14 = i3;
            columnIndexOrThrow2 = i6;
            columnIndexOrThrow13 = i;
        }
        return map;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m10896iILLL1(String str, int i) {
        if (str == null) {
            return;
        }
        try {
            l.I1I(new I1I(i, str));
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final Map m10897lIiI(Cursor cursor) {
        if (cursor == null) {
            return MapsKt.emptyMap();
        }
        HashMap map = new HashMap();
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow("package_name");
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("installed_at");
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("flags");
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("seconds_sum");
        while (cursor.moveToNext()) {
            lliiI1 lliii1 = new lliiI1();
            lliii1.Ilil(cursor.getString(columnIndexOrThrow));
            lliii1.I1I(cursor.getLong(columnIndexOrThrow2));
            lliii1.ILil(cursor.getInt(columnIndexOrThrow3));
            lliii1.m1236iILLL1(cursor.getLong(columnIndexOrThrow4));
            String string = cursor.getString(columnIndexOrThrow);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            map.put(string, lliii1);
        }
        return map;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final SortedSet m10901lLi1LL(String str) {
        if (str == null) {
            return new TreeSet();
        }
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("AppActivityLog", null, "package_name = ? AND is_sending = 0", new String[]{str}, null, null, null);
            try {
                SortedSet sortedSetIlil = Ilil(cursorQuery);
                CloseableKt.closeFinally(cursorQuery, null);
                return sortedSetIlil;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return new TreeSet();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m10902il(Set packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        Collection<L1li1> collectionValues = LL1IL().values();
        ArrayList arrayList = new ArrayList();
        for (L1li1 l1li1 : collectionValues) {
            if (packageNames.contains(l1li1.m12061()) && !l1li1.llI()) {
                l1li1.Ilil(true);
                arrayList.add(l1li1);
            }
        }
        LlLI1(arrayList);
    }

    public final Map LL1IL() {
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("PartnerApp", null, null, null, null, null, null);
            try {
                Map mapIIi1 = iIi1(cursorQuery);
                CloseableKt.closeFinally(cursorQuery, null);
                return mapIIi1;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return MapsKt.emptyMap();
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final Map m10895LlLLL() {
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("PartnerApp", null, "installed = 1", null, null, null, null);
            try {
                Map mapIIi1 = iIi1(cursorQuery);
                CloseableKt.closeFinally(cursorQuery, null);
                return mapIIi1;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return MapsKt.emptyMap();
        }
    }

    public final void iIlLiL(Collection collection) {
        if (!collection.isEmpty()) {
            try {
                l.I1I(new IiL(collection));
            } catch (Exception e) {
                iIlL1.m1230lLi1LL("SQLiteRepository", e);
            }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final LlIl m10898lIII() {
        LlIl llIl2;
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("AppActivityLog", null, null, null, null, null, "start DESC LIMIT 1");
            try {
                TreeSet treeSet = (TreeSet) Ilil(cursorQuery);
                if (treeSet.isEmpty()) {
                    llIl2 = new LlIl((String) null, 0L, 0L);
                } else {
                    Object objLast = treeSet.last();
                    Intrinsics.checkNotNull(objLast);
                    llIl2 = (LlIl) objLast;
                }
                CloseableKt.closeFinally(cursorQuery, null);
                return llIl2;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return new LlIl((String) null, 0L, 0L);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Map m10899lIlii() {
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("AppList", null, "flags = 10", null, null, null, null);
            try {
                Map mapM10897lIiI = m10897lIiI(cursorQuery);
                CloseableKt.closeFinally(cursorQuery, null);
                return mapM10897lIiI;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return MapsKt.emptyMap();
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final Map m10903lL() {
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("AppList", null, null, null, null, null, null);
            try {
                Map mapM10897lIiI = m10897lIiI(cursorQuery);
                CloseableKt.closeFinally(cursorQuery, null);
                return mapM10897lIiI;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return MapsKt.emptyMap();
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final Collection m10904l() {
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("PartnerApp", null, "click_uuid IS NOT NULL AND click_uuid != ?", new String[]{""}, null, null, null);
            try {
                Collection collectionValues = iIi1(cursorQuery).values();
                CloseableKt.closeFinally(cursorQuery, null);
                return collectionValues;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return CollectionsKt.emptyList();
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final Map m109051() {
        try {
            Cursor cursorQuery = m10892L111().getReadableDatabase().query("PartnerApp", null, "installed = 1 AND (campaign_type = 'advance' OR campaign_type = 'advance_plus')", null, null, null, null);
            try {
                Map mapIIi1 = iIi1(cursorQuery);
                CloseableKt.closeFinally(cursorQuery, null);
                return mapIIi1;
            } finally {
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("SQLiteRepository", e);
            return MapsKt.emptyMap();
        }
    }
}
