package io.adjoe.protection;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class iIlLiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final TimeZone f30509IL1Iii = TimeZone.getTimeZone("GMT");

    public static String IL1Iii(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setLenient(false);
        simpleDateFormat.setTimeZone(f30509IL1Iii);
        return simpleDateFormat.format(date);
    }
}
