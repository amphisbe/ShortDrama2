package p065LiL;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX WARN: Method from annotation default annotation not found: protobuf */
/* JADX INFO: renamed from: Li丨L.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface InterfaceC1286ILl {
    boolean active() default false;

    boolean createInDb() default true;

    boolean generateConstructors() default true;

    boolean generateGettersSetters() default true;

    llL1ii[] indexes() default {};

    String nameInDb() default "";

    String schema() default "default";
}
