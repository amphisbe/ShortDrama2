package io.grpc;

import io.grpc.IL1Iii;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import p016IiL.ILL;
import p016IiL.LlLI1;
import p016IiL.l;
import p016IiL.lIiI;
import p016IiL.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class Status {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public static final IL1Iii.L11I f30685I11L;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static final IL1Iii.iILLL1 f30693llliI;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static final IL1Iii.iILLL1 f16041lL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Throwable f30694I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Code f30695IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30696ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final List f16031IL = ILil();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Status f30688Ilil = Code.OK.toStatus();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Status f16039lLi1LL = Code.CANCELLED.toStatus();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Status f16035iILLL1 = Code.UNKNOWN.toStatus();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final Status f16032IiL = Code.INVALID_ARGUMENT.toStatus();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final Status f16034L11I = Code.DEADLINE_EXCEEDED.toStatus();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final Status f16040il = Code.NOT_FOUND.toStatus();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final Status f30687ILL = Code.ALREADY_EXISTS.toStatus();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final Status f16033Ll1 = Code.PERMISSION_DENIED.toStatus();

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final Status f16036lIiI = Code.UNAUTHENTICATED.toStatus();

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final Status f16030ILl = Code.RESOURCE_EXHAUSTED.toStatus();

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final Status f30689Lil = Code.FAILED_PRECONDITION.toStatus();

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final Status f30690LlLI1 = Code.ABORTED.toStatus();

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final Status f16038llL1ii = Code.OUT_OF_RANGE.toStatus();

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final Status f16037lIlii = Code.UNIMPLEMENTED.toStatus();

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final Status f30691iIi1 = Code.INTERNAL.toStatus();

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final Status f30692iIlLiL = Code.UNAVAILABLE.toStatus();

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final Status f30686I11li1 = Code.DATA_LOSS.toStatus();

    public enum Code {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);

        private final int value;
        private final byte[] valueAscii;

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] valueAscii() {
            return this.valueAscii;
        }

        public int value() {
            return this.value;
        }

        Code(int i) {
            this.value = i;
            this.valueAscii = Integer.toString(i).getBytes(lLi1LL.f21441IL1Iii);
        }

        public Status toStatus() {
            return (Status) Status.f16031IL.get(this.value);
        }
    }

    public static final class I1I implements IL1Iii.L11I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final byte[] f30697IL1Iii = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

        public I1I() {
        }
    }

    public static final class ILil implements IL1Iii.L11I {
        public ILil() {
        }
    }

    public Status(Code code) {
        this(code, null, null);
    }

    public Status(Code code, String str, Throwable th) {
        this.f30695IL1Iii = (Code) LlLI1.m415lIlii(code, "code");
        this.f30696ILil = str;
        this.f30694I1I = th;
    }

    public static String I1I(Status status) {
        if (status.f30696ILil == null) {
            return status.f30695IL1Iii.toString();
        }
        return status.f30695IL1Iii + ": " + status.f30696ILil;
    }

    public static List ILil() {
        TreeMap treeMap = new TreeMap();
        for (Code code : Code.values()) {
            Status status = (Status) treeMap.put(Integer.valueOf(code.value()), new Status(code));
            if (status != null) {
                throw new IllegalStateException("Code value duplication between " + status.m10979lLi1LL().name() + " & " + code.name());
            }
        }
        return Collections.unmodifiableList(new ArrayList(treeMap.values()));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Status m10976IL(int i) {
        if (i >= 0) {
            List list = f16031IL;
            if (i < list.size()) {
                return (Status) list.get(i);
            }
        }
        return f16035iILLL1.m10977IiL("Unknown code " + i);
    }

    public Throwable Ilil() {
        return this.f30694I1I;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Status m10977IiL(String str) {
        return lIiI.IL1Iii(this.f30696ILil, str) ? this : new Status(this.f30695IL1Iii, str, this.f30694I1I);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m10978iILLL1() {
        return this.f30696ILil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Code m10979lLi1LL() {
        return this.f30695IL1Iii;
    }

    static {
        f16041lL = IL1Iii.iILLL1.m10975IL("grpc-status", false, new ILil());
        I1I i1i = new I1I();
        f30685I11L = i1i;
        f30693llliI = IL1Iii.iILLL1.m10975IL("grpc-message", false, i1i);
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        ILL.ILil iLilM395IL = ILL.ILil(this).m395IL("code", this.f30695IL1Iii.name()).m395IL("description", this.f30696ILil);
        Throwable th = this.f30694I1I;
        Object objIlil = th;
        if (th != null) {
            objIlil = l.Ilil(th);
        }
        return iLilM395IL.m395IL("cause", objIlil).toString();
    }
}
