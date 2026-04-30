package io.grpc;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class StatusRuntimeException extends RuntimeException {
    private static final long serialVersionUID = 1950934672280720624L;
    private final boolean fillInStackTrace;
    private final Status status;
    private final IL1Iii trailers;

    public StatusRuntimeException(Status status) {
        this(status, null);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this.fillInStackTrace ? super.fillInStackTrace() : this;
    }

    public final IL1Iii getTrailers() {
        return null;
    }

    public StatusRuntimeException(Status status, IL1Iii iL1Iii) {
        this(status, iL1Iii, true);
    }

    public final Status getStatus() {
        return this.status;
    }

    public StatusRuntimeException(Status status, IL1Iii iL1Iii, boolean z) {
        super(Status.I1I(status), status.Ilil());
        this.status = status;
        this.fillInStackTrace = z;
        fillInStackTrace();
    }
}
