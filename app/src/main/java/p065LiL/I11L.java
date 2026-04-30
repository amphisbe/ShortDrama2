package p065LiL;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface I11L {
    iIi1[] joinProperties() default {};

    String referencedJoinProperty() default "";
}
