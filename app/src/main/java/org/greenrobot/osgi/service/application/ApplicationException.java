package org.greenrobot.osgi.service.application;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ApplicationException extends Exception {
    public static final int APPLICATION_DUPLICATE_SCHEDULE_ID = 5;
    public static final int APPLICATION_EXITVALUE_NOT_AVAILABLE = 6;
    public static final int APPLICATION_INTERNAL_ERROR = 3;
    public static final int APPLICATION_INVALID_STARTUP_ARGUMENT = 7;
    public static final int APPLICATION_LOCKED = 1;
    public static final int APPLICATION_NOT_LAUNCHABLE = 2;
    public static final int APPLICATION_SCHEDULING_FAILED = 4;
    private static final long serialVersionUID = -7173190453622508207L;
    private final int errorCode;

    public ApplicationException(int i) {
        this.errorCode = i;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public ApplicationException(int i, Throwable th) {
        super(th);
        this.errorCode = i;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return super.getCause();
    }

    public ApplicationException(int i, String str) {
        super(str);
        this.errorCode = i;
    }

    public ApplicationException(int i, String str, Throwable th) {
        super(str, th);
        this.errorCode = i;
    }
}
