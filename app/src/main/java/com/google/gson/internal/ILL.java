package com.google.gson.internal;

import com.google.gson.IiL;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.L11I;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ILL {

    public static final class ILil extends Writer implements AutoCloseable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Appendable f7643ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final IL1Iii f7644 = new IL1Iii();

        public static class IL1Iii implements CharSequence {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public char[] f7645ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public String f7646;

            public IL1Iii() {
            }

            public void IL1Iii(char[] cArr) {
                this.f7645ill = cArr;
                this.f7646 = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f7645ill[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f7645ill.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f7645ill, i, i2 - i);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f7646 == null) {
                    this.f7646 = new String(this.f7645ill);
                }
                return this.f7646;
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            this.f7644.IL1Iii(cArr);
            this.f7643ill.append(this.f7644, i, i2 + i);
        }

        public ILil(Appendable appendable) {
            this.f7643ill = appendable;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f7643ill.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f7643ill.append((char) i);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i, int i2) throws IOException {
            this.f7643ill.append(charSequence, i, i2);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i, int i2) throws IOException {
            Objects.requireNonNull(str);
            this.f7643ill.append(str, i, i2 + i);
        }
    }

    public static Writer I1I(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new ILil(appendable);
    }

    public static void ILil(IiL iiL, p028IILLI.ILil iLil) {
        TypeAdapters.f7705ILLIi.mo4432IL(iLil, iiL);
    }

    public static IiL IL1Iii(p028IILLI.IL1Iii iL1Iii) {
        boolean z;
        try {
            try {
                iL1Iii.llI();
                z = false;
                try {
                    return (IiL) TypeAdapters.f7705ILLIi.ILil(iL1Iii);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return L11I.f7634ill;
                    }
                    throw new JsonSyntaxException(e);
                }
            } catch (MalformedJsonException e2) {
                throw new JsonSyntaxException(e2);
            } catch (IOException e3) {
                throw new JsonIOException(e3);
            } catch (NumberFormatException e4) {
                throw new JsonSyntaxException(e4);
            }
        } catch (EOFException e5) {
            e = e5;
            z = true;
        }
    }
}
