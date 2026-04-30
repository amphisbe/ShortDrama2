package p256li1Ii1i;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: 丨li1Ii1i.l丨丨i11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class li11 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final IL1Iii f19934I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final IL1Iii f19935IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final IL1Iii f19936ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final IL1Iii f33717LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final IL1Iii f19939iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final List f33718iIilII1;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final IL1Iii f19940lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final IL1Iii f19941li11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f19942ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f19943;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final String f19937L11 = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static int f19938LlIl = 7;

    /* JADX INFO: renamed from: 丨li1Ii1i.l丨丨i11$IL1Iii */
    public interface IL1Iii {
        void IL1Iii(SQLiteDatabase sQLiteDatabase);
    }

    public li11(Context context, String str, int i) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.f19943 = false;
        this.f19942ill = i;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f19943 = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    static {
        IL1Iii iL1Iii = new IL1Iii() { // from class: 丨li1Ii1i.LlIl丨
            @Override // p256li1Ii1i.li11.IL1Iii
            public final void IL1Iii(SQLiteDatabase sQLiteDatabase) {
                li11.ILil(sQLiteDatabase);
            }
        };
        f19935IIiI = iL1Iii;
        IL1Iii iL1Iii2 = new IL1Iii() { // from class: 丨li1Ii1i.IIi丨丨I
            @Override // p256li1Ii1i.li11.IL1Iii
            public final void IL1Iii(SQLiteDatabase sQLiteDatabase) {
                li11.m16463iILLL1(sQLiteDatabase);
            }
        };
        f19940lliiI1 = iL1Iii2;
        IL1Iii iL1Iii3 = new IL1Iii() { // from class: 丨li1Ii1i.l丨liiI1
            @Override // p256li1Ii1i.li11.IL1Iii
            public final void IL1Iii(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f33717LLL = iL1Iii3;
        IL1Iii iL1Iii4 = new IL1Iii() { // from class: 丨li1Ii1i.LLL
            @Override // p256li1Ii1i.li11.IL1Iii
            public final void IL1Iii(SQLiteDatabase sQLiteDatabase) {
                li11.m16462IiL(sQLiteDatabase);
            }
        };
        f19939iI1iI = iL1Iii4;
        IL1Iii iL1Iii5 = new IL1Iii() { // from class: 丨li1Ii1i.iI1i丨I
            @Override // p256li1Ii1i.li11.IL1Iii
            public final void IL1Iii(SQLiteDatabase sQLiteDatabase) {
                li11.Ilil(sQLiteDatabase);
            }
        };
        f19934I1L11L = iL1Iii5;
        IL1Iii iL1Iii6 = new IL1Iii() { // from class: 丨li1Ii1i.I1L丨11L
            @Override // p256li1Ii1i.li11.IL1Iii
            public final void IL1Iii(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        f19936ILLIi = iL1Iii6;
        IL1Iii iL1Iii7 = new IL1Iii() { // from class: 丨li1Ii1i.ILL丨Ii
            @Override // p256li1Ii1i.li11.IL1Iii
            public final void IL1Iii(SQLiteDatabase sQLiteDatabase) {
                li11.I1I(sQLiteDatabase);
            }
        };
        f19941li11 = iL1Iii7;
        f33718iIilII1 = Arrays.asList(iL1Iii, iL1Iii2, iL1Iii3, iL1Iii4, iL1Iii5, iL1Iii6, iL1Iii7);
    }

    public static /* synthetic */ void I1I(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    public static /* synthetic */ void ILil(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    public static /* synthetic */ void Ilil(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f19937L11);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ void m16462IiL(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m16463iILLL1(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    public final void ILL(SQLiteDatabase sQLiteDatabase) {
        if (this.f19943) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m16465ILl(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        List list = f33718iIilII1;
        if (i2 <= list.size()) {
            while (i < i2) {
                ((IL1Iii) f33718iIilII1.get(i)).IL1Iii(sQLiteDatabase);
                i++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i + " to " + i2 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m16466Ll1(sQLiteDatabase, this.f19942ill);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        m16466Ll1(sQLiteDatabase, i2);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m16466Ll1(SQLiteDatabase sQLiteDatabase, int i) {
        ILL(sQLiteDatabase);
        m16465ILl(sQLiteDatabase, 0, i);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        ILL(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ILL(sQLiteDatabase);
        m16465ILl(sQLiteDatabase, i, i2);
    }
}
