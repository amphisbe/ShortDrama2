package p136iiIiiL;

import LliLiLl.IL;
import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.widget.MediaPlayerView;
import java.util.concurrent.CopyOnWriteArrayList;
import p026I1L.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I1I implements lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final CopyOnWriteArrayList f30755IL1Iii = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i丨iIiiL.I1I$I1I, reason: collision with other inner class name */
    public class C1071I1I implements MediaPlayer.OnErrorListener {
        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            for (int i3 = 0; i3 < I1I.this.f30755IL1Iii.size(); i3++) {
                ((IL) I1I.this.f30755IL1Iii.get(i3)).I1I();
            }
            return false;
        }

        public C1071I1I() {
        }
    }

    public class IL1Iii implements MediaPlayer.OnPreparedListener {
        public IL1Iii() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            mediaPlayer.start();
            for (int i = 0; i < I1I.this.f30755IL1Iii.size(); i++) {
                ((IL) I1I.this.f30755IL1Iii.get(i)).IL1Iii();
            }
        }
    }

    public class ILil implements MediaPlayer.OnCompletionListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ MediaPlayerView f16118ill;

        public ILil(MediaPlayerView mediaPlayerView) {
            this.f16118ill = mediaPlayerView;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.reset();
            for (int i = 0; i < I1I.this.f30755IL1Iii.size(); i++) {
                ((IL) I1I.this.f30755IL1Iii.get(i)).ILil();
            }
            this.f16118ill.ILil();
        }
    }

    @Override // p136iiIiiL.lLi1LL
    public View Ilil(Context context) {
        return new MediaPlayerView(context);
    }

    @Override // p136iiIiiL.lLi1LL
    public void addPlayListener(IL il2) {
        if (this.f30755IL1Iii.contains(il2)) {
            return;
        }
        this.f30755IL1Iii.add(il2);
    }

    @Override // p136iiIiiL.lLi1LL
    public void removePlayListener(IL il2) {
        if (il2 != null) {
            this.f30755IL1Iii.remove(il2);
        } else {
            this.f30755IL1Iii.clear();
        }
    }

    @Override // p136iiIiiL.lLi1LL
    /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
    public boolean mo11071IL(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // p136iiIiiL.lLi1LL
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo11074iILLL1(MediaPlayerView mediaPlayerView) {
        mediaPlayerView.Ilil();
    }

    @Override // p136iiIiiL.lLi1LL
    /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
    public void mo11076lLi1LL(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override // p136iiIiiL.lLi1LL
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public void ILil(MediaPlayerView mediaPlayerView, LocalMedia localMedia) {
        String strM7229iILLL1 = localMedia.m7229iILLL1();
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        mediaPlayerView.getSurfaceView().setZOrderOnTop(p026I1L.I1I.m1092iILLL1(strM7229iILLL1));
        mediaPlayer.setLooping(iILLL1.I1I().m1103IL().f21872LIlLi);
        mediaPlayerView.m7297lLi1LL(strM7229iILLL1);
    }

    @Override // p136iiIiiL.lLi1LL
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo11072IiL(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    @Override // p136iiIiiL.lLi1LL
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void I1I(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayerM7296IL = mediaPlayerView.m7296IL();
        mediaPlayerM7296IL.setOnPreparedListener(new IL1Iii());
        mediaPlayerM7296IL.setOnCompletionListener(new ILil(mediaPlayerView));
        mediaPlayerM7296IL.setOnErrorListener(new C1071I1I());
    }

    @Override // p136iiIiiL.lLi1LL
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void IL1Iii(MediaPlayerView mediaPlayerView) {
        mediaPlayerView.Ilil();
    }
}
