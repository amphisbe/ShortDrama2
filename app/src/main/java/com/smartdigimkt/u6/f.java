package com.smartdigimkt.u6;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.thinkup.core.oo.m0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class f extends b<com.smartdigimkt.w6.h> {
    private static final String b = "f";
    private static volatile f c;

    public static class a {
        public static final String A = "ad_source_id";
        public static final String B = "network_firm_id";
        public static final String C = "progress";
        public static final String D = "file_size";
        public static final String E = "apk_redownload";
        public static final String F = "apk_allow_install_in_bg";
        public static final String G = "offer_cache_time";
        public static final String H = "app_name";
        public static final String I = "downloading_scene";
        public static final String J = "recover_download_scene";
        public static final String K = "download_failed_scene_list";
        public static final String L = "dsp_id";
        public static final String M = "action_offer_download_tk";
        public static final String N = "app_desc";
        public static final String O = "CREATE TABLE IF NOT EXISTS download_task(unique_id TEXT ,click_id TEXT ,request_id TEXT ,offer_id TEXT ,pkg_name TEXT ,url TEXT ,title TEXT ,deeplink_click_action TEXT ,icon_url TEXT ,deeplink_url TEXT ,file_path TEXT ,placement_id TEXT ,ad_source_id TEXT ,network_firm_id TEXT ,app_name TEXT ,download_failed_scene_list TEXT ,dsp_id TEXT ,action_offer_download_tk TEXT ,app_desc TEXT ,apk_verify INTEGER ,enable_use_webview_ua INTEGER ,download_type INTEGER ,notification_type INTEGER ,int_open_switch INTEGER ,int_open_time INTEGER ,offer_source_type INTEGER ,part_count INTEGER ,enable_part_download INTEGER ,download_start_timestamp INTEGER ,download_end_timestamp INTEGER ,status INTEGER ,is_upload_installed_agentevent INTEGER ,progress INTEGER ,file_size INTEGER ,apk_redownload INTEGER ,apk_allow_install_in_bg INTEGER ,offer_cache_time INTEGER ,downloading_scene INTEGER ,recover_download_scene INTEGER)";
        public static final String a = "download_task";
        public static final String b = "unique_id";
        public static final String c = "click_id";
        public static final String d = "request_id";
        public static final String e = "offer_id";
        public static final String f = "url";
        public static final String g = "pkg_name";
        public static final String h = "title";
        public static final String i = "deeplink_click_action";
        public static final String j = "apk_verify";
        public static final String k = "enable_use_webview_ua";
        public static final String l = "download_type";
        public static final String m = "notification_type";
        public static final String n = "int_open_switch";
        public static final String o = "int_open_time";
        public static final String p = "icon_url";
        public static final String q = "deeplink_url";
        public static final String r = "offer_source_type";
        public static final String s = "file_path";
        public static final String t = "part_count";
        public static final String u = "enable_part_download";
        public static final String v = "download_start_timestamp";
        public static final String w = "download_end_timestamp";
        public static final String x = "status";
        public static final String y = "is_upload_installed_agentevent";
        public static final String z = "placement_id";
    }

    public static f a(Context context) {
        if (c == null) {
            synchronized (f.class) {
                try {
                    if (c == null) {
                        c = new f(d.a(context));
                    }
                } finally {
                }
            }
        }
        return c;
    }

    private boolean b(com.smartdigimkt.w6.h hVar) {
        Cursor cursorQuery = a().query("download_task", new String[]{"unique_id"}, "unique_id = ?", new String[]{hVar.K()}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery == null) {
            return false;
        }
        cursorQuery.close();
        return false;
    }

    public synchronized void c(com.smartdigimkt.w6.h hVar) {
        if (hVar == null) {
            return;
        }
        try {
            SQLiteDatabase sQLiteDatabaseB = b();
            if (b(hVar)) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("progress", Long.valueOf(hVar.F()));
                sQLiteDatabaseB.update("download_task", contentValues, "unique_id = ?", new String[]{hVar.K()});
            }
        } finally {
        }
    }

    public synchronized List<com.smartdigimkt.w6.h> d() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = a().query("download_task", null, "status = 5 AND is_upload_installed_agentevent != 1 AND download_end_timestamp >= " + (System.currentTimeMillis() - m0.om), null, null, null, "download_start_timestamp");
            while (cursorQuery.moveToNext()) {
                arrayList.add(a(cursorQuery));
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return arrayList;
    }

    public synchronized List<com.smartdigimkt.w6.h> e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = a().query("download_task", null, "download_start_timestamp <= " + System.currentTimeMillis() + " - offer_cache_time", null, null, null, "download_start_timestamp");
            while (cursorQuery.moveToNext()) {
                arrayList.add(a(cursorQuery));
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return arrayList;
    }

    private f(c cVar) {
        super(cVar);
    }

    public synchronized void a(com.smartdigimkt.w6.h hVar) {
        if (hVar != null) {
            try {
            } finally {
            }
            if (!TextUtils.isEmpty(hVar.K())) {
                SQLiteDatabase sQLiteDatabaseB = b();
                ContentValues contentValues = new ContentValues();
                contentValues.put("unique_id", hVar.K());
                contentValues.put("click_id", hVar.g());
                contentValues.put("request_id", hVar.H());
                contentValues.put("offer_id", hVar.A());
                contentValues.put("pkg_name", hVar.D());
                contentValues.put("url", hVar.L());
                contentValues.put("title", hVar.J());
                contentValues.put("deeplink_click_action", hVar.h());
                contentValues.put("icon_url", hVar.t());
                contentValues.put("deeplink_url", hVar.i());
                contentValues.put("file_path", hVar.r());
                contentValues.put("apk_verify", Integer.valueOf(hVar.e()));
                contentValues.put("enable_use_webview_ua", Integer.valueOf(hVar.q()));
                contentValues.put("download_type", Integer.valueOf(hVar.n()));
                contentValues.put("notification_type", Integer.valueOf(hVar.y()));
                contentValues.put("int_open_switch", Integer.valueOf(hVar.u()));
                contentValues.put("int_open_time", Integer.valueOf(hVar.v()));
                contentValues.put("offer_source_type", Integer.valueOf(hVar.B()));
                contentValues.put("part_count", Integer.valueOf(hVar.C()));
                contentValues.put("enable_part_download", Integer.valueOf(hVar.M() ? 1 : 0));
                contentValues.put("download_start_timestamp", Long.valueOf(hVar.m()));
                contentValues.put("download_end_timestamp", Long.valueOf(hVar.k()));
                contentValues.put("status", Integer.valueOf(hVar.I()));
                contentValues.put("is_upload_installed_agentevent", Integer.valueOf(hVar.w()));
                contentValues.put("placement_id", hVar.E());
                contentValues.put("ad_source_id", hVar.b());
                contentValues.put("network_firm_id", hVar.x());
                contentValues.put("progress", Long.valueOf(hVar.F()));
                contentValues.put("file_size", Long.valueOf(hVar.s()));
                contentValues.put("apk_redownload", Integer.valueOf(hVar.d()));
                contentValues.put("apk_allow_install_in_bg", Integer.valueOf(hVar.c()));
                contentValues.put("offer_cache_time", Long.valueOf(hVar.z()));
                contentValues.put("app_name", hVar.f());
                contentValues.put("downloading_scene", Integer.valueOf(hVar.o()));
                contentValues.put("recover_download_scene", Integer.valueOf(hVar.G()));
                contentValues.put("download_failed_scene_list", hVar.l());
                contentValues.put("dsp_id", hVar.l());
                contentValues.put("action_offer_download_tk", hVar.a());
                contentValues.put("app_desc", hVar.j());
                if (b(hVar)) {
                    sQLiteDatabaseB.update("download_task", contentValues, "unique_id = ?", new String[]{hVar.K()});
                } else {
                    sQLiteDatabaseB.insertOrThrow("download_task", null, contentValues);
                }
            }
        }
    }

    public synchronized com.smartdigimkt.w6.h b(String str) {
        Cursor cursorQuery;
        try {
            com.smartdigimkt.w6.h hVar = new com.smartdigimkt.w6.h();
            cursorQuery = a().query("download_task", null, "download_start_timestamp > " + System.currentTimeMillis() + " - offer_cache_time AND unique_id = '" + str + "'", null, null, null, "download_start_timestamp");
            try {
                if (cursorQuery.moveToFirst()) {
                    hVar = a(cursorQuery);
                }
                cursorQuery.close();
                return hVar;
            } catch (Throwable th) {
                th = th;
                try {
                    th.getMessage();
                    return null;
                } finally {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    public synchronized void c() {
        try {
            b().delete("download_task", "download_start_timestamp <= " + System.currentTimeMillis() + " - offer_cache_time", null);
        } finally {
        }
    }

    public synchronized List<com.smartdigimkt.w6.h> b(List<Integer> list, int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("status IN (");
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(list.get(i2));
                if (i2 != list.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append(")");
            sb.append(" AND ");
            sb.append("download_start_timestamp");
            sb.append(" > ");
            sb.append(System.currentTimeMillis());
            sb.append(" - ");
            sb.append("offer_cache_time");
            if (i > 0) {
                sb.append(" AND ");
                sb.append("apk_redownload");
                sb.append(" = ");
                sb.append(i);
            }
            cursorQuery = a().query("download_task", null, sb.toString(), null, null, null, "download_start_timestamp");
            while (cursorQuery.moveToNext()) {
                arrayList.add(a(cursorQuery));
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
                if (cursorQuery != null) {
                }
            } finally {
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    public synchronized com.smartdigimkt.w6.h a(List<Integer> list, int i) {
        Throwable th;
        Cursor cursor;
        Cursor cursorQuery;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("status IN (");
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(list.get(i2));
                if (i2 != list.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append(")");
            sb.append(" AND ");
            sb.append("download_start_timestamp");
            sb.append(" > ");
            sb.append(System.currentTimeMillis());
            sb.append(" - ");
            sb.append("offer_cache_time");
            cursorQuery = a().query("download_task", null, sb.toString(), null, null, null, "download_start_timestamp", String.valueOf(i));
            try {
                if (cursorQuery.moveToFirst()) {
                    com.smartdigimkt.w6.h hVarA = a(cursorQuery);
                    cursorQuery.close();
                    return hVarA;
                }
            } catch (Throwable th2) {
                cursor = cursorQuery;
                th = th2;
                try {
                    th.getMessage();
                    if (cursor != null) {
                        cursorQuery = cursor;
                    }
                    return null;
                } finally {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        cursorQuery.close();
        return null;
    }

    public synchronized void a(String str) {
        try {
            b().delete("download_task", "unique_id = ?", new String[]{str});
        } finally {
        }
    }

    private com.smartdigimkt.w6.h a(Cursor cursor) {
        com.smartdigimkt.w6.h hVar = new com.smartdigimkt.w6.h();
        try {
            hVar.r(cursor.getString(a(cursor, "unique_id")));
            hVar.d(cursor.getString(a(cursor, "click_id")));
            hVar.p(cursor.getString(a(cursor, "request_id")));
            hVar.m(cursor.getString(a(cursor, "offer_id")));
            hVar.s(cursor.getString(a(cursor, "url")));
            hVar.n(cursor.getString(a(cursor, "pkg_name")));
            hVar.q(cursor.getString(a(cursor, "title")));
            hVar.e(cursor.getString(a(cursor, "deeplink_click_action")));
            hVar.k(cursor.getString(a(cursor, "icon_url")));
            hVar.f(cursor.getString(a(cursor, "deeplink_url")));
            hVar.j(cursor.getString(a(cursor, "file_path")));
            hVar.o(cursor.getString(a(cursor, "placement_id")));
            hVar.b(cursor.getString(a(cursor, "ad_source_id")));
            hVar.l(cursor.getString(a(cursor, "network_firm_id")));
            hVar.c(cursor.getString(a(cursor, "app_name")));
            hVar.h(cursor.getString(a(cursor, "download_failed_scene_list")));
            hVar.i(cursor.getString(a(cursor, "dsp_id")));
            hVar.a(cursor.getString(a(cursor, "action_offer_download_tk")));
            hVar.g(cursor.getString(a(cursor, "app_desc")));
            hVar.c(cursor.getInt(a(cursor, "apk_verify")));
            hVar.f(cursor.getInt(a(cursor, "enable_use_webview_ua")));
            hVar.d(cursor.getInt(a(cursor, "download_type")));
            hVar.j(cursor.getInt(a(cursor, "notification_type")));
            hVar.g(cursor.getInt(a(cursor, "int_open_switch")));
            hVar.h(cursor.getInt(a(cursor, "int_open_time")));
            hVar.k(cursor.getInt(a(cursor, "offer_source_type")));
            hVar.l(cursor.getInt(a(cursor, "part_count")));
            boolean z = true;
            if (cursor.getInt(a(cursor, "enable_part_download")) != 1) {
                z = false;
            }
            hVar.a(z);
            hVar.b(cursor.getLong(a(cursor, "download_start_timestamp")));
            hVar.a(cursor.getLong(a(cursor, "download_end_timestamp")));
            hVar.n(cursor.getInt(a(cursor, "status")));
            hVar.i(cursor.getInt(a(cursor, "is_upload_installed_agentevent")));
            hVar.e(cursor.getLong(a(cursor, "progress")));
            hVar.c(cursor.getLong(a(cursor, "file_size")));
            hVar.b(cursor.getInt(a(cursor, "apk_redownload")));
            hVar.a(cursor.getInt(a(cursor, "apk_allow_install_in_bg")));
            hVar.d(cursor.getLong(a(cursor, "offer_cache_time")));
            hVar.e(cursor.getInt(a(cursor, "downloading_scene")));
            hVar.m(cursor.getInt(a(cursor, "recover_download_scene")));
            return hVar;
        } catch (Throwable th) {
            th.getMessage();
            return hVar;
        }
    }

    private int a(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        throw new IllegalArgumentException("columnIndex must >= 0.");
    }
}
