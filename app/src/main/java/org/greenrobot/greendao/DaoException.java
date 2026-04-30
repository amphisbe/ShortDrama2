package org.greenrobot.greendao;

import android.database.SQLException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class DaoException extends SQLException {
    private static final long serialVersionUID = -5877937327907457779L;

    public DaoException() {
    }

    public DaoException(String str) {
        super(str);
    }

    public DaoException(String str, Throwable th) {
        super(str);
        safeInitCause(th);
    }

    public void safeInitCause(Throwable th) {
        try {
            initCause(th);
        } catch (Throwable th2) {
            IL.ILil("Could not set initial cause", th2);
            IL.ILil("Initial cause is:", th);
        }
    }

    public DaoException(Throwable th) {
        safeInitCause(th);
    }
}
