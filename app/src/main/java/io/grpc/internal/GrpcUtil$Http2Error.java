package io.grpc.internal;

import io.grpc.Status;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NO_ERROR' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class GrpcUtil$Http2Error {
    private static final /* synthetic */ GrpcUtil$Http2Error[] $VALUES;
    public static final GrpcUtil$Http2Error CANCEL;
    public static final GrpcUtil$Http2Error COMPRESSION_ERROR;
    public static final GrpcUtil$Http2Error CONNECT_ERROR;
    public static final GrpcUtil$Http2Error ENHANCE_YOUR_CALM;
    public static final GrpcUtil$Http2Error FLOW_CONTROL_ERROR;
    public static final GrpcUtil$Http2Error FRAME_SIZE_ERROR;
    public static final GrpcUtil$Http2Error HTTP_1_1_REQUIRED;
    public static final GrpcUtil$Http2Error INADEQUATE_SECURITY;
    public static final GrpcUtil$Http2Error INTERNAL_ERROR;
    public static final GrpcUtil$Http2Error NO_ERROR;
    public static final GrpcUtil$Http2Error PROTOCOL_ERROR;
    public static final GrpcUtil$Http2Error REFUSED_STREAM;
    public static final GrpcUtil$Http2Error SETTINGS_TIMEOUT;
    public static final GrpcUtil$Http2Error STREAM_CLOSED;
    private static final GrpcUtil$Http2Error[] codeMap;
    private final int code;
    private final Status status;

    static {
        Status status = Status.f30692iIlLiL;
        GrpcUtil$Http2Error grpcUtil$Http2Error = new GrpcUtil$Http2Error("NO_ERROR", 0, 0, status);
        NO_ERROR = grpcUtil$Http2Error;
        Status status2 = Status.f30691iIi1;
        GrpcUtil$Http2Error grpcUtil$Http2Error2 = new GrpcUtil$Http2Error("PROTOCOL_ERROR", 1, 1, status2);
        PROTOCOL_ERROR = grpcUtil$Http2Error2;
        GrpcUtil$Http2Error grpcUtil$Http2Error3 = new GrpcUtil$Http2Error("INTERNAL_ERROR", 2, 2, status2);
        INTERNAL_ERROR = grpcUtil$Http2Error3;
        GrpcUtil$Http2Error grpcUtil$Http2Error4 = new GrpcUtil$Http2Error("FLOW_CONTROL_ERROR", 3, 3, status2);
        FLOW_CONTROL_ERROR = grpcUtil$Http2Error4;
        GrpcUtil$Http2Error grpcUtil$Http2Error5 = new GrpcUtil$Http2Error("SETTINGS_TIMEOUT", 4, 4, status2);
        SETTINGS_TIMEOUT = grpcUtil$Http2Error5;
        GrpcUtil$Http2Error grpcUtil$Http2Error6 = new GrpcUtil$Http2Error("STREAM_CLOSED", 5, 5, status2);
        STREAM_CLOSED = grpcUtil$Http2Error6;
        GrpcUtil$Http2Error grpcUtil$Http2Error7 = new GrpcUtil$Http2Error("FRAME_SIZE_ERROR", 6, 6, status2);
        FRAME_SIZE_ERROR = grpcUtil$Http2Error7;
        GrpcUtil$Http2Error grpcUtil$Http2Error8 = new GrpcUtil$Http2Error("REFUSED_STREAM", 7, 7, status);
        REFUSED_STREAM = grpcUtil$Http2Error8;
        GrpcUtil$Http2Error grpcUtil$Http2Error9 = new GrpcUtil$Http2Error("CANCEL", 8, 8, Status.f16039lLi1LL);
        CANCEL = grpcUtil$Http2Error9;
        GrpcUtil$Http2Error grpcUtil$Http2Error10 = new GrpcUtil$Http2Error("COMPRESSION_ERROR", 9, 9, status2);
        COMPRESSION_ERROR = grpcUtil$Http2Error10;
        GrpcUtil$Http2Error grpcUtil$Http2Error11 = new GrpcUtil$Http2Error("CONNECT_ERROR", 10, 10, status2);
        CONNECT_ERROR = grpcUtil$Http2Error11;
        GrpcUtil$Http2Error grpcUtil$Http2Error12 = new GrpcUtil$Http2Error("ENHANCE_YOUR_CALM", 11, 11, Status.f16030ILl.m10977IiL("Bandwidth exhausted"));
        ENHANCE_YOUR_CALM = grpcUtil$Http2Error12;
        GrpcUtil$Http2Error grpcUtil$Http2Error13 = new GrpcUtil$Http2Error("INADEQUATE_SECURITY", 12, 12, Status.f16033Ll1.m10977IiL("Permission denied as protocol is not secure enough to call"));
        INADEQUATE_SECURITY = grpcUtil$Http2Error13;
        GrpcUtil$Http2Error grpcUtil$Http2Error14 = new GrpcUtil$Http2Error("HTTP_1_1_REQUIRED", 13, 13, Status.f16035iILLL1);
        HTTP_1_1_REQUIRED = grpcUtil$Http2Error14;
        $VALUES = new GrpcUtil$Http2Error[]{grpcUtil$Http2Error, grpcUtil$Http2Error2, grpcUtil$Http2Error3, grpcUtil$Http2Error4, grpcUtil$Http2Error5, grpcUtil$Http2Error6, grpcUtil$Http2Error7, grpcUtil$Http2Error8, grpcUtil$Http2Error9, grpcUtil$Http2Error10, grpcUtil$Http2Error11, grpcUtil$Http2Error12, grpcUtil$Http2Error13, grpcUtil$Http2Error14};
        codeMap = buildHttp2CodeMap();
    }

    public static GrpcUtil$Http2Error forCode(long j) {
        GrpcUtil$Http2Error[] grpcUtil$Http2ErrorArr = codeMap;
        if (j >= grpcUtil$Http2ErrorArr.length || j < 0) {
            return null;
        }
        return grpcUtil$Http2ErrorArr[(int) j];
    }

    public static GrpcUtil$Http2Error valueOf(String str) {
        return (GrpcUtil$Http2Error) Enum.valueOf(GrpcUtil$Http2Error.class, str);
    }

    public static GrpcUtil$Http2Error[] values() {
        return (GrpcUtil$Http2Error[]) $VALUES.clone();
    }

    public long code() {
        return this.code;
    }

    public Status status() {
        return this.status;
    }

    private GrpcUtil$Http2Error(String str, int i, int i2, Status status) {
        this.code = i2;
        String str2 = "HTTP/2 error code: " + name();
        if (status.m10978iILLL1() != null) {
            str2 = str2 + " (" + status.m10978iILLL1() + ")";
        }
        this.status = status.m10977IiL(str2);
    }

    private static GrpcUtil$Http2Error[] buildHttp2CodeMap() {
        GrpcUtil$Http2Error[] grpcUtil$Http2ErrorArrValues = values();
        GrpcUtil$Http2Error[] grpcUtil$Http2ErrorArr = new GrpcUtil$Http2Error[((int) grpcUtil$Http2ErrorArrValues[grpcUtil$Http2ErrorArrValues.length - 1].code()) + 1];
        for (GrpcUtil$Http2Error grpcUtil$Http2Error : grpcUtil$Http2ErrorArrValues) {
            grpcUtil$Http2ErrorArr[(int) grpcUtil$Http2Error.code()] = grpcUtil$Http2Error;
        }
        return grpcUtil$Http2ErrorArr;
    }

    public static Status statusForCode(long j) {
        GrpcUtil$Http2Error grpcUtil$Http2ErrorForCode = forCode(j);
        if (grpcUtil$Http2ErrorForCode == null) {
            return Status.m10976IL(INTERNAL_ERROR.status().m10979lLi1LL().value()).m10977IiL("Unrecognized HTTP/2 error code: " + j);
        }
        return grpcUtil$Http2ErrorForCode.status();
    }
}
