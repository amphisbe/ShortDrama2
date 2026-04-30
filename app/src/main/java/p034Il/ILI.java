package p034Il;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import io.adjoe.sdk.internal.C3403lIII;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I丨l.丨ILI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ILI extends Lambda implements Function0 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ C3403lIII f911ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ Map f912;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILI(C3403lIII c3403lIII, Map map) {
        super(0);
        this.f911ill = c3403lIII;
        this.f912 = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = this.f911ill.m10892L111().getWritableDatabase();
        for (Map.Entry entry : this.f912.entrySet()) {
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("package_name", (String) entry.getKey());
            contentValues.put("image_data", (byte[]) entry.getValue());
            writableDatabase.beginTransaction();
            if (writableDatabase.insertWithOnConflict("PartnerAppIcon", null, contentValues, 4) == -1) {
                writableDatabase.update("PartnerAppIcon", contentValues, "package_name = ?", new String[]{entry.getKey()});
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        }
        return Unit.INSTANCE;
    }
}
