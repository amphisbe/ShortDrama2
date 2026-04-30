package io.grpc;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class StatusException extends Exception {
    private static final long serialVersionUID = -660954903976144640L;
    private final boolean fillInStackTrace;
    private final Status status;
    private final IL1Iii trailers;

    public StatusException(Status status) {
        this(status, null);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this.fillInStackTrace ? super.fillInStackTrace() : this;
    }

    public final IL1Iii getTrailers() {
        return null;
    }

    public StatusException(Status status, IL1Iii iL1Iii) {
        this(status, iL1Iii, true);
    }

    public final Status getStatus() {
        return this.status;
    }

    public StatusException(Status status, IL1Iii iL1Iii, boolean z) {
        super(Status.I1I(status), status.Ilil());
        this.status = status;
        this.fillInStackTrace = z;
        fillInStackTrace();
    }
}
