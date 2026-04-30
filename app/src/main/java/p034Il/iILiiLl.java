package p034Il;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.webkit.ProxyConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p139il1Li.I1I;

/* JADX INFO: renamed from: I丨l.i丨ILiiLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class iILiiLl extends SQLiteOpenHelper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iILiiLl(Context context) {
        super(context, "adjoe.db", (SQLiteDatabase.CursorFactory) null, 22);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void ILil(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppActivityLog (package_name VARCHAR(255), start BIGINT, stop BIGINT, is_partner_app INTEGER, is_sending INTEGER DEFAULT 0, transaction_id VARCHAR(36), updated_at BIGINT DEFAULT 0, CONSTRAINT app_activity_log_primary_key PRIMARY KEY (package_name, start))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS PartnerApp (package_name VARCHAR(255) PRIMARY KEY, install_clicked BIGINT, installed INTEGER, hide_engagement_notif INTEGER DEFAULT 0 NOT NULL, click_uuid VARCHAR(255), view_uuid VARCHAR(255), creative_set_uuid VARCHAR(255), targeting_group_uuid VARCHAR(255), click_url VARCHAR(255), view_url VARCHAR(255), campaign_uuid VARCHAR(255), usage BIGINT DEFAULT 0, last_reward_time BIGINT DEFAULT 0,app_name VARCHAR(255),installed_at BIGINT,campaign_type VARCHAR(255), post_install_reward_coins INTEGER DEFAULT 0 NOT NULL)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        ILil(db);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase db, int i, int i2) {
        Intrinsics.checkNotNullParameter(db, "db");
        try {
            db.execSQL("DROP TABLE IF EXISTS AppActivityLog");
            db.execSQL("DROP TABLE IF EXISTS PartnerApp");
            db.execSQL("DROP TABLE IF EXISTS RewardLevel");
            db.execSQL("DROP TABLE IF EXISTS UsageStatsHistory");
            db.execSQL("DROP TABLE IF EXISTS AppList");
            db.execSQL("DROP TABLE IF EXISTS PartnerAppIcon");
            db.execSQL("DROP TABLE IF EXISTS AppLaunchActivity");
            ILil(db);
            iIlL1.m1228L11I("PlayTimeDbHelper", "Successfully Downgraded DB from " + i + " to " + i2);
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase db, int i, int i2) {
        Intrinsics.checkNotNullParameter(db, "db");
        if (i < 2) {
            db.execSQL("DROP TABLE IF EXISTS RewardLevel");
            db.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES AppActivityLog)");
        }
        if (i < 3) {
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN ad_format VARCHAR(255) DEFAULT 'offerwall'");
        }
        if (i < 4) {
            db.execSQL("DROP TABLE IF EXISTS RewardLevel");
            db.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), ad_format VARCHAR(100), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name, ad_format), FOREIGN KEY (package_name) REFERENCES AppActivityLog)");
        }
        if (i < 5) {
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN creative_set_uuid VARCHAR(255)");
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN targeting_group_uuid VARCHAR(255)");
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN click_url VARCHAR(255)");
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN view_url VARCHAR(255)");
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN campaign_uuid VARCHAR(255)");
        }
        if (i < 6) {
            db.execSQL("ALTER TABLE AppActivityLog ADD COLUMN is_sending INTEGER DEFAULT 0");
        }
        if (i < 7) {
            if (db.inTransaction()) {
                iIlL1.m1227Ll1("PlayTimeDbHelper", "migrateSchema called with pending transaction");
            } else {
                String str = "_RewardLevel_" + i + "_old";
                String str2 = "_RewardLevel_" + i + "_old";
                iIlL1.ILL("PlayTimeDbHelper", "migrating table RewardLevel with columns " + ProxyConfig.MATCH_ALL_SCHEMES);
                iIlL1.ILL("PlayTimeDbHelper", I1I.IL1Iii("using migration table ", str2));
                iIlL1.ILL("PlayTimeDbHelper", "disabling FK constraints");
                db.setForeignKeyConstraintsEnabled(false);
                try {
                    try {
                        iIlL1.ILL("PlayTimeDbHelper", "starting transaction");
                        db.beginTransaction();
                        iIlL1.ILL("PlayTimeDbHelper", "backing up old table");
                        db.execSQL("CREATE TABLE " + str + " AS SELECT * FROM RewardLevel");
                        iIlL1.ILL("PlayTimeDbHelper", "creating migration table with new schema");
                        db.execSQL("CREATE TABLE " + str2 + " (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), ad_format VARCHAR(100), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name, ad_format), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
                        iIlL1.ILL("PlayTimeDbHelper", "inserting data into migration table");
                        db.execSQL("INSERT INTO " + str2 + " SELECT " + ProxyConfig.MATCH_ALL_SCHEMES + " FROM RewardLevel;");
                        iIlL1.ILL("PlayTimeDbHelper", "dropping old table");
                        StringBuilder sb = new StringBuilder();
                        sb.append("DROP TABLE ");
                        sb.append("RewardLevel");
                        db.execSQL(sb.toString());
                        iIlL1.ILL("PlayTimeDbHelper", "renaming migration table");
                        db.execSQL("ALTER TABLE " + str2 + " RENAME TO RewardLevel;");
                        db.setTransactionSuccessful();
                    } catch (SQLException e) {
                        iIlL1.m1226IiL("PlayTimeDbHelper", "migration failed: " + e, e);
                    }
                } finally {
                    iIlL1.ILL("PlayTimeDbHelper", "ending transaction");
                    db.endTransaction();
                    db.setForeignKeyConstraintsEnabled(true);
                    iIlL1.ILL("PlayTimeDbHelper", "enabled FK constraints");
                }
            }
        }
        if (i < 8) {
            db.delete("RewardLevel", "ad_format != 'offerwall'", new String[0]);
            db.delete("PartnerApp", "ad_format != 'offerwall'", new String[0]);
        }
        if (i < 9) {
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN app_name VARCHAR(255)");
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN installed_at BIGINT");
        }
        if (i < 10) {
            db.execSQL("DROP TABLE RewardLevel");
            db.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
        }
        if (i < 11) {
            try {
                db.execSQL("ALTER TABLE PartnerApp ADD COLUMN app_name VARCHAR(255)");
                db.execSQL("ALTER TABLE PartnerApp ADD COLUMN installed_at BIGINT");
            } catch (SQLiteException e2) {
                String message = e2.getMessage();
                Intrinsics.checkNotNull(message);
                if (!StringsKt.startsWith$default(message, "duplicate column name: app_name", false, 2, (Object) null)) {
                    throw e2;
                }
            }
        }
        if (i < 14) {
            db.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
        }
        if (i < 15) {
            db.execSQL("DROP TABLE IF EXISTS UsageStatsHistory");
            db.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
        }
        if (i < 16) {
            db.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
            db.execSQL("DROP TABLE IF EXISTS UsageStatsHistory");
            db.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
        }
        if (i < 17) {
            db.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
        }
        if (i < 18) {
            db.execSQL("ALTER TABLE AppActivityLog ADD COLUMN transaction_id VARCHAR(36)");
            db.execSQL("ALTER TABLE AppActivityLog ADD COLUMN updated_at BIGINT DEFAULT 0");
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN post_install_reward_coins INTEGER DEFAULT 0 NOT NULL");
        }
        if (i < 19) {
            db.execSQL("DROP TABLE IF EXISTS AppActivityLog");
            db.execSQL("CREATE TABLE IF NOT EXISTS AppActivityLog (package_name VARCHAR(255), start BIGINT, stop BIGINT, is_partner_app INTEGER, is_sending INTEGER DEFAULT 0, transaction_id VARCHAR(36), updated_at BIGINT DEFAULT 0, CONSTRAINT app_activity_log_primary_key PRIMARY KEY (package_name, start))");
            db.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
        }
        if (i < 20) {
            try {
                db.execSQL("ALTER TABLE PartnerApp ADD COLUMN post_install_reward_coins INTEGER DEFAULT 0 NOT NULL");
            } catch (Exception unused) {
                iIlL1.m1227Ll1("PlayTimeDbHelper", "Column already exists");
            }
        }
        if (i < 21) {
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN hide_engagement_notif INTEGER DEFAULT 0 NOT NULL");
        }
        if (i < 22) {
            db.execSQL("ALTER TABLE PartnerApp ADD COLUMN campaign_type VARCHAR(255)");
        }
    }
}
