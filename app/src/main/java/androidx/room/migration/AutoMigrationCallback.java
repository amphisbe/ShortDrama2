package androidx.room.migration;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.sqlite.db.SupportSQLiteDatabase;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface AutoMigrationCallback {
    void onPostMigrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase);
}
