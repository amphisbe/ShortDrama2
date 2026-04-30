package com.luck.picture.lib.adapter.holder;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.entity.LocalMedia;
import java.io.IOException;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PreviewAudioHolder extends BasePreviewHolder {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public final MediaPlayer.OnErrorListener f27589I11li1;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public TextView f27590ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public SeekBar f7864ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public ImageView f27591Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public ImageView f27592LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public TextView f7865Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Handler f7866L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public Runnable f27593iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final MediaPlayer.OnCompletionListener f27594iIlLiL;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public TextView f7867lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f7868lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public MediaPlayer f7869llL1ii;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public ImageView f7870il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final MediaPlayer.OnPreparedListener f7871lL;

    public class I1I implements MediaPlayer.OnPreparedListener {
        public I1I() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (!mediaPlayer.isPlaying()) {
                PreviewAudioHolder.this.m7145LlIl();
                PreviewAudioHolder.this.llI();
                PreviewAudioHolder.this.m7151LLlI1(true);
            } else {
                PreviewAudioHolder.this.f7864ILl.setMax(mediaPlayer.getDuration());
                PreviewAudioHolder.this.m7142L11();
                PreviewAudioHolder.this.m7150();
            }
        }
    }

    public class IL1Iii implements MediaPlayer.OnCompletionListener {
        public IL1Iii() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            PreviewAudioHolder.this.m7145LlIl();
            PreviewAudioHolder.this.llI();
            PreviewAudioHolder.this.m7151LLlI1(true);
        }
    }

    public class ILL implements View.OnClickListener {
        public ILL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BasePreviewHolder.IL1Iii iL1Iii = PreviewAudioHolder.this.f7843IiL;
            if (iL1Iii != null) {
                iL1Iii.IL1Iii();
            }
        }
    }

    public class ILil implements MediaPlayer.OnErrorListener {
        public ILil() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            PreviewAudioHolder.this.llI();
            PreviewAudioHolder.this.m7151LLlI1(true);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewAudioHolder$I丨L, reason: invalid class name */
    public class IL implements Runnable {
        public IL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentPosition = PreviewAudioHolder.this.f7869llL1ii.getCurrentPosition();
            String strILil = LIIiL.IL.ILil(currentPosition);
            if (!TextUtils.equals(strILil, PreviewAudioHolder.this.f7867lIiI.getText())) {
                PreviewAudioHolder.this.f7867lIiI.setText(strILil);
                if (((long) PreviewAudioHolder.this.f7869llL1ii.getDuration()) - currentPosition > 1000) {
                    PreviewAudioHolder.this.f7864ILl.setProgress((int) currentPosition);
                } else {
                    PreviewAudioHolder previewAudioHolder = PreviewAudioHolder.this;
                    previewAudioHolder.f7864ILl.setProgress(previewAudioHolder.f7869llL1ii.getDuration());
                }
            }
            PreviewAudioHolder.this.f7866L11I.postDelayed(this, 1000 - (currentPosition % 1000));
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewAudioHolder$I丨iL, reason: invalid class name */
    public class IiL implements View.OnClickListener {
        public IiL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewAudioHolder.this.m7147ill();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewAudioHolder$Ll丨1, reason: invalid class name */
    public class Ll1 implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ LocalMedia f7879ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ String f7880;

        public Ll1(LocalMedia localMedia, String str) {
            this.f7879ill = localMedia;
            this.f7880 = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (!LIIiL.iILLL1.IL1Iii()) {
                    PreviewAudioHolder.this.f7843IiL.I1I(this.f7879ill.m7241lIlii());
                    if (PreviewAudioHolder.this.Ilil()) {
                        PreviewAudioHolder.this.m7143L111();
                    } else if (PreviewAudioHolder.this.f7868lIlii) {
                        PreviewAudioHolder.this.m7148l1IIi1();
                    } else {
                        PreviewAudioHolder.this.m7152(this.f7880);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewAudioHolder$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements View.OnClickListener {
        public L11I() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewAudioHolder.this.LL1IL();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewAudioHolder$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements View.OnLongClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ LocalMedia f7882ill;

        public iILLL1(LocalMedia localMedia) {
            this.f7882ill = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BasePreviewHolder.IL1Iii iL1Iii = PreviewAudioHolder.this.f7843IiL;
            if (iL1Iii == null) {
                return false;
            }
            iL1Iii.ILil(this.f7882ill);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewAudioHolder$lIi丨I, reason: invalid class name */
    public class lIiI implements View.OnLongClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ LocalMedia f7884ill;

        public lIiI(LocalMedia localMedia) {
            this.f7884ill = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BasePreviewHolder.IL1Iii iL1Iii = PreviewAudioHolder.this.f7843IiL;
            if (iL1Iii == null) {
                return false;
            }
            iL1Iii.ILil(this.f7884ill);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewAudioHolder$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements p262lILiL.ILL {
        public lLi1LL() {
        }

        @Override // p262lILiL.ILL
        public void IL1Iii(View view, float f, float f2) {
            BasePreviewHolder.IL1Iii iL1Iii = PreviewAudioHolder.this.f7843IiL;
            if (iL1Iii != null) {
                iL1Iii.IL1Iii();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewAudioHolder$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2528il implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        public C2528il() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                seekBar.setProgress(i);
                PreviewAudioHolder.this.m7149iILLl(i);
                if (PreviewAudioHolder.this.Ilil()) {
                    PreviewAudioHolder.this.f7869llL1ii.seekTo(seekBar.getProgress());
                }
            }
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void ILil(View view) {
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public void mo7125L11I() {
        this.f7868lIlii = false;
        m7141IIi();
        m7151LLlI1(true);
    }

    public final void llI() {
        this.f7868lIlii = false;
        this.f7869llL1ii.stop();
        this.f7869llL1ii.reset();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m7149iILLl(int i) {
        this.f7867lIiI.setText(LIIiL.IL.ILil(i));
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: 丨il */
    public void mo7129il() {
        this.f7868lIlii = false;
        this.f7866L11I.removeCallbacks(this.f27593iIi1);
        m7144LIll();
        llI();
        m7151LLlI1(true);
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void ILL() {
        this.f7866L11I.removeCallbacks(this.f27593iIi1);
        if (this.f7869llL1ii != null) {
            m7144LIll();
            this.f7869llL1ii.release();
            this.f7869llL1ii = null;
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public boolean Ilil() {
        MediaPlayer mediaPlayer = this.f7869llL1ii;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m7141IIi() {
        this.f7869llL1ii.setOnCompletionListener(this.f27594iIlLiL);
        this.f7869llL1ii.setOnErrorListener(this.f27589I11li1);
        this.f7869llL1ii.setOnPreparedListener(this.f7871lL);
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: I丨iL */
    public void mo7123IiL(LocalMedia localMedia) {
        this.f7844iILLL1.setOnLongClickListener(new iILLL1(localMedia));
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m7142L11() {
        this.f7866L11I.post(this.f27593iIi1);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m7143L111() {
        this.f7869llL1ii.pause();
        this.f7868lIlii = true;
        m7151LLlI1(false);
        m7145LlIl();
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m7144LIll() {
        this.f7869llL1ii.setOnCompletionListener(null);
        this.f7869llL1ii.setOnErrorListener(null);
        this.f7869llL1ii.setOnPreparedListener(null);
    }

    public final void LL1IL() {
        long progress = ((long) this.f7864ILl.getProgress()) + 3000;
        if (progress >= this.f7864ILl.getMax()) {
            SeekBar seekBar = this.f7864ILl;
            seekBar.setProgress(seekBar.getMax());
        } else {
            this.f7864ILl.setProgress((int) progress);
        }
        m7149iILLl(this.f7864ILl.getProgress());
        this.f7869llL1ii.seekTo(this.f7864ILl.getProgress());
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m7145LlIl() {
        this.f7866L11I.removeCallbacks(this.f27593iIi1);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m7146L1l(boolean z) {
        this.f27591Lil.setEnabled(z);
        this.f27592LlLI1.setEnabled(z);
        if (z) {
            this.f27591Lil.setAlpha(1.0f);
            this.f27592LlLI1.setAlpha(1.0f);
        } else {
            this.f27591Lil.setAlpha(0.5f);
            this.f27592LlLI1.setAlpha(0.5f);
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo7126iILLL1() {
        this.f7844iILLL1.setOnViewTapListener(new lLi1LL());
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final void m7147ill() {
        long progress = ((long) this.f7864ILl.getProgress()) - 3000;
        if (progress <= 0) {
            this.f7864ILl.setProgress(0);
        } else {
            this.f7864ILl.setProgress((int) progress);
        }
        m7149iILLl(this.f7864ILl.getProgress());
        this.f7869llL1ii.seekTo(this.f7864ILl.getProgress());
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m7148l1IIi1() {
        this.f7869llL1ii.seekTo(this.f7864ILl.getProgress());
        this.f7869llL1ii.start();
        m7142L11();
        m7150();
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo7128lLi1LL(LocalMedia localMedia, int i, int i2) {
        this.f27590ILL.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R$drawable.ps_ic_audio_play_cover, 0, 0);
    }

    public PreviewAudioHolder(View view) {
        super(view);
        this.f7866L11I = new Handler(Looper.getMainLooper());
        this.f7869llL1ii = new MediaPlayer();
        this.f7868lIlii = false;
        this.f27593iIi1 = new IL();
        this.f27594iIlLiL = new IL1Iii();
        this.f27589I11li1 = new ILil();
        this.f7871lL = new I1I();
        this.f7870il = (ImageView) view.findViewById(R$id.iv_play_video);
        this.f27590ILL = (TextView) view.findViewById(R$id.tv_audio_name);
        this.f7867lIiI = (TextView) view.findViewById(R$id.tv_current_time);
        this.f7865Ll1 = (TextView) view.findViewById(R$id.tv_total_duration);
        this.f7864ILl = (SeekBar) view.findViewById(R$id.music_seek_bar);
        this.f27591Lil = (ImageView) view.findViewById(R$id.iv_play_back);
        this.f27592LlLI1 = (ImageView) view.findViewById(R$id.iv_play_fast);
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void IL1Iii(LocalMedia localMedia, int i) {
        String strM7229iILLL1 = localMedia.m7229iILLL1();
        String strM1910lLi1LL = LIIiL.IL.m1910lLi1LL(localMedia.LlLI1());
        String strIlil = LIIiL.Ll1.Ilil(localMedia.llI());
        mo7128lLi1LL(localMedia, -1, -1);
        StringBuilder sb = new StringBuilder();
        sb.append(localMedia.m7241lIlii());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(strM1910lLi1LL);
        sb.append(" - ");
        sb.append(strIlil);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb.toString());
        String str = strM1910lLi1LL + " - " + strIlil;
        int iIndexOf = sb.indexOf(str);
        int length = str.length() + iIndexOf;
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(LIIiL.lLi1LL.IL1Iii(this.itemView.getContext(), 12.0f)), iIndexOf, length, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-10132123), iIndexOf, length, 17);
        this.f27590ILL.setText(spannableStringBuilder);
        this.f7865Ll1.setText(LIIiL.IL.ILil(localMedia.m7242llL1ii()));
        this.f7864ILl.setMax((int) localMedia.m7242llL1ii());
        m7146L1l(false);
        this.f27591Lil.setOnClickListener(new IiL());
        this.f27592LlLI1.setOnClickListener(new L11I());
        this.f7864ILl.setOnSeekBarChangeListener(new C2528il());
        this.itemView.setOnClickListener(new ILL());
        this.f7870il.setOnClickListener(new Ll1(localMedia, strM7229iILLL1));
        this.itemView.setOnLongClickListener(new lIiI(localMedia));
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo7124Ll1() {
        if (Ilil()) {
            m7143L111();
        } else {
            m7148l1IIi1();
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m7150() {
        m7142L11();
        m7146L1l(true);
        this.f7870il.setImageResource(R$drawable.ps_ic_audio_stop);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m7151LLlI1(boolean z) {
        m7145LlIl();
        if (z) {
            this.f7864ILl.setProgress(0);
            this.f7867lIiI.setText("00:00");
        }
        m7146L1l(false);
        this.f7870il.setImageResource(R$drawable.ps_ic_audio_play);
        BasePreviewHolder.IL1Iii iL1Iii = this.f7843IiL;
        if (iL1Iii != null) {
            iL1Iii.I1I(null);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m7152(String str) {
        try {
            if (p026I1L.I1I.I1I(str)) {
                this.f7869llL1ii.setDataSource(this.itemView.getContext(), Uri.parse(str));
            } else {
                this.f7869llL1ii.setDataSource(str);
            }
            this.f7869llL1ii.prepare();
            this.f7869llL1ii.seekTo(this.f7864ILl.getProgress());
            this.f7869llL1ii.start();
            this.f7868lIlii = false;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
