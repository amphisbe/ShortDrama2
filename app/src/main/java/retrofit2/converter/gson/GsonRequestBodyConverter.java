package retrofit2.converter.gson;

import com.google.gson.I1I;
import com.google.gson.Lil;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import p028IILLI.ILil;
import retrofit2.Converter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
    private static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final Lil adapter;
    private final I1I gson;

    @Override // retrofit2.Converter
    public RequestBody convert(T t) throws IOException {
        Buffer buffer = new Buffer();
        ILil iLilIIi1 = this.gson.iIi1(new OutputStreamWriter(buffer.outputStream(), UTF_8));
        this.adapter.mo4432IL(iLilIIi1, t);
        iLilIIi1.close();
        return RequestBody.create(MEDIA_TYPE, buffer.readByteString());
    }

    public GsonRequestBodyConverter(I1I i1i, Lil lil) {
        this.gson = i1i;
        this.adapter = lil;
    }
}
