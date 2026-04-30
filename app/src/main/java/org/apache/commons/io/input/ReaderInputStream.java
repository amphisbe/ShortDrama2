package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ReaderInputStream extends InputStream implements AutoCloseable {
    private static final int DEFAULT_BUFFER_SIZE = 1024;
    private final CharsetEncoder encoder;
    private final CharBuffer encoderIn;
    private final ByteBuffer encoderOut;
    private boolean endOfInput;
    private CoderResult lastCoderResult;
    private final Reader reader;

    public ReaderInputStream(Reader reader, CharsetEncoder charsetEncoder) {
        this(reader, charsetEncoder, 1024);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        CoderResult coderResult;
        int i3 = 0;
        while (i2 > 0) {
            if (this.encoderOut.position() <= 0) {
                if (!this.endOfInput && ((coderResult = this.lastCoderResult) == null || coderResult.isUnderflow())) {
                    this.encoderIn.compact();
                    int iPosition = this.encoderIn.position();
                    int i4 = this.reader.read(this.encoderIn.array(), iPosition, this.encoderIn.remaining());
                    if (i4 == -1) {
                        this.endOfInput = true;
                    } else {
                        this.encoderIn.position(iPosition + i4);
                    }
                    this.encoderIn.flip();
                }
                this.lastCoderResult = this.encoder.encode(this.encoderIn, this.encoderOut, this.endOfInput);
                if (this.endOfInput && this.encoderOut.position() == 0) {
                    break;
                }
            } else {
                this.encoderOut.flip();
                int iMin = Math.min(this.encoderOut.remaining(), i2);
                this.encoderOut.get(bArr, i, iMin);
                i += iMin;
                i2 -= iMin;
                i3 += iMin;
                this.encoderOut.compact();
            }
        }
        if (i3 == 0 && this.endOfInput) {
            return -1;
        }
        return i3;
    }

    public ReaderInputStream(Reader reader, CharsetEncoder charsetEncoder, int i) {
        this.encoderOut = ByteBuffer.allocate(128);
        this.reader = reader;
        this.encoder = charsetEncoder;
        CharBuffer charBufferAllocate = CharBuffer.allocate(i);
        this.encoderIn = charBufferAllocate;
        charBufferAllocate.flip();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.reader.close();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReaderInputStream(Reader reader, Charset charset, int i) {
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this(reader, charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction), i);
    }

    public ReaderInputStream(Reader reader, Charset charset) {
        this(reader, charset, 1024);
    }

    public ReaderInputStream(Reader reader, String str, int i) {
        this(reader, Charset.forName(str), i);
    }

    public ReaderInputStream(Reader reader, String str) {
        this(reader, str, 1024);
    }

    public ReaderInputStream(Reader reader) {
        this(reader, Charset.defaultCharset());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
