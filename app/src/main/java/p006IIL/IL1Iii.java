package p006IIL;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii extends Dialog {
    public abstract View getNegativeButton();

    public abstract List getPermissionsToRequest();

    public abstract View getPositiveButton();

    public IL1Iii(Context context, int i) {
        super(context, i);
    }
}
