package org.greenrobot.greendao.gradle;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.codehaus.groovy.runtime.MethodClosure;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0005¨\u0006\u0006"}, d2 = {"Closure", "Lorg/codehaus/groovy/runtime/MethodClosure;", "P", "R", "block", "Lkotlin/Function1;", "greendao-gradle-plugin"}, k = 2, mv = {1, 1, 15})
public final class UtilKt {
    @NotNull
    public static final <P, R> MethodClosure Closure(@NotNull Function1<? super P, ? extends R> function1) {
        return new MethodClosure(function1, "invoke");
    }
}
