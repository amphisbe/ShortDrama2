package p139il1Li;

import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: i丨l1Li.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ArrayDeque f30785IL1Iii;

    /* JADX INFO: renamed from: i丨l1Li.I丨L$IL1Iii */
    public static final class IL1Iii implements iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f30786I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f30787IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f30788ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f30789Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final String f16559IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final boolean f16560lLi1LL;

        public IL1Iii(StackTraceElement stackTraceElement) {
            Intrinsics.checkNotNullParameter(stackTraceElement, "stackTraceElement");
            String methodName = stackTraceElement.getMethodName();
            Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
            this.f30787IL1Iii = methodName;
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            this.f30788ILil = className;
            this.f30786I1I = stackTraceElement.getFileName();
            this.f16559IL = stackTraceElement.getFileName();
            this.f30789Ilil = stackTraceElement.getLineNumber();
            this.f16560lLi1LL = !C3509Lil.f30820IL1Iii.m11091IL(className);
        }

        @Override // p139il1Li.iILLL1
        public final JSONObject a() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put("function", this.f30787IL1Iii).put("module", this.f30788ILil).put("filename", this.f30786I1I).put("abs_path", this.f16559IL).put("lineno", this.f30789Ilil).put("in_app", this.f16560lLi1LL);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
    }

    public IL(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.f30785IL1Iii = new ArrayDeque();
        for (StackTraceElement stackTraceElement : throwable.getStackTrace()) {
            ArrayDeque arrayDeque = this.f30785IL1Iii;
            Intrinsics.checkNotNullExpressionValue(stackTraceElement, "get(...)");
            arrayDeque.push(new IL1Iii(stackTraceElement));
        }
    }

    @Override // p139il1Li.iILLL1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("frames", C3509Lil.f30820IL1Iii.IL1Iii(this.f30785IL1Iii));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
