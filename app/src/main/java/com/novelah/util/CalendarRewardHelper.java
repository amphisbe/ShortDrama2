package com.novelah.util;

import android.app.Activity;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.novelah.storyon.R$string;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import com.thinkup.core.common.oo.o;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002J\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010 \u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0017\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0002¢\u0006\u0002\u0010\u001eJ\u0017\u0010\"\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0002¢\u0006\u0002\u0010\u001eJ\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010%\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001aJ\u0016\u0010*\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u001aJ\u000e\u0010,\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/novelah/util/CalendarRewardHelper;", "", "<init>", "()V", "PREF_NAME", "", "KEY_EVENT_ID", "KEY_EVENT_RULE_ID", "EVENT_TAG", "hasWrittenEvent", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "hasWrittenRuleEvent", "addRewardEvent", "", "canInsertCalendarEvent", "insertByIntent", "deleteRewardEvent", "jumpToAppSettings", "jumpToCalendarEvent", "addReminder", "eventId", "", "calendarMillis", "daysAfter", "", o.C0953o.n0, "minute", "getWritableCalendarId", "(Landroid/content/Context;)Ljava/lang/Long;", "saveEventId", "saveEventRuleId", "getEventId", "getEventRuleId", "clearEventId", "clearEventRuleId", "hasCalendarPermission", "requestCalendarPermission", "activity", "Landroid/app/Activity;", "requestCode", "addRewardEventWithRule", "dayCount", "deleteRewardEventWithRule", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalendarRewardHelper {

    @NotNull
    private static final String EVENT_TAG = "CUSTOM_APP_EVENT_REWARD";

    @NotNull
    public static final CalendarRewardHelper INSTANCE = new CalendarRewardHelper();

    @NotNull
    private static final String KEY_EVENT_ID = "reward_event_id";

    @NotNull
    private static final String KEY_EVENT_RULE_ID = "reward_rule_event_id";

    @NotNull
    private static final String PREF_NAME = "calendar_reward_pref";

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    private final void addReminder(Context context, long eventId) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_id", Long.valueOf(eventId));
        contentValues.put("minutes", (Integer) 5);
        contentValues.put(TJAdUnitConstants.String.METHOD, (Integer) 1);
        context.getContentResolver().insert(CalendarContract.Reminders.CONTENT_URI, contentValues);
    }

    private final void clearEventId(Context context) {
        context.getSharedPreferences(PREF_NAME, 0).edit().remove(KEY_EVENT_ID).apply();
    }

    private final void clearEventRuleId(Context context) {
        context.getSharedPreferences(PREF_NAME, 0).edit().remove(KEY_EVENT_RULE_ID).apply();
    }

    private final Long getEventId(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, 0);
        if (sharedPreferences.contains(KEY_EVENT_ID)) {
            return Long.valueOf(sharedPreferences.getLong(KEY_EVENT_ID, -1L));
        }
        return null;
    }

    private final Long getEventRuleId(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, 0);
        if (sharedPreferences.contains(KEY_EVENT_RULE_ID)) {
            return Long.valueOf(sharedPreferences.getLong(KEY_EVENT_RULE_ID, -1L));
        }
        return null;
    }

    private final void saveEventId(Context context, long eventId) {
        context.getSharedPreferences(PREF_NAME, 0).edit().putLong(KEY_EVENT_ID, eventId).apply();
    }

    private final void saveEventRuleId(Context context, long eventId) {
        context.getSharedPreferences(PREF_NAME, 0).edit().putLong(KEY_EVENT_RULE_ID, eventId).apply();
    }

    public final void addRewardEvent(@NotNull Context context) {
        String lastPathSegment;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        if (hasWrittenEvent(context)) {
            return;
        }
        if (!hasCalendarPermission(context)) {
            jumpToAppSettings(context);
            return;
        }
        Long writableCalendarId = getWritableCalendarId(context);
        if (writableCalendarId == null) {
            insertByIntent(context);
            return;
        }
        long jCalendarMillis = calendarMillis(1, 9, 0);
        long jCalendarMillis2 = calendarMillis(1, 9, 5);
        ContentValues contentValues = new ContentValues();
        contentValues.put("dtstart", Long.valueOf(jCalendarMillis));
        contentValues.put("dtend", Long.valueOf(jCalendarMillis2));
        contentValues.put("title", context.getString(R$string.key45_fd));
        contentValues.put("calendar_id", writableCalendarId);
        contentValues.put("eventTimezone", TimeZone.getDefault().getID());
        contentValues.put("customAppPackage", context.getPackageName());
        try {
            Uri uriInsert = context.getContentResolver().insert(CalendarContract.Events.CONTENT_URI, contentValues);
            if (uriInsert == null || (lastPathSegment = uriInsert.getLastPathSegment()) == null || (longOrNull = StringsKt.toLongOrNull(lastPathSegment)) == null) {
                return;
            }
            long jLongValue = longOrNull.longValue();
            addReminder(context, jLongValue);
            saveEventId(context, jLongValue);
        } catch (Exception unused) {
            insertByIntent(context);
        }
        ILLIi.ILil(context, R$string.key145_fd);
    }

    public final void addRewardEventWithRule(@NotNull Context context, int dayCount) {
        String lastPathSegment;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        if (dayCount > 0 && !hasWrittenRuleEvent(context)) {
            if (!hasCalendarPermission(context)) {
                jumpToAppSettings(context);
                return;
            }
            Long writableCalendarId = getWritableCalendarId(context);
            if (writableCalendarId == null) {
                return;
            }
            long jCalendarMillis = calendarMillis(1, 9, 30);
            long jCalendarMillis2 = calendarMillis(1, 9, 35);
            ContentValues contentValues = new ContentValues();
            contentValues.put("dtstart", Long.valueOf(jCalendarMillis));
            contentValues.put("dtend", Long.valueOf(jCalendarMillis2));
            contentValues.put("title", context.getString(R$string.key144_fd));
            contentValues.put("calendar_id", writableCalendarId);
            contentValues.put("eventTimezone", TimeZone.getDefault().getID());
            contentValues.put("rrule", "FREQ=DAILY;COUNT=" + dayCount);
            contentValues.put("customAppPackage", context.getPackageName());
            try {
                Uri uriInsert = context.getContentResolver().insert(CalendarContract.Events.CONTENT_URI, contentValues);
                if (uriInsert == null || (lastPathSegment = uriInsert.getLastPathSegment()) == null || (longOrNull = StringsKt.toLongOrNull(lastPathSegment)) == null) {
                    return;
                }
                long jLongValue = longOrNull.longValue();
                addReminder(context, jLongValue);
                saveEventRuleId(context, jLongValue);
                ILLIi.ILil(context, R$string.key145_fd);
            } catch (Exception unused) {
            }
        }
    }

    public final boolean canInsertCalendarEvent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent data = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI);
        Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
        Intrinsics.checkNotNullExpressionValue(context.getPackageManager().queryIntentActivities(data, 0), "queryIntentActivities(...)");
        return !r3.isEmpty();
    }

    public final void deleteRewardEvent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long eventId = getEventId(context);
        if (eventId != null) {
            try {
                Uri uriWithAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, eventId.longValue());
                Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                context.getContentResolver().delete(uriWithAppendedId, null, null);
            } catch (Exception unused) {
            }
            clearEventId(context);
            ILLIi.ILil(context, R$string.key146_fd);
        }
    }

    public final void deleteRewardEventWithRule(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long eventRuleId = getEventRuleId(context);
        if (eventRuleId != null) {
            try {
                Uri uriWithAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, eventRuleId.longValue());
                Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                context.getContentResolver().delete(uriWithAppendedId, null, null);
            } catch (Exception unused) {
            }
            clearEventRuleId(context);
            ILLIi.ILil(context, R$string.key146_fd);
        }
    }

    @Nullable
    public final Long getWritableCalendarId(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Cursor cursorQuery = context.getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, new String[]{"_id"}, "visible=1\nAND sync_events=1\nAND calendar_access_level>=500", null, null);
            if (cursorQuery == null) {
                return null;
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                Long lValueOf = Long.valueOf(cursor2.moveToFirst() ? cursor2.getLong(0) : 1L);
                CloseableKt.closeFinally(cursor, null);
                return lValueOf;
            } finally {
            }
        } catch (Exception unused) {
            return 1L;
        }
    }

    public final boolean hasCalendarPermission(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (ContextCompat.checkSelfPermission(context, "android.permission.READ_CALENDAR") == 0) && (ContextCompat.checkSelfPermission(context, "android.permission.WRITE_CALENDAR") == 0);
    }

    public final boolean hasWrittenEvent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREF_NAME, 0).contains(KEY_EVENT_ID);
    }

    public final boolean hasWrittenRuleEvent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREF_NAME, 0).contains(KEY_EVENT_RULE_ID);
    }

    public final void insertByIntent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (canInsertCalendarEvent(context)) {
            long jCalendarMillis = calendarMillis(1, 9, 0);
            Intent intentAddFlags = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra("beginTime", jCalendarMillis).putExtra("endTime", calendarMillis(1, 9, 5)).putExtra("title", context.getString(R$string.key45_fd)).putExtra("eventTimezone", TimeZone.getDefault().getID()).putExtra("minutes", 5).putExtra(TJAdUnitConstants.String.METHOD, 1).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentAddFlags);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void jumpToAppSettings(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null));
        intent.addFlags(268435456);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    public final void jumpToCalendarEvent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long eventId = getEventId(context);
        if (eventId != null) {
            Uri uriWithAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, eventId.longValue());
            Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
            Intent data = new Intent("android.intent.action.VIEW").setData(uriWithAppendedId);
            Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
            data.setFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, data);
        }
    }

    public final void requestCalendarPermission(@NotNull Activity activity, int requestCode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ActivityCompat.requestPermissions(activity, new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"}, requestCode);
    }

    private CalendarRewardHelper() {
    }

    private final long calendarMillis(int daysAfter, int hour, int minute) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, daysAfter);
        calendar.set(11, hour);
        calendar.set(12, minute);
        calendar.set(13, 0);
        return calendar.getTimeInMillis();
    }
}
