package p066LlIl;

import com.bumptech.glide.load.data.lLi1LL;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii implements lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ByteBuffer f23228IL1Iii;

    /* JADX INFO: renamed from: LlIl丨.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0068IL1Iii implements lLi1LL.IL1Iii {
        @Override // com.bumptech.glide.load.data.lLi1LL.IL1Iii
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public lLi1LL ILil(ByteBuffer byteBuffer) {
            return new IL1Iii(byteBuffer);
        }

        @Override // com.bumptech.glide.load.data.lLi1LL.IL1Iii
        public Class IL1Iii() {
            return ByteBuffer.class;
        }
    }

    @Override // com.bumptech.glide.load.data.lLi1LL
    public void ILil() {
    }

    @Override // com.bumptech.glide.load.data.lLi1LL
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public ByteBuffer IL1Iii() {
        this.f23228IL1Iii.position(0);
        return this.f23228IL1Iii;
    }

    public IL1Iii(ByteBuffer byteBuffer) {
        this.f23228IL1Iii = byteBuffer;
    }
}
