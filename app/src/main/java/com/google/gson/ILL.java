package com.google.gson;

import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ILL {
    public static IiL I1I(Reader reader) {
        try {
            p028IILLI.IL1Iii iL1Iii = new p028IILLI.IL1Iii(reader);
            IiL iiLILil = ILil(iL1Iii);
            if (!iiLILil.Ilil() && iL1Iii.llI() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return iiLILil;
        } catch (MalformedJsonException e) {
            throw new JsonSyntaxException(e);
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        } catch (NumberFormatException e3) {
            throw new JsonSyntaxException(e3);
        }
    }

    public static IiL ILil(p028IILLI.IL1Iii iL1Iii) {
        boolean zLlLI1 = iL1Iii.LlLI1();
        iL1Iii.m1132(true);
        try {
            try {
                return com.google.gson.internal.ILL.IL1Iii(iL1Iii);
            } catch (OutOfMemoryError e) {
                throw new JsonParseException("Failed parsing JSON source: " + iL1Iii + " to Json", e);
            } catch (StackOverflowError e2) {
                throw new JsonParseException("Failed parsing JSON source: " + iL1Iii + " to Json", e2);
            }
        } finally {
            iL1Iii.m1132(zLlLI1);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IiL m6870IL(String str) {
        return I1I(new StringReader(str));
    }

    public IiL IL1Iii(String str) {
        return m6870IL(str);
    }
}
