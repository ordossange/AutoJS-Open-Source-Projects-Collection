package vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2;

import io.reactivex.Observable;
import okhttp3.ResponseBody;
import retrofit2.http.GET;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes2.dex */
public interface oSemz8 {
    @Streaming
    @GET
    Observable<ResponseBody> download(@Url String str);
}
