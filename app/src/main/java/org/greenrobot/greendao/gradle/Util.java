package org.greenrobot.greendao.gradle;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u000e"}, d2 = {"Lorg/greenrobot/greendao/gradle/Util;", "", "()V", "containsIgnoreSpaces", "", "file", "Ljava/io/File;", BidResponsed.KEY_TOKEN, "", "buffer", "charset", "Ljava/nio/charset/Charset;", "stream", "Ljava/io/InputStream;", "greendao-gradle-plugin"}, k = 1, mv = {1, 1, 15})
public final class Util {
    public static final Util INSTANCE = new Util();

    public final boolean containsIgnoreSpaces(@NotNull File file, @NotNull char[] token, @NotNull char[] buffer, @NotNull Charset charset) {
        return containsIgnoreSpaces(new FileInputStream(file), token, buffer, charset);
    }

    public final boolean containsIgnoreSpaces(@NotNull InputStream stream, @NotNull char[] token, @NotNull char[] buffer, @NotNull Charset charset) {
        int i;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(stream, charset), 8192);
        try {
            int length = token.length;
            int i2 = 0;
            do {
                i = bufferedReader.read(buffer);
                int i3 = i - 1;
                if (i3 >= 0) {
                    int i4 = 0;
                    while (true) {
                        char c = buffer[i4];
                        if (i2 == 0) {
                            if (c == token[0]) {
                                i2 = 1;
                            }
                        } else if (c == token[i2]) {
                            i2++;
                            if (i2 == length) {
                                CloseableKt.closeFinally(bufferedReader, null);
                                return true;
                            }
                        } else if (c != ' ' && c != '\t' && c != '\r' && c != '\n') {
                            i2 = 0;
                        }
                        if (i4 == i3) {
                            break;
                        }
                        i4++;
                    }
                }
            } while (i >= 0);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedReader, null);
            return false;
        } finally {
        }
    }

    private Util() {
    }
}
