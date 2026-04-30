package androidx.databinding;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Target({ElementType.ANNOTATION_TYPE})
public @interface BindingMethod {
    String attribute();

    String method();

    Class type();
}
