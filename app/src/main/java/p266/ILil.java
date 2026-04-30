package p266;

import androidx.annotation.NonNull;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Charset f33968IL1Iii = Charset.forName("UTF-8");

    void IL1Iii(@NonNull MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
