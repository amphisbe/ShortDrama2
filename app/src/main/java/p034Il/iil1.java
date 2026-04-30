package p034Il;

import android.database.sqlite.SQLiteDatabase;
import io.adjoe.sdk.internal.C3403lIII;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import p139il1Li.L111;

/* JADX INFO: renamed from: I丨l.iil1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class iil1 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ C3403lIII f869ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ Collection f870;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iil1(C3403lIII c3403lIII, Collection collection) {
        super(0);
        this.f869ill = c3403lIII;
        this.f870 = collection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = this.f869ill.m10892L111().getWritableDatabase();
        StringBuilder sbIL1Iii = L111.IL1Iii("package_name IN (");
        sbIL1Iii.append(CollectionsKt.joinToString$default(this.f870, ",", null, null, 0, null, LII.f800ill, 30, null));
        sbIL1Iii.append(')');
        writableDatabase.delete("AppList", sbIL1Iii.toString(), (String[]) this.f870.toArray(new String[0]));
        return Unit.INSTANCE;
    }
}
