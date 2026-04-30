package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class iIlLiL extends BaseAudioProcessor {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f25608I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f25609IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f25610ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public byte[] f25611Ilil = Util.EMPTY_BYTE_ARRAY;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f5234IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f5235iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f5236lLi1LL;

    public void I1I(int i, int i2) {
        this.f25609IL1Iii = i;
        this.f25610ILil = i2;
    }

    public long IL1Iii() {
        return this.f5235iILLL1;
    }

    public void ILil() {
        this.f5235iILLL1 = 0L;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.encoding != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        this.f25608I1I = true;
        return (this.f25609IL1Iii == 0 && this.f25610ILil == 0) ? AudioProcessor.AudioFormat.NOT_SET : audioFormat;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public void onFlush() {
        if (this.f25608I1I) {
            this.f25608I1I = false;
            int i = this.f25610ILil;
            int i2 = this.inputAudioFormat.bytesPerFrame;
            this.f25611Ilil = new byte[i * i2];
            this.f5234IL = this.f25609IL1Iii * i2;
        }
        this.f5236lLi1LL = 0;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public void onQueueEndOfStream() {
        if (this.f25608I1I) {
            int i = this.f5236lLi1LL;
            if (i > 0) {
                this.f5235iILLL1 += (long) (i / this.inputAudioFormat.bytesPerFrame);
            }
            this.f5236lLi1LL = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public void onReset() {
        this.f25611Ilil = Util.EMPTY_BYTE_ARRAY;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int i;
        if (super.isEnded() && (i = this.f5236lLi1LL) > 0) {
            replaceOutputBuffer(i).put(this.f25611Ilil, 0, this.f5236lLi1LL).flip();
            this.f5236lLi1LL = 0;
        }
        return super.getOutput();
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        if (super.isEnded() && this.f5236lLi1LL == 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i != 0) {
            int iMin = Math.min(i, this.f5234IL);
            this.f5235iILLL1 += (long) (iMin / this.inputAudioFormat.bytesPerFrame);
            this.f5234IL -= iMin;
            byteBuffer.position(iPosition + iMin);
            if (this.f5234IL > 0) {
                return;
            }
            int i2 = i - iMin;
            int length = (this.f5236lLi1LL + i2) - this.f25611Ilil.length;
            ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(length);
            int iConstrainValue = Util.constrainValue(length, 0, this.f5236lLi1LL);
            byteBufferReplaceOutputBuffer.put(this.f25611Ilil, 0, iConstrainValue);
            int iConstrainValue2 = Util.constrainValue(length - iConstrainValue, 0, i2);
            byteBuffer.limit(byteBuffer.position() + iConstrainValue2);
            byteBufferReplaceOutputBuffer.put(byteBuffer);
            byteBuffer.limit(iLimit);
            int i3 = i2 - iConstrainValue2;
            int i4 = this.f5236lLi1LL - iConstrainValue;
            this.f5236lLi1LL = i4;
            byte[] bArr = this.f25611Ilil;
            System.arraycopy(bArr, iConstrainValue, bArr, 0, i4);
            byteBuffer.get(this.f25611Ilil, this.f5236lLi1LL, i3);
            this.f5236lLi1LL += i3;
            byteBufferReplaceOutputBuffer.flip();
        }
    }
}
